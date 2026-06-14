package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.a5;
import com.google.common.collect.q4;
import com.tapjoy.TJAdUnitConstants;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ImmutableMultimap<K, V> extends j implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final transient ImmutableMap f26618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final transient int f26619h;

    private static class EntryCollection<K, V> extends ImmutableCollection<Map.Entry<K, V>> {
        private static final long serialVersionUID = 0;
        final ImmutableMultimap<K, V> multimap;

        EntryCollection(ImmutableMultimap immutableMultimap) {
            this.multimap = immutableMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.multimap.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return this.multimap.q();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.multimap.size();
        }

        @Override // com.google.common.collect.ImmutableCollection
        Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.c5
        public z5 iterator() {
            return this.multimap.k();
        }
    }

    class Keys extends ImmutableMultiset<K> {
        Keys() {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use KeysSerializedForm");
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return ImmutableMultimap.this.containsKey(obj);
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.q4
        public int count(Object obj) {
            Collection collection = (Collection) ImmutableMultimap.this.f26618g.get(obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableMultiset
        q4.a m(int i10) {
            Map.Entry<K, V> entry = ImmutableMultimap.this.f26618g.entrySet().asList().get(i10);
            return Multisets.immutableEntry(entry.getKey(), ((Collection) entry.getValue()).size());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
        public int size() {
            return ImmutableMultimap.this.size();
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
        Object writeReplace() {
            return new KeysSerializedForm(ImmutableMultimap.this);
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.q4
        public ImmutableSet<K> elementSet() {
            return ImmutableMultimap.this.keySet();
        }
    }

    private static final class KeysSerializedForm implements Serializable {
        final ImmutableMultimap<?, ?> multimap;

        KeysSerializedForm(ImmutableMultimap immutableMultimap) {
            this.multimap = immutableMultimap;
        }

        Object readResolve() {
            return this.multimap.keys();
        }
    }

    private static final class Values<K, V> extends ImmutableCollection<V> {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final transient ImmutableMultimap f26620b;

        Values(ImmutableMultimap immutableMultimap) {
            this.f26620b = immutableMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection
        int a(Object[] objArr, int i10) {
            z5 it = this.f26620b.f26618g.values().iterator();
            while (it.hasNext()) {
                i10 = ((ImmutableCollection) it.next()).a(objArr, i10);
            }
            return i10;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f26620b.containsValue(obj);
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f26620b.size();
        }

        @Override // com.google.common.collect.ImmutableCollection
        Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.c5
        public z5 iterator() {
            return this.f26620b.l();
        }
    }

    class a extends z5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator f26621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26622b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Iterator f26623c = Iterators.e();

        a() {
            this.f26621a = ImmutableMultimap.this.f26618g.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26623c.hasNext() || this.f26621a.hasNext();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (!this.f26623c.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f26621a.next();
                this.f26622b = entry.getKey();
                this.f26623c = ((ImmutableCollection) entry.getValue()).iterator();
            }
            Object obj = this.f26622b;
            Objects.requireNonNull(obj);
            return Maps.immutableEntry(obj, this.f26623c.next());
        }
    }

    class b extends z5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator f26625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Iterator f26626b = Iterators.e();

        b() {
            this.f26625a = ImmutableMultimap.this.f26618g.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26626b.hasNext() || this.f26625a.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            if (!this.f26626b.hasNext()) {
                this.f26626b = ((ImmutableCollection) this.f26625a.next()).iterator();
            }
            return (V) this.f26626b.next();
        }
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a5.b f26632a = a5.a(ImmutableMultimap.class, "map");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a5.b f26633b = a5.a(ImmutableMultimap.class, TJAdUnitConstants.String.SIZE);
    }

    ImmutableMultimap(ImmutableMap immutableMap, int i10) {
        this.f26618g = immutableMap;
        this.f26619h = i10;
    }

    public static <K, V> c builder() {
        return new c();
    }

    public static <K, V> c builderWithExpectedKeys(int i10) {
        l2.b(i10, "expectedKeys");
        return new c(i10);
    }

    public static <K, V> ImmutableMultimap<K, V> copyOf(m4 m4Var) {
        if (m4Var instanceof ImmutableMultimap) {
            ImmutableMultimap<K, V> immutableMultimap = (ImmutableMultimap) m4Var;
            if (!immutableMultimap.q()) {
                return immutableMultimap;
            }
        }
        return ImmutableListMultimap.copyOf(m4Var);
    }

    public static <K, V> ImmutableMultimap<K, V> of() {
        return ImmutableListMultimap.of();
    }

    @Override // com.google.common.collect.j, com.google.common.collect.c, com.google.common.collect.m4
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean containsEntry(Object obj, Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.j, com.google.common.collect.c, com.google.common.collect.m4
    public boolean containsKey(Object obj) {
        return this.f26618g.containsKey(obj);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public boolean containsValue(Object obj) {
        return obj != null && super.containsValue(obj);
    }

    @Override // com.google.common.collect.c
    Map d() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.j, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public abstract ImmutableCollection<V> get(K k10);

    @Override // com.google.common.collect.c
    Set h() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public abstract ImmutableMultimap<V, K> inverse();

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.c
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ImmutableCollection g() {
        return new EntryCollection(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.c
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public ImmutableMultiset i() {
        return new Keys();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.c
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public ImmutableCollection j() {
        return new Values(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.c
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public z5 k() {
        return new a();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    @Deprecated
    public final boolean put(K k10, V v10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    @Deprecated
    public final boolean putAll(K k10, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    boolean q() {
        return this.f26618g.k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.c
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public z5 l() {
        return new b();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    @Deprecated
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.j, com.google.common.collect.c, com.google.common.collect.m4
    public int size() {
        return this.f26619h;
    }

    @Override // com.google.common.collect.c
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Map f26628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Comparator f26629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Comparator f26630c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f26631d = 4;

        public c() {
        }

        c a(c cVar) {
            Map map = cVar.f26628a;
            if (map != null) {
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    putAll(entry.getKey(), ((ImmutableCollection.b) entry.getValue()).build());
                }
            }
            return this;
        }

        Map b() {
            Map map = this.f26628a;
            if (map != null) {
                return map;
            }
            Map mapH = v4.h();
            this.f26628a = mapH;
            return mapH;
        }

        public ImmutableMultimap<Object, Object> build() {
            Map map = this.f26628a;
            if (map == null) {
                return ImmutableListMultimap.of();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator comparator = this.f26629b;
            if (comparator != null) {
                collectionEntrySet = Ordering.from(comparator).d().immutableSortedCopy(collectionEntrySet);
            }
            return ImmutableListMultimap.s(collectionEntrySet, this.f26630c);
        }

        int c(int i10, Iterable iterable) {
            return iterable instanceof Collection ? Math.max(i10, ((Collection) iterable).size()) : i10;
        }

        ImmutableCollection.b d(int i10) {
            return ImmutableList.builderWithExpectedSize(i10);
        }

        public c expectedValuesPerKey(int i10) {
            l2.b(i10, "expectedValuesPerKey");
            this.f26631d = Math.max(i10, 1);
            return this;
        }

        public c orderKeysBy(Comparator<Object> comparator) {
            this.f26629b = (Comparator) Preconditions.checkNotNull(comparator);
            return this;
        }

        public c orderValuesBy(Comparator<Object> comparator) {
            this.f26630c = (Comparator) Preconditions.checkNotNull(comparator);
            return this;
        }

        public c put(Object obj, Object obj2) {
            l2.a(obj, obj2);
            ImmutableCollection.b bVarD = (ImmutableCollection.b) b().get(obj);
            if (bVarD == null) {
                bVarD = d(this.f26631d);
                b().put(obj, bVarD);
            }
            bVarD.add(obj2);
            return this;
        }

        public c putAll(Iterable<? extends Map.Entry<Object, Object>> iterable) {
            Iterator<? extends Map.Entry<Object, Object>> it = iterable.iterator();
            while (it.hasNext()) {
                put(it.next());
            }
            return this;
        }

        c(int i10) {
            if (i10 > 0) {
                this.f26628a = v4.i(i10);
            }
        }

        public c putAll(Object obj, Iterable<Object> iterable) {
            if (obj != null) {
                Iterator<Object> it = iterable.iterator();
                if (!it.hasNext()) {
                    return this;
                }
                ImmutableCollection.b bVarD = (ImmutableCollection.b) b().get(obj);
                if (bVarD == null) {
                    bVarD = d(c(this.f26631d, iterable));
                    b().put(obj, bVarD);
                }
                while (it.hasNext()) {
                    Object next = it.next();
                    l2.a(obj, next);
                    bVarD.add(next);
                }
                return this;
            }
            throw new NullPointerException("null key in entry: null=" + Iterables.toString(iterable));
        }

        public c put(Map.Entry<Object, Object> entry) {
            return put(entry.getKey(), entry.getValue());
        }

        public c putAll(Object obj, Object... objArr) {
            return putAll(obj, Arrays.asList(objArr));
        }

        public c putAll(m4 m4Var) {
            for (Map.Entry<Object, Collection<Object>> entry : m4Var.asMap().entrySet()) {
                putAll(entry.getKey(), entry.getValue());
            }
            return this;
        }
    }

    public static <K, V> ImmutableMultimap<K, V> of(K k10, V v10) {
        return ImmutableListMultimap.of((Object) k10, (Object) v10);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public ImmutableMap<K, Collection<V>> asMap() {
        return this.f26618g;
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public ImmutableCollection<Map.Entry<K, V>> entries() {
        return (ImmutableCollection) super.entries();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.b5, com.google.common.collect.h5
    public ImmutableSet<K> keySet() {
        return this.f26618g.keySet();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public ImmutableMultiset<K> keys() {
        return (ImmutableMultiset) super.keys();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    @Deprecated
    public final boolean putAll(m4 m4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.j, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    @Deprecated
    public ImmutableCollection<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    @Deprecated
    public ImmutableCollection<V> replaceValues(K k10, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public ImmutableCollection<V> values() {
        return (ImmutableCollection) super.values();
    }

    public static <K, V> ImmutableMultimap<K, V> of(K k10, V v10, K k11, V v11) {
        return ImmutableListMultimap.of((Object) k10, (Object) v10, (Object) k11, (Object) v11);
    }

    public static <K, V> ImmutableMultimap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12) {
        return ImmutableListMultimap.of((Object) k10, (Object) v10, (Object) k11, (Object) v11, (Object) k12, (Object) v12);
    }

    public static <K, V> ImmutableMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return ImmutableListMultimap.copyOf((Iterable) iterable);
    }

    public static <K, V> ImmutableMultimap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        return ImmutableListMultimap.of((Object) k10, (Object) v10, (Object) k11, (Object) v11, (Object) k12, (Object) v12, (Object) k13, (Object) v13);
    }

    public static <K, V> ImmutableMultimap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        return ImmutableListMultimap.of((Object) k10, (Object) v10, (Object) k11, (Object) v11, (Object) k12, (Object) v12, (Object) k13, (Object) v13, (Object) k14, (Object) v14);
    }
}
