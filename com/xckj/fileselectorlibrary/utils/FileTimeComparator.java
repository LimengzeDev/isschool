package com.xckj.fileselectorlibrary.utils;

import android.text.TextUtils;
import com.xckj.fileselectorlibrary.model.FileInfo;
import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;

public class FileTimeComparator implements Comparator<FileInfo> {
    @Override // java.util.Comparator
    public int compare(FileInfo fileInfo, FileInfo fileInfo2) {
        int compare;
        if (TextUtils.isDigitsOnly(fileInfo.getTime()) && TextUtils.isDigitsOnly(fileInfo.getTime())) {
            compare = Collator.getInstance(Locale.getDefault()).compare(fileInfo.getTime(), fileInfo2.getTime());
        } else {
            compare = Collator.getInstance(Locale.CHINA).compare(fileInfo.getTime(), fileInfo2.getTime());
        }
        return compare * (-1);
    }
}