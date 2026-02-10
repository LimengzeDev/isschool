package org.mockito.cglib.util;

import java.util.Arrays;
import java.util.List;
import org.mockito.asm.ClassVisitor;
import org.mockito.asm.Label;
import org.mockito.asm.Type;
import org.mockito.cglib.core.AbstractClassGenerator;
import org.mockito.cglib.core.ClassEmitter;
import org.mockito.cglib.core.CodeEmitter;
import org.mockito.cglib.core.Constants;
import org.mockito.cglib.core.EmitUtils;
import org.mockito.cglib.core.KeyFactory;
import org.mockito.cglib.core.ObjectSwitchCallback;
import org.mockito.cglib.core.ReflectUtils;
import org.mockito.cglib.core.Signature;
import org.mockito.cglib.core.TypeUtils;

public abstract class StringSwitcher {
    private static final Type STRING_SWITCHER = TypeUtils.parseType("org.mockito.cglib.util.StringSwitcher");
    private static final Signature INT_VALUE = TypeUtils.parseSignature("int intValue(String)");
    private static final StringSwitcherKey KEY_FACTORY = (StringSwitcherKey) KeyFactory.create(StringSwitcherKey.class);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface StringSwitcherKey {
        Object newInstance(String[] strArr, int[] iArr, boolean z);
    }

    public abstract int intValue(String str);

    public static StringSwitcher create(String[] strArr, int[] iArr, boolean z) {
        Generator generator = new Generator();
        generator.setStrings(strArr);
        generator.setInts(iArr);
        generator.setFixedInput(z);
        return generator.create();
    }

    protected StringSwitcher() {
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Generator extends AbstractClassGenerator {
        private static final AbstractClassGenerator.Source SOURCE = new AbstractClassGenerator.Source(StringSwitcher.class.getName());
        private boolean fixedInput;
        private int[] ints;
        private String[] strings;

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object nextInstance(Object obj) {
            return obj;
        }

        public Generator() {
            super(SOURCE);
        }

        public void setStrings(String[] strArr) {
            this.strings = strArr;
        }

        public void setInts(int[] iArr) {
            this.ints = iArr;
        }

        public void setFixedInput(boolean z) {
            this.fixedInput = z;
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected ClassLoader getDefaultClassLoader() {
            return getClass().getClassLoader();
        }

        public StringSwitcher create() {
            setNamePrefix(StringSwitcher.class.getName());
            return (StringSwitcher) super.create(StringSwitcher.KEY_FACTORY.newInstance(this.strings, this.ints, this.fixedInput));
        }

        @Override // org.mockito.cglib.core.ClassGenerator
        public void generateClass(ClassVisitor classVisitor) throws Exception {
            ClassEmitter classEmitter = new ClassEmitter(classVisitor);
            classEmitter.begin_class(46, 1, getClassName(), StringSwitcher.STRING_SWITCHER, null, Constants.SOURCE_FILE);
            EmitUtils.null_constructor(classEmitter);
            final CodeEmitter begin_method = classEmitter.begin_method(1, StringSwitcher.INT_VALUE, null);
            begin_method.load_arg(0);
            final List asList = Arrays.asList(this.strings);
            EmitUtils.string_switch(begin_method, this.strings, this.fixedInput ? 2 : 1, new ObjectSwitchCallback() { // from class: org.mockito.cglib.util.StringSwitcher.Generator.1
                @Override // org.mockito.cglib.core.ObjectSwitchCallback
                public void processCase(Object obj, Label label) {
                    begin_method.push(Generator.this.ints[asList.indexOf(obj)]);
                    begin_method.return_value();
                }

                @Override // org.mockito.cglib.core.ObjectSwitchCallback
                public void processDefault() {
                    begin_method.push(-1);
                    begin_method.return_value();
                }
            });
            begin_method.end_method();
            classEmitter.end_class();
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object firstInstance(Class cls) {
            return (StringSwitcher) ReflectUtils.newInstance(cls);
        }
    }
}