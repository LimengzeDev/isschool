package com.tencent.tbs.one.impl.c.b;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import com.tencent.tbs.one.impl.a.g;
import java.lang.reflect.Constructor;
import java.util.HashMap;

public final class a extends LayoutInflater {
    private static final StackTraceElement[] b = new StackTraceElement[0];
    private static final Class<?>[] c = {Context.class, AttributeSet.class};
    public ClassLoader a;
    private final Object[] d;
    private final HashMap<String, Constructor<? extends View>> e;
    private HashMap<String, Boolean> f;

    /* JADX INFO: Access modifiers changed from: protected */
    public a(Context context) {
        super(context);
        this.d = new Object[2];
        this.e = new HashMap<>();
        a();
    }

    private a(LayoutInflater layoutInflater, Context context) {
        super(layoutInflater, context);
        this.d = new Object[2];
        this.e = new HashMap<>();
        a();
    }

    private Class<? extends View> a(String str) {
        ClassLoader classLoader = this.a;
        if (classLoader != null) {
            try {
                return classLoader.loadClass(str).asSubclass(View.class);
            } catch (ClassNotFoundException unused) {
            }
        }
        return a.class.getClassLoader().loadClass(str).asSubclass(View.class);
    }

    private void a() {
        if (Build.VERSION.SDK_INT >= 11) {
            try {
                setFactory2(new LayoutInflater.Factory2() { // from class: com.tencent.tbs.one.impl.c.b.a.1
                    @Override // android.view.LayoutInflater.Factory2
                    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
                        return a.this.a(str, attributeSet);
                    }

                    @Override // android.view.LayoutInflater.Factory
                    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
                        return null;
                    }
                });
                return;
            } catch (Exception unused) {
            }
        }
        setFactory(new LayoutInflater.Factory() { // from class: com.tencent.tbs.one.impl.c.b.a.2
            @Override // android.view.LayoutInflater.Factory
            public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
                return a.this.a(str, attributeSet);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
        if (r6.equals(java.lang.Boolean.FALSE) != false) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private View b(String str, AttributeSet attributeSet) {
        View newInstance;
        synchronized (this.d) {
            boolean z = false;
            this.d[0] = getContext();
            Constructor<? extends View> constructor = this.e.get(str);
            Class<? extends View> cls = null;
            try {
                try {
                    LayoutInflater.Filter filter = getFilter();
                    if (constructor == null) {
                        cls = a(str);
                        if (filter != null && cls != null && !filter.onLoadClass(cls)) {
                            c(str, attributeSet);
                        }
                        constructor = cls.getConstructor(c);
                        constructor.setAccessible(true);
                        this.e.put(str, constructor);
                    } else if (filter != null) {
                        Boolean bool = this.f.get(str);
                        if (bool == null) {
                            cls = a(str);
                            if (cls != null && filter.onLoadClass(cls)) {
                                z = true;
                            }
                            this.f.put(str, Boolean.valueOf(z));
                            if (!z) {
                                c(str, attributeSet);
                            }
                        }
                    }
                    Object[] objArr = this.d;
                    objArr[1] = attributeSet;
                    newInstance = constructor.newInstance(objArr);
                    if (Build.VERSION.SDK_INT >= 16 && (newInstance instanceof ViewStub)) {
                        ((ViewStub) newInstance).setLayoutInflater(this);
                    }
                } catch (ClassCastException unused) {
                    InflateException inflateException = new InflateException(attributeSet.getPositionDescription() + ": Class is not a View " + str);
                    inflateException.setStackTrace(b);
                    throw inflateException;
                } catch (NoSuchMethodException e) {
                    InflateException inflateException2 = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str, e);
                    inflateException2.setStackTrace(b);
                    throw inflateException2;
                }
            } catch (ClassNotFoundException e2) {
                throw e2;
            } catch (Exception unused2) {
                StringBuilder sb = new StringBuilder();
                sb.append(attributeSet.getPositionDescription());
                sb.append(": Error inflating class ");
                sb.append(cls == null ? "<unknown>" : cls.getName());
                InflateException inflateException3 = new InflateException(sb.toString());
                inflateException3.setStackTrace(b);
                throw inflateException3;
            }
        }
        return newInstance;
    }

    private static void c(String str, AttributeSet attributeSet) {
        throw new InflateException(attributeSet.getPositionDescription() + ": Class not allowed to be inflated " + str);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0021 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View a(String str, AttributeSet attributeSet) {
        View b2;
        if (-1 != str.indexOf(46)) {
            try {
                b2 = b(str, attributeSet);
            } catch (Throwable th) {
                g.b("Failed to create view %s", str, th);
            }
            if (b2 != null) {
                try {
                    return -1 == str.indexOf(46) ? onCreateView(str, attributeSet) : createView(str, null, attributeSet);
                } catch (Throwable th2) {
                    g.b("Failed to create view %s", str, th2);
                    return b2;
                }
            }
            return b2;
        }
        b2 = null;
        if (b2 != null) {
        }
    }

    @Override // android.view.LayoutInflater
    public final LayoutInflater cloneInContext(Context context) {
        return new a(this, context);
    }

    @Override // android.view.LayoutInflater
    public final void setFilter(LayoutInflater.Filter filter) {
        super.setFilter(filter);
        if (filter != null) {
            this.f = new HashMap<>();
        }
    }
}