package com.xiaomi.push;

import java.util.LinkedList;

public class ay {
    private LinkedList<a> a = new LinkedList<>();

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {
        private static final ay a = new ay();

        /* renamed from: a  reason: collision with other field name */
        public int f165a;

        /* renamed from: a  reason: collision with other field name */
        public Object f166a;

        /* renamed from: a  reason: collision with other field name */
        public String f167a;

        a(int i, Object obj) {
            this.f165a = i;
            this.f166a = obj;
        }
    }

    public static ay a() {
        return a.a;
    }

    public synchronized void a(Object obj) {
        this.a.add(new a(0, obj));
        m124a();
    }

    /* renamed from: a  reason: collision with other method in class */
    private void m124a() {
        if (this.a.size() > 100) {
            this.a.removeFirst();
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized int m125a() {
        return this.a.size();
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized LinkedList<a> m126a() {
        LinkedList<a> linkedList;
        linkedList = this.a;
        this.a = new LinkedList<>();
        return linkedList;
    }
}