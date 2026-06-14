package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.ironsource.C3411b4;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Map.Entry[] f26597f = new Map.Entry[0];
    private static final long serialVersionUID = 912559;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient ImmutableSet f26598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient ImmutableSet f26599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient ImmutableCollection f26600c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient ImmutableSetMultimap f26601e;

    static abstract class IteratorBasedImmutableMap<K, V> extends ImmutableMap<K, V> {
        IteratorBasedImmutableMap() {
        }

        @Override // com.google.common.collect.ImmutableMap
        ImmutableSet d() {
            return new ImmutableMapEntrySet<K, V>() { // from class: com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap.1EntrySetImpl
                @Override // com.google.common.collect.ImmutableMapEntrySet
                ImmutableMap p() {
                    return IteratorBasedImmutableMap.this;
                }

                @Override // com.google.common.collect.ImmutableMapEntrySet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
                Object writeReplace() {
                    return super.writeReplace();
                }

                @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.c5
                public z5 iterator() {
                    return IteratorBasedImmutableMap.this.m();
                }
            };
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set entrySet() {
            return super.entrySet();
        }

        @Override // com.google.common.collect.ImmutableMap
        ImmutableSet g() {
            return new ImmutableMapKeySet(this);
        }

        @Override // com.google.common.collect.ImmutableMap
        ImmutableCollection h() {
            return new ImmutableMapValues(this);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return super.keySet();
        }

        abstract z5 m();

        @Override // com.google.common.collect.ImmutableMap, java.util.Map, com.google.common.collect.k
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }

        @Override // com.google.common.collect.ImmutableMap
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    private final class MapViewOfValuesAsSingletonSets extends IteratorBasedImmutableMap<K, ImmutableSet<V>> {

        class a extends z5 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Iterator f26602a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MapViewOfValuesAsSingletonSets f26603b;

            /* JADX INFO: renamed from: com.google.common.collect.ImmutableMap$MapViewOfValuesAsSingletonSets$a$a, reason: collision with other inner class name */
            class C0341a extends com.google.common.collect.b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Map.Entry f26604a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ a f26605b;

                C0341a(a aVar, Map.Entry entry) {
                    this.f26604a = entry;
                    this.f26605b = aVar;
                }

                @Override // com.google.common.collect.b, java.util.Map.Entry
                public K getKey() {
                    return (K) this.f26604a.getKey();
                }

                @Override // com.google.common.collect.b, java.util.Map.Entry
                public ImmutableSet<V> getValue() {
                    return ImmutableSet.of(this.f26604a.getValue());
                }
            }

            a(MapViewOfValuesAsSingletonSets mapViewOfValuesAsSingletonSets, Iterator it) {
                this.f26602a = it;
                this.f26603b = mapViewOfValuesAsSingletonSets;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f26602a.hasNext();
            }

            @Override // java.util.Iterator
            public Map.Entry<K, ImmutableSet<V>> next() {
                return new C0341a(this, (Map.Entry) this.f26602a.next());
            }
        }

        private MapViewOfValuesAsSingletonSets() {
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public boolean containsKey(Object obj) {
            return ImmutableMap.this.containsKey(obj);
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap, com.google.common.collect.ImmutableMap
        ImmutableSet g() {
            return ImmutableMap.this.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public int hashCode() {
            return ImmutableMap.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableMap
        boolean j() {
            return ImmutableMap.this.j();
        }

        @Override // com.google.common.collect.ImmutableMap
        boolean k() {
            return ImmutableMap.this.k();
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap
        z5 m() {
            return new a(this, ImmutableMap.this.entrySet().iterator());
        }

        @Override // java.util.Map
        public int size() {
            return ImmutableMap.this.size();
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap, com.google.common.collect.ImmutableMap
        Object writeReplace() {
            return super.writeReplace();
        }

        /* synthetic */ MapViewOfValuesAsSingletonSets(ImmutableMap immutableMap, a aVar) {
            this();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public ImmutableSet<V> get(Object obj) {
            Object obj2 = ImmutableMap.this.get(obj);
            if (obj2 == null) {
                return null;
            }
            return ImmutableSet.of(obj2);
        }
    }

    static class SerializedForm<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Object keys;
        private final Object values;

        SerializedForm(ImmutableMap immutableMap) {
            Object[] objArr = new Object[immutableMap.size()];
            Object[] objArr2 = new Object[immutableMap.size()];
            z5 it = immutableMap.entrySet().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                objArr[i10] = entry.getKey();
                objArr2[i10] = entry.getValue();
                i10++;
            }
            this.keys = objArr;
            this.values = objArr2;
        }

        final Object d() {
            Object[] objArr = (Object[]) this.keys;
            Object[] objArr2 = (Object[]) this.values;
            b bVarE = e(objArr.length);
            for (int i10 = 0; i10 < objArr.length; i10++) {
                bVarE.put(objArr[i10], objArr2[i10]);
            }
            return bVarE.buildOrThrow();
        }

        b e(int i10) {
            return new b(i10);
        }

        final Object readResolve() {
            Object obj = this.keys;
            if (!(obj instanceof ImmutableSet)) {
                return d();
            }
            ImmutableSet immutableSet = (ImmutableSet) obj;
            ImmutableCollection immutableCollection = (ImmutableCollection) this.values;
            b bVarE = e(immutableSet.size());
            z5 it = immutableSet.iterator();
            z5 it2 = immutableCollection.iterator();
            while (it.hasNext()) {
                bVarE.put(it.next(), it2.next());
            }
            return bVarE.buildOrThrow();
        }
    }

    class a extends z5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z5 f26606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ImmutableMap f26607b;

        a(ImmutableMap immutableMap, z5 z5Var) {
            this.f26606a = z5Var;
            this.f26607b = immutableMap;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26606a.hasNext();
        }

        @Override // java.util.Iterator
        public K next() {
            return (K) ((Map.Entry) this.f26606a.next()).getKey();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Comparator f26608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object[] f26609b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f26610c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f26611d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        a f26612e;

        static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f26613a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Object f26614b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Object f26615c;

            a(Object obj, Object obj2, Object obj3) {
                this.f26613a = obj;
                this.f26614b = obj2;
                this.f26615c = obj3;
            }

            IllegalArgumentException a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.f26613a + C3411b4.j.f36696b + this.f26614b + " and " + this.f26613a + C3411b4.j.f36696b + this.f26615c);
            }
        }

        public b() {
            this(4);
        }

        private ImmutableMap a(boolean z10) {
            Object[] objArrD;
            a aVar;
            a aVar2;
            if (z10 && (aVar2 = this.f26612e) != null) {
                throw aVar2.a();
            }
            int length = this.f26610c;
            if (this.f26608a == null) {
                objArrD = this.f26609b;
            } else {
                if (this.f26611d) {
                    this.f26609b = Arrays.copyOf(this.f26609b, length * 2);
                }
                objArrD = this.f26609b;
                if (!z10) {
                    objArrD = d(objArrD, this.f26610c);
                    if (objArrD.length < this.f26609b.length) {
                        length = objArrD.length >>> 1;
                    }
                }
                e(objArrD, length, this.f26608a);
            }
            this.f26611d = true;
            RegularImmutableMap regularImmutableMapN = RegularImmutableMap.n(length, objArrD, this);
            if (!z10 || (aVar = this.f26612e) == null) {
                return regularImmutableMapN;
            }
            throw aVar.a();
        }

        private void c(int i10) {
            int i11 = i10 * 2;
            Object[] objArr = this.f26609b;
            if (i11 > objArr.length) {
                this.f26609b = Arrays.copyOf(objArr, ImmutableCollection.b.a(objArr.length, i11));
                this.f26611d = false;
            }
        }

        private Object[] d(Object[] objArr, int i10) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                Object obj = objArr[i11 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i11);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i10 - bitSet.cardinality()) * 2];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10 * 2) {
                if (bitSet.get(i12 >>> 1)) {
                    i12 += 2;
                } else {
                    int i14 = i13 + 1;
                    int i15 = i12 + 1;
                    Object obj2 = objArr[i12];
                    Objects.requireNonNull(obj2);
                    objArr2[i13] = obj2;
                    i13 += 2;
                    i12 += 2;
                    Object obj3 = objArr[i15];
                    Objects.requireNonNull(obj3);
                    objArr2[i14] = obj3;
                }
            }
            return objArr2;
        }

        static void e(Object[] objArr, int i10, Comparator comparator) {
            Map.Entry[] entryArr = new Map.Entry[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = i11 * 2;
                Object obj = objArr[i12];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i12 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i11] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i10, Ordering.from(comparator).onResultOf(Maps.Q()));
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = i13 * 2;
                objArr[i14] = entryArr[i13].getKey();
                objArr[i14 + 1] = entryArr[i13].getValue();
            }
        }

        b b(b bVar) {
            Preconditions.checkNotNull(bVar);
            c(this.f26610c + bVar.f26610c);
            System.arraycopy(bVar.f26609b, 0, this.f26609b, this.f26610c * 2, bVar.f26610c * 2);
            this.f26610c += bVar.f26610c;
            return this;
        }

        public ImmutableMap<Object, Object> build() {
            return buildOrThrow();
        }

        public ImmutableMap<Object, Object> buildKeepingLast() {
            return a(false);
        }

        public ImmutableMap<Object, Object> buildOrThrow() {
            return a(true);
        }

        public b orderEntriesByValue(Comparator<Object> comparator) {
            Preconditions.checkState(this.f26608a == null, "valueComparator was already set");
            this.f26608a = (Comparator) Preconditions.checkNotNull(comparator, "valueComparator");
            return this;
        }

        public b put(Object obj, Object obj2) {
            c(this.f26610c + 1);
            l2.a(obj, obj2);
            Object[] objArr = this.f26609b;
            int i10 = this.f26610c;
            objArr[i10 * 2] = obj;
            objArr[(i10 * 2) + 1] = obj2;
            this.f26610c = i10 + 1;
            return this;
        }

        public b putAll(Map<Object, Object> map) {
            return putAll(map.entrySet());
        }

        b(int i10) {
            this.f26609b = new Object[i10 * 2];
            this.f26610c = 0;
            this.f26611d = false;
        }

        public b putAll(Iterable<? extends Map.Entry<Object, Object>> iterable) {
            if (iterable instanceof Collection) {
                c(this.f26610c + ((Collection) iterable).size());
            }
            Iterator<? extends Map.Entry<Object, Object>> it = iterable.iterator();
            while (it.hasNext()) {
                put(it.next());
            }
            return this;
        }

        public b put(Map.Entry<Object, Object> entry) {
            return put(entry.getKey(), entry.getValue());
        }
    }

    ImmutableMap() {
    }

    static void a(boolean z10, String str, Object obj, Object obj2) {
        if (!z10) {
            throw b(str, obj, obj2);
        }
    }

    static IllegalArgumentException b(String str, Object obj, Object obj2) {
        return new IllegalArgumentException("Multiple entries with same " + str + ": " + obj + " and " + obj2);
    }

    public static <K, V> b builder() {
        return new b();
    }

    public static <K, V> b builderWithExpectedSize(int i10) {
        l2.b(i10, "expectedSize");
        return new b(i10);
    }

    public static <K, V> ImmutableMap<K, V> copyOf(Map<? extends K, ? extends V> map) {
        if ((map instanceof ImmutableMap) && !(map instanceof SortedMap)) {
            ImmutableMap<K, V> immutableMap = (ImmutableMap) map;
            if (!immutableMap.k()) {
                return immutableMap;
            }
        }
        return copyOf(map.entrySet());
    }

    static Map.Entry i(Object obj, Object obj2) {
        l2.a(obj, obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    public static <K, V> ImmutableMap<K, V> of() {
        return RegularImmutableMap.f27045j;
    }

    @SafeVarargs
    public static <K, V> ImmutableMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entryArr) {
        return copyOf(Arrays.asList(entryArr));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return j2.p0(function, function2);
    }

    public ImmutableSetMultimap<K, V> asMultimap() {
        if (isEmpty()) {
            return ImmutableSetMultimap.of();
        }
        ImmutableSetMultimap<K, V> immutableSetMultimap = this.f26601e;
        if (immutableSetMultimap != null) {
            return immutableSetMultimap;
        }
        ImmutableSetMultimap<K, V> immutableSetMultimap2 = new ImmutableSetMultimap<>(new MapViewOfValuesAsSingletonSets(this, null), size(), null);
        this.f26601e = immutableSetMultimap2;
        return immutableSetMultimap2;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    abstract ImmutableSet d();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return Maps.p(this, obj);
    }

    abstract ImmutableSet g();

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v10) {
        V v11 = get(obj);
        return v11 != null ? v11 : v10;
    }

    abstract ImmutableCollection h();

    @Override // java.util.Map
    public int hashCode() {
        return Sets.b(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    boolean j() {
        return false;
    }

    abstract boolean k();

    z5 l() {
        return new a(this, entrySet().iterator());
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k10, V v10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return Maps.I(this);
    }

    Object writeReplace() {
        return new SerializedForm(this);
    }

    public static <K, V> ImmutableMap<K, V> of(K k10, V v10) {
        l2.a(k10, v10);
        return RegularImmutableMap.m(1, new Object[]{k10, v10});
    }

    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        return j2.q0(function, function2, binaryOperator);
    }

    @Override // java.util.Map
    public ImmutableSet<Map.Entry<K, V>> entrySet() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.f26598a;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<Map.Entry<K, V>> immutableSetD = d();
        this.f26598a = immutableSetD;
        return immutableSetD;
    }

    @Override // java.util.Map
    public ImmutableSet<K> keySet() {
        ImmutableSet<K> immutableSet = this.f26599b;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<K> immutableSetG = g();
        this.f26599b = immutableSetG;
        return immutableSetG;
    }

    @Override // java.util.Map, com.google.common.collect.k
    public ImmutableCollection<V> values() {
        ImmutableCollection<V> immutableCollection = this.f26600c;
        if (immutableCollection != null) {
            return immutableCollection;
        }
        ImmutableCollection<V> immutableCollectionH = h();
        this.f26600c = immutableCollectionH;
        return immutableCollectionH;
    }

    public static <K, V> ImmutableMap<K, V> of(K k10, V v10, K k11, V v11) {
        l2.a(k10, v10);
        l2.a(k11, v11);
        return RegularImmutableMap.m(2, new Object[]{k10, v10, k11, v11});
    }

    public static <K, V> ImmutableMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        b bVar = new b(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        bVar.putAll(iterable);
        return (ImmutableMap<K, V>) bVar.build();
    }

    public static <K, V> ImmutableMap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12) {
        l2.a(k10, v10);
        l2.a(k11, v11);
        l2.a(k12, v12);
        return RegularImmutableMap.m(3, new Object[]{k10, v10, k11, v11, k12, v12});
    }

    public static <K, V> ImmutableMap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        l2.a(k10, v10);
        l2.a(k11, v11);
        l2.a(k12, v12);
        l2.a(k13, v13);
        return RegularImmutableMap.m(4, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13});
    }

    public static <K, V> ImmutableMap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        l2.a(k10, v10);
        l2.a(k11, v11);
        l2.a(k12, v12);
        l2.a(k13, v13);
        l2.a(k14, v14);
        return RegularImmutableMap.m(5, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13, k14, v14});
    }

    public static <K, V> ImmutableMap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15) {
        l2.a(k10, v10);
        l2.a(k11, v11);
        l2.a(k12, v12);
        l2.a(k13, v13);
        l2.a(k14, v14);
        l2.a(k15, v15);
        return RegularImmutableMap.m(6, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15});
    }

    public static <K, V> ImmutableMap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16) {
        l2.a(k10, v10);
        l2.a(k11, v11);
        l2.a(k12, v12);
        l2.a(k13, v13);
        l2.a(k14, v14);
        l2.a(k15, v15);
        l2.a(k16, v16);
        return RegularImmutableMap.m(7, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16});
    }

    public static <K, V> ImmutableMap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17) {
        l2.a(k10, v10);
        l2.a(k11, v11);
        l2.a(k12, v12);
        l2.a(k13, v13);
        l2.a(k14, v14);
        l2.a(k15, v15);
        l2.a(k16, v16);
        l2.a(k17, v17);
        return RegularImmutableMap.m(8, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17});
    }

    public static <K, V> ImmutableMap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17, K k18, V v18) {
        l2.a(k10, v10);
        l2.a(k11, v11);
        l2.a(k12, v12);
        l2.a(k13, v13);
        l2.a(k14, v14);
        l2.a(k15, v15);
        l2.a(k16, v16);
        l2.a(k17, v17);
        l2.a(k18, v18);
        return RegularImmutableMap.m(9, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17, k18, v18});
    }

    public static <K, V> ImmutableMap<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17, K k18, V v18, K k19, V v19) {
        l2.a(k10, v10);
        l2.a(k11, v11);
        l2.a(k12, v12);
        l2.a(k13, v13);
        l2.a(k14, v14);
        l2.a(k15, v15);
        l2.a(k16, v16);
        l2.a(k17, v17);
        l2.a(k18, v18);
        l2.a(k19, v19);
        return RegularImmutableMap.m(10, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17, k18, v18, k19, v19});
    }
}
