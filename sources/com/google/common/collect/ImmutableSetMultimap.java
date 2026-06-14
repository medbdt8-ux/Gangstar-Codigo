package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSortedSet;
import com.google.common.collect.a5;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes6.dex */
public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> implements b5 {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final transient ImmutableSet f26662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private transient ImmutableSetMultimap f26663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private transient ImmutableSet f26664k;

    private static final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final transient ImmutableSetMultimap f26665c;

        EntrySet(ImmutableSetMultimap immutableSetMultimap) {
            this.f26665c = immutableSetMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f26665c.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f26665c.size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.c5
        public z5 iterator() {
            return this.f26665c.k();
        }
    }

    public static final class a extends ImmutableMultimap.c {
        public a() {
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        int c(int i10, Iterable iterable) {
            return iterable instanceof Set ? Math.max(i10, ((Set) iterable).size()) : i10;
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        ImmutableCollection.b d(int i10) {
            Comparator comparator = this.f26630c;
            return comparator == null ? ImmutableSet.builderWithExpectedSize(i10) : new ImmutableSortedSet.a(comparator, i10);
        }

        a e(ImmutableMultimap.c cVar) {
            super.a(cVar);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public /* bridge */ /* synthetic */ ImmutableMultimap.c orderKeysBy(Comparator comparator) {
            return orderKeysBy((Comparator<Object>) comparator);
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public /* bridge */ /* synthetic */ ImmutableMultimap.c orderValuesBy(Comparator comparator) {
            return orderValuesBy((Comparator<Object>) comparator);
        }

        a(int i10) {
            super(i10);
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public ImmutableSetMultimap<Object, Object> build() {
            Map map = this.f26628a;
            if (map == null) {
                return ImmutableSetMultimap.of();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator comparator = this.f26629b;
            if (comparator != null) {
                collectionEntrySet = Ordering.from(comparator).d().immutableSortedCopy(collectionEntrySet);
            }
            return ImmutableSetMultimap.u(collectionEntrySet, this.f26630c);
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public a expectedValuesPerKey(int i10) {
            super.expectedValuesPerKey(i10);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public a orderKeysBy(Comparator<Object> comparator) {
            super.orderKeysBy(comparator);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public a orderValuesBy(Comparator<Object> comparator) {
            super.orderValuesBy(comparator);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public /* bridge */ /* synthetic */ ImmutableMultimap.c put(Map.Entry entry) {
            return put((Map.Entry<Object, Object>) entry);
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public /* bridge */ /* synthetic */ ImmutableMultimap.c putAll(Iterable iterable) {
            return putAll((Iterable<? extends Map.Entry<Object, Object>>) iterable);
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public a put(Object obj, Object obj2) {
            super.put(obj, obj2);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public /* bridge */ /* synthetic */ ImmutableMultimap.c putAll(Object obj, Iterable iterable) {
            return putAll(obj, (Iterable<Object>) iterable);
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public a put(Map.Entry<Object, Object> entry) {
            super.put(entry);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public a putAll(Iterable<? extends Map.Entry<Object, Object>> iterable) {
            super.putAll(iterable);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public a putAll(Object obj, Iterable<Object> iterable) {
            super.putAll(obj, iterable);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public a putAll(Object obj, Object... objArr) {
            return putAll(obj, (Iterable<Object>) Arrays.asList(objArr));
        }

        @Override // com.google.common.collect.ImmutableMultimap.c
        public a putAll(m4 m4Var) {
            for (Map.Entry<Object, Collection<Object>> entry : m4Var.asMap().entrySet()) {
                putAll(entry.getKey(), (Iterable<Object>) entry.getValue());
            }
            return this;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a5.b f26666a = a5.a(ImmutableSetMultimap.class, "emptySet");
    }

    ImmutableSetMultimap(ImmutableMap immutableMap, int i10, Comparator comparator) {
        super(immutableMap, i10);
        this.f26662i = t(comparator);
    }

    public static <K, V> a builder() {
        return new a();
    }

    public static <K, V> a builderWithExpectedKeys(int i10) {
        l2.b(i10, "expectedKeys");
        return new a(i10);
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(m4 m4Var) {
        return s(m4Var, null);
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> flatteningToImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        return j2.E(function, function2);
    }

    public static <K, V> ImmutableSetMultimap<K, V> of() {
        return EmptyImmutableSetMultimap.f26528l;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException("Invalid key count " + i10);
        }
        ImmutableMap.b bVarBuilder = ImmutableMap.builder();
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            int i13 = objectInputStream.readInt();
            if (i13 <= 0) {
                throw new InvalidObjectException("Invalid value count " + i13);
            }
            ImmutableSet.a aVarY = y(comparator);
            for (int i14 = 0; i14 < i13; i14++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                aVarY.add(object2);
            }
            ImmutableSet<Object> immutableSetBuild = aVarY.build();
            if (immutableSetBuild.size() != i13) {
                throw new InvalidObjectException("Duplicate key-value pairs exist for key " + object);
            }
            bVarBuilder.put(object, immutableSetBuild);
            i11 += i13;
        }
        try {
            ImmutableMultimap.d.f26632a.b(this, bVarBuilder.buildOrThrow());
            ImmutableMultimap.d.f26633b.a(this, i11);
            b.f26666a.b(this, t(comparator));
        } catch (IllegalArgumentException e10) {
            throw ((InvalidObjectException) new InvalidObjectException(e10.getMessage()).initCause(e10));
        }
    }

    private static ImmutableSetMultimap s(m4 m4Var, Comparator comparator) {
        Preconditions.checkNotNull(m4Var);
        if (m4Var.isEmpty() && comparator == null) {
            return of();
        }
        if (m4Var instanceof ImmutableSetMultimap) {
            ImmutableSetMultimap immutableSetMultimap = (ImmutableSetMultimap) m4Var;
            if (!immutableSetMultimap.q()) {
                return immutableSetMultimap;
            }
        }
        return v(m4Var.asMap().entrySet(), comparator);
    }

    private static ImmutableSet t(Comparator comparator) {
        return comparator == null ? ImmutableSet.of() : ImmutableSortedSet.r(comparator);
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> toImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return j2.v0(function, function2);
    }

    static ImmutableSetMultimap u(Collection collection, Comparator comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        ImmutableMap.b bVar = new ImmutableMap.b(collection.size());
        Iterator it = collection.iterator();
        int size = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            ImmutableSet immutableSetX = x(comparator, ((ImmutableSet.a) entry.getValue()).build());
            if (!immutableSetX.isEmpty()) {
                bVar.put(key, immutableSetX);
                size += immutableSetX.size();
            }
        }
        return new ImmutableSetMultimap(bVar.buildOrThrow(), size, comparator);
    }

    static ImmutableSetMultimap v(Collection collection, Comparator comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        ImmutableMap.b bVar = new ImmutableMap.b(collection.size());
        Iterator it = collection.iterator();
        int size = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            ImmutableSet immutableSetX = x(comparator, (Collection) entry.getValue());
            if (!immutableSetX.isEmpty()) {
                bVar.put(key, immutableSetX);
                size += immutableSetX.size();
            }
        }
        return new ImmutableSetMultimap(bVar.buildOrThrow(), size, comparator);
    }

    private ImmutableSetMultimap w() {
        a aVarBuilder = builder();
        z5 it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aVarBuilder.put(entry.getValue(), entry.getKey());
        }
        ImmutableSetMultimap<Object, Object> immutableSetMultimapBuild = aVarBuilder.build();
        immutableSetMultimapBuild.f26663j = this;
        return immutableSetMultimapBuild;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(valueComparator());
        a5.j(this, objectOutputStream);
    }

    private static ImmutableSet x(Comparator comparator, Collection collection) {
        return comparator == null ? ImmutableSet.copyOf(collection) : ImmutableSortedSet.copyOf(comparator, collection);
    }

    private static ImmutableSet.a y(Comparator comparator) {
        return comparator == null ? new ImmutableSet.a() : new ImmutableSortedSet.a(comparator);
    }

    Comparator valueComparator() {
        ImmutableSet immutableSet = this.f26662i;
        if (immutableSet instanceof ImmutableSortedSet) {
            return ((ImmutableSortedSet) immutableSet).comparator();
        }
        return null;
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return (ImmutableSetMultimap<K, V>) new a().putAll((Iterable<? extends Map.Entry<Object, Object>>) iterable).build();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k10, V v10) {
        a aVarBuilder = builder();
        aVarBuilder.put((Object) k10, (Object) v10);
        return (ImmutableSetMultimap<K, V>) aVarBuilder.build();
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableSetMultimap<V, K> inverse() {
        ImmutableSetMultimap<V, K> immutableSetMultimap = this.f26663j;
        if (immutableSetMultimap != null) {
            return immutableSetMultimap;
        }
        ImmutableSetMultimap<V, K> immutableSetMultimapW = w();
        this.f26663j = immutableSetMultimapW;
        return immutableSetMultimapW;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.m4
    public ImmutableSet<Map.Entry<K, V>> entries() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.f26664k;
        if (immutableSet != null) {
            return immutableSet;
        }
        EntrySet entrySet = new EntrySet(this);
        this.f26664k = entrySet;
        return entrySet;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public ImmutableSet<V> get(K k10) {
        return (ImmutableSet) MoreObjects.firstNonNull((ImmutableSet) this.f26618g.get(k10), this.f26662i);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.j, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    @Deprecated
    public final ImmutableSet<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    @Deprecated
    public final ImmutableSet<V> replaceValues(K k10, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k10, V v10, K k11, V v11) {
        a aVarBuilder = builder();
        aVarBuilder.put((Object) k10, (Object) v10);
        aVarBuilder.put((Object) k11, (Object) v11);
        return (ImmutableSetMultimap<K, V>) aVarBuilder.build();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12) {
        a aVarBuilder = builder();
        aVarBuilder.put((Object) k10, (Object) v10);
        aVarBuilder.put((Object) k11, (Object) v11);
        aVarBuilder.put((Object) k12, (Object) v12);
        return (ImmutableSetMultimap<K, V>) aVarBuilder.build();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        a aVarBuilder = builder();
        aVarBuilder.put((Object) k10, (Object) v10);
        aVarBuilder.put((Object) k11, (Object) v11);
        aVarBuilder.put((Object) k12, (Object) v12);
        aVarBuilder.put((Object) k13, (Object) v13);
        return (ImmutableSetMultimap<K, V>) aVarBuilder.build();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        a aVarBuilder = builder();
        aVarBuilder.put((Object) k10, (Object) v10);
        aVarBuilder.put((Object) k11, (Object) v11);
        aVarBuilder.put((Object) k12, (Object) v12);
        aVarBuilder.put((Object) k13, (Object) v13);
        aVarBuilder.put((Object) k14, (Object) v14);
        return (ImmutableSetMultimap<K, V>) aVarBuilder.build();
    }
}
