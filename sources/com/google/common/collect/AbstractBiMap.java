package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class AbstractBiMap<K, V> extends h3 implements k, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Map f26355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient AbstractBiMap f26356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Set f26357c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient Set f26358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient Set f26359f;

    static class Inverse<K, V> extends AbstractBiMap<K, V> {
        private static final long serialVersionUID = 0;

        Inverse(Map map, AbstractBiMap abstractBiMap) {
            super(map, abstractBiMap, null);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            m((AbstractBiMap) object);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(inverse());
        }

        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.m3
        /* JADX INFO: renamed from: delegate */
        protected /* bridge */ /* synthetic */ Object d() {
            return super.d();
        }

        @Override // com.google.common.collect.AbstractBiMap
        Object e(Object obj) {
            return this.f26356b.f(obj);
        }

        @Override // com.google.common.collect.AbstractBiMap
        Object f(Object obj) {
            return this.f26356b.e(obj);
        }

        Object readResolve() {
            return inverse().inverse();
        }

        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.h3, java.util.Map, com.google.common.collect.k
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    class a implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Map.Entry f26360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterator f26361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractBiMap f26362c;

        a(AbstractBiMap abstractBiMap, Iterator it) {
            this.f26361b = it;
            this.f26362c = abstractBiMap;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26361b.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            Map.Entry entry = this.f26360a;
            if (entry == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            Object value = entry.getValue();
            this.f26361b.remove();
            this.f26362c.k(value);
            this.f26360a = null;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            Map.Entry entry = (Map.Entry) this.f26361b.next();
            this.f26360a = entry;
            return new b(entry);
        }
    }

    class b extends i3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map.Entry f26363a;

        b(Map.Entry entry) {
            this.f26363a = entry;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        public Map.Entry d() {
            return this.f26363a;
        }

        @Override // com.google.common.collect.i3, java.util.Map.Entry
        public V setValue(V v10) {
            AbstractBiMap.this.f(v10);
            Preconditions.checkState(AbstractBiMap.this.entrySet().contains(this), "entry no longer in map");
            if (com.google.common.base.Objects.equal(v10, getValue())) {
                return v10;
            }
            Preconditions.checkArgument(!AbstractBiMap.this.containsValue(v10), "value already present: %s", v10);
            V v11 = (V) this.f26363a.setValue(v10);
            Preconditions.checkState(com.google.common.base.Objects.equal(v10, AbstractBiMap.this.get(getKey())), "entry no longer in map");
            AbstractBiMap.this.n(getKey(), true, v11, v10);
            return v11;
        }
    }

    private class c extends o3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set f26365a;

        private c() {
            this.f26365a = AbstractBiMap.this.f26355a.entrySet();
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public void clear() {
            AbstractBiMap.this.clear();
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return Maps.l(d(), obj);
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return f(collection);
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return AbstractBiMap.this.g();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        /* JADX INFO: renamed from: j */
        public Set d() {
            return this.f26365a;
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!this.f26365a.contains(obj) || !(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            AbstractBiMap.this.f26356b.f26355a.remove(entry.getValue());
            this.f26365a.remove(entry);
            return true;
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return k(collection);
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return g(collection);
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return h();
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) i(tArr);
        }

        /* synthetic */ c(AbstractBiMap abstractBiMap, a aVar) {
            this();
        }
    }

    private class d extends o3 {
        private d() {
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public void clear() {
            AbstractBiMap.this.clear();
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return Maps.w(AbstractBiMap.this.entrySet().iterator());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        /* JADX INFO: renamed from: j */
        public Set d() {
            return AbstractBiMap.this.f26355a.keySet();
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!contains(obj)) {
                return false;
            }
            AbstractBiMap.this.j(obj);
            return true;
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return k(collection);
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return g(collection);
        }

        /* synthetic */ d(AbstractBiMap abstractBiMap, a aVar) {
            this();
        }
    }

    private class e extends o3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set f26368a;

        private e() {
            this.f26368a = AbstractBiMap.this.f26356b.keySet();
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return Maps.R(AbstractBiMap.this.entrySet().iterator());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        /* JADX INFO: renamed from: j */
        public Set d() {
            return this.f26368a;
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return h();
        }

        @Override // com.google.common.collect.m3
        public String toString() {
            return standardToString();
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) i(tArr);
        }

        /* synthetic */ e(AbstractBiMap abstractBiMap, a aVar) {
            this();
        }
    }

    /* synthetic */ AbstractBiMap(Map map, AbstractBiMap abstractBiMap, a aVar) {
        this(map, abstractBiMap);
    }

    private Object i(Object obj, Object obj2, boolean z10) {
        e(obj);
        f(obj2);
        boolean zContainsKey = containsKey(obj);
        if (zContainsKey && com.google.common.base.Objects.equal(obj2, get(obj))) {
            return obj2;
        }
        if (z10) {
            inverse().remove(obj2);
        } else {
            Preconditions.checkArgument(!containsValue(obj2), "value already present: %s", obj2);
        }
        Object objPut = this.f26355a.put(obj, obj2);
        n(obj, zContainsKey, objPut, obj2);
        return objPut;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object j(Object obj) {
        Object objA = r4.a(this.f26355a.remove(obj));
        k(objA);
        return objA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(Object obj) {
        this.f26356b.f26355a.remove(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(Object obj, boolean z10, Object obj2, Object obj3) {
        if (z10) {
            k(r4.a(obj2));
        }
        this.f26356b.f26355a.put(obj3, obj);
    }

    @Override // com.google.common.collect.h3, java.util.Map
    public void clear() {
        this.f26355a.clear();
        this.f26356b.f26355a.clear();
    }

    @Override // com.google.common.collect.h3, java.util.Map
    public boolean containsValue(Object obj) {
        return this.f26356b.containsKey(obj);
    }

    abstract Object e(Object obj);

    @Override // com.google.common.collect.h3, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f26359f;
        if (set != null) {
            return set;
        }
        c cVar = new c(this, null);
        this.f26359f = cVar;
        return cVar;
    }

    Object f(Object obj) {
        return obj;
    }

    @Override // com.google.common.collect.k
    public V forcePut(K k10, V v10) {
        return (V) i(k10, v10, true);
    }

    Iterator g() {
        return new a(this, this.f26355a.entrySet().iterator());
    }

    AbstractBiMap h(Map map) {
        return new Inverse(map, this);
    }

    @Override // com.google.common.collect.k
    public k inverse() {
        return this.f26356b;
    }

    @Override // com.google.common.collect.h3, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f26357c;
        if (set != null) {
            return set;
        }
        d dVar = new d(this, null);
        this.f26357c = dVar;
        return dVar;
    }

    void l(Map map, Map map2) {
        Preconditions.checkState(this.f26355a == null);
        Preconditions.checkState(this.f26356b == null);
        Preconditions.checkArgument(map.isEmpty());
        Preconditions.checkArgument(map2.isEmpty());
        Preconditions.checkArgument(map != map2);
        this.f26355a = map;
        this.f26356b = h(map2);
    }

    void m(AbstractBiMap abstractBiMap) {
        this.f26356b = abstractBiMap;
    }

    @Override // com.google.common.collect.h3, java.util.Map, com.google.common.collect.k
    public V put(K k10, V v10) {
        return (V) i(k10, v10, false);
    }

    @Override // com.google.common.collect.h3, java.util.Map, com.google.common.collect.k
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.common.collect.h3, java.util.Map
    public V remove(Object obj) {
        if (containsKey(obj)) {
            return (V) j(obj);
        }
        return null;
    }

    AbstractBiMap(Map map, Map map2) {
        l(map, map2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.m3
    /* JADX INFO: renamed from: delegate */
    public Map d() {
        return this.f26355a;
    }

    @Override // com.google.common.collect.h3, java.util.Map, com.google.common.collect.k
    public Set<V> values() {
        Set<V> set = this.f26358e;
        if (set != null) {
            return set;
        }
        e eVar = new e(this, null);
        this.f26358e = eVar;
        return eVar;
    }

    private AbstractBiMap(Map map, AbstractBiMap abstractBiMap) {
        this.f26355a = map;
        this.f26356b = abstractBiMap;
    }
}
