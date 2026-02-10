package com.xckj.fileselectorlibrary.utils;

import android.content.Context;
import android.os.storage.StorageManager;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.fileselectorlibrary.R;
import com.xckj.fileselectorlibrary.model.FileInfo;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.io.FileFilter;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class FileSelectorUtil {
    public static final String FILE_SELECT_TYPE_ALL = "*";
    public static final String FILE_SELECT_TYPE_AUDIO = "audio";
    public static final String FILE_SELECT_TYPE_DOCUMENT = "document";
    public static final String FILE_SELECT_TYPE_IMAGE = "image";
    public static final String FILE_SELECT_TYPE_VIDEO = "video";
    public static final String RECEIVER_CHANGE_SELECT_NUM = "file_select_change_select_num";
    public static int REQUEST_CODE_REQUEST_PERMISSION = 2296;
    private static final ArrayList<FileInfo> fileInfos = new ArrayList<>();
    public static int maxSelectCount = 1;

    public static void addFileInfo(FileInfo fileInfo) {
        fileInfos.add(fileInfo);
    }

    public static void removeFileInfo(FileInfo fileInfo) {
        fileInfos.remove(fileInfo);
    }

    public static void removeFileInfo(String str) {
        Iterator<FileInfo> it = fileInfos.iterator();
        while (it.hasNext()) {
            FileInfo next = it.next();
            if (next.getFilePath().equals(str)) {
                fileInfos.remove(next);
                return;
            }
        }
    }

    public static void cleanFileInfo() {
        fileInfos.clear();
    }

    public static int getFileInfoCount() {
        return fileInfos.size();
    }

    public static ArrayList<FileInfo> getFileInfoData() {
        return fileInfos;
    }

    public static String getFileSzie(Long l) {
        if (l.longValue() >= Config.DEFAULT_MAX_FILE_LENGTH) {
            return (l.longValue() / Config.DEFAULT_MAX_FILE_LENGTH) + "MB";
        } else if (l.longValue() >= ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) {
            return (l.longValue() / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) + "KB";
        } else if (l.longValue() < ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) {
            return l + "B";
        } else {
            return "0KB";
        }
    }

    public static String FormetFileSize(long j) {
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        if (j == 0) {
            return "0B";
        }
        if (j < ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) {
            return decimalFormat.format(j) + "B";
        } else if (j < Config.DEFAULT_MAX_FILE_LENGTH) {
            return decimalFormat.format(j / 1024.0d) + "KB";
        } else if (j < 1073741824) {
            return decimalFormat.format(j / 1048576.0d) + "MB";
        } else {
            return decimalFormat.format(j / 1.073741824E9d) + "GB";
        }
    }

    public static String getStrTime(String str) {
        return new SimpleDateFormat("yyyy年MM月dd日 hh:mm").format(new Date(Long.valueOf(str).longValue() * 1000));
    }

    public static String getFileLastModifiedTime(File file) {
        Calendar calendar = Calendar.getInstance();
        long lastModified = file.lastModified();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        calendar.setTimeInMillis(lastModified);
        return simpleDateFormat.format(calendar.getTime());
    }

    public static String getStoragePath(Context context) {
        StorageManager storageManager = (StorageManager) context.getSystemService("storage");
        try {
            Class<?> cls = Class.forName("android.os.storage.StorageVolume");
            Method method = storageManager.getClass().getMethod("getVolumeList", new Class[0]);
            Method method2 = cls.getMethod("getPath", new Class[0]);
            Method method3 = cls.getMethod("isRemovable", new Class[0]);
            Object invoke = method.invoke(storageManager, new Object[0]);
            int length = Array.getLength(invoke);
            for (int i = 0; i < length; i++) {
                Object obj = Array.get(invoke, i);
                String str = (String) method2.invoke(obj, new Object[0]);
                if (((Boolean) method3.invoke(obj, new Object[0])).booleanValue()) {
                    return str;
                }
            }
            return null;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return null;
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public static int getFileTypeImageId(String str) {
        String[] strArr = {".jpg", ".jpeg", ".JPEG", ".gif", ".GIF", ".bmp", ".BMP", ".png", ".PNG"};
        if (checkSuffix(str, new String[]{"doc", "docx"})) {
            return R.drawable.word;
        }
        if (checkSuffix(str, new String[]{"ppt", "pptx"})) {
            return R.drawable.ppt;
        }
        if (checkSuffix(str, new String[]{"xls", "xlsx"})) {
            return R.drawable.xls;
        }
        if (checkSuffix(str, new String[]{"pdf"})) {
            return R.drawable.pdf;
        }
        if (checkSuffix(str, new String[]{"txt"})) {
            return R.drawable.txt;
        }
        if (checkSuffix(str, strArr)) {
            return R.drawable.image;
        }
        if (FileUtils.isAudioFile(str)) {
            return R.drawable.audio;
        }
        if (checkSuffix(str, new String[]{"zip", "rar", "7z", ".tar", ".gz"})) {
            return R.drawable.zip;
        }
        return R.drawable.file_common;
    }

    public static boolean checkSuffix(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str != null && str.toLowerCase().endsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static File[] fileFilter(File file) {
        return file.listFiles(new FileFilter() { // from class: com.xckj.fileselectorlibrary.utils.FileSelectorUtil.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return !file2.isHidden();
            }
        });
    }

    private static List<FileInfo> FilesInfo(File file, Context context) {
        ArrayList arrayList = new ArrayList();
        File[] fileFilter = fileFilter(file);
        if (fileFilter != null) {
            for (File file2 : fileFilter) {
                if (file2.isDirectory()) {
                    FilesInfo(file2, context);
                } else {
                    arrayList.add(getFileInfoFromFile(file2));
                }
            }
        }
        return arrayList;
    }

    public static List<FileInfo> getFileInfosFromFileArray(File[] fileArr) {
        ArrayList arrayList = new ArrayList();
        for (File file : fileArr) {
            arrayList.add(getFileInfoFromFile(file));
        }
        Collections.sort(arrayList, new FileNameComparator());
        return arrayList;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class FileNameComparator implements Comparator<FileInfo> {
        protected static final int FIRST = -1;
        protected static final int SECOND = 1;

        @Override // java.util.Comparator
        public int compare(FileInfo fileInfo, FileInfo fileInfo2) {
            return fileInfo.getFileName().compareToIgnoreCase(fileInfo2.getFileName());
        }
    }

    public static FileInfo getFileInfoFromFile(File file) {
        FileInfo fileInfo = new FileInfo();
        fileInfo.setFileName(file.getName());
        fileInfo.setFilePath(file.getPath());
        fileInfo.setFileSize(file.length());
        fileInfo.setTime(getFileLastModifiedTime(file));
        int lastIndexOf = file.getName().lastIndexOf(".");
        if (lastIndexOf > 0) {
            file.getName().substring(lastIndexOf + 1);
        }
        return fileInfo;
    }
}