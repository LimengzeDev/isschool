package com.tencent.tbs.reader;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class d {
    public static void a(File file) {
        File[] fileArr;
        if (file == null) {
            return;
        }
        if (!file.exists()) {
            throw new IllegalArgumentException(file + " does not exist");
        } else if (!file.isDirectory()) {
            throw new IllegalArgumentException(file + " is not a directory");
        } else {
            IOException e = null;
            try {
                fileArr = file.listFiles();
            } catch (Error e2) {
                e2.printStackTrace();
                fileArr = null;
            }
            if (fileArr == null) {
                throw new IOException("Failed to list contents of " + file);
            }
            for (File file2 : fileArr) {
                try {
                    b(file2);
                } catch (IOException e3) {
                    e = e3;
                }
            }
            if (e != null) {
                throw e;
            }
        }
    }

    public static void b(File file) {
        if (file == null) {
            return;
        }
        if (file.isDirectory() && file.getCanonicalPath().equals(file.getAbsolutePath())) {
            a(file);
        }
        boolean exists = file.exists();
        if (file.delete()) {
            return;
        }
        if (exists) {
            throw new IOException("Unable to delete file: " + file);
        }
        throw new FileNotFoundException("File does not exist: " + file);
    }
}