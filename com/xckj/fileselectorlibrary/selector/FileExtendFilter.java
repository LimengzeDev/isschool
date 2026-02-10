package com.xckj.fileselectorlibrary.selector;

import java.io.File;
import java.io.FileFilter;
import java.util.List;

public class FileExtendFilter implements FileFilter {
    private List<String> extList;

    public FileExtendFilter(List<String> list) {
        this.extList = list;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        if (this.extList.isEmpty() || file.isDirectory()) {
            return true;
        }
        for (String str : this.extList) {
            if (file.getName().toLowerCase().endsWith(str)) {
                return true;
            }
        }
        return false;
    }
}