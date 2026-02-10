package com.xckj.fileselectorlibrary.selector;

import java.io.File;
import java.io.FileFilter;
import java.util.List;

public class FileContainsFieldsFilter implements FileFilter {
    private List<String> fieldsList;

    public FileContainsFieldsFilter(List<String> list) {
        this.fieldsList = list;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        if (this.fieldsList.isEmpty() || file.isDirectory()) {
            return true;
        }
        for (String str : this.fieldsList) {
            if (file.getName().contains(str)) {
                return true;
            }
        }
        return false;
    }
}