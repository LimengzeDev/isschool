package org.mockito.cglib.core;

import java.util.HashMap;
import java.util.Map;
import org.mockito.asm.ClassAdapter;
import org.mockito.asm.ClassVisitor;
import org.mockito.asm.FieldVisitor;
import org.mockito.asm.MethodAdapter;
import org.mockito.asm.MethodVisitor;
import org.mockito.asm.Type;

public class ClassEmitter extends ClassAdapter {
    private static int hookCounter;
    private ClassInfo classInfo;
    private Map fieldInfo;
    private MethodVisitor rawStaticInit;
    private CodeEmitter staticHook;
    private Signature staticHookSig;
    private CodeEmitter staticInit;

    protected void init() {
    }

    public ClassEmitter(ClassVisitor classVisitor) {
        super(null);
        setTarget(classVisitor);
    }

    public ClassEmitter() {
        super(null);
    }

    public void setTarget(ClassVisitor classVisitor) {
        this.cv = classVisitor;
        this.fieldInfo = new HashMap();
        this.staticHook = null;
        this.staticInit = null;
        this.staticHookSig = null;
    }

    private static synchronized int getNextHook() {
        int i;
        synchronized (ClassEmitter.class) {
            i = hookCounter + 1;
            hookCounter = i;
        }
        return i;
    }

    public ClassInfo getClassInfo() {
        return this.classInfo;
    }

    public void begin_class(int i, final int i2, String str, final Type type, final Type[] typeArr, String str2) {
        final Type type2 = Type.getType("L" + str.replace('.', '/') + ";");
        this.classInfo = new ClassInfo() { // from class: org.mockito.cglib.core.ClassEmitter.1
            @Override // org.mockito.cglib.core.ClassInfo
            public Type getType() {
                return type2;
            }

            @Override // org.mockito.cglib.core.ClassInfo
            public Type getSuperType() {
                Type type3 = type;
                return type3 != null ? type3 : Constants.TYPE_OBJECT;
            }

            @Override // org.mockito.cglib.core.ClassInfo
            public Type[] getInterfaces() {
                return typeArr;
            }

            @Override // org.mockito.cglib.core.ClassInfo
            public int getModifiers() {
                return i2;
            }
        };
        this.cv.visit(i, i2, this.classInfo.getType().getInternalName(), null, this.classInfo.getSuperType().getInternalName(), TypeUtils.toInternalNames(typeArr));
        if (str2 != null) {
            this.cv.visitSource(str2, null);
        }
        init();
    }

    public CodeEmitter getStaticHook() {
        if (TypeUtils.isInterface(getAccess())) {
            throw new IllegalStateException("static hook is invalid for this class");
        }
        if (this.staticHook == null) {
            Signature signature = new Signature("CGLIB$STATICHOOK" + getNextHook(), "()V");
            this.staticHookSig = signature;
            this.staticHook = begin_method(8, signature, null);
            CodeEmitter codeEmitter = this.staticInit;
            if (codeEmitter != null) {
                codeEmitter.invoke_static_this(this.staticHookSig);
            }
        }
        return this.staticHook;
    }

    public int getAccess() {
        return this.classInfo.getModifiers();
    }

    public Type getClassType() {
        return this.classInfo.getType();
    }

    public Type getSuperType() {
        return this.classInfo.getSuperType();
    }

    public void end_class() {
        if (this.staticHook != null && this.staticInit == null) {
            begin_static();
        }
        if (this.staticInit != null) {
            this.staticHook.return_value();
            this.staticHook.end_method();
            this.rawStaticInit.visitInsn(177);
            this.rawStaticInit.visitMaxs(0, 0);
            this.staticHook = null;
            this.staticInit = null;
            this.staticHookSig = null;
        }
        this.cv.visitEnd();
    }

    public CodeEmitter begin_method(int i, Signature signature, Type[] typeArr) {
        if (this.classInfo == null) {
            throw new IllegalStateException("classInfo is null! " + this);
        }
        MethodVisitor visitMethod = this.cv.visitMethod(i, signature.getName(), signature.getDescriptor(), null, TypeUtils.toInternalNames(typeArr));
        if (signature.equals(Constants.SIG_STATIC) && !TypeUtils.isInterface(getAccess())) {
            this.rawStaticInit = visitMethod;
            CodeEmitter codeEmitter = new CodeEmitter(this, new MethodAdapter(visitMethod) { // from class: org.mockito.cglib.core.ClassEmitter.2
                @Override // org.mockito.asm.MethodAdapter, org.mockito.asm.MethodVisitor
                public void visitMaxs(int i2, int i3) {
                }

                @Override // org.mockito.asm.MethodAdapter, org.mockito.asm.MethodVisitor
                public void visitInsn(int i2) {
                    if (i2 != 177) {
                        super.visitInsn(i2);
                    }
                }
            }, i, signature, typeArr);
            this.staticInit = codeEmitter;
            if (this.staticHook == null) {
                getStaticHook();
            } else {
                codeEmitter.invoke_static_this(this.staticHookSig);
            }
            return this.staticInit;
        } else if (signature.equals(this.staticHookSig)) {
            return new CodeEmitter(this, visitMethod, i, signature, typeArr) { // from class: org.mockito.cglib.core.ClassEmitter.3
                @Override // org.mockito.cglib.core.CodeEmitter
                public boolean isStaticHook() {
                    return true;
                }
            };
        } else {
            return new CodeEmitter(this, visitMethod, i, signature, typeArr);
        }
    }

    public CodeEmitter begin_static() {
        return begin_method(8, Constants.SIG_STATIC, null);
    }

    public void declare_field(int i, String str, Type type, Object obj) {
        FieldInfo fieldInfo = (FieldInfo) this.fieldInfo.get(str);
        FieldInfo fieldInfo2 = new FieldInfo(i, str, type, obj);
        if (fieldInfo != null) {
            if (fieldInfo2.equals(fieldInfo)) {
                return;
            }
            throw new IllegalArgumentException("Field \"" + str + "\" has been declared differently");
        }
        this.fieldInfo.put(str, fieldInfo2);
        this.cv.visitField(i, str, type.getDescriptor(), null, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isFieldDeclared(String str) {
        return this.fieldInfo.get(str) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FieldInfo getFieldInfo(String str) {
        FieldInfo fieldInfo = (FieldInfo) this.fieldInfo.get(str);
        if (fieldInfo != null) {
            return fieldInfo;
        }
        throw new IllegalArgumentException("Field " + str + " is not declared in " + getClassType().getClassName());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class FieldInfo {
        int access;
        String name;
        Type type;
        Object value;

        public FieldInfo(int i, String str, Type type, Object obj) {
            this.access = i;
            this.name = str;
            this.type = type;
            this.value = obj;
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof FieldInfo)) {
                FieldInfo fieldInfo = (FieldInfo) obj;
                if (this.access == fieldInfo.access && this.name.equals(fieldInfo.name) && this.type.equals(fieldInfo.type)) {
                    Object obj2 = this.value;
                    boolean z = obj2 == null;
                    Object obj3 = fieldInfo.value;
                    if (z ^ (obj3 == null)) {
                        return false;
                    }
                    return obj2 == null || obj2.equals(obj3);
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = (this.access ^ this.name.hashCode()) ^ this.type.hashCode();
            Object obj = this.value;
            return hashCode ^ (obj == null ? 0 : obj.hashCode());
        }
    }

    @Override // org.mockito.asm.ClassAdapter, org.mockito.asm.ClassVisitor
    public void visit(int i, int i2, String str, String str2, String str3, String[] strArr) {
        begin_class(i, i2, str.replace('/', '.'), TypeUtils.fromInternalName(str3), TypeUtils.fromInternalNames(strArr), null);
    }

    @Override // org.mockito.asm.ClassAdapter, org.mockito.asm.ClassVisitor
    public void visitEnd() {
        end_class();
    }

    @Override // org.mockito.asm.ClassAdapter, org.mockito.asm.ClassVisitor
    public FieldVisitor visitField(int i, String str, String str2, String str3, Object obj) {
        declare_field(i, str, Type.getType(str2), obj);
        return null;
    }

    @Override // org.mockito.asm.ClassAdapter, org.mockito.asm.ClassVisitor
    public MethodVisitor visitMethod(int i, String str, String str2, String str3, String[] strArr) {
        return begin_method(i, new Signature(str, str2), TypeUtils.fromInternalNames(strArr));
    }
}