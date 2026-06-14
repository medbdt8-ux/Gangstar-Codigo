package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.Multimaps;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class c implements m4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Collection f27307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Set f27308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient q4 f27309c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient Collection f27310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient Map f27311f;

    class a extends Multimaps.b {
        a() {
        }

        @Override // com.google.common.collect.Multimaps.b
        m4 c() {
            return c.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<Object, Object>> iterator() {
            return c.this.k();
        }
    }

    class b extends a implements Set {
        b() {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return Sets.a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.b(this);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.c$c, reason: collision with other inner class name */
    class C0360c extends AbstractCollection {
        C0360c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            c.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return c.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return c.this.l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return c.this.size();
        }
    }

    c() {
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public Map<Object, Collection<Object>> asMap() {
        Map<Object, Collection<Object>> map = this.f27311f;
        if (map != null) {
            return map;
        }
        Map<Object, Collection<Object>> mapD = d();
        this.f27311f = mapD;
        return mapD;
    }

    @Override // com.google.common.collect.m4
    public abstract /* synthetic */ void clear();

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public boolean containsEntry(Object obj, Object obj2) {
        Collection<Object> collection = asMap().get(obj);
        return collection != null && collection.contains(obj2);
    }

    @Override // com.google.common.collect.m4
    public abstract /* synthetic */ boolean containsKey(Object obj);

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public boolean containsValue(Object obj) {
        Iterator<Collection<Object>> it = asMap().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    abstract Map d();

    @Override // com.google.common.collect.m4
    public Collection<Map.Entry<Object, Object>> entries() {
        Collection<Map.Entry<Object, Object>> collection = this.f27307a;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<Object, Object>> collectionG = g();
        this.f27307a = collectionG;
        return collectionG;
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public boolean equals(Object obj) {
        return Multimaps.c(this, obj);
    }

    abstract Collection g();

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public abstract /* synthetic */ Collection get(Object obj);

    abstract Set h();

    @Override // com.google.common.collect.m4
    public int hashCode() {
        return asMap().hashCode();
    }

    abstract q4 i();

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public boolean isEmpty() {
        return size() == 0;
    }

    abstract Collection j();

    abstract Iterator k();

    @Override // com.google.common.collect.m4, com.google.common.collect.b5, com.google.common.collect.h5
    public Set<Object> keySet() {
        Set<Object> set = this.f27308b;
        if (set != null) {
            return set;
        }
        Set<Object> setH = h();
        this.f27308b = setH;
        return setH;
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public q4 keys() {
        q4 q4Var = this.f27309c;
        if (q4Var != null) {
            return q4Var;
        }
        q4 q4VarI = i();
        this.f27309c = q4VarI;
        return q4VarI;
    }

    Iterator l() {
        return Maps.R(entries().iterator());
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public boolean put(Object obj, Object obj2) {
        return get(obj).add(obj2);
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public boolean putAll(Object obj, Iterable<Object> iterable) {
        Preconditions.checkNotNull(iterable);
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            return !collection.isEmpty() && get(obj).addAll(collection);
        }
        Iterator<Object> it = iterable.iterator();
        return it.hasNext() && Iterators.addAll(get(obj), it);
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public boolean remove(Object obj, Object obj2) {
        Collection<Object> collection = asMap().get(obj);
        return collection != null && collection.remove(obj2);
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public abstract /* synthetic */ Collection removeAll(Object obj);

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public Collection<Object> replaceValues(Object obj, Iterable<Object> iterable) {
        Preconditions.checkNotNull(iterable);
        Collection<Object> collectionRemoveAll = removeAll(obj);
        putAll(obj, iterable);
        return collectionRemoveAll;
    }

    @Override // com.google.common.collect.m4
    public abstract /* synthetic */ int size();

    public String toString() {
        return asMap().toString();
    }

    @Override // com.google.common.collect.m4
    public Collection<Object> values() {
        Collection<Object> collection = this.f27310e;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionJ = j();
        this.f27310e = collectionJ;
        return collectionJ;
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public boolean putAll(m4 m4Var) {
        boolean zPut = false;
        for (Map.Entry<Object, Object> entry : m4Var.entries()) {
            zPut |= put(entry.getKey(), entry.getValue());
        }
        return zPut;
    }
}
