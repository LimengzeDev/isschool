package com.example.is.utils.net;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.core.content.ContextCompat;
import com.example.is.R;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.tool.phoneOperation.PhoneOperationUtil;
import com.example.is.utils.ui.KeyboardUtil;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import com.xckj.base.Utils.tool.PhoneInfoUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.httplibrary.Cancelable;
import com.xckj.httplibrary.CommonHttpCallback;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.util.Calendar;
import java.util.List;

public class BlockAppUtil {
    private static final int DOWN_OVER = 2;
    private static final int DOWN_UPDATE = 1;
    private static Context allContext;
    private static Cancelable cancelable;
    private static ProgressDialog downloadDialog;
    private static Handler mHandler = new Handler() { // from class: com.example.is.utils.net.BlockAppUtil.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                BlockAppUtil.downloadDialog.setProgress(BlockAppUtil.progress);
            } else if (i != 2) {
            } else {
                if (BlockAppUtil.downloadDialog != null && BlockAppUtil.downloadDialog.isShowing()) {
                    BlockAppUtil.downloadDialog.dismiss();
                }
                BlockAppUtil.installApk(BlockAppUtil.allContext);
            }
        }
    };
    private static int progress;
    private static String saveFileName;

    /* JADX INFO: Access modifiers changed from: private */
    public static void installApk(Context context) {
        PackageInfo packageArchiveInfo;
        File file = new File(saveFileName);
        if (!file.exists()) {
            showAlert(context, context.getString(R.string.update_failed), context.getString(R.string.apk_is_delete_or_moved));
            progress = -1;
            return;
        }
        synchronized (context.getApplicationContext()) {
            packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(saveFileName, 0);
        }
        String str = null;
        if (packageArchiveInfo != null) {
            packageArchiveInfo.applicationInfo.sourceDir = saveFileName;
            packageArchiveInfo.applicationInfo.publicSourceDir = saveFileName;
            str = packageArchiveInfo.packageName;
        }
        if (str == null || str.equals("com.xckj.blockapp")) {
            showAlert(context, context.getString(R.string.update_failed), context.getString(R.string.apk_file_have_error));
            file.delete();
            progress = -1;
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(FileUtils.getFileUri(context, file), "application/vnd.android.package-archive");
        intent.setFlags(1);
        intent.addFlags(268435456);
        if (AppInfoUtil.isIntentAvaileble(context, intent)) {
            context.startActivity(intent);
        } else {
            ToastUtil.showToast(context, 2131820715);
        }
        progress = -1;
    }

    private static void showAlert(Context context, String str, String str2) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(context, 2131886361);
        iSAlertDialog.setTitle(str);
        iSAlertDialog.setMessage(str2);
        iSAlertDialog.show();
    }

    public static void startSanAPK(Activity activity, String str, String str2) {
        if ("com.xckj.blockapp".equals(str)) {
            str = "com.xckj.blockapp";
        }
        "com.xckj.blockapp".equals(str);
        if (!isAppInstall(activity, str)) {
            allContext = activity;
            showsanapk(activity, str2, ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/update/" + (str + ".apk"));
            return;
        }
        "com.xckj.blockapp".equals(str);
        PhoneOperationUtil.getInstance().controlPhoneBlock(activity, true);
    }

    private static void showsanapk(final Activity activity, final String str, final String str2) {
        if (ContextCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            PermissionDialog.showPermissionDialog(activity, activity.getString(2131821568), new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.net.BlockAppUtil.2
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    AndPermission.with(activity).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).onGranted(new Action() { // from class: com.example.is.utils.net.BlockAppUtil.2.2
                        public void onAction(List<String> list) {
                            BlockAppUtil.startDownload(activity, str, str2);
                        }
                    }).onDenied(new Action() { // from class: com.example.is.utils.net.BlockAppUtil.2.1
                        public void onAction(List<String> list) {
                            if (AndPermission.hasAlwaysDeniedPermission(activity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                                final SettingService permissionSetting = AndPermission.permissionSetting(activity);
                                ISAlertDialog iSAlertDialog2 = new ISAlertDialog(activity, 2131886361);
                                iSAlertDialog2.setTitle(2131822020);
                                iSAlertDialog2.setMessage(activity.getString(2131821568));
                                iSAlertDialog2.setCancelable(false);
                                iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.net.BlockAppUtil.2.1.1
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.execute();
                                    }
                                });
                                iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.net.BlockAppUtil.2.1.2
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.cancel();
                                    }
                                });
                                iSAlertDialog2.show();
                                return;
                            }
                            ToastUtil.showToast(activity, 2131821568);
                        }
                    }).start();
                }
            }, (ISAlertDialog.OnClickListener) null);
        } else {
            startDownload(activity, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startDownload(Context context, String str, String str2) {
        ProgressDialog progressDialog = new ProgressDialog(context);
        downloadDialog = progressDialog;
        progressDialog.setProgressStyle(1);
        downloadDialog.setTitle(R.string.toast_new_sanapk);
        downloadDialog.setButton(-2, context.getString(R.string.toast_stop), new DialogInterface.OnClickListener() { // from class: com.example.is.utils.net.BlockAppUtil.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                if (BlockAppUtil.cancelable == null || BlockAppUtil.cancelable.isCancelled()) {
                    return;
                }
                BlockAppUtil.cancelable.cancel();
            }
        });
        downloadDialog.setCancelable(false);
        downloadDialog.show();
        saveFileName = str2;
        if (IsStringUtil.isEmpty(str)) {
            return;
        }
        cancelable = ISHttpUtils.download(str, null, null, new CommonHttpCallback<File>() { // from class: com.example.is.utils.net.BlockAppUtil.4
            public void onFail(int i, String str3) {
            }

            public void onFail(String str3, String str4) {
            }

            public void onSuccess(File file) {
                BlockAppUtil.mHandler.sendEmptyMessage(2);
            }

            public void onFinish() {
                BlockAppUtil.downloadDialog.dismiss();
            }

            public void onProgress(double d) {
                BlockAppUtil.downloadDialog.setMax(100);
                BlockAppUtil.downloadDialog.setProgress((int) (d * 100.0d));
            }

            public void onCancelled() {
                BlockAppUtil.downloadDialog.dismiss();
            }
        }, saveFileName, true);
    }

    public static boolean isAppInstall(Context context, String str) {
        boolean z;
        if (str == null || "".equals(str)) {
            return false;
        }
        synchronized (context.getApplicationContext()) {
            try {
                try {
                    z = context.getPackageManager().getApplicationInfo(str, 0) != null;
                } catch (PackageManager.NameNotFoundException unused) {
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public static void exit(final Activity activity) {
        Calendar calendar = Calendar.getInstance();
        String str = "" + calendar.get(1) + (calendar.get(2) + 1) + calendar.get(5);
        if (IsStringUtil.isEmpty(str)) {
            return;
        }
        final String md5Coding = MDCodingUtil.md5Coding("ispad" + str);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle(R.string.alert_quit);
        final View inflate = LayoutInflater.from(activity).inflate(R.layout.back_home_layout, (ViewGroup) null);
        final EditText editText = (EditText) inflate.findViewById(R.id.back_home_ed);
        builder.setView(inflate);
        editText.setInputType(0);
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.example.is.utils.net.BlockAppUtil.5
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                EditText editText2 = editText;
                editText2.setSelection(editText2.getText().toString().length());
                if (KeyboardUtil.keyboardView != null) {
                    KeyboardUtil.showKeyboard();
                    return false;
                }
                new KeyboardUtil(inflate, activity, editText);
                KeyboardUtil.showKeyboard();
                return false;
            }
        });
        builder.setNegativeButton(2131820897, new DialogInterface.OnClickListener() { // from class: com.example.is.utils.net.BlockAppUtil.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                String obj = editText.getText().toString();
                String substring = md5Coding.substring(0, 6);
                if (!obj.equals("")) {
                    if (obj.equals(substring)) {
                        ISConstant.SHOW_NAR = true;
                        PhoneInfoUtil.showBar(activity);
                        BlockAppUtil.startSanAPK(activity, "com.xckj.blockapp", "http://app.ispt.com.cn/APP/block.apk");
                    }
                } else {
                    ToastUtil.showToast(activity, (int) R.string.pwd_empty_and_entry);
                }
                KeyboardUtil.keyboardView = null;
            }
        });
        builder.setPositiveButton(2131820797, new DialogInterface.OnClickListener() { // from class: com.example.is.utils.net.BlockAppUtil.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                KeyboardUtil.keyboardView = null;
            }
        });
        builder.setCancelable(false);
        builder.create().show();
    }
}