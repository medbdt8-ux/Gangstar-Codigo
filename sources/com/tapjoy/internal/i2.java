package com.tapjoy.internal;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public final class i2 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f53353a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f53354b = new d0();

    public final void a() {
        while (true) {
            c0 c0VarA = this.f53354b.a();
            if (c0VarA == null) {
                return;
            } else {
                this.f53353a.remove(c0VarA.f53273a);
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f53353a.clear();
        while (this.f53354b.a() != null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        a();
        return this.f53353a.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        a();
        Iterator it = this.f53353a.values().iterator();
        while (it.hasNext()) {
            if (obj.equals(((c0) it.next()).get())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        a();
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        a();
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        a();
        c0 c0Var = (c0) this.f53353a.get(obj);
        if (c0Var != null) {
            return c0Var.get();
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        a();
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        a();
        return this.f53353a.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        a();
        HashMap map = this.f53353a;
        d0 d0Var = this.f53354b;
        d0Var.getClass();
        c0 c0Var = (c0) map.put(obj, new c0(obj, obj2, d0Var));
        if (c0Var != null) {
            return c0Var.get();
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        a();
        c0 c0Var = (c0) this.f53353a.remove(obj);
        if (c0Var != null) {
            return c0Var.get();
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        a();
        return this.f53353a.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        a();
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        a();
        throw new UnsupportedOperationException();
    }
}
