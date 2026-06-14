package com.google.common.collect;

import com.google.common.collect.i5;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class i implements i5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Set f27332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Collection f27333b;

    class a extends w5 {
        a(Iterator it) {
            super(it);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.w5
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Object a(i5.a aVar) {
            return aVar.getValue();
        }
    }

    class b extends AbstractSet {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            i.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof i5.a)) {
                return false;
            }
            i5.a aVar = (i5.a) obj;
            Map map = (Map) Maps.G(i.this.rowMap(), aVar.getRowKey());
            return map != null && Collections2.f(map.entrySet(), Maps.immutableEntry(aVar.getColumnKey(), aVar.getValue()));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<i5.a> iterator() {
            return i.this.d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof i5.a)) {
                return false;
            }
            i5.a aVar = (i5.a) obj;
            Map map = (Map) Maps.G(i.this.rowMap(), aVar.getRowKey());
            return map != null && Collections2.g(map.entrySet(), Maps.immutableEntry(aVar.getColumnKey(), aVar.getValue()));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return i.this.size();
        }
    }

    class c extends AbstractCollection {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            i.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return i.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return i.this.i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return i.this.size();
        }
    }

    i() {
    }

    @Override // com.google.common.collect.i5
    public Set<i5.a> cellSet() {
        Set<i5.a> set = this.f27332a;
        if (set != null) {
            return set;
        }
        Set<i5.a> setG = g();
        this.f27332a = setG;
        return setG;
    }

    @Override // com.google.common.collect.i5
    public void clear() {
        Iterators.b(cellSet().iterator());
    }

    @Override // com.google.common.collect.i5
    public abstract /* synthetic */ Map column(Object obj);

    @Override // com.google.common.collect.i5
    public Set<Object> columnKeySet() {
        return columnMap().keySet();
    }

    @Override // com.google.common.collect.i5
    public abstract /* synthetic */ Map columnMap();

    @Override // com.google.common.collect.i5
    public boolean contains(Object obj, Object obj2) {
        Map map = (Map) Maps.G(rowMap(), obj);
        return map != null && Maps.F(map, obj2);
    }

    @Override // com.google.common.collect.i5
    public boolean containsColumn(Object obj) {
        return Maps.F(columnMap(), obj);
    }

    @Override // com.google.common.collect.i5
    public boolean containsRow(Object obj) {
        return Maps.F(rowMap(), obj);
    }

    @Override // com.google.common.collect.i5
    public boolean containsValue(Object obj) {
        Iterator it = rowMap().values().iterator();
        while (it.hasNext()) {
            if (((Map) it.next()).containsValue(obj)) {
                return true;
            }
        }
        return false;
    }

    abstract Iterator d();

    @Override // com.google.common.collect.i5
    public boolean equals(Object obj) {
        return Tables.c(this, obj);
    }

    Set g() {
        return new b();
    }

    @Override // com.google.common.collect.i5
    public Object get(Object obj, Object obj2) {
        Map map = (Map) Maps.G(rowMap(), obj);
        if (map == null) {
            return null;
        }
        return Maps.G(map, obj2);
    }

    Collection h() {
        return new c();
    }

    @Override // com.google.common.collect.i5
    public int hashCode() {
        return cellSet().hashCode();
    }

    Iterator i() {
        return new a(cellSet().iterator());
    }

    @Override // com.google.common.collect.i5
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.i5
    public Object put(Object obj, Object obj2, Object obj3) {
        return row(obj).put(obj2, obj3);
    }

    @Override // com.google.common.collect.i5
    public void putAll(i5 i5Var) {
        for (i5.a aVar : i5Var.cellSet()) {
            put(aVar.getRowKey(), aVar.getColumnKey(), aVar.getValue());
        }
    }

    @Override // com.google.common.collect.i5
    public Object remove(Object obj, Object obj2) {
        Map map = (Map) Maps.G(rowMap(), obj);
        if (map == null) {
            return null;
        }
        return Maps.H(map, obj2);
    }

    @Override // com.google.common.collect.i5
    public abstract /* synthetic */ Map row(Object obj);

    @Override // com.google.common.collect.i5
    public Set<Object> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.i5
    public abstract /* synthetic */ Map rowMap();

    @Override // com.google.common.collect.i5
    public abstract /* synthetic */ int size();

    public String toString() {
        return rowMap().toString();
    }

    @Override // com.google.common.collect.i5
    public Collection<Object> values() {
        Collection<Object> collection = this.f27333b;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionH = h();
        this.f27333b = collectionH;
        return collectionH;
    }
}
