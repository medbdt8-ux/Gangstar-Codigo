package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multisets;
import com.google.common.collect.Sets;
import com.google.common.collect.c;
import com.google.common.collect.q4;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes6.dex */
public final class Multimaps {

    private static class CustomListMultimap<K, V> extends AbstractListMultimap<K, V> {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        transient com.google.common.base.k f26966i;

        CustomListMultimap(Map map, com.google.common.base.k kVar) {
            super(map);
            this.f26966i = (com.google.common.base.k) Preconditions.checkNotNull(kVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.f26966i = (com.google.common.base.k) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            C((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.f26966i);
            objectOutputStream.writeObject(t());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractMapBasedMultimap
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public List u() {
            return (List) this.f26966i.get();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Map d() {
            return w();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Set h() {
            return x();
        }
    }

    private static class CustomMultimap<K, V> extends AbstractMapBasedMultimap<K, V> {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        transient com.google.common.base.k f26967i;

        CustomMultimap(Map map, com.google.common.base.k kVar) {
            super(map);
            this.f26967i = (com.google.common.base.k) Preconditions.checkNotNull(kVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.f26967i = (com.google.common.base.k) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            C((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.f26967i);
            objectOutputStream.writeObject(t());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        Collection D(Collection collection) {
            return collection instanceof NavigableSet ? Sets.unmodifiableNavigableSet((NavigableSet) collection) : collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : collection instanceof Set ? Collections.unmodifiableSet((Set) collection) : collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        Collection E(Object obj, Collection collection) {
            return collection instanceof List ? F(obj, (List) collection, null) : collection instanceof NavigableSet ? new AbstractMapBasedMultimap.m(obj, (NavigableSet) collection, null) : collection instanceof SortedSet ? new AbstractMapBasedMultimap.o(obj, (SortedSet) collection, null) : collection instanceof Set ? new AbstractMapBasedMultimap.n(obj, (Set) collection) : new AbstractMapBasedMultimap.k(obj, collection, null);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Map d() {
            return w();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Set h() {
            return x();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        protected Collection u() {
            return (Collection) this.f26967i.get();
        }
    }

    private static class CustomSetMultimap<K, V> extends AbstractSetMultimap<K, V> {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        transient com.google.common.base.k f26968i;

        CustomSetMultimap(Map map, com.google.common.base.k kVar) {
            super(map);
            this.f26968i = (com.google.common.base.k) Preconditions.checkNotNull(kVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.f26968i = (com.google.common.base.k) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            C((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.f26968i);
            objectOutputStream.writeObject(t());
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        Collection D(Collection collection) {
            return collection instanceof NavigableSet ? Sets.unmodifiableNavigableSet((NavigableSet) collection) : collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : Collections.unmodifiableSet((Set) collection);
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        Collection E(Object obj, Collection collection) {
            return collection instanceof NavigableSet ? new AbstractMapBasedMultimap.m(obj, (NavigableSet) collection, null) : collection instanceof SortedSet ? new AbstractMapBasedMultimap.o(obj, (SortedSet) collection, null) : new AbstractMapBasedMultimap.n(obj, (Set) collection);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractMapBasedMultimap
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public Set u() {
            return (Set) this.f26968i.get();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Map d() {
            return w();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Set h() {
            return x();
        }
    }

    private static class CustomSortedSetMultimap<K, V> extends AbstractSortedSetMultimap<K, V> {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        transient com.google.common.base.k f26969i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        transient Comparator f26970j;

        CustomSortedSetMultimap(Map map, com.google.common.base.k kVar) {
            super(map);
            this.f26969i = (com.google.common.base.k) Preconditions.checkNotNull(kVar);
            this.f26970j = ((SortedSet) kVar.get()).comparator();
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            com.google.common.base.k kVar = (com.google.common.base.k) object;
            this.f26969i = kVar;
            this.f26970j = ((SortedSet) kVar.get()).comparator();
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            C((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.f26969i);
            objectOutputStream.writeObject(t());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractMapBasedMultimap
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public SortedSet u() {
            return (SortedSet) this.f26969i.get();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Map d() {
            return w();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
        Set h() {
            return x();
        }

        @Override // com.google.common.collect.AbstractSortedSetMultimap, com.google.common.collect.h5
        public Comparator<? super V> valueComparator() {
            return this.f26970j;
        }
    }

    private static class MapMultimap<K, V> extends com.google.common.collect.c implements b5, Serializable {
        private static final long serialVersionUID = 7845222491160860175L;
        final Map<K, V> map;

        class a extends Sets.i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f26971a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MapMultimap f26972b;

            /* JADX INFO: renamed from: com.google.common.collect.Multimaps$MapMultimap$a$a, reason: collision with other inner class name */
            class C0345a implements Iterator {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f26973a;

                C0345a() {
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    if (this.f26973a == 0) {
                        a aVar = a.this;
                        if (aVar.f26972b.map.containsKey(aVar.f26971a)) {
                            return true;
                        }
                    }
                    return false;
                }

                @Override // java.util.Iterator
                public V next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    this.f26973a++;
                    a aVar = a.this;
                    return (V) r4.a(aVar.f26972b.map.get(aVar.f26971a));
                }

                @Override // java.util.Iterator
                public void remove() {
                    l2.e(this.f26973a == 1);
                    this.f26973a = -1;
                    a aVar = a.this;
                    aVar.f26972b.map.remove(aVar.f26971a);
                }
            }

            a(MapMultimap mapMultimap, Object obj) {
                this.f26971a = obj;
                this.f26972b = mapMultimap;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<V> iterator() {
                return new C0345a();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.f26972b.map.containsKey(this.f26971a) ? 1 : 0;
            }
        }

        MapMultimap(Map map) {
            this.map = (Map) Preconditions.checkNotNull(map);
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4
        public void clear() {
            this.map.clear();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public boolean containsEntry(Object obj, Object obj2) {
            return this.map.entrySet().contains(Maps.immutableEntry(obj, obj2));
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4
        public boolean containsKey(Object obj) {
            return this.map.containsKey(obj);
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public boolean containsValue(Object obj) {
            return this.map.containsValue(obj);
        }

        @Override // com.google.common.collect.c
        Map d() {
            return new a(this);
        }

        @Override // com.google.common.collect.c
        Collection g() {
            throw new AssertionError("unreachable");
        }

        @Override // com.google.common.collect.c
        Set h() {
            return this.map.keySet();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4
        public int hashCode() {
            return this.map.hashCode();
        }

        @Override // com.google.common.collect.c
        q4 i() {
            return new c(this);
        }

        @Override // com.google.common.collect.c
        Collection j() {
            return this.map.values();
        }

        @Override // com.google.common.collect.c
        Iterator k() {
            return this.map.entrySet().iterator();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public boolean put(K k10, V v10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public boolean putAll(K k10, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public boolean remove(Object obj, Object obj2) {
            return this.map.entrySet().remove(Maps.immutableEntry(obj, obj2));
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4
        public int size() {
            return this.map.size();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4
        public Set<Map.Entry<K, V>> entries() {
            return this.map.entrySet();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public Set<V> get(K k10) {
            return new a(this, k10);
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public boolean putAll(m4 m4Var) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public Set<V> removeAll(Object obj) {
            HashSet hashSet = new HashSet(2);
            if (!this.map.containsKey(obj)) {
                return hashSet;
            }
            hashSet.add(this.map.remove(obj));
            return hashSet;
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public Set<V> replaceValues(K k10, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }
    }

    private static class UnmodifiableListMultimap<K, V> extends UnmodifiableMultimap<K, V> implements e4 {
        private static final long serialVersionUID = 0;

        UnmodifiableListMultimap(e4 e4Var) {
            super(e4Var);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public List<V> get(K k10) {
            return Collections.unmodifiableList(d().get((Object) k10));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public List<V> removeAll(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public List<V> replaceValues(K k10, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.m3
        /* JADX INFO: renamed from: delegate */
        public e4 d() {
            return (e4) super.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class UnmodifiableMultimap<K, V> extends j3 implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        transient Collection f26975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        transient q4 f26976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        transient Set f26977c;
        final m4 delegate;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        transient Collection f26978e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        transient Map f26979f;

        UnmodifiableMultimap(m4 m4Var) {
            this.delegate = (m4) Preconditions.checkNotNull(m4Var);
        }

        @Override // com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public Map<K, Collection<V>> asMap() {
            Map<K, Collection<V>> map = this.f26979f;
            if (map != null) {
                return map;
            }
            Map<K, Collection<V>> mapUnmodifiableMap = Collections.unmodifiableMap(Maps.transformValues(this.delegate.asMap(), new com.google.common.base.d() { // from class: com.google.common.collect.p4
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return Multimaps.b((Collection) obj);
                }
            }));
            this.f26979f = mapUnmodifiableMap;
            return mapUnmodifiableMap;
        }

        @Override // com.google.common.collect.j3, com.google.common.collect.m4
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.j3, com.google.common.collect.m4
        public Collection<Map.Entry<K, V>> entries() {
            Collection<Map.Entry<K, V>> collection = this.f26975a;
            if (collection != null) {
                return collection;
            }
            Collection<Map.Entry<K, V>> collectionF = Multimaps.f(this.delegate.entries());
            this.f26975a = collectionF;
            return collectionF;
        }

        @Override // com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public Collection<V> get(K k10) {
            return Multimaps.g(this.delegate.get(k10));
        }

        @Override // com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.b5, com.google.common.collect.h5
        public Set<K> keySet() {
            Set<K> set = this.f26977c;
            if (set != null) {
                return set;
            }
            Set<K> setUnmodifiableSet = Collections.unmodifiableSet(this.delegate.keySet());
            this.f26977c = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public q4 keys() {
            q4 q4Var = this.f26976b;
            if (q4Var != null) {
                return q4Var;
            }
            q4 q4VarUnmodifiableMultiset = Multisets.unmodifiableMultiset(this.delegate.keys());
            this.f26976b = q4VarUnmodifiableMultiset;
            return q4VarUnmodifiableMultiset;
        }

        @Override // com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public boolean put(K k10, V v10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public boolean putAll(K k10, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public boolean remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public Collection<V> removeAll(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public Collection<V> replaceValues(K k10, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.j3, com.google.common.collect.m4
        public Collection<V> values() {
            Collection<V> collection = this.f26978e;
            if (collection != null) {
                return collection;
            }
            Collection<V> collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.delegate.values());
            this.f26978e = collectionUnmodifiableCollection;
            return collectionUnmodifiableCollection;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        /* JADX INFO: renamed from: delegate */
        public m4 d() {
            return this.delegate;
        }

        @Override // com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public boolean putAll(m4 m4Var) {
            throw new UnsupportedOperationException();
        }
    }

    private static class UnmodifiableSetMultimap<K, V> extends UnmodifiableMultimap<K, V> implements b5 {
        private static final long serialVersionUID = 0;

        UnmodifiableSetMultimap(b5 b5Var) {
            super(b5Var);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.j3, com.google.common.collect.m4
        public Set<Map.Entry<K, V>> entries() {
            return Maps.N(d().entries());
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public Set<V> get(K k10) {
            return Collections.unmodifiableSet(d().get((Object) k10));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public Set<V> removeAll(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public Set<V> replaceValues(K k10, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.m3
        /* JADX INFO: renamed from: delegate */
        public b5 d() {
            return (b5) super.d();
        }
    }

    static final class a extends Maps.n0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final m4 f26980e;

        /* JADX INFO: renamed from: com.google.common.collect.Multimaps$a$a, reason: collision with other inner class name */
        class C0346a extends Maps.q {
            C0346a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ Collection e(Object obj) {
                return a.this.f26980e.get(obj);
            }

            @Override // com.google.common.collect.Maps.q
            Map c() {
                return a.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<Object, Collection<Object>>> iterator() {
                return Maps.i(a.this.f26980e.keySet(), new com.google.common.base.d() { // from class: com.google.common.collect.n4
                    @Override // com.google.common.base.d
                    public final Object apply(Object obj) {
                        return this.f27359a.e(obj);
                    }
                });
            }

            @Override // com.google.common.collect.Maps.q, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                a.this.c(entry.getKey());
                return true;
            }
        }

        a(m4 m4Var) {
            this.f26980e = (m4) Preconditions.checkNotNull(m4Var);
        }

        void c(Object obj) {
            this.f26980e.keySet().remove(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f26980e.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f26980e.containsKey(obj);
        }

        @Override // com.google.common.collect.Maps.n0
        protected Set createEntrySet() {
            return new C0346a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f26980e.isEmpty();
        }

        @Override // com.google.common.collect.Maps.n0, java.util.AbstractMap, java.util.Map
        public Set<Object> keySet() {
            return this.f26980e.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f26980e.keySet().size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<Object> get(Object obj) {
            if (containsKey(obj)) {
                return this.f26980e.get(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<Object> remove(Object obj) {
            if (containsKey(obj)) {
                return this.f26980e.removeAll(obj);
            }
            return null;
        }
    }

    static abstract class b extends AbstractCollection {
        b() {
        }

        abstract m4 c();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            c().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return c().containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return c().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return c().size();
        }
    }

    static class c extends com.google.common.collect.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final m4 f26982c;

        class a extends w5 {

            /* JADX INFO: renamed from: com.google.common.collect.Multimaps$c$a$a, reason: collision with other inner class name */
            class C0347a extends Multisets.f {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Map.Entry f26984a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ a f26985b;

                C0347a(a aVar, Map.Entry entry) {
                    this.f26984a = entry;
                    this.f26985b = aVar;
                }

                @Override // com.google.common.collect.Multisets.f, com.google.common.collect.q4.a
                public int getCount() {
                    return ((Collection) this.f26984a.getValue()).size();
                }

                @Override // com.google.common.collect.Multisets.f, com.google.common.collect.q4.a
                public Object getElement() {
                    return this.f26984a.getKey();
                }
            }

            a(Iterator it) {
                super(it);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.w5
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public q4.a a(Map.Entry entry) {
                return new C0347a(this, entry);
            }
        }

        c(m4 m4Var) {
            this.f26982c = m4Var;
        }

        @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f26982c.clear();
        }

        @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
        public boolean contains(Object obj) {
            return this.f26982c.containsKey(obj);
        }

        @Override // com.google.common.collect.d, com.google.common.collect.q4
        public int count(Object obj) {
            Collection collection = (Collection) Maps.G(this.f26982c.asMap(), obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // com.google.common.collect.d, com.google.common.collect.q4
        public Set<Object> elementSet() {
            return this.f26982c.keySet();
        }

        @Override // com.google.common.collect.d
        int g() {
            return this.f26982c.asMap().size();
        }

        @Override // com.google.common.collect.d
        Iterator h() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.d
        Iterator i() {
            return new a(this.f26982c.asMap().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.q4
        public Iterator<Object> iterator() {
            return Maps.w(this.f26982c.entries().iterator());
        }

        @Override // com.google.common.collect.d, com.google.common.collect.q4
        public int remove(Object obj, int i10) {
            l2.b(i10, "occurrences");
            if (i10 == 0) {
                return count(obj);
            }
            Collection collection = (Collection) Maps.G(this.f26982c.asMap(), obj);
            if (collection == null) {
                return 0;
            }
            int size = collection.size();
            if (i10 >= size) {
                collection.clear();
            } else {
                Iterator it = collection.iterator();
                for (int i11 = 0; i11 < i10; i11++) {
                    it.next();
                    it.remove();
                }
            }
            return size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
        public int size() {
            return this.f26982c.size();
        }
    }

    private static final class d extends e implements e4 {
        d(e4 e4Var, Maps.r rVar) {
            super(e4Var, rVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Multimaps.e
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public List n(Object obj, Collection collection) {
            return Lists.transform((List) collection, Maps.j(this.f26987h, obj));
        }

        @Override // com.google.common.collect.Multimaps.e, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
            return replaceValues(obj, (Iterable<Object>) iterable);
        }

        @Override // com.google.common.collect.Multimaps.e, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public List<Object> get(Object obj) {
            return o(obj, this.f26986g.get(obj));
        }

        @Override // com.google.common.collect.Multimaps.e, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public List<Object> removeAll(Object obj) {
            return o(obj, this.f26986g.removeAll(obj));
        }

        @Override // com.google.common.collect.Multimaps.e, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public List<Object> replaceValues(Object obj, Iterable<Object> iterable) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class e extends com.google.common.collect.c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final m4 f26986g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final Maps.r f26987h;

        e(m4 m4Var, Maps.r rVar) {
            this.f26986g = (m4) Preconditions.checkNotNull(m4Var);
            this.f26987h = (Maps.r) Preconditions.checkNotNull(rVar);
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4
        public void clear() {
            this.f26986g.clear();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4
        public boolean containsKey(Object obj) {
            return this.f26986g.containsKey(obj);
        }

        @Override // com.google.common.collect.c
        Map d() {
            return Maps.transformEntries(this.f26986g.asMap(), new Maps.r() { // from class: com.google.common.collect.o4
                @Override // com.google.common.collect.Maps.r
                public final Object transformEntry(Object obj, Object obj2) {
                    return this.f27362a.n(obj, (Collection) obj2);
                }
            });
        }

        @Override // com.google.common.collect.c
        Collection g() {
            return new c.a();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public Collection<Object> get(Object obj) {
            return n(obj, this.f26986g.get(obj));
        }

        @Override // com.google.common.collect.c
        Set h() {
            return this.f26986g.keySet();
        }

        @Override // com.google.common.collect.c
        q4 i() {
            return this.f26986g.keys();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public boolean isEmpty() {
            return this.f26986g.isEmpty();
        }

        @Override // com.google.common.collect.c
        Collection j() {
            return Collections2.transform(this.f26986g.entries(), Maps.g(this.f26987h));
        }

        @Override // com.google.common.collect.c
        Iterator k() {
            return Iterators.transform(this.f26986g.entries().iterator(), Maps.f(this.f26987h));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Collection n(Object obj, Collection collection) {
            com.google.common.base.d dVarJ = Maps.j(this.f26987h, obj);
            return collection instanceof List ? Lists.transform((List) collection, dVarJ) : Collections2.transform(collection, dVarJ);
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public boolean put(Object obj, Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public boolean putAll(Object obj, Iterable<Object> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public boolean remove(Object obj, Object obj2) {
            return get(obj).remove(obj2);
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public Collection<Object> removeAll(Object obj) {
            return n(obj, this.f26986g.removeAll(obj));
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public Collection<Object> replaceValues(Object obj, Iterable<Object> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4
        public int size() {
            return this.f26986g.size();
        }

        @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
        public boolean putAll(m4 m4Var) {
            throw new UnsupportedOperationException();
        }
    }

    public static <K, V> Map<K, List<V>> asMap(e4 e4Var) {
        return (Map<K, List<V>>) e4Var.asMap();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Collection b(Collection collection) {
        return g(collection);
    }

    static boolean c(m4 m4Var, Object obj) {
        if (obj == m4Var) {
            return true;
        }
        if (obj instanceof m4) {
            return m4Var.asMap().equals(((m4) obj).asMap());
        }
        return false;
    }

    private static m4 d(z2 z2Var, com.google.common.base.i iVar) {
        return new t2(z2Var.unfiltered(), Predicates.and(z2Var.entryPredicate(), iVar));
    }

    private static b5 e(b3 b3Var, com.google.common.base.i iVar) {
        return new v2(b3Var.unfiltered(), Predicates.and(b3Var.entryPredicate(), iVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Collection f(Collection collection) {
        return collection instanceof Set ? Maps.N((Set) collection) : new Maps.j0(Collections.unmodifiableCollection(collection));
    }

    public static <K, V> m4 filterEntries(m4 m4Var, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(iVar);
        return m4Var instanceof b5 ? filterEntries((b5) m4Var, iVar) : m4Var instanceof z2 ? d((z2) m4Var, iVar) : new t2((m4) Preconditions.checkNotNull(m4Var), iVar);
    }

    public static <K, V> m4 filterKeys(m4 m4Var, com.google.common.base.i iVar) {
        if (m4Var instanceof b5) {
            return filterKeys((b5) m4Var, iVar);
        }
        if (m4Var instanceof e4) {
            return filterKeys((e4) m4Var, iVar);
        }
        if (!(m4Var instanceof x2)) {
            return m4Var instanceof z2 ? d((z2) m4Var, Maps.y(iVar)) : new x2(m4Var, iVar);
        }
        x2 x2Var = (x2) m4Var;
        return new x2(x2Var.f27422g, Predicates.and(x2Var.f27423h, iVar));
    }

    public static <K, V> m4 filterValues(m4 m4Var, com.google.common.base.i iVar) {
        return filterEntries(m4Var, Maps.T(iVar));
    }

    public static <T, K, V, M extends m4> Collector<T, ?, M> flatteningToMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2, Supplier<M> supplier) {
        return j2.F(function, function2, supplier);
    }

    public static <K, V> b5 forMap(Map<K, V> map) {
        return new MapMultimap(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Collection g(Collection collection) {
        return collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : collection instanceof Set ? Collections.unmodifiableSet((Set) collection) : collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
    }

    public static <K, V> ImmutableListMultimap<K, V> index(Iterable<V> iterable, com.google.common.base.d dVar) {
        return index(iterable.iterator(), dVar);
    }

    public static <K, V, M extends m4> M invertFrom(m4 m4Var, M m10) {
        Preconditions.checkNotNull(m10);
        for (Map.Entry<Object, Object> entry : m4Var.entries()) {
            m10.put(entry.getValue(), entry.getKey());
        }
        return m10;
    }

    public static <K, V> e4 newListMultimap(Map<K, Collection<V>> map, com.google.common.base.k kVar) {
        return new CustomListMultimap(map, kVar);
    }

    public static <K, V> m4 newMultimap(Map<K, Collection<V>> map, com.google.common.base.k kVar) {
        return new CustomMultimap(map, kVar);
    }

    public static <K, V> b5 newSetMultimap(Map<K, Collection<V>> map, com.google.common.base.k kVar) {
        return new CustomSetMultimap(map, kVar);
    }

    public static <K, V> h5 newSortedSetMultimap(Map<K, Collection<V>> map, com.google.common.base.k kVar) {
        return new CustomSortedSetMultimap(map, kVar);
    }

    public static <K, V> e4 synchronizedListMultimap(e4 e4Var) {
        return Synchronized.k(e4Var, null);
    }

    public static <K, V> m4 synchronizedMultimap(m4 m4Var) {
        return Synchronized.m(m4Var, null);
    }

    public static <K, V> b5 synchronizedSetMultimap(b5 b5Var) {
        return Synchronized.v(b5Var, null);
    }

    public static <K, V> h5 synchronizedSortedSetMultimap(h5 h5Var) {
        return Synchronized.y(h5Var, null);
    }

    public static <T, K, V, M extends m4> Collector<T, ?, M> toMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, Supplier<M> supplier) {
        return j2.z0(function, function2, supplier);
    }

    public static <K, V1, V2> m4 transformEntries(m4 m4Var, Maps.r rVar) {
        return new e(m4Var, rVar);
    }

    public static <K, V1, V2> m4 transformValues(m4 m4Var, com.google.common.base.d dVar) {
        Preconditions.checkNotNull(dVar);
        return transformEntries(m4Var, Maps.h(dVar));
    }

    public static <K, V> e4 unmodifiableListMultimap(e4 e4Var) {
        return ((e4Var instanceof UnmodifiableListMultimap) || (e4Var instanceof ImmutableListMultimap)) ? e4Var : new UnmodifiableListMultimap(e4Var);
    }

    public static <K, V> m4 unmodifiableMultimap(m4 m4Var) {
        return ((m4Var instanceof UnmodifiableMultimap) || (m4Var instanceof ImmutableMultimap)) ? m4Var : new UnmodifiableMultimap(m4Var);
    }

    public static <K, V> b5 unmodifiableSetMultimap(b5 b5Var) {
        return ((b5Var instanceof UnmodifiableSetMultimap) || (b5Var instanceof ImmutableSetMultimap)) ? b5Var : new UnmodifiableSetMultimap(b5Var);
    }

    public static <K, V> h5 unmodifiableSortedSetMultimap(h5 h5Var) {
        return h5Var instanceof UnmodifiableSortedSetMultimap ? h5Var : new UnmodifiableSortedSetMultimap(h5Var);
    }

    private static class UnmodifiableSortedSetMultimap<K, V> extends UnmodifiableSetMultimap<K, V> implements h5 {
        private static final long serialVersionUID = 0;

        UnmodifiableSortedSetMultimap(h5 h5Var) {
            super(h5Var);
        }

        @Override // com.google.common.collect.h5
        public Comparator<? super V> valueComparator() {
            return d().valueComparator();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public SortedSet<V> get(K k10) {
            return Collections.unmodifiableSortedSet(d().get((Object) k10));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public SortedSet<V> removeAll(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.j3, com.google.common.collect.m4, com.google.common.collect.e4
        public SortedSet<V> replaceValues(K k10, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.m3
        /* JADX INFO: renamed from: delegate */
        public h5 d() {
            return (h5) super.d();
        }
    }

    public static <K, V> Map<K, Set<V>> asMap(b5 b5Var) {
        return (Map<K, Set<V>>) b5Var.asMap();
    }

    public static <K, V> b5 filterValues(b5 b5Var, com.google.common.base.i iVar) {
        return filterEntries(b5Var, Maps.T(iVar));
    }

    public static <K, V> ImmutableListMultimap<K, V> index(Iterator<V> it, com.google.common.base.d dVar) {
        Preconditions.checkNotNull(dVar);
        ImmutableListMultimap.a aVarBuilder = ImmutableListMultimap.builder();
        while (it.hasNext()) {
            V next = it.next();
            Preconditions.checkNotNull(next, it);
            aVarBuilder.put(dVar.apply(next), (Object) next);
        }
        return (ImmutableListMultimap<K, V>) aVarBuilder.build();
    }

    public static <K, V1, V2> e4 transformEntries(e4 e4Var, Maps.r rVar) {
        return new d(e4Var, rVar);
    }

    public static <K, V> Map<K, SortedSet<V>> asMap(h5 h5Var) {
        return (Map<K, SortedSet<V>>) h5Var.asMap();
    }

    @Deprecated
    public static <K, V> e4 unmodifiableListMultimap(ImmutableListMultimap<K, V> immutableListMultimap) {
        return (e4) Preconditions.checkNotNull(immutableListMultimap);
    }

    @Deprecated
    public static <K, V> m4 unmodifiableMultimap(ImmutableMultimap<K, V> immutableMultimap) {
        return (m4) Preconditions.checkNotNull(immutableMultimap);
    }

    @Deprecated
    public static <K, V> b5 unmodifiableSetMultimap(ImmutableSetMultimap<K, V> immutableSetMultimap) {
        return (b5) Preconditions.checkNotNull(immutableSetMultimap);
    }

    public static <K, V> Map<K, Collection<V>> asMap(m4 m4Var) {
        return (Map<K, Collection<V>>) m4Var.asMap();
    }

    public static <K, V1, V2> e4 transformValues(e4 e4Var, com.google.common.base.d dVar) {
        Preconditions.checkNotNull(dVar);
        return transformEntries(e4Var, Maps.h(dVar));
    }

    public static <K, V> b5 filterEntries(b5 b5Var, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(iVar);
        if (b5Var instanceof b3) {
            return e((b3) b5Var, iVar);
        }
        return new v2((b5) Preconditions.checkNotNull(b5Var), iVar);
    }

    public static <K, V> b5 filterKeys(b5 b5Var, com.google.common.base.i iVar) {
        if (b5Var instanceof y2) {
            y2 y2Var = (y2) b5Var;
            return new y2(y2Var.unfiltered(), Predicates.and(y2Var.f27423h, iVar));
        }
        if (b5Var instanceof b3) {
            return e((b3) b5Var, Maps.y(iVar));
        }
        return new y2(b5Var, iVar);
    }

    public static <K, V> e4 filterKeys(e4 e4Var, com.google.common.base.i iVar) {
        if (e4Var instanceof w2) {
            w2 w2Var = (w2) e4Var;
            return new w2(w2Var.unfiltered(), Predicates.and(w2Var.f27423h, iVar));
        }
        return new w2(e4Var, iVar);
    }
}
