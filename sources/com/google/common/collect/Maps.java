package com.google.common.collect;

import com.google.common.base.Converter;
import com.google.common.base.Equivalence;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import com.google.common.collect.f4;
import com.ironsource.D5;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Properties;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public final class Maps {

    private static final class BiMapConverter<A, B> extends Converter<A, B> implements Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.collect.k bimap;

        BiMapConverter(com.google.common.collect.k kVar) {
            this.bimap = (com.google.common.collect.k) Preconditions.checkNotNull(kVar);
        }

        private static Object h(com.google.common.collect.k kVar, Object obj) {
            Object obj2 = kVar.get(obj);
            Preconditions.checkArgument(obj2 != null, "No non-null mapping present for input: %s", obj);
            return obj2;
        }

        @Override // com.google.common.base.Converter
        protected Object d(Object obj) {
            return h(this.bimap.inverse(), obj);
        }

        @Override // com.google.common.base.Converter
        protected Object e(Object obj) {
            return h(this.bimap, obj);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.d
        public boolean equals(Object obj) {
            if (obj instanceof BiMapConverter) {
                return this.bimap.equals(((BiMapConverter) obj).bimap);
            }
            return false;
        }

        public int hashCode() {
            return this.bimap.hashCode();
        }

        public String toString() {
            return "Maps.asConverter(" + this.bimap + ")";
        }
    }

    private enum EntryFunction implements com.google.common.base.d {
        KEY { // from class: com.google.common.collect.Maps.EntryFunction.1
            @Override // com.google.common.collect.Maps.EntryFunction, com.google.common.base.d
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        },
        VALUE { // from class: com.google.common.collect.Maps.EntryFunction.2
            @Override // com.google.common.collect.Maps.EntryFunction, com.google.common.base.d
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        };

        @Override // com.google.common.base.d
        public abstract /* synthetic */ Object apply(Object obj);

        /* synthetic */ EntryFunction(e eVar) {
            this();
        }
    }

    private static class UnmodifiableBiMap<K, V> extends h3 implements com.google.common.collect.k, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        transient Set f26865a;
        final com.google.common.collect.k delegate;
        com.google.common.collect.k inverse;
        final Map<K, V> unmodifiableMap;

        UnmodifiableBiMap(com.google.common.collect.k kVar, com.google.common.collect.k kVar2) {
            this.unmodifiableMap = Collections.unmodifiableMap(kVar);
            this.delegate = kVar;
            this.inverse = kVar2;
        }

        @Override // com.google.common.collect.k
        public V forcePut(K k10, V v10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.k
        public com.google.common.collect.k inverse() {
            com.google.common.collect.k kVar = this.inverse;
            if (kVar != null) {
                return kVar;
            }
            UnmodifiableBiMap unmodifiableBiMap = new UnmodifiableBiMap(this.delegate.inverse(), this);
            this.inverse = unmodifiableBiMap;
            return unmodifiableBiMap;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        /* JADX INFO: renamed from: delegate */
        public Map d() {
            return this.unmodifiableMap;
        }

        @Override // com.google.common.collect.h3, java.util.Map, com.google.common.collect.k
        public Set<V> values() {
            Set<V> set = this.f26865a;
            if (set != null) {
                return set;
            }
            Set<V> setUnmodifiableSet = Collections.unmodifiableSet(this.delegate.values());
            this.f26865a = setUnmodifiableSet;
            return setUnmodifiableSet;
        }
    }

    static class UnmodifiableNavigableMap<K, V> extends p3 implements NavigableMap<K, V>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient UnmodifiableNavigableMap f26866a;
        private final NavigableMap<K, ? extends V> delegate;

        UnmodifiableNavigableMap(NavigableMap navigableMap) {
            this.delegate = navigableMap;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> ceilingEntry(K k10) {
            return Maps.P(this.delegate.ceilingEntry(k10));
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k10) {
            return this.delegate.ceilingKey(k10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.h3, com.google.common.collect.m3
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public SortedMap d() {
            return Collections.unmodifiableSortedMap(this.delegate);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return Sets.unmodifiableNavigableSet(this.delegate.descendingKeySet());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            UnmodifiableNavigableMap unmodifiableNavigableMap = this.f26866a;
            if (unmodifiableNavigableMap != null) {
                return unmodifiableNavigableMap;
            }
            UnmodifiableNavigableMap unmodifiableNavigableMap2 = new UnmodifiableNavigableMap(this.delegate.descendingMap(), this);
            this.f26866a = unmodifiableNavigableMap2;
            return unmodifiableNavigableMap2;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> firstEntry() {
            return Maps.P(this.delegate.firstEntry());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> floorEntry(K k10) {
            return Maps.P(this.delegate.floorEntry(k10));
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k10) {
            return this.delegate.floorKey(k10);
        }

        @Override // com.google.common.collect.p3, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> headMap(K k10) {
            return headMap(k10, false);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> higherEntry(K k10) {
            return Maps.P(this.delegate.higherEntry(k10));
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k10) {
            return this.delegate.higherKey(k10);
        }

        @Override // com.google.common.collect.h3, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> lastEntry() {
            return Maps.P(this.delegate.lastEntry());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> lowerEntry(K k10) {
            return Maps.P(this.delegate.lowerEntry(k10));
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k10) {
            return this.delegate.lowerKey(k10);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return Sets.unmodifiableNavigableSet(this.delegate.navigableKeySet());
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, V> pollFirstEntry() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, V> pollLastEntry() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.p3, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> subMap(K k10, K k11) {
            return subMap(k10, true, k11, false);
        }

        @Override // com.google.common.collect.p3, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> tailMap(K k10) {
            return tailMap(k10, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(K k10, boolean z10) {
            return Maps.unmodifiableNavigableMap(this.delegate.headMap(k10, z10));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(K k10, boolean z10, K k11, boolean z11) {
            return Maps.unmodifiableNavigableMap(this.delegate.subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(K k10, boolean z10) {
            return Maps.unmodifiableNavigableMap(this.delegate.tailMap(k10, z10));
        }

        UnmodifiableNavigableMap(NavigableMap navigableMap, UnmodifiableNavigableMap unmodifiableNavigableMap) {
            this.delegate = navigableMap;
            this.f26866a = unmodifiableNavigableMap;
        }
    }

    class a implements com.google.common.base.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f26867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f26868b;

        a(r rVar, Object obj) {
            this.f26867a = rVar;
            this.f26868b = obj;
        }

        @Override // com.google.common.base.d
        public Object apply(Object obj) {
            return this.f26867a.transformEntry(this.f26868b, obj);
        }
    }

    static class a0 implements f4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map f26869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map f26870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Map f26871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Map f26872d;

        a0(Map map, Map map2, Map map3, Map map4) {
            this.f26869a = Maps.O(map);
            this.f26870b = Maps.O(map2);
            this.f26871c = Maps.O(map3);
            this.f26872d = Maps.O(map4);
        }

        @Override // com.google.common.collect.f4
        public boolean areEqual() {
            return this.f26869a.isEmpty() && this.f26870b.isEmpty() && this.f26872d.isEmpty();
        }

        @Override // com.google.common.collect.f4
        public Map<Object, f4.a> entriesDiffering() {
            return this.f26872d;
        }

        @Override // com.google.common.collect.f4
        public Map<Object, Object> entriesInCommon() {
            return this.f26871c;
        }

        @Override // com.google.common.collect.f4
        public Map<Object, Object> entriesOnlyOnLeft() {
            return this.f26869a;
        }

        @Override // com.google.common.collect.f4
        public Map<Object, Object> entriesOnlyOnRight() {
            return this.f26870b;
        }

        @Override // com.google.common.collect.f4
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof f4)) {
                return false;
            }
            f4 f4Var = (f4) obj;
            return entriesOnlyOnLeft().equals(f4Var.entriesOnlyOnLeft()) && entriesOnlyOnRight().equals(f4Var.entriesOnlyOnRight()) && entriesInCommon().equals(f4Var.entriesInCommon()) && entriesDiffering().equals(f4Var.entriesDiffering());
        }

        @Override // com.google.common.collect.f4
        public int hashCode() {
            return Objects.hashCode(entriesOnlyOnLeft(), entriesOnlyOnRight(), entriesInCommon(), entriesDiffering());
        }

        public String toString() {
            if (areEqual()) {
                return "equal";
            }
            StringBuilder sb2 = new StringBuilder("not equal");
            if (!this.f26869a.isEmpty()) {
                sb2.append(": only on left=");
                sb2.append(this.f26869a);
            }
            if (!this.f26870b.isEmpty()) {
                sb2.append(": only on right=");
                sb2.append(this.f26870b);
            }
            if (!this.f26872d.isEmpty()) {
                sb2.append(": value differences=");
                sb2.append(this.f26872d);
            }
            return sb2.toString();
        }
    }

    class b implements com.google.common.base.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f26873a;

        b(r rVar) {
            this.f26873a = rVar;
        }

        @Override // com.google.common.base.d
        public Object apply(Map.Entry<Object, Object> entry) {
            return this.f26873a.transformEntry(entry.getKey(), entry.getValue());
        }
    }

    private static final class b0 extends com.google.common.collect.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final NavigableSet f26874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.common.base.d f26875b;

        b0(NavigableSet navigableSet, com.google.common.base.d dVar) {
            this.f26874a = (NavigableSet) Preconditions.checkNotNull(navigableSet);
            this.f26875b = (com.google.common.base.d) Preconditions.checkNotNull(dVar);
        }

        @Override // com.google.common.collect.Maps.y
        Iterator a() {
            return Maps.i(this.f26874a, this.f26875b);
        }

        @Override // com.google.common.collect.e
        Iterator b() {
            return descendingMap().entrySet().iterator();
        }

        @Override // com.google.common.collect.Maps.y, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f26874a.clear();
        }

        @Override // java.util.SortedMap
        public Comparator<Object> comparator() {
            return this.f26874a.comparator();
        }

        @Override // com.google.common.collect.e, java.util.NavigableMap
        public NavigableMap<Object, Object> descendingMap() {
            return Maps.asMap(this.f26874a.descendingSet(), this.f26875b);
        }

        @Override // com.google.common.collect.e, java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            if (Collections2.f(this.f26874a, obj)) {
                return this.f26875b.apply(obj);
            }
            return null;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Object, Object> headMap(Object obj, boolean z10) {
            return Maps.asMap(this.f26874a.headSet(obj, z10), this.f26875b);
        }

        @Override // com.google.common.collect.e, java.util.NavigableMap
        public NavigableSet<Object> navigableKeySet() {
            return Maps.C(this.f26874a);
        }

        @Override // com.google.common.collect.Maps.y, java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f26874a.size();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Object, Object> subMap(Object obj, boolean z10, Object obj2, boolean z11) {
            return Maps.asMap(this.f26874a.subSet(obj, z10, obj2, z11), this.f26875b);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Object, Object> tailMap(Object obj, boolean z10) {
            return Maps.asMap(this.f26874a.tailSet(obj, z10), this.f26875b);
        }
    }

    class c extends com.google.common.collect.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map.Entry f26876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f26877b;

        c(Map.Entry entry, r rVar) {
            this.f26876a = entry;
            this.f26877b = rVar;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public Object getKey() {
            return this.f26876a.getKey();
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public Object getValue() {
            return this.f26877b.transformEntry(this.f26876a.getKey(), this.f26876a.getValue());
        }
    }

    static class c0 extends e0 implements NavigableSet {
        c0(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return c().ceilingKey(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator<Object> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> descendingSet() {
            return c().descendingKeySet();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Maps.e0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableMap d() {
            return (NavigableMap) this.f26921a;
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return c().floorKey(obj);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> headSet(Object obj, boolean z10) {
            return c().headMap(obj, z10).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return c().higherKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return c().lowerKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return Maps.x(c().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return Maps.x(c().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> subSet(Object obj, boolean z10, Object obj2, boolean z11) {
            return c().subMap(obj, z10, obj2, z11).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> tailSet(Object obj, boolean z10) {
            return c().tailMap(obj, z10).navigableKeySet();
        }

        @Override // com.google.common.collect.Maps.e0, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<Object> headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // com.google.common.collect.Maps.e0, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<Object> subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // com.google.common.collect.Maps.e0, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<Object> tailSet(Object obj) {
            return tailSet(obj, true);
        }
    }

    class d implements com.google.common.base.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f26878a;

        d(r rVar) {
            this.f26878a = rVar;
        }

        @Override // com.google.common.base.d
        public Map.Entry<Object, Object> apply(Map.Entry<Object, Object> entry) {
            return Maps.J(this.f26878a, entry);
        }
    }

    private static class d0 extends o implements SortedMap {
        d0(SortedSet sortedSet, com.google.common.base.d dVar) {
            super(sortedSet, dVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Maps.o
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public SortedSet b() {
            return (SortedSet) super.b();
        }

        @Override // java.util.SortedMap
        public Comparator<Object> comparator() {
            return b().comparator();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return b().first();
        }

        @Override // java.util.SortedMap
        public SortedMap<Object, Object> headMap(Object obj) {
            return Maps.asMap(b().headSet(obj), this.f26898f);
        }

        @Override // com.google.common.collect.Maps.n0, java.util.AbstractMap, java.util.Map
        public Set<Object> keySet() {
            return Maps.E(b());
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return b().last();
        }

        @Override // java.util.SortedMap
        public SortedMap<Object, Object> subMap(Object obj, Object obj2) {
            return Maps.asMap(b().subSet(obj, obj2), this.f26898f);
        }

        @Override // java.util.SortedMap
        public SortedMap<Object, Object> tailMap(Object obj) {
            return Maps.asMap(b().tailSet(obj), this.f26898f);
        }
    }

    class e extends w5 {
        e(Iterator it) {
            super(it);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.w5
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Object a(Map.Entry entry) {
            return entry.getKey();
        }
    }

    static class e0 extends z implements SortedSet {
        e0(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator<Object> comparator() {
            return d().comparator();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Maps.z
        public SortedMap d() {
            return (SortedMap) super.d();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return d().firstKey();
        }

        public SortedSet<Object> headSet(Object obj) {
            return new e0(d().headMap(obj));
        }

        @Override // java.util.SortedSet
        public Object last() {
            return d().lastKey();
        }

        public SortedSet<Object> subSet(Object obj, Object obj2) {
            return new e0(d().subMap(obj, obj2));
        }

        public SortedSet<Object> tailSet(Object obj) {
            return new e0(d().tailMap(obj));
        }
    }

    class f extends w5 {
        f(Iterator it) {
            super(it);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.w5
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Object a(Map.Entry entry) {
            return entry.getValue();
        }
    }

    static class f0 extends a0 implements d5 {
        f0(SortedMap sortedMap, SortedMap sortedMap2, SortedMap sortedMap3, SortedMap sortedMap4) {
            super(sortedMap, sortedMap2, sortedMap3, sortedMap4);
        }

        @Override // com.google.common.collect.Maps.a0, com.google.common.collect.f4
        public SortedMap<Object, f4.a> entriesDiffering() {
            return (SortedMap) super.entriesDiffering();
        }

        @Override // com.google.common.collect.Maps.a0, com.google.common.collect.f4
        public SortedMap<Object, Object> entriesInCommon() {
            return (SortedMap) super.entriesInCommon();
        }

        @Override // com.google.common.collect.Maps.a0, com.google.common.collect.f4
        public SortedMap<Object, Object> entriesOnlyOnLeft() {
            return (SortedMap) super.entriesOnlyOnLeft();
        }

        @Override // com.google.common.collect.Maps.a0, com.google.common.collect.f4
        public SortedMap<Object, Object> entriesOnlyOnRight() {
            return (SortedMap) super.entriesOnlyOnRight();
        }
    }

    class g extends w5 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.d f26879b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Iterator it, com.google.common.base.d dVar) {
            super(it);
            this.f26879b = dVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.w5
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry a(Object obj) {
            return Maps.immutableEntry(obj, this.f26879b.apply(obj));
        }
    }

    static class g0 extends y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map f26880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final r f26881b;

        g0(Map map, r rVar) {
            this.f26880a = (Map) Preconditions.checkNotNull(map);
            this.f26881b = (r) Preconditions.checkNotNull(rVar);
        }

        @Override // com.google.common.collect.Maps.y
        Iterator a() {
            return Iterators.transform(this.f26880a.entrySet().iterator(), Maps.f(this.f26881b));
        }

        @Override // com.google.common.collect.Maps.y, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f26880a.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f26880a.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Object obj2 = this.f26880a.get(obj);
            if (obj2 != null || this.f26880a.containsKey(obj)) {
                return this.f26881b.transformEntry(obj, r4.a(obj2));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Object> keySet() {
            return this.f26880a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            if (this.f26880a.containsKey(obj)) {
                return this.f26881b.transformEntry(obj, r4.a(this.f26880a.remove(obj)));
            }
            return null;
        }

        @Override // com.google.common.collect.Maps.y, java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f26880a.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<Object> values() {
            return new m0(this);
        }
    }

    class h extends o3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f26882a;

        h(Set set) {
            this.f26882a = set;
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Queue
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.d3, java.util.Collection
        public boolean addAll(Collection<Object> collection) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Set d() {
            return this.f26882a;
        }
    }

    private static class h0 extends i0 implements NavigableMap {
        h0(NavigableMap navigableMap, r rVar) {
            super(navigableMap, rVar);
        }

        private Map.Entry d(Map.Entry entry) {
            if (entry == null) {
                return null;
            }
            return Maps.J(this.f26881b, entry);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.Maps.i0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public NavigableMap b() {
            return (NavigableMap) super.b();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> ceilingEntry(Object obj) {
            return d(b().ceilingEntry(obj));
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return b().ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<Object> descendingKeySet() {
            return b().descendingKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Object, Object> descendingMap() {
            return Maps.transformEntries(b().descendingMap(), this.f26881b);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> firstEntry() {
            return d(b().firstEntry());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> floorEntry(Object obj) {
            return d(b().floorEntry(obj));
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return b().floorKey(obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> higherEntry(Object obj) {
            return d(b().higherEntry(obj));
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return b().higherKey(obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> lastEntry() {
            return d(b().lastEntry());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> lowerEntry(Object obj) {
            return d(b().lowerEntry(obj));
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return b().lowerKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<Object> navigableKeySet() {
            return b().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> pollFirstEntry() {
            return d(b().pollFirstEntry());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> pollLastEntry() {
            return d(b().pollLastEntry());
        }

        @Override // com.google.common.collect.Maps.i0, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<Object, Object> headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Object, Object> subMap(Object obj, boolean z10, Object obj2, boolean z11) {
            return Maps.transformEntries(b().subMap(obj, z10, obj2, z11), this.f26881b);
        }

        @Override // com.google.common.collect.Maps.i0, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<Object, Object> tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Object, Object> headMap(Object obj, boolean z10) {
            return Maps.transformEntries(b().headMap(obj, z10), this.f26881b);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Object, Object> tailMap(Object obj, boolean z10) {
            return Maps.transformEntries(b().tailMap(obj, z10), this.f26881b);
        }

        @Override // com.google.common.collect.Maps.i0, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<Object, Object> subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }
    }

    class i extends q3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SortedSet f26883a;

        i(SortedSet sortedSet) {
            this.f26883a = sortedSet;
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Queue
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.d3, java.util.Collection
        public boolean addAll(Collection<Object> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.q3, java.util.SortedSet
        public SortedSet<Object> headSet(Object obj) {
            return Maps.E(super.headSet(obj));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.o3
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SortedSet d() {
            return this.f26883a;
        }

        @Override // com.google.common.collect.q3, java.util.SortedSet
        public SortedSet<Object> subSet(Object obj, Object obj2) {
            return Maps.E(super.subSet(obj, obj2));
        }

        @Override // com.google.common.collect.q3, java.util.SortedSet
        public SortedSet<Object> tailSet(Object obj) {
            return Maps.E(super.tailSet(obj));
        }
    }

    static class i0 extends g0 implements SortedMap {
        i0(SortedMap sortedMap, r rVar) {
            super(sortedMap, rVar);
        }

        protected SortedMap b() {
            return (SortedMap) this.f26880a;
        }

        @Override // java.util.SortedMap
        public Comparator<Object> comparator() {
            return b().comparator();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return b().firstKey();
        }

        public SortedMap<Object, Object> headMap(Object obj) {
            return Maps.transformEntries(b().headMap(obj), this.f26881b);
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return b().lastKey();
        }

        public SortedMap<Object, Object> subMap(Object obj, Object obj2) {
            return Maps.transformEntries(b().subMap(obj, obj2), this.f26881b);
        }

        public SortedMap<Object, Object> tailMap(Object obj) {
            return Maps.transformEntries(b().tailMap(obj), this.f26881b);
        }
    }

    class j extends l3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NavigableSet f26884a;

        j(NavigableSet navigableSet) {
            this.f26884a = navigableSet;
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Queue
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.d3, java.util.Collection
        public boolean addAll(Collection<Object> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.l3, java.util.NavigableSet
        public NavigableSet<Object> descendingSet() {
            return Maps.C(super.descendingSet());
        }

        @Override // com.google.common.collect.q3, java.util.SortedSet
        public SortedSet<Object> headSet(Object obj) {
            return Maps.E(super.headSet(obj));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.q3
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet d() {
            return this.f26884a;
        }

        @Override // com.google.common.collect.q3, java.util.SortedSet
        public SortedSet<Object> subSet(Object obj, Object obj2) {
            return Maps.E(super.subSet(obj, obj2));
        }

        @Override // com.google.common.collect.q3, java.util.SortedSet
        public SortedSet<Object> tailSet(Object obj) {
            return Maps.E(super.tailSet(obj));
        }

        @Override // com.google.common.collect.l3, java.util.NavigableSet
        public NavigableSet<Object> headSet(Object obj, boolean z10) {
            return Maps.C(super.headSet(obj, z10));
        }

        @Override // com.google.common.collect.l3, java.util.NavigableSet
        public NavigableSet<Object> subSet(Object obj, boolean z10, Object obj2, boolean z11) {
            return Maps.C(super.subSet(obj, z10, obj2, z11));
        }

        @Override // com.google.common.collect.l3, java.util.NavigableSet
        public NavigableSet<Object> tailSet(Object obj, boolean z10) {
            return Maps.C(super.tailSet(obj, z10));
        }
    }

    static class j0 extends d3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Collection f26885a;

        j0(Collection collection) {
            this.f26885a = collection;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        public Collection d() {
            return this.f26885a;
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<Object, Object>> iterator() {
            return Maps.M(this.f26885a.iterator());
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return h();
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) i(tArr);
        }
    }

    class k extends com.google.common.collect.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map.Entry f26886a;

        k(Map.Entry entry) {
            this.f26886a = entry;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public Object getKey() {
            return this.f26886a.getKey();
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public Object getValue() {
            return this.f26886a.getValue();
        }
    }

    static class k0 extends j0 implements Set {
        k0(Set set) {
            super(set);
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

    class l extends z5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f26887a;

        l(Iterator it) {
            this.f26887a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26887a.hasNext();
        }

        @Override // java.util.Iterator
        public Map.Entry<Object, Object> next() {
            return Maps.L((Map.Entry) this.f26887a.next());
        }
    }

    static class l0 implements f4.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f26888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f26889b;

        private l0(Object obj, Object obj2) {
            this.f26888a = obj;
            this.f26889b = obj2;
        }

        static f4.a a(Object obj, Object obj2) {
            return new l0(obj, obj2);
        }

        @Override // com.google.common.collect.f4.a
        public boolean equals(Object obj) {
            if (!(obj instanceof f4.a)) {
                return false;
            }
            f4.a aVar = (f4.a) obj;
            return Objects.equal(this.f26888a, aVar.leftValue()) && Objects.equal(this.f26889b, aVar.rightValue());
        }

        @Override // com.google.common.collect.f4.a
        public int hashCode() {
            return Objects.hashCode(this.f26888a, this.f26889b);
        }

        @Override // com.google.common.collect.f4.a
        public Object leftValue() {
            return this.f26888a;
        }

        @Override // com.google.common.collect.f4.a
        public Object rightValue() {
            return this.f26889b;
        }

        public String toString() {
            return "(" + this.f26888a + ", " + this.f26889b + ")";
        }
    }

    class m implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.d f26890a;

        m(com.google.common.base.d dVar) {
            this.f26890a = dVar;
        }

        @Override // com.google.common.collect.Maps.r
        public Object transformEntry(Object obj, Object obj2) {
            return this.f26890a.apply(obj2);
        }
    }

    static class m0 extends AbstractCollection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map f26891a;

        m0(Map map) {
            this.f26891a = (Map) Preconditions.checkNotNull(map);
        }

        final Map c() {
            return this.f26891a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            c().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return c().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return c().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return Maps.R(c().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry entry : c().entrySet()) {
                    if (Objects.equal(obj, entry.getValue())) {
                        c().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) Preconditions.checkNotNull(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetNewHashSet = Sets.newHashSet();
                for (Map.Entry entry : c().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetNewHashSet.add(entry.getKey());
                    }
                }
                return c().keySet().removeAll(hashSetNewHashSet);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) Preconditions.checkNotNull(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetNewHashSet = Sets.newHashSet();
                for (Map.Entry entry : c().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetNewHashSet.add(entry.getKey());
                    }
                }
                return c().keySet().retainAll(hashSetNewHashSet);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return c().size();
        }
    }

    private static abstract class n extends n0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Map f26892e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final com.google.common.base.i f26893f;

        n(Map map, com.google.common.base.i iVar) {
            this.f26892e = map;
            this.f26893f = iVar;
        }

        @Override // com.google.common.collect.Maps.n0
        Collection a() {
            return new x(this, this.f26892e, this.f26893f);
        }

        boolean b(Object obj, Object obj2) {
            return this.f26893f.apply(Maps.immutableEntry(obj, obj2));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f26892e.containsKey(obj) && b(obj, this.f26892e.get(obj));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Object obj2 = this.f26892e.get(obj);
            if (obj2 == null || !b(obj, obj2)) {
                return null;
            }
            return obj2;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return entrySet().isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            Preconditions.checkArgument(b(obj, obj2));
            return this.f26892e.put(obj, obj2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void putAll(Map<Object, Object> map) {
            for (Map.Entry<Object, Object> entry : map.entrySet()) {
                Preconditions.checkArgument(b(entry.getKey(), entry.getValue()));
            }
            this.f26892e.putAll(map);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            if (containsKey(obj)) {
                return this.f26892e.remove(obj);
            }
            return null;
        }
    }

    static abstract class n0 extends AbstractMap {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Set f26894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private transient Set f26895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private transient Collection f26896c;

        n0() {
        }

        Collection a() {
            return new m0(this);
        }

        abstract Set createEntrySet();

        Set createKeySet() {
            return new z(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<Object, Object>> entrySet() {
            Set<Map.Entry<Object, Object>> set = this.f26894a;
            if (set != null) {
                return set;
            }
            Set<Map.Entry<Object, Object>> setCreateEntrySet = createEntrySet();
            this.f26894a = setCreateEntrySet;
            return setCreateEntrySet;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Object> keySet() {
            Set<Object> set = this.f26895b;
            if (set != null) {
                return set;
            }
            Set<Object> setCreateKeySet = createKeySet();
            this.f26895b = setCreateKeySet;
            return setCreateKeySet;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<Object> values() {
            Collection<Object> collection = this.f26896c;
            if (collection != null) {
                return collection;
            }
            Collection<Object> collectionA = a();
            this.f26896c = collectionA;
            return collectionA;
        }
    }

    private static class o extends n0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Set f26897e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final com.google.common.base.d f26898f;

        class a extends q {
            a() {
            }

            @Override // com.google.common.collect.Maps.q
            Map c() {
                return o.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<Object, Object>> iterator() {
                return Maps.i(o.this.b(), o.this.f26898f);
            }
        }

        o(Set set, com.google.common.base.d dVar) {
            this.f26897e = (Set) Preconditions.checkNotNull(set);
            this.f26898f = (com.google.common.base.d) Preconditions.checkNotNull(dVar);
        }

        @Override // com.google.common.collect.Maps.n0
        Collection a() {
            return Collections2.transform(this.f26897e, this.f26898f);
        }

        Set b() {
            return this.f26897e;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            b().clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return b().contains(obj);
        }

        @Override // com.google.common.collect.Maps.n0
        protected Set createEntrySet() {
            return new a();
        }

        @Override // com.google.common.collect.Maps.n0
        public Set<Object> createKeySet() {
            return Maps.D(b());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            if (Collections2.f(b(), obj)) {
                return this.f26898f.apply(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            if (b().remove(obj)) {
                return this.f26898f.apply(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return b().size();
        }
    }

    static abstract class p extends h3 implements NavigableMap {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Comparator f26900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private transient Set f26901b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private transient NavigableSet f26902c;

        class a extends q {
            a() {
            }

            @Override // com.google.common.collect.Maps.q
            Map c() {
                return p.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<Object, Object>> iterator() {
                return p.this.g();
            }
        }

        p() {
        }

        private static Ordering i(Comparator comparator) {
            return Ordering.from(comparator).reverse();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> ceilingEntry(Object obj) {
            return h().floorEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return h().floorKey(obj);
        }

        @Override // java.util.SortedMap
        public Comparator<Object> comparator() {
            Comparator<Object> comparator = this.f26900a;
            if (comparator != null) {
                return comparator;
            }
            Comparator comparator2 = h().comparator();
            if (comparator2 == null) {
                comparator2 = Ordering.natural();
            }
            Ordering orderingI = i(comparator2);
            this.f26900a = orderingI;
            return orderingI;
        }

        Set d() {
            return new a();
        }

        @Override // java.util.NavigableMap
        public NavigableSet<Object> descendingKeySet() {
            return h().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Object, Object> descendingMap() {
            return h();
        }

        @Override // com.google.common.collect.h3, java.util.Map
        public Set<Map.Entry<Object, Object>> entrySet() {
            Set<Map.Entry<Object, Object>> set = this.f26901b;
            if (set != null) {
                return set;
            }
            Set<Map.Entry<Object, Object>> setD = d();
            this.f26901b = setD;
            return setD;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> firstEntry() {
            return h().lastEntry();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return h().lastKey();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> floorEntry(Object obj) {
            return h().ceilingEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return h().ceilingKey(obj);
        }

        abstract Iterator g();

        abstract NavigableMap h();

        @Override // java.util.NavigableMap
        public NavigableMap<Object, Object> headMap(Object obj, boolean z10) {
            return h().tailMap(obj, z10).descendingMap();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> higherEntry(Object obj) {
            return h().lowerEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return h().lowerKey(obj);
        }

        @Override // com.google.common.collect.h3, java.util.Map
        public Set<Object> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> lastEntry() {
            return h().firstEntry();
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return h().firstKey();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> lowerEntry(Object obj) {
            return h().higherEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return h().higherKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<Object> navigableKeySet() {
            NavigableSet<Object> navigableSet = this.f26902c;
            if (navigableSet != null) {
                return navigableSet;
            }
            c0 c0Var = new c0(this);
            this.f26902c = c0Var;
            return c0Var;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> pollFirstEntry() {
            return h().pollLastEntry();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<Object, Object> pollLastEntry() {
            return h().pollFirstEntry();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Object, Object> subMap(Object obj, boolean z10, Object obj2, boolean z11) {
            return h().subMap(obj2, z11, obj, z10).descendingMap();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Object, Object> tailMap(Object obj, boolean z10) {
            return h().headMap(obj, z10).descendingMap();
        }

        @Override // com.google.common.collect.m3
        public String toString() {
            return standardToString();
        }

        @Override // com.google.common.collect.h3, java.util.Map, com.google.common.collect.k
        public Collection<Object> values() {
            return new m0(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        /* JADX INFO: renamed from: delegate */
        public final Map d() {
            return h();
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap<Object, Object> headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap<Object, Object> subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap<Object, Object> tailMap(Object obj) {
            return tailMap(obj, true);
        }
    }

    static abstract class q extends Sets.i {
        q() {
        }

        abstract Map c();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            c().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object objG = Maps.G(c(), key);
            if (Objects.equal(objG, entry.getValue())) {
                return objG != null || c().containsKey(key);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return c().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (contains(obj) && (obj instanceof Map.Entry)) {
                return c().keySet().remove(((Map.Entry) obj).getKey());
            }
            return false;
        }

        @Override // com.google.common.collect.Sets.i, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            try {
                return super.removeAll((Collection) Preconditions.checkNotNull(collection));
            } catch (UnsupportedOperationException unused) {
                return Sets.e(this, collection.iterator());
            }
        }

        @Override // com.google.common.collect.Sets.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            try {
                return super.retainAll((Collection) Preconditions.checkNotNull(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetNewHashSetWithExpectedSize = Sets.newHashSetWithExpectedSize(collection.size());
                for (Object obj : collection) {
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        hashSetNewHashSetWithExpectedSize.add(((Map.Entry) obj).getKey());
                    }
                }
                return c().keySet().retainAll(hashSetNewHashSetWithExpectedSize);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return c().size();
        }
    }

    public interface r {
        Object transformEntry(Object obj, Object obj2);
    }

    static final class s extends t implements com.google.common.collect.k {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final com.google.common.collect.k f26904h;

        class a implements com.google.common.base.i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.google.common.base.i f26905a;

            a(com.google.common.base.i iVar) {
                this.f26905a = iVar;
            }

            @Override // com.google.common.base.i
            public boolean apply(Map.Entry<Object, Object> entry) {
                return this.f26905a.apply(Maps.immutableEntry(entry.getValue(), entry.getKey()));
            }
        }

        s(com.google.common.collect.k kVar, com.google.common.base.i iVar) {
            super(kVar, iVar);
            this.f26904h = new s(kVar.inverse(), e(iVar), this);
        }

        private static com.google.common.base.i e(com.google.common.base.i iVar) {
            return new a(iVar);
        }

        com.google.common.collect.k f() {
            return (com.google.common.collect.k) this.f26892e;
        }

        @Override // com.google.common.collect.k
        public Object forcePut(Object obj, Object obj2) {
            Preconditions.checkArgument(b(obj, obj2));
            return f().forcePut(obj, obj2);
        }

        @Override // com.google.common.collect.k
        public com.google.common.collect.k inverse() {
            return this.f26904h;
        }

        @Override // com.google.common.collect.Maps.n0, java.util.AbstractMap, java.util.Map
        public Set<Object> values() {
            return this.f26904h.keySet();
        }

        private s(com.google.common.collect.k kVar, com.google.common.base.i iVar, com.google.common.collect.k kVar2) {
            super(kVar, iVar);
            this.f26904h = kVar2;
        }
    }

    static class t extends n {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Set f26906g;

        private class a extends o3 {

            /* JADX INFO: renamed from: com.google.common.collect.Maps$t$a$a, reason: collision with other inner class name */
            class C0342a extends w5 {

                /* JADX INFO: renamed from: com.google.common.collect.Maps$t$a$a$a, reason: collision with other inner class name */
                class C0343a extends i3 {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ Map.Entry f26909a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ C0342a f26910b;

                    C0343a(C0342a c0342a, Map.Entry entry) {
                        this.f26909a = entry;
                        this.f26910b = c0342a;
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.common.collect.m3
                    public Map.Entry d() {
                        return this.f26909a;
                    }

                    @Override // com.google.common.collect.i3, java.util.Map.Entry
                    public Object setValue(Object obj) {
                        Preconditions.checkArgument(t.this.b(getKey(), obj));
                        return super.setValue(obj);
                    }
                }

                C0342a(Iterator it) {
                    super(it);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // com.google.common.collect.w5
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Map.Entry a(Map.Entry entry) {
                    return new C0343a(this, entry);
                }
            }

            private a() {
            }

            @Override // com.google.common.collect.d3, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<Object, Object>> iterator() {
                return new C0342a(t.this.f26906g.iterator());
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.m3
            /* JADX INFO: renamed from: j */
            public Set d() {
                return t.this.f26906g;
            }

            /* synthetic */ a(t tVar, e eVar) {
                this();
            }
        }

        class b extends z {
            b() {
                super(t.this);
            }

            @Override // com.google.common.collect.Maps.z, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!t.this.containsKey(obj)) {
                    return false;
                }
                t.this.f26892e.remove(obj);
                return true;
            }

            @Override // com.google.common.collect.Sets.i, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> collection) {
                t tVar = t.this;
                return t.c(tVar.f26892e, tVar.f26893f, collection);
            }

            @Override // com.google.common.collect.Sets.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                t tVar = t.this;
                return t.d(tVar.f26892e, tVar.f26893f, collection);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray() {
                return Lists.newArrayList(iterator()).toArray();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public <T> T[] toArray(T[] tArr) {
                return (T[]) Lists.newArrayList(iterator()).toArray(tArr);
            }
        }

        t(Map map, com.google.common.base.i iVar) {
            super(map, iVar);
            this.f26906g = Sets.filter(map.entrySet(), this.f26893f);
        }

        static boolean c(Map map, com.google.common.base.i iVar, Collection collection) {
            Iterator it = map.entrySet().iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (iVar.apply(entry) && collection.contains(entry.getKey())) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        static boolean d(Map map, com.google.common.base.i iVar, Collection collection) {
            Iterator it = map.entrySet().iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (iVar.apply(entry) && !collection.contains(entry.getKey())) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // com.google.common.collect.Maps.n0
        protected Set createEntrySet() {
            return new a(this, null);
        }

        @Override // com.google.common.collect.Maps.n0
        Set createKeySet() {
            return new b();
        }
    }

    private static class u extends com.google.common.collect.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final NavigableMap f26912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.common.base.i f26913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f26914c;

        class a extends c0 {
            a(NavigableMap navigableMap) {
                super(navigableMap);
            }

            @Override // com.google.common.collect.Sets.i, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> collection) {
                return t.c(u.this.f26912a, u.this.f26913b, collection);
            }

            @Override // com.google.common.collect.Sets.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                return t.d(u.this.f26912a, u.this.f26913b, collection);
            }
        }

        u(NavigableMap navigableMap, com.google.common.base.i iVar) {
            this.f26912a = (NavigableMap) Preconditions.checkNotNull(navigableMap);
            this.f26913b = iVar;
            this.f26914c = new t(navigableMap, iVar);
        }

        @Override // com.google.common.collect.Maps.y
        Iterator a() {
            return Iterators.filter(this.f26912a.entrySet().iterator(), this.f26913b);
        }

        @Override // com.google.common.collect.e
        Iterator b() {
            return Iterators.filter(this.f26912a.descendingMap().entrySet().iterator(), this.f26913b);
        }

        @Override // com.google.common.collect.Maps.y, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f26914c.clear();
        }

        @Override // java.util.SortedMap
        public Comparator<Object> comparator() {
            return this.f26912a.comparator();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f26914c.containsKey(obj);
        }

        @Override // com.google.common.collect.e, java.util.NavigableMap
        public NavigableMap<Object, Object> descendingMap() {
            return Maps.filterEntries(this.f26912a.descendingMap(), this.f26913b);
        }

        @Override // com.google.common.collect.Maps.y, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<Map.Entry<Object, Object>> entrySet() {
            return this.f26914c.entrySet();
        }

        @Override // com.google.common.collect.e, java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            return this.f26914c.get(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Object, Object> headMap(Object obj, boolean z10) {
            return Maps.filterEntries(this.f26912a.headMap(obj, z10), this.f26913b);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return !Iterables.any(this.f26912a.entrySet(), this.f26913b);
        }

        @Override // com.google.common.collect.e, java.util.NavigableMap
        public NavigableSet<Object> navigableKeySet() {
            return new a(this);
        }

        @Override // com.google.common.collect.e, java.util.NavigableMap
        public Map.Entry<Object, Object> pollFirstEntry() {
            return (Map.Entry) Iterables.c(this.f26912a.entrySet(), this.f26913b);
        }

        @Override // com.google.common.collect.e, java.util.NavigableMap
        public Map.Entry<Object, Object> pollLastEntry() {
            return (Map.Entry) Iterables.c(this.f26912a.descendingMap().entrySet(), this.f26913b);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            return this.f26914c.put(obj, obj2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void putAll(Map<Object, Object> map) {
            this.f26914c.putAll(map);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            return this.f26914c.remove(obj);
        }

        @Override // com.google.common.collect.Maps.y, java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f26914c.size();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Object, Object> subMap(Object obj, boolean z10, Object obj2, boolean z11) {
            return Maps.filterEntries(this.f26912a.subMap(obj, z10, obj2, z11), this.f26913b);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Object, Object> tailMap(Object obj, boolean z10) {
            return Maps.filterEntries(this.f26912a.tailMap(obj, z10), this.f26913b);
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Collection<Object> values() {
            return new x(this, this.f26912a, this.f26913b);
        }
    }

    private static class v extends t implements SortedMap {

        class a extends t.b implements SortedSet {
            a() {
                super();
            }

            @Override // java.util.SortedSet
            public Comparator<Object> comparator() {
                return v.this.f().comparator();
            }

            @Override // java.util.SortedSet
            public Object first() {
                return v.this.firstKey();
            }

            @Override // java.util.SortedSet
            public SortedSet<Object> headSet(Object obj) {
                return (SortedSet) v.this.headMap(obj).keySet();
            }

            @Override // java.util.SortedSet
            public Object last() {
                return v.this.lastKey();
            }

            @Override // java.util.SortedSet
            public SortedSet<Object> subSet(Object obj, Object obj2) {
                return (SortedSet) v.this.subMap(obj, obj2).keySet();
            }

            @Override // java.util.SortedSet
            public SortedSet<Object> tailSet(Object obj) {
                return (SortedSet) v.this.tailMap(obj).keySet();
            }
        }

        v(SortedMap sortedMap, com.google.common.base.i iVar) {
            super(sortedMap, iVar);
        }

        @Override // java.util.SortedMap
        public Comparator<Object> comparator() {
            return f().comparator();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Maps.t, com.google.common.collect.Maps.n0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public SortedSet createKeySet() {
            return new a();
        }

        SortedMap f() {
            return (SortedMap) this.f26892e;
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return keySet().iterator().next();
        }

        @Override // java.util.SortedMap
        public SortedMap<Object, Object> headMap(Object obj) {
            return new v(f().headMap(obj), this.f26893f);
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            SortedMap sortedMapF = f();
            while (true) {
                Object objLastKey = sortedMapF.lastKey();
                if (b(objLastKey, r4.a(this.f26892e.get(objLastKey)))) {
                    return objLastKey;
                }
                sortedMapF = f().headMap(objLastKey);
            }
        }

        @Override // java.util.SortedMap
        public SortedMap<Object, Object> subMap(Object obj, Object obj2) {
            return new v(f().subMap(obj, obj2), this.f26893f);
        }

        @Override // java.util.SortedMap
        public SortedMap<Object, Object> tailMap(Object obj) {
            return new v(f().tailMap(obj), this.f26893f);
        }

        @Override // com.google.common.collect.Maps.n0, java.util.AbstractMap, java.util.Map
        public SortedSet<Object> keySet() {
            return (SortedSet) super.keySet();
        }
    }

    private static class w extends n {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final com.google.common.base.i f26917g;

        w(Map map, com.google.common.base.i iVar, com.google.common.base.i iVar2) {
            super(map, iVar2);
            this.f26917g = iVar;
        }

        @Override // com.google.common.collect.Maps.n, java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f26892e.containsKey(obj) && this.f26917g.apply(obj);
        }

        @Override // com.google.common.collect.Maps.n0
        protected Set createEntrySet() {
            return Sets.filter(this.f26892e.entrySet(), this.f26893f);
        }

        @Override // com.google.common.collect.Maps.n0
        Set createKeySet() {
            return Sets.filter(this.f26892e.keySet(), this.f26917g);
        }
    }

    private static final class x extends m0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map f26918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final com.google.common.base.i f26919c;

        x(Map map, Map map2, com.google.common.base.i iVar) {
            super(map);
            this.f26918b = map2;
            this.f26919c = iVar;
        }

        @Override // com.google.common.collect.Maps.m0, java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            Iterator it = this.f26918b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (this.f26919c.apply(entry) && Objects.equal(entry.getValue(), obj)) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.Maps.m0, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            Iterator it = this.f26918b.entrySet().iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (this.f26919c.apply(entry) && collection.contains(entry.getValue())) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // com.google.common.collect.Maps.m0, java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            Iterator it = this.f26918b.entrySet().iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (this.f26919c.apply(entry) && !collection.contains(entry.getValue())) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return Lists.newArrayList(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) Lists.newArrayList(iterator()).toArray(tArr);
        }
    }

    static abstract class y extends AbstractMap {

        class a extends q {
            a() {
            }

            @Override // com.google.common.collect.Maps.q
            Map c() {
                return y.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<Object, Object>> iterator() {
                return y.this.a();
            }
        }

        y() {
        }

        abstract Iterator a();

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            Iterators.b(a());
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<Map.Entry<Object, Object>> entrySet() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public abstract int size();
    }

    static class z extends Sets.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map f26921a;

        z(Map map) {
            this.f26921a = (Map) Preconditions.checkNotNull(map);
        }

        /* JADX INFO: renamed from: c */
        Map d() {
            return this.f26921a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            d().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return d().containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return d().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Object> iterator() {
            return Maps.w(d().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!contains(obj)) {
                return false;
            }
            d().remove(obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return d().size();
        }
    }

    static void A(Map map, Map map2) {
        for (Map.Entry entry : map2.entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
    }

    static boolean B(Collection collection, Object obj) {
        if (obj instanceof Map.Entry) {
            return collection.remove(L((Map.Entry) obj));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static NavigableSet C(NavigableSet navigableSet) {
        return new j(navigableSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Set D(Set set) {
        return new h(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SortedSet E(SortedSet sortedSet) {
        return new i(sortedSet);
    }

    static boolean F(Map map, Object obj) {
        Preconditions.checkNotNull(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    static Object G(Map map, Object obj) {
        Preconditions.checkNotNull(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    static Object H(Map map, Object obj) {
        Preconditions.checkNotNull(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    static String I(Map map) {
        StringBuilder sbE = Collections2.e(map.size());
        sbE.append('{');
        boolean z10 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z10) {
                sbE.append(", ");
            }
            sbE.append(entry.getKey());
            sbE.append(D5.T);
            sbE.append(entry.getValue());
            z10 = false;
        }
        sbE.append('}');
        return sbE.toString();
    }

    static Map.Entry J(r rVar, Map.Entry entry) {
        Preconditions.checkNotNull(rVar);
        Preconditions.checkNotNull(entry);
        return new c(entry, rVar);
    }

    private static ImmutableMap K(Iterator it, com.google.common.base.d dVar, ImmutableMap.b bVar) {
        Preconditions.checkNotNull(dVar);
        while (it.hasNext()) {
            Object next = it.next();
            bVar.put(dVar.apply(next), next);
        }
        try {
            return bVar.buildOrThrow();
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException(e10.getMessage() + ". To index multiple values under a key, use Multimaps.index.");
        }
    }

    static Map.Entry L(Map.Entry entry) {
        Preconditions.checkNotNull(entry);
        return new k(entry);
    }

    static z5 M(Iterator it) {
        return new l(it);
    }

    static Set N(Set set) {
        return new k0(Collections.unmodifiableSet(set));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map O(Map map) {
        return map instanceof SortedMap ? Collections.unmodifiableSortedMap((SortedMap) map) : Collections.unmodifiableMap(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map.Entry P(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return L(entry);
    }

    static com.google.common.base.d Q() {
        return EntryFunction.VALUE;
    }

    static Iterator R(Iterator it) {
        return new f(it);
    }

    static Object S(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    static com.google.common.base.i T(com.google.common.base.i iVar) {
        return Predicates.compose(iVar, Q());
    }

    public static <A, B> Converter<A, B> asConverter(com.google.common.collect.k kVar) {
        return new BiMapConverter(kVar);
    }

    public static <K, V> Map<K, V> asMap(Set<K> set, com.google.common.base.d dVar) {
        return new o(set, dVar);
    }

    public static <K, V> f4 difference(Map<? extends K, ? extends V> map, Map<? extends K, ? extends V> map2) {
        return map instanceof SortedMap ? difference((SortedMap) map, (Map) map2) : difference(map, map2, Equivalence.equals());
    }

    static com.google.common.base.d f(r rVar) {
        Preconditions.checkNotNull(rVar);
        return new d(rVar);
    }

    public static <K, V> Map<K, V> filterEntries(Map<K, V> map, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(iVar);
        return map instanceof n ? r((n) map, iVar) : new t((Map) Preconditions.checkNotNull(map), iVar);
    }

    public static <K, V> Map<K, V> filterKeys(Map<K, V> map, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(iVar);
        com.google.common.base.i iVarY = y(iVar);
        return map instanceof n ? r((n) map, iVarY) : new w((Map) Preconditions.checkNotNull(map), iVar, iVarY);
    }

    public static <K, V> Map<K, V> filterValues(Map<K, V> map, com.google.common.base.i iVar) {
        return filterEntries(map, T(iVar));
    }

    public static ImmutableMap<String, String> fromProperties(Properties properties) {
        ImmutableMap.b bVarBuilder = ImmutableMap.builder();
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        while (enumerationPropertyNames.hasMoreElements()) {
            Object objNextElement = enumerationPropertyNames.nextElement();
            java.util.Objects.requireNonNull(objNextElement);
            String str = (String) objNextElement;
            String property = properties.getProperty(str);
            java.util.Objects.requireNonNull(property);
            bVarBuilder.put(str, property);
        }
        return bVarBuilder.buildOrThrow();
    }

    static com.google.common.base.d g(r rVar) {
        Preconditions.checkNotNull(rVar);
        return new b(rVar);
    }

    static r h(com.google.common.base.d dVar) {
        Preconditions.checkNotNull(dVar);
        return new m(dVar);
    }

    static Iterator i(Set set, com.google.common.base.d dVar) {
        return new g(set.iterator(), dVar);
    }

    public static <K, V> Map.Entry<K, V> immutableEntry(K k10, V v10) {
        return new ImmutableEntry(k10, v10);
    }

    public static <K extends Enum<K>, V> ImmutableMap<K, V> immutableEnumMap(Map<K, ? extends V> map) {
        if (map instanceof ImmutableEnumMap) {
            return (ImmutableEnumMap) map;
        }
        Iterator<Map.Entry<K, ? extends V>> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return ImmutableMap.of();
        }
        Map.Entry<K, ? extends V> next = it.next();
        K key = next.getKey();
        V value = next.getValue();
        l2.a(key, value);
        EnumMap enumMap = new EnumMap(Collections.singletonMap(key, value));
        while (it.hasNext()) {
            Map.Entry<K, ? extends V> next2 = it.next();
            K key2 = next2.getKey();
            V value2 = next2.getValue();
            l2.a(key2, value2);
            enumMap.put((Enum) key2, (Object) value2);
        }
        return ImmutableEnumMap.n(enumMap);
    }

    static com.google.common.base.d j(r rVar, Object obj) {
        Preconditions.checkNotNull(rVar);
        return new a(rVar, obj);
    }

    static int k(int i10) {
        if (i10 < 3) {
            l2.b(i10, "expectedSize");
            return i10 + 1;
        }
        if (i10 < 1073741824) {
            return (int) Math.ceil(((double) i10) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    static boolean l(Collection collection, Object obj) {
        if (obj instanceof Map.Entry) {
            return collection.contains(L((Map.Entry) obj));
        }
        return false;
    }

    static boolean m(Map map, Object obj) {
        return Iterators.contains(w(map.entrySet().iterator()), obj);
    }

    static boolean n(Map map, Object obj) {
        return Iterators.contains(R(map.entrySet().iterator()), obj);
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentMap() {
        return new ConcurrentHashMap();
    }

    public static <K extends Enum<K>, V> EnumMap<K, V> newEnumMap(Class<K> cls) {
        return new EnumMap<>((Class) Preconditions.checkNotNull(cls));
    }

    public static <K, V> HashMap<K, V> newHashMap() {
        return new HashMap<>();
    }

    public static <K, V> HashMap<K, V> newHashMapWithExpectedSize(int i10) {
        return new HashMap<>(k(i10));
    }

    public static <K, V> IdentityHashMap<K, V> newIdentityHashMap() {
        return new IdentityHashMap<>();
    }

    public static <K, V> LinkedHashMap<K, V> newLinkedHashMap() {
        return new LinkedHashMap<>();
    }

    public static <K, V> LinkedHashMap<K, V> newLinkedHashMapWithExpectedSize(int i10) {
        return new LinkedHashMap<>(k(i10));
    }

    public static <K extends Comparable, V> TreeMap<K, V> newTreeMap() {
        return new TreeMap<>();
    }

    private static void o(Map map, Map map2, Equivalence equivalence, Map map3, Map map4, Map map5, Map map6) {
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (map2.containsKey(key)) {
                Object objA = r4.a(map4.remove(key));
                if (equivalence.equivalent(value, objA)) {
                    map5.put(key, value);
                } else {
                    map6.put(key, l0.a(value, objA));
                }
            } else {
                map3.put(key, value);
            }
        }
    }

    static boolean p(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    private static com.google.common.collect.k q(s sVar, com.google.common.base.i iVar) {
        return new s(sVar.f(), Predicates.and(sVar.f26893f, iVar));
    }

    private static Map r(n nVar, com.google.common.base.i iVar) {
        return new t(nVar.f26892e, Predicates.and(nVar.f26893f, iVar));
    }

    private static NavigableMap s(u uVar, com.google.common.base.i iVar) {
        return new u(uVar.f26912a, Predicates.and(uVar.f26913b, iVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <K extends Comparable<? super K>, V> NavigableMap<K, V> subMap(NavigableMap<K, V> navigableMap, Range<K> range) {
        if (navigableMap.comparator() != null && navigableMap.comparator() != Ordering.natural() && range.hasLowerBound() && range.hasUpperBound()) {
            Preconditions.checkArgument(navigableMap.comparator().compare(range.lowerEndpoint(), range.upperEndpoint()) <= 0, "map is using a custom comparator which is inconsistent with the natural ordering.");
        }
        if (range.hasLowerBound() && range.hasUpperBound()) {
            Comparable comparableLowerEndpoint = range.lowerEndpoint();
            BoundType boundTypeLowerBoundType = range.lowerBoundType();
            BoundType boundType = BoundType.CLOSED;
            return navigableMap.subMap(comparableLowerEndpoint, boundTypeLowerBoundType == boundType, range.upperEndpoint(), range.upperBoundType() == boundType);
        }
        if (range.hasLowerBound()) {
            return navigableMap.tailMap(range.lowerEndpoint(), range.lowerBoundType() == BoundType.CLOSED);
        }
        if (range.hasUpperBound()) {
            return navigableMap.headMap(range.upperEndpoint(), range.upperBoundType() == BoundType.CLOSED);
        }
        return (NavigableMap) Preconditions.checkNotNull(navigableMap);
    }

    public static <K, V> com.google.common.collect.k synchronizedBiMap(com.google.common.collect.k kVar) {
        return Synchronized.g(kVar, null);
    }

    public static <K, V> NavigableMap<K, V> synchronizedNavigableMap(NavigableMap<K, V> navigableMap) {
        return Synchronized.o(navigableMap);
    }

    private static SortedMap t(v vVar, com.google.common.base.i iVar) {
        return new v(vVar.f(), Predicates.and(vVar.f26893f, iVar));
    }

    public static <T, K extends Enum<K>, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableEnumMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return j2.j0(function, function2);
    }

    public static <K, V> ImmutableMap<K, V> toMap(Iterable<K> iterable, com.google.common.base.d dVar) {
        return toMap(iterable.iterator(), dVar);
    }

    public static <K, V1, V2> Map<K, V2> transformEntries(Map<K, V1> map, r rVar) {
        return new g0(map, rVar);
    }

    public static <K, V1, V2> Map<K, V2> transformValues(Map<K, V1> map, com.google.common.base.d dVar) {
        return transformEntries(map, h(dVar));
    }

    static ImmutableMap u(Collection collection) {
        ImmutableMap.b bVar = new ImmutableMap.b(collection.size());
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            bVar.put(it.next(), Integer.valueOf(i10));
            i10++;
        }
        return bVar.buildOrThrow();
    }

    public static <K, V> ImmutableMap<K, V> uniqueIndex(Iterable<V> iterable, com.google.common.base.d dVar) {
        return iterable instanceof Collection ? K(iterable.iterator(), dVar, ImmutableMap.builderWithExpectedSize(((Collection) iterable).size())) : uniqueIndex(iterable.iterator(), dVar);
    }

    public static <K, V> com.google.common.collect.k unmodifiableBiMap(com.google.common.collect.k kVar) {
        return new UnmodifiableBiMap(kVar, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <K, V> NavigableMap<K, V> unmodifiableNavigableMap(NavigableMap<K, ? extends V> navigableMap) {
        Preconditions.checkNotNull(navigableMap);
        return navigableMap instanceof UnmodifiableNavigableMap ? navigableMap : new UnmodifiableNavigableMap(navigableMap);
    }

    static com.google.common.base.d v() {
        return EntryFunction.KEY;
    }

    static Iterator w(Iterator it) {
        return new e(it);
    }

    static Object x(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    static com.google.common.base.i y(com.google.common.base.i iVar) {
        return Predicates.compose(iVar, v());
    }

    static Comparator z(Comparator comparator) {
        return comparator != null ? comparator : Ordering.natural();
    }

    public static <K, V> SortedMap<K, V> asMap(SortedSet<K> sortedSet, com.google.common.base.d dVar) {
        return new d0(sortedSet, dVar);
    }

    public static <K, V> SortedMap<K, V> filterValues(SortedMap<K, V> sortedMap, com.google.common.base.i iVar) {
        return filterEntries((SortedMap) sortedMap, T(iVar));
    }

    public static <K extends Enum<K>, V> EnumMap<K, V> newEnumMap(Map<K, ? extends V> map) {
        return new EnumMap<>(map);
    }

    public static <K, V> HashMap<K, V> newHashMap(Map<? extends K, ? extends V> map) {
        return new HashMap<>(map);
    }

    public static <K, V> LinkedHashMap<K, V> newLinkedHashMap(Map<? extends K, ? extends V> map) {
        return new LinkedHashMap<>(map);
    }

    public static <K, V> TreeMap<K, V> newTreeMap(SortedMap<K, ? extends V> sortedMap) {
        return new TreeMap<>((SortedMap) sortedMap);
    }

    public static <T, K extends Enum<K>, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableEnumMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        return j2.k0(function, function2, binaryOperator);
    }

    public static <K, V> ImmutableMap<K, V> toMap(Iterator<K> it, com.google.common.base.d dVar) {
        Preconditions.checkNotNull(dVar);
        ImmutableMap.b bVarBuilder = ImmutableMap.builder();
        while (it.hasNext()) {
            K next = it.next();
            bVarBuilder.put(next, dVar.apply(next));
        }
        return (ImmutableMap<K, V>) bVarBuilder.buildKeepingLast();
    }

    public static <K, V1, V2> SortedMap<K, V2> transformEntries(SortedMap<K, V1> sortedMap, r rVar) {
        return new i0(sortedMap, rVar);
    }

    public static <K, V1, V2> SortedMap<K, V2> transformValues(SortedMap<K, V1> sortedMap, com.google.common.base.d dVar) {
        return transformEntries((SortedMap) sortedMap, h(dVar));
    }

    public static <K, V> NavigableMap<K, V> asMap(NavigableSet<K> navigableSet, com.google.common.base.d dVar) {
        return new b0(navigableSet, dVar);
    }

    public static <K, V> NavigableMap<K, V> filterValues(NavigableMap<K, V> navigableMap, com.google.common.base.i iVar) {
        return filterEntries((NavigableMap) navigableMap, T(iVar));
    }

    public static <C, K extends C, V> TreeMap<K, V> newTreeMap(Comparator<C> comparator) {
        return new TreeMap<>(comparator);
    }

    public static <K, V1, V2> NavigableMap<K, V2> transformEntries(NavigableMap<K, V1> navigableMap, r rVar) {
        return new h0(navigableMap, rVar);
    }

    public static <K, V1, V2> NavigableMap<K, V2> transformValues(NavigableMap<K, V1> navigableMap, com.google.common.base.d dVar) {
        return transformEntries((NavigableMap) navigableMap, h(dVar));
    }

    public static <K, V> com.google.common.collect.k filterValues(com.google.common.collect.k kVar, com.google.common.base.i iVar) {
        return filterEntries(kVar, T(iVar));
    }

    public static <K, V> f4 difference(Map<? extends K, ? extends V> map, Map<? extends K, ? extends V> map2, Equivalence<? super V> equivalence) {
        Preconditions.checkNotNull(equivalence);
        LinkedHashMap linkedHashMapNewLinkedHashMap = newLinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
        LinkedHashMap linkedHashMapNewLinkedHashMap2 = newLinkedHashMap();
        LinkedHashMap linkedHashMapNewLinkedHashMap3 = newLinkedHashMap();
        o(map, map2, equivalence, linkedHashMapNewLinkedHashMap, linkedHashMap, linkedHashMapNewLinkedHashMap2, linkedHashMapNewLinkedHashMap3);
        return new a0(linkedHashMapNewLinkedHashMap, linkedHashMap, linkedHashMapNewLinkedHashMap2, linkedHashMapNewLinkedHashMap3);
    }

    public static <K, V> SortedMap<K, V> filterEntries(SortedMap<K, V> sortedMap, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(iVar);
        if (sortedMap instanceof v) {
            return t((v) sortedMap, iVar);
        }
        return new v((SortedMap) Preconditions.checkNotNull(sortedMap), iVar);
    }

    public static <K, V> SortedMap<K, V> filterKeys(SortedMap<K, V> sortedMap, com.google.common.base.i iVar) {
        return filterEntries((SortedMap) sortedMap, y(iVar));
    }

    public static <K, V> ImmutableMap<K, V> uniqueIndex(Iterator<V> it, com.google.common.base.d dVar) {
        return K(it, dVar, ImmutableMap.builder());
    }

    public static <K, V> NavigableMap<K, V> filterKeys(NavigableMap<K, V> navigableMap, com.google.common.base.i iVar) {
        return filterEntries((NavigableMap) navigableMap, y(iVar));
    }

    public static <K, V> com.google.common.collect.k filterKeys(com.google.common.collect.k kVar, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(iVar);
        return filterEntries(kVar, y(iVar));
    }

    public static <K, V> NavigableMap<K, V> filterEntries(NavigableMap<K, V> navigableMap, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(iVar);
        if (navigableMap instanceof u) {
            return s((u) navigableMap, iVar);
        }
        return new u((NavigableMap) Preconditions.checkNotNull(navigableMap), iVar);
    }

    public static <K, V> d5 difference(SortedMap<K, ? extends V> sortedMap, Map<? extends K, ? extends V> map) {
        Preconditions.checkNotNull(sortedMap);
        Preconditions.checkNotNull(map);
        Comparator comparatorZ = z(sortedMap.comparator());
        TreeMap treeMapNewTreeMap = newTreeMap(comparatorZ);
        TreeMap treeMapNewTreeMap2 = newTreeMap(comparatorZ);
        treeMapNewTreeMap2.putAll(map);
        TreeMap treeMapNewTreeMap3 = newTreeMap(comparatorZ);
        TreeMap treeMapNewTreeMap4 = newTreeMap(comparatorZ);
        o(sortedMap, map, Equivalence.equals(), treeMapNewTreeMap, treeMapNewTreeMap2, treeMapNewTreeMap3, treeMapNewTreeMap4);
        return new f0(treeMapNewTreeMap, treeMapNewTreeMap2, treeMapNewTreeMap3, treeMapNewTreeMap4);
    }

    public static <K, V> com.google.common.collect.k filterEntries(com.google.common.collect.k kVar, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(kVar);
        Preconditions.checkNotNull(iVar);
        if (kVar instanceof s) {
            return q((s) kVar, iVar);
        }
        return new s(kVar, iVar);
    }
}
