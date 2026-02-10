package com.mob.commons.cc;

public class aa {
    private a a;

    public aa(Number number, Number number2, Number number3) {
        this.a = new a(number, number2, number3);
    }

    public a a() {
        return this.a;
    }

    public boolean a(Number number) {
        return ((Comparable) this.a.a).compareTo(number) <= 0 && ((Comparable) this.a.b).compareTo(number) >= 0;
    }

    public boolean b(Number number) {
        return a(number);
    }

    public Number[] b() {
        return new Number[]{this.a.a, this.a.b};
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {
        private Number a;
        private Number b;
        private Number c;
        private Number d;
        private boolean e;

        public a(Number number, Number number2, Number number3) {
            Number[] numberArr = {number, number2, number3};
            int[] iArr = {0, 0, 0};
            for (int i = 0; i < 3; i++) {
                Number number4 = numberArr[i];
                if (number4 != null) {
                    if (number4 instanceof Byte) {
                        iArr[i] = 1;
                    } else if (number4 instanceof Short) {
                        iArr[i] = 2;
                    } else if (number4 instanceof Integer) {
                        iArr[i] = 3;
                    } else if (number4 instanceof Long) {
                        iArr[i] = 4;
                    } else if (number4 instanceof Float) {
                        iArr[i] = 5;
                    } else if (number4 instanceof Double) {
                        iArr[i] = 6;
                    }
                }
            }
            int i2 = 0;
            for (int i3 = 0; i3 < 3; i3++) {
                if (i2 < iArr[i3]) {
                    i2 = iArr[i3];
                }
            }
            if (number == null) {
                number = new Number[]{Integer.MIN_VALUE, Byte.MIN_VALUE, Short.MIN_VALUE, Integer.MIN_VALUE, Long.MIN_VALUE, Float.valueOf(Float.MIN_VALUE), Double.valueOf(Double.MIN_VALUE)}[i2];
            } else {
                switch (i2) {
                    case 1:
                        number = Byte.valueOf(Double.valueOf(String.valueOf(number)).byteValue());
                        break;
                    case 2:
                        number = Short.valueOf(Double.valueOf(String.valueOf(number)).shortValue());
                        break;
                    case 3:
                        number = Integer.valueOf(Double.valueOf(String.valueOf(number)).intValue());
                        break;
                    case 4:
                        number = Long.valueOf(Double.valueOf(String.valueOf(number)).longValue());
                        break;
                    case 5:
                        number = Float.valueOf(Double.valueOf(String.valueOf(number)).floatValue());
                        break;
                    case 6:
                        number = Double.valueOf(String.valueOf(number));
                        break;
                }
            }
            if (number2 == null) {
                number2 = new Number[]{Integer.MAX_VALUE, Byte.MAX_VALUE, Short.MAX_VALUE, Integer.MAX_VALUE, Long.MAX_VALUE, Float.valueOf(Float.MAX_VALUE), Double.valueOf(Double.MAX_VALUE)}[i2];
            } else {
                switch (i2) {
                    case 1:
                        number2 = Byte.valueOf(Double.valueOf(String.valueOf(number2)).byteValue());
                        break;
                    case 2:
                        number2 = Short.valueOf(Double.valueOf(String.valueOf(number2)).shortValue());
                        break;
                    case 3:
                        number2 = Integer.valueOf(Double.valueOf(String.valueOf(number2)).intValue());
                        break;
                    case 4:
                        number2 = Long.valueOf(Double.valueOf(String.valueOf(number2)).longValue());
                        break;
                    case 5:
                        number2 = Float.valueOf(Double.valueOf(String.valueOf(number2)).floatValue());
                        break;
                    case 6:
                        number2 = Double.valueOf(String.valueOf(number2));
                        break;
                }
            }
            this.a = number;
            this.b = number2;
            this.c = number3;
            boolean z = ((Comparable) number).compareTo(number2) > 0;
            this.e = z;
            if (this.c == null) {
                this.c = Integer.valueOf(z ? -1 : 1);
            }
        }

        public boolean a() {
            Number number = this.d;
            if (number == null) {
                number = this.a;
            }
            return this.e ? ((Comparable) number).compareTo(this.b) >= 0 : ((Comparable) number).compareTo(this.b) <= 0;
        }

        public Number b() {
            if (this.d == null) {
                this.d = this.a;
            }
            Number number = this.d;
            Number number2 = this.c;
            if (number2 instanceof Double) {
                this.d = Double.valueOf(number.doubleValue() + this.c.doubleValue());
            } else if (number2 instanceof Float) {
                this.d = Float.valueOf(number.floatValue() + this.c.floatValue());
            } else if (number2 instanceof Long) {
                this.d = Long.valueOf(number.longValue() + this.c.longValue());
            } else if (number2 instanceof Integer) {
                this.d = Integer.valueOf(number.intValue() + this.c.intValue());
            } else if (number2 instanceof Short) {
                this.d = Integer.valueOf(number.shortValue() + this.c.shortValue());
            } else {
                this.d = Integer.valueOf(number.byteValue() + this.c.byteValue());
            }
            return number;
        }
    }
}