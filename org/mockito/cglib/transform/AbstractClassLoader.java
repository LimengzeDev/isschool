package org.mockito.cglib.transform;

import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import org.mockito.asm.Attribute;
import org.mockito.asm.ClassReader;
import org.mockito.cglib.core.ClassGenerator;
import org.mockito.cglib.core.CodeGenerationException;
import org.mockito.cglib.core.DebuggingClassWriter;

public abstract class AbstractClassLoader extends ClassLoader {
    private static ProtectionDomain DOMAIN = (ProtectionDomain) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.mockito.cglib.transform.AbstractClassLoader.1
        @Override // java.security.PrivilegedAction
        public Object run() {
            return AbstractClassLoader.class.getProtectionDomain();
        }
    });
    private ClassLoader classPath;
    private ClassFilter filter;

    protected Attribute[] attributes() {
        return null;
    }

    protected int getFlags() {
        return 0;
    }

    protected void postProcess(Class cls) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractClassLoader(ClassLoader classLoader, ClassLoader classLoader2, ClassFilter classFilter) {
        super(classLoader);
        this.filter = classFilter;
        this.classPath = classLoader2;
    }

    @Override // java.lang.ClassLoader
    public Class loadClass(String str) throws ClassNotFoundException {
        Class<?> findLoadedClass = findLoadedClass(str);
        if (findLoadedClass == null || findLoadedClass.getClassLoader() != this) {
            if (!this.filter.accept(str)) {
                return super.loadClass(str);
            }
            try {
                ClassLoader classLoader = this.classPath;
                InputStream resourceAsStream = classLoader.getResourceAsStream(str.replace('.', '/') + ".class");
                if (resourceAsStream == null) {
                    throw new ClassNotFoundException(str);
                }
                ClassReader classReader = new ClassReader(resourceAsStream);
                resourceAsStream.close();
                try {
                    DebuggingClassWriter debuggingClassWriter = new DebuggingClassWriter(1);
                    getGenerator(classReader).generateClass(debuggingClassWriter);
                    byte[] byteArray = debuggingClassWriter.toByteArray();
                    Class<?> defineClass = super.defineClass(str, byteArray, 0, byteArray.length, DOMAIN);
                    postProcess(defineClass);
                    return defineClass;
                } catch (Error e) {
                    throw e;
                } catch (RuntimeException e2) {
                    throw e2;
                } catch (Exception e3) {
                    throw new CodeGenerationException(e3);
                }
            } catch (IOException e4) {
                throw new ClassNotFoundException(str + Constants.COLON_SEPARATOR + e4.getMessage());
            }
        }
        return findLoadedClass;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ClassGenerator getGenerator(ClassReader classReader) {
        return new ClassReaderGenerator(classReader, attributes(), getFlags());
    }
}