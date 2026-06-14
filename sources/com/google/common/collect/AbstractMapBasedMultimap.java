package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimaps;
import com.google.common.collect.c;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes6.dex */
abstract class AbstractMapBasedMultimap<K, V> extends com.google.common.collect.c implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient Map f26377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient int f26378h;

    class a extends d {
        a() {
            super();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.d
        Object a(Object obj, Object obj2) {
            return obj2;
        }
    }

    class b extends d {
        b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultimap.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry a(Object obj, Object obj2) {
            return Maps.immutableEntry(obj, obj2);
        }
    }

    private class c extends Maps.n0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final transient Map f26381e;

        class a extends Maps.q {
            a() {
            }

            @Override // com.google.common.collect.Maps.q
            Map c() {
                return c.this;
            }

            @Override // com.google.common.collect.Maps.q, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return Collections2.f(c.this.f26381e.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return c.this.new b();
            }

            @Override // com.google.common.collect.Maps.q, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractMapBasedMultimap.this.B(entry.getKey());
                return true;
            }
        }

        class b implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Iterator f26384a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Collection f26385b;

            b() {
                this.f26384a = c.this.f26381e.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f26384a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                Preconditions.checkState(this.f26385b != null, "no calls to next() since the last call to remove()");
                this.f26384a.remove();
                AbstractMapBasedMultimap.r(AbstractMapBasedMultimap.this, this.f26385b.size());
                this.f26385b.clear();
                this.f26385b = null;
            }

            @Override // java.util.Iterator
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry entry = (Map.Entry) this.f26384a.next();
                this.f26385b = (Collection) entry.getValue();
                return c.this.b(entry);
            }
        }

        c(Map map) {
            this.f26381e = map;
        }

        Map.Entry b(Map.Entry entry) {
            Object key = entry.getKey();
            return Maps.immutableEntry(key, AbstractMapBasedMultimap.this.E(key, (Collection) entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f26381e == AbstractMapBasedMultimap.this.f26377g) {
                AbstractMapBasedMultimap.this.clear();
            } else {
                Iterators.b(new b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return Maps.F(this.f26381e, obj);
        }

        @Override // com.google.common.collect.Maps.n0
        protected Set createEntrySet() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f26381e.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f26381e.hashCode();
        }

        @Override // com.google.common.collect.Maps.n0, java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return (Set<K>) AbstractMapBasedMultimap.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f26381e.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f26381e.toString();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> get(Object obj) {
            Collection collection = (Collection) Maps.G(this.f26381e, obj);
            if (collection == null) {
                return null;
            }
            return AbstractMapBasedMultimap.this.E(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> remove(Object obj) {
            Collection<? extends V> collection = (Collection) this.f26381e.remove(obj);
            if (collection == null) {
                return null;
            }
            Collection<V> collectionU = AbstractMapBasedMultimap.this.u();
            collectionU.addAll(collection);
            AbstractMapBasedMultimap.r(AbstractMapBasedMultimap.this, collection.size());
            collection.clear();
            return collectionU;
        }
    }

    private abstract class d implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator f26387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26388b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Collection f26389c = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Iterator f26390e = Iterators.g();

        d() {
            this.f26387a = AbstractMapBasedMultimap.this.f26377g.entrySet().iterator();
        }

        abstract Object a(Object obj, Object obj2);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26387a.hasNext() || this.f26390e.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f26390e.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f26387a.next();
                this.f26388b = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                this.f26389c = collection;
                this.f26390e = collection.iterator();
            }
            return a(r4.a(this.f26388b), this.f26390e.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f26390e.remove();
            Collection collection = this.f26389c;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f26387a.remove();
            }
            AbstractMapBasedMultimap.p(AbstractMapBasedMultimap.this);
        }
    }

    private class e extends Maps.z {

        class a implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Map.Entry f26393a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Iterator f26394b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e f26395c;

            a(e eVar, Iterator it) {
                this.f26394b = it;
                this.f26395c = eVar;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f26394b.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                Map.Entry entry = (Map.Entry) this.f26394b.next();
                this.f26393a = entry;
                return (K) entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                Preconditions.checkState(this.f26393a != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) this.f26393a.getValue();
                this.f26394b.remove();
                AbstractMapBasedMultimap.r(AbstractMapBasedMultimap.this, collection.size());
                collection.clear();
                this.f26393a = null;
            }
        }

        e(Map map) {
            super(map);
        }

        @Override // com.google.common.collect.Maps.z, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Iterators.b(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return d().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || d().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return d().keySet().hashCode();
        }

        @Override // com.google.common.collect.Maps.z, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(this, d().entrySet().iterator());
        }

        @Override // com.google.common.collect.Maps.z, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection collection = (Collection) d().remove(obj);
            if (collection != null) {
                size = collection.size();
                collection.clear();
                AbstractMapBasedMultimap.r(AbstractMapBasedMultimap.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    private final class f extends i implements NavigableMap {
        f(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K k10) {
            Map.Entry<K, V> entryCeilingEntry = d().ceilingEntry(k10);
            if (entryCeilingEntry == null) {
                return null;
            }
            return b(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k10) {
            return (K) d().ceilingKey(k10);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new f(d().descendingMap());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultimap.i, com.google.common.collect.Maps.n0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet createKeySet() {
            return new g(d());
        }

        Map.Entry f(Iterator it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Collection collectionU = AbstractMapBasedMultimap.this.u();
            collectionU.addAll((Collection) entry.getValue());
            it.remove();
            return Maps.immutableEntry(entry.getKey(), AbstractMapBasedMultimap.this.D(collectionU));
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, V> entryFirstEntry = d().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return b(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> floorEntry(K k10) {
            Map.Entry<K, V> entryFloorEntry = d().floorEntry(k10);
            if (entryFloorEntry == null) {
                return null;
            }
            return b(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k10) {
            return (K) d().floorKey(k10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultimap.i
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableMap d() {
            return (NavigableMap) super.d();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K k10) {
            Map.Entry<K, V> entryHigherEntry = d().higherEntry(k10);
            if (entryHigherEntry == null) {
                return null;
            }
            return b(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k10) {
            return (K) d().higherKey(k10);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, V> entryLastEntry = d().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return b(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lowerEntry(K k10) {
            Map.Entry<K, V> entryLowerEntry = d().lowerEntry(k10);
            if (entryLowerEntry == null) {
                return null;
            }
            return b(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k10) {
            return (K) d().lowerKey(k10);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return keySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return f(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return f(descendingMap().entrySet().iterator());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k10) {
            return headMap(k10, false);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k10, K k11) {
            return subMap(k10, true, k11, false);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k10) {
            return tailMap(k10, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k10, boolean z10) {
            return new f(d().headMap(k10, z10));
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.i, com.google.common.collect.AbstractMapBasedMultimap.c, com.google.common.collect.Maps.n0, java.util.AbstractMap, java.util.Map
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

    private final class g extends j implements NavigableSet {
        g(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k10) {
            return (K) d().ceilingKey(k10);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new g(d().descendingMap());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultimap.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public NavigableMap d() {
            return (NavigableMap) super.d();
        }

        @Override // java.util.NavigableSet
        public K floor(K k10) {
            return (K) d().floorKey(k10);
        }

        @Override // java.util.NavigableSet
        public K higher(K k10) {
            return (K) d().higherKey(k10);
        }

        @Override // java.util.NavigableSet
        public K lower(K k10) {
            return (K) d().lowerKey(k10);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) Iterators.j(iterator());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) Iterators.j(descendingIterator());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.j, java.util.SortedSet, java.util.NavigableSet
        public NavigableSet<K> headSet(K k10) {
            return headSet(k10, false);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.j, java.util.SortedSet, java.util.NavigableSet
        public NavigableSet<K> subSet(K k10, K k11) {
            return subSet(k10, true, k11, false);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.j, java.util.SortedSet, java.util.NavigableSet
        public NavigableSet<K> tailSet(K k10) {
            return tailSet(k10, true);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k10, boolean z10) {
            return new g(d().headMap(k10, z10));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k10, boolean z10, K k11, boolean z11) {
            return new g(d().subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k10, boolean z10) {
            return new g(d().tailMap(k10, z10));
        }
    }

    private class h extends l implements RandomAccess {
        h(Object obj, List list, k kVar) {
            super(obj, list, kVar);
        }
    }

    private class i extends c implements SortedMap {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        SortedSet f26399g;

        i(SortedMap sortedMap) {
            super(sortedMap);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Maps.n0
        /* JADX INFO: renamed from: c */
        public SortedSet createKeySet() {
            return new j(d());
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return d().comparator();
        }

        SortedMap d() {
            return (SortedMap) this.f26381e;
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return (K) d().firstKey();
        }

        public SortedMap<K, Collection<V>> headMap(K k10) {
            return new i(d().headMap(k10));
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return (K) d().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k10, K k11) {
            return new i(d().subMap(k10, k11));
        }

        public SortedMap<K, Collection<V>> tailMap(K k10) {
            return new i(d().tailMap(k10));
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.c, com.google.common.collect.Maps.n0, java.util.AbstractMap, java.util.Map
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f26399g;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> sortedSetCreateKeySet = createKeySet();
            this.f26399g = sortedSetCreateKeySet;
            return sortedSetCreateKeySet;
        }
    }

    private class j extends e implements SortedSet {
        j(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return d().comparator();
        }

        SortedMap d() {
            return (SortedMap) super.d();
        }

        @Override // java.util.SortedSet
        public K first() {
            return (K) d().firstKey();
        }

        public SortedSet<K> headSet(K k10) {
            return new j(d().headMap(k10));
        }

        @Override // java.util.SortedSet
        public K last() {
            return (K) d().lastKey();
        }

        public SortedSet<K> subSet(K k10, K k11) {
            return new j(d().subMap(k10, k11));
        }

        public SortedSet<K> tailSet(K k10) {
            return new j(d().tailMap(k10));
        }
    }

    class m extends o implements NavigableSet {
        m(Object obj, NavigableSet navigableSet, k kVar) {
            super(obj, navigableSet, kVar);
        }

        private NavigableSet k(NavigableSet navigableSet) {
            return new m(this.f26402a, navigableSet, d() == null ? this : d());
        }

        @Override // java.util.NavigableSet
        public V ceiling(V v10) {
            return (V) i().ceiling(v10);
        }

        @Override // java.util.NavigableSet
        public Iterator<V> descendingIterator() {
            return new k.a(i().descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> descendingSet() {
            return k(i().descendingSet());
        }

        @Override // java.util.NavigableSet
        public V floor(V v10) {
            return (V) i().floor(v10);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> headSet(V v10, boolean z10) {
            return k(i().headSet(v10, z10));
        }

        @Override // java.util.NavigableSet
        public V higher(V v10) {
            return (V) i().higher(v10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultimap.o
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableSet i() {
            return (NavigableSet) super.i();
        }

        @Override // java.util.NavigableSet
        public V lower(V v10) {
            return (V) i().lower(v10);
        }

        @Override // java.util.NavigableSet
        public V pollFirst() {
            return (V) Iterators.j(iterator());
        }

        @Override // java.util.NavigableSet
        public V pollLast() {
            return (V) Iterators.j(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> subSet(V v10, boolean z10, V v11, boolean z11) {
            return k(i().subSet(v10, z10, v11, z11));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> tailSet(V v10, boolean z10) {
            return k(i().tailSet(v10, z10));
        }
    }

    class n extends k implements Set {
        n(Object obj, Set set) {
            super(obj, set, null);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.k, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zD = Sets.d((Set) this.f26403b, collection);
            if (zD) {
                AbstractMapBasedMultimap.q(AbstractMapBasedMultimap.this, this.f26403b.size() - size);
                h();
            }
            return zD;
        }
    }

    class o extends k implements SortedSet {
        o(Object obj, SortedSet sortedSet, k kVar) {
            super(obj, sortedSet, kVar);
        }

        @Override // java.util.SortedSet
        public Comparator<? super V> comparator() {
            return i().comparator();
        }

        @Override // java.util.SortedSet
        public V first() {
            g();
            return (V) i().first();
        }

        @Override // java.util.SortedSet
        public SortedSet<V> headSet(V v10) {
            g();
            return new o(f(), i().headSet(v10), d() == null ? this : d());
        }

        SortedSet i() {
            return (SortedSet) e();
        }

        @Override // java.util.SortedSet
        public V last() {
            g();
            return (V) i().last();
        }

        @Override // java.util.SortedSet
        public SortedSet<V> subSet(V v10, V v11) {
            g();
            return new o(f(), i().subSet(v10, v11), d() == null ? this : d());
        }

        @Override // java.util.SortedSet
        public SortedSet<V> tailSet(V v10) {
            g();
            return new o(f(), i().tailSet(v10), d() == null ? this : d());
        }
    }

    protected AbstractMapBasedMultimap(Map map) {
        Preconditions.checkArgument(map.isEmpty());
        this.f26377g = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Iterator A(Collection collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(Object obj) {
        Collection collection = (Collection) Maps.H(this.f26377g, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f26378h -= size;
        }
    }

    static /* synthetic */ int o(AbstractMapBasedMultimap abstractMapBasedMultimap) {
        int i10 = abstractMapBasedMultimap.f26378h;
        abstractMapBasedMultimap.f26378h = i10 + 1;
        return i10;
    }

    static /* synthetic */ int p(AbstractMapBasedMultimap abstractMapBasedMultimap) {
        int i10 = abstractMapBasedMultimap.f26378h;
        abstractMapBasedMultimap.f26378h = i10 - 1;
        return i10;
    }

    static /* synthetic */ int q(AbstractMapBasedMultimap abstractMapBasedMultimap, int i10) {
        int i11 = abstractMapBasedMultimap.f26378h + i10;
        abstractMapBasedMultimap.f26378h = i11;
        return i11;
    }

    static /* synthetic */ int r(AbstractMapBasedMultimap abstractMapBasedMultimap, int i10) {
        int i11 = abstractMapBasedMultimap.f26378h - i10;
        abstractMapBasedMultimap.f26378h = i11;
        return i11;
    }

    private Collection z(Object obj) {
        Collection collection = (Collection) this.f26377g.get(obj);
        if (collection != null) {
            return collection;
        }
        Collection collectionV = v(obj);
        this.f26377g.put(obj, collectionV);
        return collectionV;
    }

    final void C(Map map) {
        this.f26377g = map;
        this.f26378h = 0;
        for (V v10 : map.values()) {
            Preconditions.checkArgument(!v10.isEmpty());
            this.f26378h += v10.size();
        }
    }

    abstract Collection D(Collection collection);

    abstract Collection E(Object obj, Collection collection);

    final List F(Object obj, List list, k kVar) {
        return list instanceof RandomAccess ? new h(obj, list, kVar) : new l(obj, list, kVar);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public void clear() {
        Iterator<V> it = this.f26377g.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f26377g.clear();
        this.f26378h = 0;
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public boolean containsKey(Object obj) {
        return this.f26377g.containsKey(obj);
    }

    @Override // com.google.common.collect.c
    Map d() {
        return new c(this.f26377g);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public Collection<Map.Entry<K, V>> entries() {
        return (Collection<Map.Entry<K, V>>) super.entries();
    }

    @Override // com.google.common.collect.c
    Collection g() {
        return this instanceof b5 ? new c.b() : new c.a();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public Collection<V> get(K k10) {
        Collection collectionV = (Collection) this.f26377g.get(k10);
        if (collectionV == null) {
            collectionV = v(k10);
        }
        return E(k10, collectionV);
    }

    @Override // com.google.common.collect.c
    Set h() {
        return new e(this.f26377g);
    }

    @Override // com.google.common.collect.c
    q4 i() {
        return new Multimaps.c(this);
    }

    @Override // com.google.common.collect.c
    Collection j() {
        return new c.C0360c();
    }

    @Override // com.google.common.collect.c
    Iterator k() {
        return new b();
    }

    @Override // com.google.common.collect.c
    Iterator l() {
        return new a();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public boolean put(K k10, V v10) {
        Collection collection = (Collection) this.f26377g.get(k10);
        if (collection != null) {
            if (!collection.add(v10)) {
                return false;
            }
            this.f26378h++;
            return true;
        }
        Collection collectionV = v(k10);
        if (!collectionV.add(v10)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f26378h++;
        this.f26377g.put(k10, collectionV);
        return true;
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public Collection<V> removeAll(Object obj) {
        Collection collection = (Collection) this.f26377g.remove(obj);
        if (collection == null) {
            return y();
        }
        Collection collectionU = u();
        collectionU.addAll(collection);
        this.f26378h -= collection.size();
        collection.clear();
        return D(collectionU);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public Collection<V> replaceValues(K k10, Iterable<? extends V> iterable) {
        Iterator<? extends V> it = iterable.iterator();
        if (!it.hasNext()) {
            return removeAll(k10);
        }
        Collection collectionZ = z(k10);
        Collection collectionU = u();
        collectionU.addAll(collectionZ);
        this.f26378h -= collectionZ.size();
        collectionZ.clear();
        while (it.hasNext()) {
            if (collectionZ.add(it.next())) {
                this.f26378h++;
            }
        }
        return D(collectionU);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public int size() {
        return this.f26378h;
    }

    Map t() {
        return this.f26377g;
    }

    abstract Collection u();

    Collection v(Object obj) {
        return u();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public Collection<V> values() {
        return (Collection<V>) super.values();
    }

    final Map w() {
        Map map = this.f26377g;
        return map instanceof NavigableMap ? new f((NavigableMap) this.f26377g) : map instanceof SortedMap ? new i((SortedMap) this.f26377g) : new c(this.f26377g);
    }

    final Set x() {
        Map map = this.f26377g;
        return map instanceof NavigableMap ? new g((NavigableMap) this.f26377g) : map instanceof SortedMap ? new j((SortedMap) this.f26377g) : new e(this.f26377g);
    }

    Collection y() {
        return D(u());
    }

    class k extends AbstractCollection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f26402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Collection f26403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final k f26404c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Collection f26405e;

        k(Object obj, Collection collection, k kVar) {
            this.f26402a = obj;
            this.f26403b = collection;
            this.f26404c = kVar;
            this.f26405e = kVar == null ? null : kVar.e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V v10) {
            g();
            boolean zIsEmpty = this.f26403b.isEmpty();
            boolean zAdd = this.f26403b.add(v10);
            if (zAdd) {
                AbstractMapBasedMultimap.o(AbstractMapBasedMultimap.this);
                if (zIsEmpty) {
                    c();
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
            boolean zAddAll = this.f26403b.addAll(collection);
            if (zAddAll) {
                AbstractMapBasedMultimap.q(AbstractMapBasedMultimap.this, this.f26403b.size() - size);
                if (size == 0) {
                    c();
                }
            }
            return zAddAll;
        }

        /* JADX WARN: Multi-variable type inference failed */
        void c() {
            k kVar = this.f26404c;
            if (kVar != null) {
                kVar.c();
            } else {
                AbstractMapBasedMultimap.this.f26377g.put(this.f26402a, this.f26403b);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f26403b.clear();
            AbstractMapBasedMultimap.r(AbstractMapBasedMultimap.this, size);
            h();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            g();
            return this.f26403b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            g();
            return this.f26403b.containsAll(collection);
        }

        k d() {
            return this.f26404c;
        }

        Collection e() {
            return this.f26403b;
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            g();
            return this.f26403b.equals(obj);
        }

        Object f() {
            return this.f26402a;
        }

        void g() {
            Collection collection;
            k kVar = this.f26404c;
            if (kVar != null) {
                kVar.g();
                if (this.f26404c.e() != this.f26405e) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f26403b.isEmpty() || (collection = (Collection) AbstractMapBasedMultimap.this.f26377g.get(this.f26402a)) == null) {
                    return;
                }
                this.f26403b = collection;
            }
        }

        void h() {
            k kVar = this.f26404c;
            if (kVar != null) {
                kVar.h();
            } else if (this.f26403b.isEmpty()) {
                AbstractMapBasedMultimap.this.f26377g.remove(this.f26402a);
            }
        }

        @Override // java.util.Collection
        public int hashCode() {
            g();
            return this.f26403b.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            g();
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            g();
            boolean zRemove = this.f26403b.remove(obj);
            if (zRemove) {
                AbstractMapBasedMultimap.p(AbstractMapBasedMultimap.this);
                h();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f26403b.removeAll(collection);
            if (zRemoveAll) {
                AbstractMapBasedMultimap.q(AbstractMapBasedMultimap.this, this.f26403b.size() - size);
                h();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            Preconditions.checkNotNull(collection);
            int size = size();
            boolean zRetainAll = this.f26403b.retainAll(collection);
            if (zRetainAll) {
                AbstractMapBasedMultimap.q(AbstractMapBasedMultimap.this, this.f26403b.size() - size);
                h();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            g();
            return this.f26403b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            g();
            return this.f26403b.toString();
        }

        class a implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Iterator f26407a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final Collection f26408b;

            a() {
                Collection collection = k.this.f26403b;
                this.f26408b = collection;
                this.f26407a = AbstractMapBasedMultimap.A(collection);
            }

            Iterator a() {
                b();
                return this.f26407a;
            }

            void b() {
                k.this.g();
                if (k.this.f26403b != this.f26408b) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                b();
                return this.f26407a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                b();
                return (V) this.f26407a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f26407a.remove();
                AbstractMapBasedMultimap.p(AbstractMapBasedMultimap.this);
                k.this.h();
            }

            a(Iterator it) {
                this.f26408b = k.this.f26403b;
                this.f26407a = it;
            }
        }
    }

    class l extends k implements List {

        private class a extends k.a implements ListIterator {
            a() {
                super();
            }

            private ListIterator c() {
                return (ListIterator) a();
            }

            @Override // java.util.ListIterator
            public void add(V v10) {
                boolean zIsEmpty = l.this.isEmpty();
                c().add(v10);
                AbstractMapBasedMultimap.o(AbstractMapBasedMultimap.this);
                if (zIsEmpty) {
                    l.this.c();
                }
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
                return (V) c().previous();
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
                super(l.this.i().listIterator(i10));
            }
        }

        l(Object obj, List list, k kVar) {
            super(obj, list, kVar);
        }

        @Override // java.util.List
        public void add(int i10, V v10) {
            g();
            boolean zIsEmpty = e().isEmpty();
            i().add(i10, v10);
            AbstractMapBasedMultimap.o(AbstractMapBasedMultimap.this);
            if (zIsEmpty) {
                c();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = i().addAll(i10, collection);
            if (zAddAll) {
                AbstractMapBasedMultimap.q(AbstractMapBasedMultimap.this, e().size() - size);
                if (size == 0) {
                    c();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public V get(int i10) {
            g();
            return (V) i().get(i10);
        }

        List i() {
            return (List) e();
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            g();
            return i().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            g();
            return i().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            g();
            return new a();
        }

        @Override // java.util.List
        public V remove(int i10) {
            g();
            V v10 = (V) i().remove(i10);
            AbstractMapBasedMultimap.p(AbstractMapBasedMultimap.this);
            h();
            return v10;
        }

        @Override // java.util.List
        public V set(int i10, V v10) {
            g();
            return (V) i().set(i10, v10);
        }

        @Override // java.util.List
        public List<V> subList(int i10, int i11) {
            g();
            return AbstractMapBasedMultimap.this.F(f(), i().subList(i10, i11), d() == null ? this : d());
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i10) {
            g();
            return new a(i10);
        }
    }
}
