package org.mockito.asm.tree.analysis;

import java.util.AbstractSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

class SmallSet extends AbstractSet implements Iterator {
    static final Set EMPTY_SET = new SmallSet(null, null);
    Object e1;
    Object e2;

    @Override // java.util.Iterator
    public void remove() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SmallSet(Object obj, Object obj2) {
        this.e1 = obj;
        this.e2 = obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new SmallSet(this.e1, this.e2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        if (this.e1 == null) {
            return 0;
        }
        return this.e2 == null ? 1 : 2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.e1 != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        Object obj = this.e1;
        this.e1 = this.e2;
        this.e2 = null;
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set union(SmallSet smallSet) {
        Object obj;
        Object obj2 = smallSet.e1;
        Object obj3 = this.e1;
        if ((obj2 == obj3 && smallSet.e2 == this.e2) || ((obj2 == (obj = this.e2) && smallSet.e2 == obj3) || obj2 == null)) {
            return this;
        }
        if (obj3 == null) {
            return smallSet;
        }
        Object obj4 = smallSet.e2;
        if (obj4 == null) {
            if (obj == null) {
                return new SmallSet(this.e1, smallSet.e1);
            }
            if (obj2 == obj3 || obj2 == obj) {
                return this;
            }
        }
        if (obj == null && (obj3 == obj2 || obj3 == obj4)) {
            return smallSet;
        }
        HashSet hashSet = new HashSet(4);
        hashSet.add(this.e1);
        Object obj5 = this.e2;
        if (obj5 != null) {
            hashSet.add(obj5);
        }
        hashSet.add(smallSet.e1);
        Object obj6 = smallSet.e2;
        if (obj6 != null) {
            hashSet.add(obj6);
        }
        return hashSet;
    }
}