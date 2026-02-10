package org.mockito.cglib.transform;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import org.mockito.asm.Attribute;
import org.mockito.asm.ClassReader;
import org.mockito.cglib.core.ClassNameReader;
import org.mockito.cglib.core.DebuggingClassWriter;

public abstract class AbstractTransformTask extends AbstractProcessTask {
    private static final int CLASS_MAGIC = -889275714;
    private static final int ZIP_MAGIC = 1347093252;
    private boolean verbose;

    protected Attribute[] attributes() {
        return null;
    }

    protected abstract ClassTransformer getClassTransformer(String[] strArr);

    protected int getFlags() {
        return 0;
    }

    public void setVerbose(boolean z) {
        this.verbose = z;
    }

    @Override // org.mockito.cglib.transform.AbstractProcessTask
    protected void processFile(File file) throws Exception {
        if (isClassFile(file)) {
            processClassFile(file);
        } else if (isJarFile(file)) {
            processJarFile(file);
        } else {
            log("ignoring " + file.toURL(), 1);
        }
    }

    private void processClassFile(File file) throws Exception, FileNotFoundException, IOException, MalformedURLException {
        String[] classInfo = ClassNameReader.getClassInfo(getClassReader(file));
        DebuggingClassWriter debuggingClassWriter = new DebuggingClassWriter(1);
        ClassTransformer classTransformer = getClassTransformer(classInfo);
        if (classTransformer != null) {
            if (this.verbose) {
                log("processing " + file.toURL());
            }
            new TransformingClassGenerator(new ClassReaderGenerator(getClassReader(file), attributes(), getFlags()), classTransformer).generateClass(debuggingClassWriter);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(debuggingClassWriter.toByteArray());
            } finally {
                fileOutputStream.close();
            }
        }
    }

    private static ClassReader getClassReader(File file) throws Exception {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        try {
            return new ClassReader(bufferedInputStream);
        } finally {
            bufferedInputStream.close();
        }
    }

    protected boolean isClassFile(File file) throws IOException {
        return checkMagic(file, -889275714L);
    }

    protected void processJarFile(File file) throws Exception {
        if (this.verbose) {
            log("processing " + file.toURL());
        }
        File createTempFile = File.createTempFile(file.getName(), null, new File(file.getAbsoluteFile().getParent()));
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile, false);
            try {
                ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream);
                while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        break;
                    }
                    byte[] bytes = getBytes(zipInputStream);
                    if (!nextEntry.isDirectory()) {
                        if (new DataInputStream(new ByteArrayInputStream(bytes)).readInt() == CLASS_MAGIC) {
                            bytes = process(bytes);
                        } else if (this.verbose) {
                            log("ignoring " + nextEntry.toString());
                        }
                    }
                    ZipEntry zipEntry = new ZipEntry(nextEntry.getName());
                    zipEntry.setMethod(nextEntry.getMethod());
                    zipEntry.setComment(nextEntry.getComment());
                    zipEntry.setSize(bytes.length);
                    if (zipEntry.getMethod() == 0) {
                        CRC32 crc32 = new CRC32();
                        crc32.update(bytes);
                        zipEntry.setCrc(crc32.getValue());
                        zipEntry.setCompressedSize(bytes.length);
                    }
                    zipOutputStream.putNextEntry(zipEntry);
                    zipOutputStream.write(bytes);
                    zipOutputStream.closeEntry();
                    zipInputStream.closeEntry();
                }
                zipOutputStream.close();
                zipInputStream.close();
                if (file.delete()) {
                    if (new File(createTempFile.getAbsolutePath()).renameTo(file)) {
                        return;
                    }
                    throw new IOException("can not rename " + createTempFile + " to " + file);
                }
                throw new IOException("can not delete " + file);
            } finally {
                fileOutputStream.close();
            }
        } finally {
            createTempFile.delete();
        }
    }

    private byte[] process(byte[] bArr) throws Exception {
        String[] classInfo = ClassNameReader.getClassInfo(new ClassReader(new ByteArrayInputStream(bArr)));
        DebuggingClassWriter debuggingClassWriter = new DebuggingClassWriter(1);
        ClassTransformer classTransformer = getClassTransformer(classInfo);
        if (classTransformer != null) {
            if (this.verbose) {
                log("processing " + classInfo[0]);
            }
            new TransformingClassGenerator(new ClassReaderGenerator(new ClassReader(new ByteArrayInputStream(bArr)), attributes(), getFlags()), classTransformer).generateClass(debuggingClassWriter);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(debuggingClassWriter.toByteArray());
            return byteArrayOutputStream.toByteArray();
        }
        return bArr;
    }

    private byte[] getBytes(ZipInputStream zipInputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(zipInputStream);
        while (true) {
            int read = bufferedInputStream.read();
            if (read != -1) {
                byteArrayOutputStream.write(read);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    private boolean checkMagic(File file, long j) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            return j == ((long) dataInputStream.readInt());
        } finally {
            dataInputStream.close();
        }
    }

    protected boolean isJarFile(File file) throws IOException {
        return checkMagic(file, 1347093252L);
    }
}