package org.mockito.cglib.transform.impl;

import org.mockito.asm.Type;
import org.mockito.cglib.core.CodeEmitter;
import org.mockito.cglib.core.Constants;
import org.mockito.cglib.core.Signature;
import org.mockito.cglib.core.TypeUtils;
import org.mockito.cglib.transform.ClassEmitterTransformer;

public class AccessFieldTransformer extends ClassEmitterTransformer {
    private Callback callback;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface Callback {
        String getPropertyName(Type type, String str);
    }

    public AccessFieldTransformer(Callback callback) {
        this.callback = callback;
    }

    @Override // org.mockito.cglib.core.ClassEmitter
    public void declare_field(int i, String str, Type type, Object obj) {
        super.declare_field(i, str, type, obj);
        String upperFirst = TypeUtils.upperFirst(this.callback.getPropertyName(getClassType(), str));
        if (upperFirst != null) {
            CodeEmitter begin_method = begin_method(1, new Signature("get" + upperFirst, type, Constants.TYPES_EMPTY), null);
            begin_method.load_this();
            begin_method.getfield(str);
            begin_method.return_value();
            begin_method.end_method();
            CodeEmitter begin_method2 = begin_method(1, new Signature("set" + upperFirst, Type.VOID_TYPE, new Type[]{type}), null);
            begin_method2.load_this();
            begin_method2.load_arg(0);
            begin_method2.putfield(str);
            begin_method2.return_value();
            begin_method2.end_method();
        }
    }
}