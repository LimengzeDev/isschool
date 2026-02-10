package com.xckj.isptchat.model;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.UriUtils;
import com.hyphenate.util.VersionUtils;
import com.tencent.tbs.reader.ITbsReader;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.isptchat.R;
import java.io.File;

public class EaseCompat {
    private static final String TAG = "EaseCompat";

    public static void openImage(Activity activity, int i) {
        Intent intent;
        if (VersionUtils.isTargetQ(activity)) {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        } else {
            intent = new Intent("android.intent.action.GET_CONTENT");
        }
        intent.setType("image/*");
        intent.addCategory("android.intent.category.OPENABLE");
        activity.startActivityForResult(intent, i);
    }

    public static void openImage(Fragment fragment, int i) {
        Intent intent;
        if (VersionUtils.isTargetQ(fragment.getActivity())) {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
        } else if (Build.VERSION.SDK_INT < 19) {
            intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
        } else {
            intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        }
        intent.setType("image/*");
        fragment.startActivityForResult(intent, i);
    }

    public static void openFile(File file, Activity activity) {
        Uri fileUri = FileUtils.getFileUri(activity, file);
        if (isVideoFile(activity, file.getName())) {
            fileUri = Uri.parse(file.getAbsolutePath());
        }
        openFile(fileUri, activity);
    }

    public static void openFile(Uri uri, String str, Activity activity) {
        if (openApk(activity, uri)) {
            return;
        }
        EMLog.e(TAG, "openFile uri = " + uri + " type = " + str);
        String fileNameByUri = UriUtils.getFileNameByUri(activity, uri);
        Intent intent = new Intent("android.intent.action.VIEW");
        setIntentByType(activity, fileNameByUri, intent);
        intent.addFlags(1);
        intent.setDataAndType(uri, str);
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            EMLog.e(TAG, e.getMessage());
            Toast.makeText(activity, "Can't find proper app to open this file", 1).show();
        }
    }

    public static void openFile(Uri uri, Activity activity) {
        String mimeType = UriUtils.getMimeType(activity, uri);
        if (IsStringUtil.isEmpty(mimeType) || TextUtils.equals(mimeType, "application/octet-stream")) {
            mimeType = getMimeType(activity, UriUtils.getFileNameByUri(activity, uri));
        }
        EMLog.d(TAG, "mimeType = " + mimeType);
        openFile(uri, mimeType, activity);
    }

    public static int getSupportedWindowType() {
        return Build.VERSION.SDK_INT >= 26 ? 2038 : 2003;
    }

    public static String getMimeType(Context context, File file) {
        return getMimeType(context, file.getName());
    }

    public static String getMimeType(Context context, String str) {
        Resources resources = context.getResources();
        return checkSuffix(str, resources.getStringArray(R.array.ease_image_file_suffix)) ? "image/*" : checkSuffix(str, resources.getStringArray(R.array.ease_video_file_suffix)) ? "video/*" : checkSuffix(str, resources.getStringArray(R.array.ease_audio_file_suffix)) ? "audio/*" : checkSuffix(str, resources.getStringArray(R.array.ease_file_file_suffix)) ? "text/plain" : checkSuffix(str, resources.getStringArray(R.array.ease_word_file_suffix)) ? "application/msword" : checkSuffix(str, resources.getStringArray(R.array.ease_excel_file_suffix)) ? "application/vnd.ms-excel" : checkSuffix(str, resources.getStringArray(R.array.ease_pdf_file_suffix)) ? "application/pdf" : checkSuffix(str, resources.getStringArray(R.array.ease_apk_file_suffix)) ? "application/vnd.android.package-archive" : "application/octet-stream";
    }

    public static boolean isVideoFile(Context context, String str) {
        return checkSuffix(str, context.getResources().getStringArray(R.array.ease_video_file_suffix));
    }

    public static void setIntentByType(Context context, String str, Intent intent) {
        Resources resources = context.getResources();
        if (checkSuffix(str, resources.getStringArray(R.array.ease_audio_file_suffix)) || checkSuffix(str, resources.getStringArray(R.array.ease_video_file_suffix))) {
            intent.addFlags(67108864);
            intent.putExtra("oneshot", 0);
            intent.putExtra("configchange", 0);
        } else if (checkSuffix(str, resources.getStringArray(R.array.ease_image_file_suffix))) {
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
        } else if (checkSuffix(str, resources.getStringArray(R.array.ease_excel_file_suffix)) || checkSuffix(str, resources.getStringArray(R.array.ease_word_file_suffix)) || checkSuffix(str, resources.getStringArray(R.array.ease_pdf_file_suffix))) {
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
        } else {
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
        }
    }

    public static boolean openApk(Context context, Uri uri) {
        String fileNameByUri = UriUtils.getFileNameByUri(context, uri);
        String filePath = UriUtils.getFilePath(context, uri);
        if (fileNameByUri.endsWith(".apk")) {
            if (IsStringUtil.isEmpty(filePath) || !new File(filePath).exists()) {
                Toast.makeText(context, "Can't find proper app to open this file", 1).show();
                return true;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".fileProvider", new File(filePath));
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(1);
                intent.setDataAndType(uriForFile, getMimeType(context, fileNameByUri));
                context.startActivity(intent);
            } else {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                intent2.setFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
                intent2.setDataAndType(Uri.fromFile(new File(filePath)), getMimeType(context, fileNameByUri));
                context.startActivity(intent2);
            }
            return true;
        }
        return false;
    }

    private static boolean checkSuffix(String str, String[] strArr) {
        if (!IsStringUtil.isEmpty(str) && strArr != null && strArr.length > 0) {
            for (String str2 : strArr) {
                if (str.toLowerCase().endsWith(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String getPath(Context context, Uri uri) {
        return UriUtils.getFilePath(context, uri);
    }
}