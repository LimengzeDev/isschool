package com.sun.jna;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class WeakIdentityHashMap<K, V> implements Map<K, V> {
    private final ReferenceQueue<K> queue = new ReferenceQueue<>();
    private Map<Reference<K>, V> backingStore = new HashMap();

    @Override // java.util.Map
    public void clear() {
        this.backingStore.clear();
        reap();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        reap();
        return this.backingStore.containsKey(new IdentityWeakReference(obj, this.queue));
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        reap();
        return this.backingStore.containsValue(obj);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        reap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<Reference<K>, V> entry : this.backingStore.entrySet()) {
            final K k = entry.getKey().get();
            final V value = entry.getValue();
            linkedHashSet.add(new Map.Entry<K, V>() { // from class: com.sun.jna.WeakIdentityHashMap.1
                @Override // java.util.Map.Entry
                public K getKey() {
                    return (K) k;
                }

                @Override // java.util.Map.Entry
                public V getValue() {
                    return (V) value;
                }

                @Override // java.util.Map.Entry
                public V setValue(V v) {
                    throw new UnsupportedOperationException();
                }
            });
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        reap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Reference<K> reference : this.backingStore.keySet()) {
            linkedHashSet.add(reference.get());
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof WeakIdentityHashMap) {
            return this.backingStore.equals(((WeakIdentityHashMap) obj).backingStore);
        }
        return false;
    }

    @Override // java.util.Map
    public V get(Object obj) {
        reap();
        return this.backingStore.get(new IdentityWeakReference(obj, this.queue));
    }

    @Override // java.util.Map
    public V put(K k, V v) {
        reap();
        return this.backingStore.put(new IdentityWeakReference(k, this.queue), v);
    }

    @Override // java.util.Map
    public int hashCode() {
        reap();
        return this.backingStore.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        reap();
        return this.backingStore.isEmpty();
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        reap();
        return this.backingStore.remove(new IdentityWeakReference(obj, this.queue));
    }

    @Override // java.util.Map
    public int size() {
        reap();
        return this.backingStore.size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        reap();
        return this.backingStore.values();
    }

    private synchronized void reap() {
        ReferenceQueue<K> referenceQueue = this.queue;
        while (true) {
            Reference<? extends K> poll = referenceQueue.poll();
            if (poll != null) {
                this.backingStore.remove(poll);
                referenceQueue = this.queue;
            }
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static class IdentityWeakReference<T> extends WeakReference<T> {
        private final int hash;

        IdentityWeakReference(T t, ReferenceQueue<? super T> referenceQueue) {
            super(t, referenceQueue);
            this.hash = System.identityHashCode(t);
        }

        public int hashCode() {
            return this.hash;
        }

        public boolean equals(Object obj) {
            return this == obj || get() == ((IdentityWeakReference) obj).get();
        }
    }
}