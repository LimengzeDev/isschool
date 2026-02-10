package org.mockito.cglib.transform;

public class ClassFilterTransformer extends AbstractClassFilterTransformer {
    private ClassFilter filter;

    public ClassFilterTransformer(ClassFilter classFilter, ClassTransformer classTransformer) {
        super(classTransformer);
        this.filter = classFilter;
    }

    @Override // org.mockito.cglib.transform.AbstractClassFilterTransformer
    protected boolean accept(int i, int i2, String str, String str2, String str3, String[] strArr) {
        return this.filter.accept(str.replace('/', '.'));
    }
}