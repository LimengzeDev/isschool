package org.mockito.cglib.util;

import java.util.Comparator;
import org.mockito.asm.ClassVisitor;
import org.mockito.cglib.core.AbstractClassGenerator;
import org.mockito.cglib.core.ClassesKey;
import org.mockito.cglib.core.ReflectUtils;

public abstract class ParallelSorter extends SorterTemplate {
    protected Object[] a;
    private Comparer comparer;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface Comparer {
        int compare(int i, int i2);
    }

    public abstract ParallelSorter newInstance(Object[] objArr);

    protected ParallelSorter() {
    }

    public static ParallelSorter create(Object[] objArr) {
        Generator generator = new Generator();
        generator.setArrays(objArr);
        return generator.create();
    }

    private int len() {
        return ((Object[]) this.a[0]).length;
    }

    public void quickSort(int i) {
        quickSort(i, 0, len(), null);
    }

    public void quickSort(int i, int i2, int i3) {
        quickSort(i, i2, i3, null);
    }

    public void quickSort(int i, Comparator comparator) {
        quickSort(i, 0, len(), comparator);
    }

    public void quickSort(int i, int i2, int i3, Comparator comparator) {
        chooseComparer(i, comparator);
        super.quickSort(i2, i3 - 1);
    }

    public void mergeSort(int i) {
        mergeSort(i, 0, len(), null);
    }

    public void mergeSort(int i, int i2, int i3) {
        mergeSort(i, i2, i3, null);
    }

    public void mergeSort(int i, Comparator comparator) {
        mergeSort(i, 0, len(), comparator);
    }

    public void mergeSort(int i, int i2, int i3, Comparator comparator) {
        chooseComparer(i, comparator);
        super.mergeSort(i2, i3 - 1);
    }

    private void chooseComparer(int i, Comparator comparator) {
        Object obj = this.a[i];
        Class<?> componentType = obj.getClass().getComponentType();
        if (componentType.equals(Integer.TYPE)) {
            this.comparer = new IntComparer((int[]) obj);
        } else if (componentType.equals(Long.TYPE)) {
            this.comparer = new LongComparer((long[]) obj);
        } else if (componentType.equals(Double.TYPE)) {
            this.comparer = new DoubleComparer((double[]) obj);
        } else if (componentType.equals(Float.TYPE)) {
            this.comparer = new FloatComparer((float[]) obj);
        } else if (componentType.equals(Short.TYPE)) {
            this.comparer = new ShortComparer((short[]) obj);
        } else if (componentType.equals(Byte.TYPE)) {
            this.comparer = new ByteComparer((byte[]) obj);
        } else if (comparator != null) {
            this.comparer = new ComparatorComparer((Object[]) obj, comparator);
        } else {
            this.comparer = new ObjectComparer((Object[]) obj);
        }
    }

    @Override // org.mockito.cglib.util.SorterTemplate
    protected int compare(int i, int i2) {
        return this.comparer.compare(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class ComparatorComparer implements Comparer {
        private Object[] a;
        private Comparator cmp;

        public ComparatorComparer(Object[] objArr, Comparator comparator) {
            this.a = objArr;
            this.cmp = comparator;
        }

        @Override // org.mockito.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int i2) {
            Comparator comparator = this.cmp;
            Object[] objArr = this.a;
            return comparator.compare(objArr[i], objArr[i2]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class ObjectComparer implements Comparer {
        private Object[] a;

        public ObjectComparer(Object[] objArr) {
            this.a = objArr;
        }

        @Override // org.mockito.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int i2) {
            Object[] objArr = this.a;
            return ((Comparable) objArr[i]).compareTo(objArr[i2]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class IntComparer implements Comparer {
        private int[] a;

        public IntComparer(int[] iArr) {
            this.a = iArr;
        }

        @Override // org.mockito.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int i2) {
            int[] iArr = this.a;
            return iArr[i] - iArr[i2];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class LongComparer implements Comparer {
        private long[] a;

        public LongComparer(long[] jArr) {
            this.a = jArr;
        }

        @Override // org.mockito.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int i2) {
            long[] jArr = this.a;
            int i3 = (jArr[i] > jArr[i2] ? 1 : (jArr[i] == jArr[i2] ? 0 : -1));
            if (i3 == 0) {
                return 0;
            }
            return i3 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class FloatComparer implements Comparer {
        private float[] a;

        public FloatComparer(float[] fArr) {
            this.a = fArr;
        }

        @Override // org.mockito.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int i2) {
            float[] fArr = this.a;
            int i3 = (fArr[i] > fArr[i2] ? 1 : (fArr[i] == fArr[i2] ? 0 : -1));
            if (i3 == 0) {
                return 0;
            }
            return i3 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class DoubleComparer implements Comparer {
        private double[] a;

        public DoubleComparer(double[] dArr) {
            this.a = dArr;
        }

        @Override // org.mockito.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int i2) {
            double[] dArr = this.a;
            int i3 = (dArr[i] > dArr[i2] ? 1 : (dArr[i] == dArr[i2] ? 0 : -1));
            if (i3 == 0) {
                return 0;
            }
            return i3 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class ShortComparer implements Comparer {
        private short[] a;

        public ShortComparer(short[] sArr) {
            this.a = sArr;
        }

        @Override // org.mockito.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int i2) {
            short[] sArr = this.a;
            return sArr[i] - sArr[i2];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class ByteComparer implements Comparer {
        private byte[] a;

        public ByteComparer(byte[] bArr) {
            this.a = bArr;
        }

        @Override // org.mockito.cglib.util.ParallelSorter.Comparer
        public int compare(int i, int i2) {
            byte[] bArr = this.a;
            return bArr[i] - bArr[i2];
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Generator extends AbstractClassGenerator {
        private static final AbstractClassGenerator.Source SOURCE = new AbstractClassGenerator.Source(ParallelSorter.class.getName());
        private Object[] arrays;

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected ClassLoader getDefaultClassLoader() {
            return null;
        }

        public Generator() {
            super(SOURCE);
        }

        public void setArrays(Object[] objArr) {
            this.arrays = objArr;
        }

        public ParallelSorter create() {
            return (ParallelSorter) super.create(ClassesKey.create(this.arrays));
        }

        @Override // org.mockito.cglib.core.ClassGenerator
        public void generateClass(ClassVisitor classVisitor) throws Exception {
            if (this.arrays.length == 0) {
                throw new IllegalArgumentException("No arrays specified to sort");
            }
            int i = 0;
            while (true) {
                Object[] objArr = this.arrays;
                if (i < objArr.length) {
                    if (!objArr[i].getClass().isArray()) {
                        throw new IllegalArgumentException(this.arrays[i].getClass() + " is not an array");
                    }
                    i++;
                } else {
                    new ParallelSorterEmitter(classVisitor, getClassName(), this.arrays);
                    return;
                }
            }
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object firstInstance(Class cls) {
            return ((ParallelSorter) ReflectUtils.newInstance(cls)).newInstance(this.arrays);
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object nextInstance(Object obj) {
            return ((ParallelSorter) obj).newInstance(this.arrays);
        }
    }
}