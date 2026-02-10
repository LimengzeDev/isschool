package org.mockito.cglib.core;

import java.util.ArrayList;
import org.mockito.asm.ClassAdapter;
import org.mockito.asm.ClassReader;

public class ClassNameReader {
    private static final EarlyExitException EARLY_EXIT = new EarlyExitException();

    private ClassNameReader() {
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private static class EarlyExitException extends RuntimeException {
        private EarlyExitException() {
        }
    }

    public static String getClassName(ClassReader classReader) {
        return getClassInfo(classReader)[0];
    }

    public static String[] getClassInfo(ClassReader classReader) {
        final ArrayList arrayList = new ArrayList();
        try {
            classReader.accept(new ClassAdapter(null) { // from class: org.mockito.cglib.core.ClassNameReader.1
                @Override // org.mockito.asm.ClassAdapter, org.mockito.asm.ClassVisitor
                public void visit(int i, int i2, String str, String str2, String str3, String[] strArr) {
                    arrayList.add(str.replace('/', '.'));
                    if (str3 != null) {
                        arrayList.add(str3.replace('/', '.'));
                    }
                    for (String str4 : strArr) {
                        arrayList.add(str4.replace('/', '.'));
                    }
                    throw ClassNameReader.EARLY_EXIT;
                }
            }, 6);
        } catch (EarlyExitException unused) {
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}