package org.mockito.cglib.proxy;

import java.util.List;
import org.mockito.cglib.core.ClassEmitter;
import org.mockito.cglib.core.CodeEmitter;
import org.mockito.cglib.core.MethodInfo;
import org.mockito.cglib.core.Signature;

interface CallbackGenerator {

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface Context {
        CodeEmitter beginMethod(ClassEmitter classEmitter, MethodInfo methodInfo);

        void emitCallback(CodeEmitter codeEmitter, int i);

        ClassLoader getClassLoader();

        Signature getImplSignature(MethodInfo methodInfo);

        int getIndex(MethodInfo methodInfo);

        int getOriginalModifiers(MethodInfo methodInfo);
    }

    void generate(ClassEmitter classEmitter, Context context, List list) throws Exception;

    void generateStatic(CodeEmitter codeEmitter, Context context, List list) throws Exception;
}