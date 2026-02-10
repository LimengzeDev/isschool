package org.mockito.cglib.core;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.security.AccessController;
import java.security.PrivilegedAction;
import org.mockito.asm.ClassReader;
import org.mockito.asm.ClassWriter;
import org.mockito.asm.util.TraceClassVisitor;

public class DebuggingClassWriter extends ClassWriter {
    public static final String DEBUG_LOCATION_PROPERTY = "cglib.debugLocation";
    private static String debugLocation;
    private static boolean traceEnabled;
    private String className;
    private String superName;

    static {
        String property = System.getProperty(DEBUG_LOCATION_PROPERTY);
        debugLocation = property;
        if (property != null) {
            PrintStream printStream = System.err;
            printStream.println("CGLIB debugging enabled, writing to '" + debugLocation + "'");
            try {
                Class.forName("org.mockito.asm.util.TraceClassVisitor");
                traceEnabled = true;
            } catch (Throwable unused) {
            }
        }
    }

    public DebuggingClassWriter(int i) {
        super(i);
    }

    @Override // org.mockito.asm.ClassWriter, org.mockito.asm.ClassVisitor
    public void visit(int i, int i2, String str, String str2, String str3, String[] strArr) {
        this.className = str.replace('/', '.');
        this.superName = str3.replace('/', '.');
        super.visit(i, i2, str, str2, str3, strArr);
    }

    public String getClassName() {
        return this.className;
    }

    public String getSuperName() {
        return this.superName;
    }

    @Override // org.mockito.asm.ClassWriter
    public byte[] toByteArray() {
        return (byte[]) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.mockito.cglib.core.DebuggingClassWriter.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                byte[] byteArray = DebuggingClassWriter.super.toByteArray();
                if (DebuggingClassWriter.debugLocation != null) {
                    String replace = DebuggingClassWriter.this.className.replace('.', File.separatorChar);
                    try {
                        new File(DebuggingClassWriter.debugLocation + File.separatorChar + replace).getParentFile().mkdirs();
                        File file = new File(DebuggingClassWriter.debugLocation);
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(file, replace + ".class")));
                        bufferedOutputStream.write(byteArray);
                        bufferedOutputStream.close();
                        if (DebuggingClassWriter.traceEnabled) {
                            File file2 = new File(DebuggingClassWriter.debugLocation);
                            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(new File(file2, replace + ".asm")));
                            ClassReader classReader = new ClassReader(byteArray);
                            PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(bufferedOutputStream2));
                            classReader.accept(new TraceClassVisitor(null, printWriter), 0);
                            printWriter.flush();
                            bufferedOutputStream2.close();
                        }
                    } catch (IOException e) {
                        throw new CodeGenerationException(e);
                    }
                }
                return byteArray;
            }
        });
    }
}