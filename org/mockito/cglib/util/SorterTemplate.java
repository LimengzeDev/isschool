package org.mockito.cglib.util;

abstract class SorterTemplate {
    private static final int MERGESORT_THRESHOLD = 12;
    private static final int QUICKSORT_THRESHOLD = 7;

    protected abstract int compare(int i, int i2);

    protected abstract void swap(int i, int i2);

    /* JADX INFO: Access modifiers changed from: protected */
    public void quickSort(int i, int i2) {
        quickSortHelper(i, i2);
        insertionSort(i, i2);
    }

    private void quickSortHelper(int i, int i2) {
        while (i2 - i > 7) {
            int i3 = (i2 + i) / 2;
            if (compare(i, i3) > 0) {
                swap(i, i3);
            }
            if (compare(i, i2) > 0) {
                swap(i, i2);
            }
            if (compare(i3, i2) > 0) {
                swap(i3, i2);
            }
            int i4 = i2 - 1;
            swap(i3, i4);
            int i5 = i;
            int i6 = i4;
            while (true) {
                i5++;
                if (compare(i5, i4) >= 0) {
                    do {
                        i6--;
                    } while (compare(i6, i4) > 0);
                    if (i6 < i5) {
                        break;
                    }
                    swap(i5, i6);
                }
            }
            swap(i5, i4);
            if (i6 - i <= (i2 - i5) + 1) {
                quickSortHelper(i, i6);
                i = i5 + 1;
            } else {
                quickSortHelper(i5 + 1, i2);
                i2 = i6;
            }
        }
    }

    private void insertionSort(int i, int i2) {
        for (int i3 = i + 1; i3 <= i2; i3++) {
            for (int i4 = i3; i4 > i; i4--) {
                int i5 = i4 - 1;
                if (compare(i5, i4) > 0) {
                    swap(i5, i4);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void mergeSort(int i, int i2) {
        int i3 = i2 - i;
        if (i3 <= 12) {
            insertionSort(i, i2);
            return;
        }
        int i4 = i + (i3 / 2);
        mergeSort(i, i4);
        mergeSort(i4, i2);
        merge(i, i4, i2, i4 - i, i2 - i4);
    }

    private void merge(int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int upper;
        int i8;
        if (i4 == 0 || i5 == 0) {
            return;
        }
        if (i4 + i5 == 2) {
            if (compare(i2, i) < 0) {
                swap(i2, i);
                return;
            }
            return;
        }
        if (i4 > i5) {
            i8 = i4 / 2;
            upper = i + i8;
            i7 = lower(i2, i3, upper);
            i6 = i7 - i2;
        } else {
            i6 = i5 / 2;
            i7 = i2 + i6;
            upper = upper(i, i2, i7);
            i8 = upper - i;
        }
        int i9 = upper;
        int i10 = i6;
        int i11 = i7;
        rotate(i9, i2, i11);
        int i12 = i9 + i10;
        merge(i, i9, i12, i8, i10);
        merge(i12, i11, i3, i4 - i8, i5 - i10);
    }

    private void rotate(int i, int i2, int i3) {
        int i4 = i;
        for (int i5 = i2 - 1; i4 < i5; i5--) {
            swap(i4, i5);
            i4++;
        }
        int i6 = i3 - 1;
        for (int i7 = i6; i2 < i7; i7--) {
            swap(i2, i7);
            i2++;
        }
        while (i < i6) {
            swap(i, i6);
            i++;
            i6--;
        }
    }

    private int lower(int i, int i2, int i3) {
        int i4 = i2 - i;
        while (i4 > 0) {
            int i5 = i4 / 2;
            int i6 = i + i5;
            if (compare(i6, i3) < 0) {
                i4 = (i4 - i5) - 1;
                i = i6 + 1;
            } else {
                i4 = i5;
            }
        }
        return i;
    }

    private int upper(int i, int i2, int i3) {
        int i4 = i2 - i;
        while (i4 > 0) {
            int i5 = i4 / 2;
            int i6 = i + i5;
            if (compare(i3, i6) < 0) {
                i4 = i5;
            } else {
                i4 = (i4 - i5) - 1;
                i = i6 + 1;
            }
        }
        return i;
    }
}