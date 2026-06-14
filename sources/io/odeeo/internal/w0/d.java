package io.odeeo.internal.w0;

import io.odeeo.internal.w0.d2;
import io.odeeo.internal.w0.g;
import io.odeeo.internal.w0.g2;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes10.dex */
public abstract class d<K, V> extends io.odeeo.internal.w0.g<K, V> implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient Map<K, Collection<V>> f75654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient int f75655g;

    public class a extends d<K, V>.AbstractC1028d<V> {
        public a() {
            super();
        }

        @Override // io.odeeo.internal.w0.d.AbstractC1028d
        public V a(K k10, V v10) {
            return v10;
        }
    }

    public class b extends d<K, V>.AbstractC1028d<Map.Entry<K, V>> {
        public b() {
            super();
        }

        @Override // io.odeeo.internal.w0.d.AbstractC1028d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(K k10, V v10) {
            return d2.immutableEntry(k10, v10);
        }
    }

    public class c extends d2.r0<K, Collection<V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final transient Map<K, Collection<V>> f75658d;

        public class a extends d2.s<K, Collection<V>> {
            public a() {
            }

            @Override // io.odeeo.internal.w0.d2.s
            public Map<K, Collection<V>> a() {
                return c.this;
            }

            @Override // io.odeeo.internal.w0.d2.s, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return s.a(c.this.f75658d.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return c.this.new b();
            }

            @Override // io.odeeo.internal.w0.d2.s, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                d.this.c(((Map.Entry) obj).getKey());
                return true;
            }
        }

        public class b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Iterator<Map.Entry<K, Collection<V>>> f75661a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Collection<V> f75662b;

            public b() {
                this.f75661a = c.this.f75658d.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f75661a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                r.a(this.f75662b != null);
                this.f75661a.remove();
                d.this.f75655g -= this.f75662b.size();
                this.f75662b.clear();
                this.f75662b = null;
            }

            @Override // java.util.Iterator
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.f75661a.next();
                this.f75662b = next.getValue();
                return c.this.a(next);
            }
        }

        public c(Map<K, Collection<V>> map) {
            this.f75658d = map;
        }

        @Override // io.odeeo.internal.w0.d2.r0
        public Set<Map.Entry<K, Collection<V>>> a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f75658d == d.this.f75654f) {
                d.this.clear();
            } else {
                w1.b(new b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return d2.c(this.f75658d, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f75658d.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f75658d.hashCode();
        }

        @Override // io.odeeo.internal.w0.d2.r0, java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return d.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f75658d.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f75658d.toString();
        }

        public Map.Entry<K, Collection<V>> a(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return d2.immutableEntry(key, d.this.a(key, entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> get(Object obj) {
            Collection<V> collection = (Collection) d2.d(this.f75658d, obj);
            if (collection == null) {
                return null;
            }
            return d.this.a(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> remove(Object obj) {
            Collection<V> collectionRemove = this.f75658d.remove(obj);
            if (collectionRemove == null) {
                return null;
            }
            Collection<V> collectionI = d.this.i();
            collectionI.addAll(collectionRemove);
            d.this.f75655g -= collectionRemove.size();
            collectionRemove.clear();
            return collectionI;
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.w0.d$d, reason: collision with other inner class name */
    public abstract class AbstractC1028d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<Map.Entry<K, Collection<V>>> f75664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public K f75665b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Collection<V> f75666c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Iterator<V> f75667d = w1.c();

        public AbstractC1028d() {
            this.f75664a = d.this.f75654f.entrySet().iterator();
        }

        public abstract T a(K k10, V v10);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f75664a.hasNext() || this.f75667d.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f75667d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f75664a.next();
                this.f75665b = next.getKey();
                Collection<V> value = next.getValue();
                this.f75666c = value;
                this.f75667d = value.iterator();
            }
            return a(this.f75665b, this.f75667d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f75667d.remove();
            if (this.f75666c.isEmpty()) {
                this.f75664a.remove();
            }
            d.d(d.this);
        }
    }

    public class e extends d2.b0<K, Collection<V>> {

        public class a implements Iterator<K> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Map.Entry<K, Collection<V>> f75670a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Iterator f75671b;

            public a(Iterator it) {
                this.f75671b = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f75671b.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f75671b.next();
                this.f75670a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                r.a(this.f75670a != null);
                Collection<V> value = this.f75670a.getValue();
                this.f75671b.remove();
                d.this.f75655g -= value.size();
                value.clear();
                this.f75670a = null;
            }
        }

        public e(Map<K, Collection<V>> map) {
            super(map);
        }

        @Override // io.odeeo.internal.w0.d2.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            w1.b(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return b().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || b().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return b().keySet().hashCode();
        }

        @Override // io.odeeo.internal.w0.d2.b0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(b().entrySet().iterator());
        }

        @Override // io.odeeo.internal.w0.d2.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection<V> collectionRemove = b().remove(obj);
            if (collectionRemove != null) {
                size = collectionRemove.size();
                collectionRemove.clear();
                d.this.f75655g -= size;
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    public class f extends d<K, V>.i implements NavigableMap<K, Collection<V>> {
        public f(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        public Map.Entry<K, Collection<V>> a(Iterator<Map.Entry<K, Collection<V>>> it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = it.next();
            Collection<V> collectionI = d.this.i();
            collectionI.addAll(next.getValue());
            it.remove();
            return d2.immutableEntry(next.getKey(), d.this.c((Collection) collectionI));
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K k10) {
            Map.Entry<K, Collection<V>> entryCeilingEntry = d().ceilingEntry(k10);
            if (entryCeilingEntry == null) {
                return null;
            }
            return a(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k10) {
            return d().ceilingKey(k10);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new f(d().descendingMap());
        }

        @Override // io.odeeo.internal.w0.d.i, io.odeeo.internal.w0.d2.r0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<K> createKeySet() {
            return new g(d());
        }

        @Override // io.odeeo.internal.w0.d.i
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> d() {
            return (NavigableMap) super.d();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> entryFirstEntry = d().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return a(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> floorEntry(K k10) {
            Map.Entry<K, Collection<V>> entryFloorEntry = d().floorEntry(k10);
            if (entryFloorEntry == null) {
                return null;
            }
            return a(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k10) {
            return d().floorKey(k10);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K k10) {
            Map.Entry<K, Collection<V>> entryHigherEntry = d().higherEntry(k10);
            if (entryHigherEntry == null) {
                return null;
            }
            return a(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k10) {
            return d().higherKey(k10);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> entryLastEntry = d().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return a(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lowerEntry(K k10) {
            Map.Entry<K, Collection<V>> entryLowerEntry = d().lowerEntry(k10);
            if (entryLowerEntry == null) {
                return null;
            }
            return a(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k10) {
            return d().lowerKey(k10);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return keySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return a(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return a(descendingMap().entrySet().iterator());
        }

        @Override // io.odeeo.internal.w0.d.i, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k10) {
            return headMap(k10, false);
        }

        @Override // io.odeeo.internal.w0.d.i, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k10, K k11) {
            return subMap(k10, true, k11, false);
        }

        @Override // io.odeeo.internal.w0.d.i, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k10) {
            return tailMap(k10, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k10, boolean z10) {
            return new f(d().headMap(k10, z10));
        }

        @Override // io.odeeo.internal.w0.d.i, io.odeeo.internal.w0.d.c, io.odeeo.internal.w0.d2.r0, java.util.AbstractMap, java.util.Map
        public NavigableSet<K> keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k10, boolean z10, K k11, boolean z11) {
            return new f(d().subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k10, boolean z10) {
            return new f(d().tailMap(k10, z10));
        }
    }

    public class g extends d<K, V>.j implements NavigableSet<K> {
        public g(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // io.odeeo.internal.w0.d.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> b() {
            return (NavigableMap) super.b();
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k10) {
            return b().ceilingKey(k10);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new g(b().descendingMap());
        }

        @Override // java.util.NavigableSet
        public K floor(K k10) {
            return b().floorKey(k10);
        }

        @Override // java.util.NavigableSet
        public K higher(K k10) {
            return b().higherKey(k10);
        }

        @Override // java.util.NavigableSet
        public K lower(K k10) {
            return b().lowerKey(k10);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) w1.c(iterator());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) w1.c(descendingIterator());
        }

        @Override // io.odeeo.internal.w0.d.j, java.util.SortedSet, java.util.NavigableSet
        public NavigableSet<K> headSet(K k10) {
            return headSet(k10, false);
        }

        @Override // io.odeeo.internal.w0.d.j, java.util.SortedSet, java.util.NavigableSet
        public NavigableSet<K> subSet(K k10, K k11) {
            return subSet(k10, true, k11, false);
        }

        @Override // io.odeeo.internal.w0.d.j, java.util.SortedSet, java.util.NavigableSet
        public NavigableSet<K> tailSet(K k10) {
            return tailSet(k10, true);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k10, boolean z10) {
            return new g(b().headMap(k10, z10));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k10, boolean z10, K k11, boolean z11) {
            return new g(b().subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k10, boolean z10) {
            return new g(b().tailMap(k10, z10));
        }
    }

    public class h extends d<K, V>.l implements RandomAccess {
        public h(K k10, List<V> list, d<K, V>.k kVar) {
            super(k10, list, kVar);
        }
    }

    public class i extends d<K, V>.c implements SortedMap<K, Collection<V>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SortedSet<K> f75676f;

        public i(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        @Override // io.odeeo.internal.w0.d2.r0
        /* JADX INFO: renamed from: c */
        public SortedSet<K> createKeySet() {
            return new j(d());
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return d().comparator();
        }

        public SortedMap<K, Collection<V>> d() {
            return (SortedMap) this.f75658d;
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return d().firstKey();
        }

        public SortedMap<K, Collection<V>> headMap(K k10) {
            return new i(d().headMap(k10));
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return d().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k10, K k11) {
            return new i(d().subMap(k10, k11));
        }

        public SortedMap<K, Collection<V>> tailMap(K k10) {
            return new i(d().tailMap(k10));
        }

        @Override // io.odeeo.internal.w0.d.c, io.odeeo.internal.w0.d2.r0, java.util.AbstractMap, java.util.Map
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f75676f;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> sortedSetCreateKeySet = createKeySet();
            this.f75676f = sortedSetCreateKeySet;
            return sortedSetCreateKeySet;
        }
    }

    public class j extends d<K, V>.e implements SortedSet<K> {
        public j(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        public SortedMap<K, Collection<V>> b() {
            return (SortedMap) super.b();
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return b().comparator();
        }

        @Override // java.util.SortedSet
        public K first() {
            return b().firstKey();
        }

        public SortedSet<K> headSet(K k10) {
            return new j(b().headMap(k10));
        }

        @Override // java.util.SortedSet
        public K last() {
            return b().lastKey();
        }

        public SortedSet<K> subSet(K k10, K k11) {
            return new j(b().subMap(k10, k11));
        }

        public SortedSet<K> tailSet(K k10) {
            return new j(b().tailMap(k10));
        }
    }

    public class m extends d<K, V>.o implements NavigableSet<V> {
        public m(K k10, NavigableSet<V> navigableSet, d<K, V>.k kVar) {
            super(k10, navigableSet, kVar);
        }

        public final NavigableSet<V> a(NavigableSet<V> navigableSet) {
            return new m(this.f75679a, navigableSet, b() == null ? this : b());
        }

        @Override // java.util.NavigableSet
        public V ceiling(V v10) {
            return g().ceiling(v10);
        }

        @Override // java.util.NavigableSet
        public Iterator<V> descendingIterator() {
            return new k.a(g().descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> descendingSet() {
            return a(g().descendingSet());
        }

        @Override // java.util.NavigableSet
        public V floor(V v10) {
            return g().floor(v10);
        }

        @Override // io.odeeo.internal.w0.d.o
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public NavigableSet<V> g() {
            return (NavigableSet) super.g();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> headSet(V v10, boolean z10) {
            return a(g().headSet(v10, z10));
        }

        @Override // java.util.NavigableSet
        public V higher(V v10) {
            return g().higher(v10);
        }

        @Override // java.util.NavigableSet
        public V lower(V v10) {
            return g().lower(v10);
        }

        @Override // java.util.NavigableSet
        public V pollFirst() {
            return (V) w1.c(iterator());
        }

        @Override // java.util.NavigableSet
        public V pollLast() {
            return (V) w1.c(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> subSet(V v10, boolean z10, V v11, boolean z11) {
            return a(g().subSet(v10, z10, v11, z11));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> tailSet(V v10, boolean z10) {
            return a(g().tailSet(v10, z10));
        }
    }

    public class n extends d<K, V>.k implements Set<V> {
        public n(K k10, Set<V> set) {
            super(k10, set, null);
        }

        @Override // io.odeeo.internal.w0.d.k, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zA = e3.a((Set<?>) this.f75680b, collection);
            if (zA) {
                int size2 = this.f75680b.size();
                d.this.f75655g += size2 - size;
                f();
            }
            return zA;
        }
    }

    public class o extends d<K, V>.k implements SortedSet<V> {
        public o(K k10, SortedSet<V> sortedSet, d<K, V>.k kVar) {
            super(k10, sortedSet, kVar);
        }

        @Override // java.util.SortedSet
        public Comparator<? super V> comparator() {
            return g().comparator();
        }

        @Override // java.util.SortedSet
        public V first() {
            e();
            return g().first();
        }

        public SortedSet<V> g() {
            return (SortedSet) c();
        }

        @Override // java.util.SortedSet
        public SortedSet<V> headSet(V v10) {
            e();
            return new o(d(), g().headSet(v10), b() == null ? this : b());
        }

        @Override // java.util.SortedSet
        public V last() {
            e();
            return g().last();
        }

        @Override // java.util.SortedSet
        public SortedSet<V> subSet(V v10, V v11) {
            e();
            return new o(d(), g().subSet(v10, v11), b() == null ? this : b());
        }

        @Override // java.util.SortedSet
        public SortedSet<V> tailSet(V v10) {
            e();
            return new o(d(), g().tailSet(v10), b() == null ? this : b());
        }
    }

    public d(Map<K, Collection<V>> map) {
        io.odeeo.internal.v0.u.checkArgument(map.isEmpty());
        this.f75654f = map;
    }

    public static /* synthetic */ int c(d dVar) {
        int i10 = dVar.f75655g;
        dVar.f75655g = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int d(d dVar) {
        int i10 = dVar.f75655g;
        dVar.f75655g = i10 - 1;
        return i10;
    }

    @Override // io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2
    public void clear() {
        Iterator<Collection<V>> it = this.f75654f.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f75654f.clear();
        this.f75655g = 0;
    }

    @Override // io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2
    public boolean containsKey(Object obj) {
        return this.f75654f.containsKey(obj);
    }

    @Override // io.odeeo.internal.w0.g
    public Collection<V> e() {
        return new g.c();
    }

    @Override // io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2
    public Collection<Map.Entry<K, V>> entries() {
        return super.entries();
    }

    @Override // io.odeeo.internal.w0.g
    public Iterator<Map.Entry<K, V>> f() {
        return new b();
    }

    @Override // io.odeeo.internal.w0.g
    public Iterator<V> g() {
        return new a();
    }

    @Override // io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    public Collection<V> get(K k10) {
        Collection<V> collectionA = this.f75654f.get(k10);
        if (collectionA == null) {
            collectionA = a(k10);
        }
        return a(k10, collectionA);
    }

    public Map<K, Collection<V>> h() {
        return this.f75654f;
    }

    public abstract Collection<V> i();

    public final Map<K, Collection<V>> j() {
        Map<K, Collection<V>> map = this.f75654f;
        return map instanceof NavigableMap ? new f((NavigableMap) this.f75654f) : map instanceof SortedMap ? new i((SortedMap) this.f75654f) : new c(this.f75654f);
    }

    public final Set<K> k() {
        Map<K, Collection<V>> map = this.f75654f;
        return map instanceof NavigableMap ? new g((NavigableMap) this.f75654f) : map instanceof SortedMap ? new j((SortedMap) this.f75654f) : new e(this.f75654f);
    }

    public Collection<V> l() {
        return (Collection<V>) c(i());
    }

    @Override // io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    public boolean put(K k10, V v10) {
        Collection<V> collection = this.f75654f.get(k10);
        if (collection != null) {
            if (!collection.add(v10)) {
                return false;
            }
            this.f75655g++;
            return true;
        }
        Collection<V> collectionA = a(k10);
        if (!collectionA.add(v10)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f75655g++;
        this.f75654f.put(k10, collectionA);
        return true;
    }

    @Override // io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    public Collection<V> removeAll(Object obj) {
        Collection<V> collectionRemove = this.f75654f.remove(obj);
        if (collectionRemove == null) {
            return l();
        }
        Collection collectionI = i();
        collectionI.addAll(collectionRemove);
        this.f75655g -= collectionRemove.size();
        collectionRemove.clear();
        return (Collection<V>) c(collectionI);
    }

    @Override // io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    public Collection<V> replaceValues(K k10, Iterable<? extends V> iterable) {
        Iterator<? extends V> it = iterable.iterator();
        if (!it.hasNext()) {
            return removeAll(k10);
        }
        Collection<V> collectionB = b(k10);
        Collection<V> collectionI = i();
        collectionI.addAll(collectionB);
        this.f75655g -= collectionB.size();
        collectionB.clear();
        while (it.hasNext()) {
            if (collectionB.add(it.next())) {
                this.f75655g++;
            }
        }
        return (Collection<V>) c((Collection) collectionI);
    }

    @Override // io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2
    public int size() {
        return this.f75655g;
    }

    @Override // io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2
    public Collection<V> values() {
        return super.values();
    }

    public class k extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f75679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Collection<V> f75680b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d<K, V>.k f75681c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Collection<V> f75682d;

        public k(K k10, Collection<V> collection, d<K, V>.k kVar) {
            this.f75679a = k10;
            this.f75680b = collection;
            this.f75681c = kVar;
            this.f75682d = kVar == null ? null : kVar.c();
        }

        public void a() {
            d<K, V>.k kVar = this.f75681c;
            if (kVar != null) {
                kVar.a();
            } else {
                d.this.f75654f.put(this.f75679a, this.f75680b);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V v10) {
            e();
            boolean zIsEmpty = this.f75680b.isEmpty();
            boolean zAdd = this.f75680b.add(v10);
            if (zAdd) {
                d.c(d.this);
                if (zIsEmpty) {
                    a();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f75680b.addAll(collection);
            if (zAddAll) {
                int size2 = this.f75680b.size();
                d.this.f75655g += size2 - size;
                if (size == 0) {
                    a();
                }
            }
            return zAddAll;
        }

        public d<K, V>.k b() {
            return this.f75681c;
        }

        public Collection<V> c() {
            return this.f75680b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f75680b.clear();
            d.this.f75655g -= size;
            f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            e();
            return this.f75680b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            e();
            return this.f75680b.containsAll(collection);
        }

        K d() {
            return this.f75679a;
        }

        public void e() {
            Collection<V> collection;
            d<K, V>.k kVar = this.f75681c;
            if (kVar != null) {
                kVar.e();
                if (this.f75681c.c() != this.f75682d) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f75680b.isEmpty() || (collection = (Collection) d.this.f75654f.get(this.f75679a)) == null) {
                    return;
                }
                this.f75680b = collection;
            }
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            e();
            return this.f75680b.equals(obj);
        }

        public void f() {
            d<K, V>.k kVar = this.f75681c;
            if (kVar != null) {
                kVar.f();
            } else if (this.f75680b.isEmpty()) {
                d.this.f75654f.remove(this.f75679a);
            }
        }

        @Override // java.util.Collection
        public int hashCode() {
            e();
            return this.f75680b.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            e();
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            e();
            boolean zRemove = this.f75680b.remove(obj);
            if (zRemove) {
                d.d(d.this);
                f();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f75680b.removeAll(collection);
            if (zRemoveAll) {
                int size2 = this.f75680b.size();
                d.this.f75655g += size2 - size;
                f();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            io.odeeo.internal.v0.u.checkNotNull(collection);
            int size = size();
            boolean zRetainAll = this.f75680b.retainAll(collection);
            if (zRetainAll) {
                int size2 = this.f75680b.size();
                d.this.f75655g += size2 - size;
                f();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            e();
            return this.f75680b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            e();
            return this.f75680b.toString();
        }

        public class a implements Iterator<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Iterator<V> f75684a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Collection<V> f75685b;

            public a() {
                Collection<V> collection = k.this.f75680b;
                this.f75685b = collection;
                this.f75684a = d.b((Collection) collection);
            }

            public Iterator<V> a() {
                b();
                return this.f75684a;
            }

            public void b() {
                k.this.e();
                if (k.this.f75680b != this.f75685b) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                b();
                return this.f75684a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                b();
                return this.f75684a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f75684a.remove();
                d.d(d.this);
                k.this.f();
            }

            public a(Iterator<V> it) {
                this.f75685b = k.this.f75680b;
                this.f75684a = it;
            }
        }
    }

    public class l extends d<K, V>.k implements List<V> {

        public class a extends d<K, V>.k.a implements ListIterator<V> {
            public a() {
                super();
            }

            @Override // java.util.ListIterator
            public void add(V v10) {
                boolean zIsEmpty = l.this.isEmpty();
                c().add(v10);
                d.c(d.this);
                if (zIsEmpty) {
                    l.this.a();
                }
            }

            public final ListIterator<V> c() {
                return (ListIterator) a();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return c().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return c().nextIndex();
            }

            @Override // java.util.ListIterator
            public V previous() {
                return c().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return c().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(V v10) {
                c().set(v10);
            }

            public a(int i10) {
                super(l.this.g().listIterator(i10));
            }
        }

        public l(K k10, List<V> list, d<K, V>.k kVar) {
            super(k10, list, kVar);
        }

        @Override // java.util.List
        public void add(int i10, V v10) {
            e();
            boolean zIsEmpty = c().isEmpty();
            g().add(i10, v10);
            d.c(d.this);
            if (zIsEmpty) {
                a();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = g().addAll(i10, collection);
            if (zAddAll) {
                int size2 = c().size();
                d.this.f75655g += size2 - size;
                if (size == 0) {
                    a();
                }
            }
            return zAddAll;
        }

        public List<V> g() {
            return (List) c();
        }

        @Override // java.util.List
        public V get(int i10) {
            e();
            return g().get(i10);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            e();
            return g().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            e();
            return g().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            e();
            return new a();
        }

        @Override // java.util.List
        public V remove(int i10) {
            e();
            V vRemove = g().remove(i10);
            d.d(d.this);
            f();
            return vRemove;
        }

        @Override // java.util.List
        public V set(int i10, V v10) {
            e();
            return g().set(i10, v10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public List<V> subList(int i10, int i11) {
            e();
            return d.this.a(d(), g().subList(i10, i11), b() == null ? this : b());
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i10) {
            e();
            return new a(i10);
        }
    }

    public final Collection<V> b(K k10) {
        Collection<V> collection = this.f75654f.get(k10);
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionA = a(k10);
        this.f75654f.put(k10, collectionA);
        return collectionA;
    }

    public <E> Collection<E> c(Collection<E> collection) {
        return Collections.unmodifiableCollection(collection);
    }

    @Override // io.odeeo.internal.w0.g
    public h2<K> d() {
        return new g2.g(this);
    }

    @Override // io.odeeo.internal.w0.g
    public Set<K> c() {
        return new e(this.f75654f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Object obj) {
        Collection collection = (Collection) d2.e(this.f75654f, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f75655g -= size;
        }
    }

    public static <E> Iterator<E> b(Collection<E> collection) {
        if (collection instanceof List) {
            return ((List) collection).listIterator();
        }
        return collection.iterator();
    }

    public final void a(Map<K, Collection<V>> map) {
        this.f75654f = map;
        this.f75655g = 0;
        for (Collection<V> collection : map.values()) {
            io.odeeo.internal.v0.u.checkArgument(!collection.isEmpty());
            this.f75655g += collection.size();
        }
    }

    @Override // io.odeeo.internal.w0.g
    public Collection<Map.Entry<K, V>> b() {
        if (this instanceof d3) {
            return new g.b();
        }
        return new g.a();
    }

    public Collection<V> a(K k10) {
        return i();
    }

    public Collection<V> a(K k10, Collection<V> collection) {
        return new k(k10, collection, null);
    }

    public final List<V> a(K k10, List<V> list, d<K, V>.k kVar) {
        return list instanceof RandomAccess ? new h(k10, list, kVar) : new l(k10, list, kVar);
    }

    @Override // io.odeeo.internal.w0.g
    public Map<K, Collection<V>> a() {
        return new c(this.f75654f);
    }
}
