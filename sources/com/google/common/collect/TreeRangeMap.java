package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.Maps;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class TreeRangeMap<K extends Comparable, V> implements w4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w4 f27235b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NavigableMap f27236a = Maps.newTreeMap();

    class a implements w4 {
        a() {
        }

        @Override // com.google.common.collect.w4
        public Map<Range<Comparable<?>>, Object> asDescendingMapOfRanges() {
            return Collections.emptyMap();
        }

        @Override // com.google.common.collect.w4
        public Map<Range<Comparable<?>>, Object> asMapOfRanges() {
            return Collections.emptyMap();
        }

        @Override // com.google.common.collect.w4
        public void clear() {
        }

        @Override // com.google.common.collect.w4
        public Object get(Comparable<?> comparable) {
            return null;
        }

        @Override // com.google.common.collect.w4
        public Map.Entry<Range<Comparable<?>>, Object> getEntry(Comparable<?> comparable) {
            return null;
        }

        @Override // com.google.common.collect.w4
        public void put(Range<Comparable<?>> range, Object obj) {
            Preconditions.checkNotNull(range);
            throw new IllegalArgumentException("Cannot insert range " + range + " into an empty subRangeMap");
        }

        @Override // com.google.common.collect.w4
        public void putAll(w4 w4Var) {
            if (!w4Var.asMapOfRanges().isEmpty()) {
                throw new IllegalArgumentException("Cannot putAll(nonEmptyRangeMap) into an empty subRangeMap");
            }
        }

        @Override // com.google.common.collect.w4
        public void putCoalescing(Range<Comparable<?>> range, Object obj) {
            Preconditions.checkNotNull(range);
            throw new IllegalArgumentException("Cannot insert range " + range + " into an empty subRangeMap");
        }

        @Override // com.google.common.collect.w4
        public void remove(Range<Comparable<?>> range) {
            Preconditions.checkNotNull(range);
        }

        @Override // com.google.common.collect.w4
        public Range<Comparable<?>> span() {
            throw new NoSuchElementException();
        }

        @Override // com.google.common.collect.w4
        public w4 subRangeMap(Range<Comparable<?>> range) {
            Preconditions.checkNotNull(range);
            return this;
        }
    }

    private final class b extends Maps.y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterable f27237a;

        b(Iterable iterable) {
            this.f27237a = iterable;
        }

        @Override // com.google.common.collect.Maps.y
        Iterator a() {
            return this.f27237a.iterator();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            if (!(obj instanceof Range)) {
                return null;
            }
            Range range = (Range) obj;
            c cVar = (c) TreeRangeMap.this.f27236a.get(range.lowerBound);
            if (cVar == null || !cVar.getKey().equals(range)) {
                return null;
            }
            return (V) cVar.getValue();
        }

        @Override // com.google.common.collect.Maps.y, java.util.AbstractMap, java.util.Map
        public int size() {
            return TreeRangeMap.this.f27236a.size();
        }
    }

    private static final class c extends com.google.common.collect.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Range f27239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f27240b;

        c(Cut cut, Cut cut2, Object obj) {
            this(Range.b(cut, cut2), obj);
        }

        public boolean contains(Comparable comparable) {
            return this.f27239a.contains(comparable);
        }

        Cut d() {
            return this.f27239a.lowerBound;
        }

        Cut g() {
            return this.f27239a.upperBound;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public Object getValue() {
            return this.f27240b;
        }

        c(Range range, Object obj) {
            this.f27239a = range;
            this.f27240b = obj;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public Range<Comparable> getKey() {
            return this.f27239a;
        }
    }

    private class d implements w4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Range f27241a;

        class a extends b {

            /* JADX INFO: renamed from: com.google.common.collect.TreeRangeMap$d$a$a, reason: collision with other inner class name */
            class C0357a extends AbstractIterator {

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Iterator f27244c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ a f27245e;

                C0357a(a aVar, Iterator it) {
                    this.f27244c = it;
                    this.f27245e = aVar;
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public Map.Entry computeNext() {
                    if (!this.f27244c.hasNext()) {
                        return (Map.Entry) a();
                    }
                    c cVar = (c) this.f27244c.next();
                    return cVar.g().compareTo((Cut) d.this.f27241a.lowerBound) <= 0 ? (Map.Entry) a() : Maps.immutableEntry(cVar.getKey().intersection(d.this.f27241a), cVar.getValue());
                }
            }

            a() {
                super();
            }

            @Override // com.google.common.collect.TreeRangeMap.d.b
            Iterator b() {
                return d.this.f27241a.isEmpty() ? Iterators.e() : new C0357a(this, TreeRangeMap.this.f27236a.headMap(d.this.f27241a.upperBound, false).descendingMap().values().iterator());
            }
        }

        class b extends AbstractMap {

            class a extends Maps.z {
                a(Map map) {
                    super(map);
                }

                @Override // com.google.common.collect.Maps.z, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean remove(Object obj) {
                    return b.this.remove(obj) != null;
                }

                @Override // com.google.common.collect.Sets.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(Collection<?> collection) {
                    return b.this.c(Predicates.compose(Predicates.not(Predicates.in(collection)), Maps.v()));
                }
            }

            /* JADX INFO: renamed from: com.google.common.collect.TreeRangeMap$d$b$b, reason: collision with other inner class name */
            class C0358b extends Maps.q {
                C0358b() {
                }

                @Override // com.google.common.collect.Maps.q
                Map c() {
                    return b.this;
                }

                @Override // com.google.common.collect.Maps.q, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean isEmpty() {
                    return !iterator().hasNext();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator<Map.Entry<Range<K>, V>> iterator() {
                    return b.this.b();
                }

                @Override // com.google.common.collect.Maps.q, com.google.common.collect.Sets.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(Collection<?> collection) {
                    return b.this.c(Predicates.not(Predicates.in(collection)));
                }

                @Override // com.google.common.collect.Maps.q, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return Iterators.size(iterator());
                }
            }

            class c extends AbstractIterator {

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Iterator f27249c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ b f27250e;

                c(b bVar, Iterator it) {
                    this.f27249c = it;
                    this.f27250e = bVar;
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public Map.Entry computeNext() {
                    while (this.f27249c.hasNext()) {
                        c cVar = (c) this.f27249c.next();
                        if (cVar.d().compareTo((Cut) d.this.f27241a.upperBound) >= 0) {
                            return (Map.Entry) a();
                        }
                        if (cVar.g().compareTo((Cut) d.this.f27241a.lowerBound) > 0) {
                            return Maps.immutableEntry(cVar.getKey().intersection(d.this.f27241a), cVar.getValue());
                        }
                    }
                    return (Map.Entry) a();
                }
            }

            /* JADX INFO: renamed from: com.google.common.collect.TreeRangeMap$d$b$d, reason: collision with other inner class name */
            class C0359d extends Maps.m0 {
                C0359d(Map map) {
                    super(map);
                }

                @Override // com.google.common.collect.Maps.m0, java.util.AbstractCollection, java.util.Collection
                public boolean removeAll(Collection<?> collection) {
                    return b.this.c(Predicates.compose(Predicates.in(collection), Maps.Q()));
                }

                @Override // com.google.common.collect.Maps.m0, java.util.AbstractCollection, java.util.Collection
                public boolean retainAll(Collection<?> collection) {
                    return b.this.c(Predicates.compose(Predicates.not(Predicates.in(collection)), Maps.Q()));
                }
            }

            b() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean c(com.google.common.base.i iVar) {
                ArrayList arrayListNewArrayList = Lists.newArrayList();
                for (Map.Entry<Range<K>, V> entry : entrySet()) {
                    if (iVar.apply(entry)) {
                        arrayListNewArrayList.add(entry.getKey());
                    }
                }
                Iterator it = arrayListNewArrayList.iterator();
                while (it.hasNext()) {
                    TreeRangeMap.this.remove((Range) it.next());
                }
                return !arrayListNewArrayList.isEmpty();
            }

            Iterator b() {
                if (d.this.f27241a.isEmpty()) {
                    return Iterators.e();
                }
                return new c(this, TreeRangeMap.this.f27236a.tailMap((Cut) MoreObjects.firstNonNull((Cut) TreeRangeMap.this.f27236a.floorKey(d.this.f27241a.lowerBound), d.this.f27241a.lowerBound), true).values().iterator());
            }

            @Override // java.util.AbstractMap, java.util.Map
            public void clear() {
                d.this.clear();
            }

            @Override // java.util.AbstractMap, java.util.Map
            public boolean containsKey(Object obj) {
                return get(obj) != null;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Set<Map.Entry<Range<K>, V>> entrySet() {
                return new C0358b();
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.util.AbstractMap, java.util.Map
            public V get(Object obj) {
                c cVar;
                try {
                    if (obj instanceof Range) {
                        Range range = (Range) obj;
                        if (d.this.f27241a.encloses(range) && !range.isEmpty()) {
                            if (range.lowerBound.compareTo((Cut) d.this.f27241a.lowerBound) == 0) {
                                Map.Entry entryFloorEntry = TreeRangeMap.this.f27236a.floorEntry(range.lowerBound);
                                cVar = entryFloorEntry != null ? (c) entryFloorEntry.getValue() : null;
                            } else {
                                cVar = (c) TreeRangeMap.this.f27236a.get(range.lowerBound);
                            }
                            if (cVar != null && cVar.getKey().isConnected(d.this.f27241a) && cVar.getKey().intersection(d.this.f27241a).equals(range)) {
                                return (V) cVar.getValue();
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
                return null;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Set<Range<K>> keySet() {
                return new a(this);
            }

            @Override // java.util.AbstractMap, java.util.Map
            public V remove(Object obj) {
                V v10 = (V) get(obj);
                if (v10 == null) {
                    return null;
                }
                Objects.requireNonNull(obj);
                TreeRangeMap.this.remove((Range) obj);
                return v10;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Collection<V> values() {
                return new C0359d(this);
            }
        }

        d(Range range) {
            this.f27241a = range;
        }

        @Override // com.google.common.collect.w4
        public Map<Range<K>, V> asDescendingMapOfRanges() {
            return new a();
        }

        @Override // com.google.common.collect.w4
        public Map<Range<K>, V> asMapOfRanges() {
            return new b();
        }

        @Override // com.google.common.collect.w4
        public void clear() {
            TreeRangeMap.this.remove(this.f27241a);
        }

        @Override // com.google.common.collect.w4
        public boolean equals(Object obj) {
            if (obj instanceof w4) {
                return asMapOfRanges().equals(((w4) obj).asMapOfRanges());
            }
            return false;
        }

        @Override // com.google.common.collect.w4
        public V get(K k10) {
            if (this.f27241a.contains(k10)) {
                return (V) TreeRangeMap.this.get(k10);
            }
            return null;
        }

        @Override // com.google.common.collect.w4
        public Map.Entry<Range<K>, V> getEntry(K k10) {
            Map.Entry<Range<K>, V> entry;
            if (!this.f27241a.contains(k10) || (entry = TreeRangeMap.this.getEntry(k10)) == null) {
                return null;
            }
            return Maps.immutableEntry(entry.getKey().intersection(this.f27241a), entry.getValue());
        }

        @Override // com.google.common.collect.w4
        public int hashCode() {
            return asMapOfRanges().hashCode();
        }

        @Override // com.google.common.collect.w4
        public void put(Range<K> range, V v10) {
            Preconditions.checkArgument(this.f27241a.encloses(range), "Cannot put range %s into a subRangeMap(%s)", range, this.f27241a);
            TreeRangeMap.this.put(range, v10);
        }

        @Override // com.google.common.collect.w4
        public void putAll(w4 w4Var) {
            if (w4Var.asMapOfRanges().isEmpty()) {
                return;
            }
            Range<Comparable> rangeSpan = w4Var.span();
            Preconditions.checkArgument(this.f27241a.encloses(rangeSpan), "Cannot putAll rangeMap with span %s into a subRangeMap(%s)", rangeSpan, this.f27241a);
            TreeRangeMap.this.putAll(w4Var);
        }

        @Override // com.google.common.collect.w4
        public void putCoalescing(Range<K> range, V v10) {
            if (TreeRangeMap.this.f27236a.isEmpty() || !this.f27241a.encloses(range)) {
                put(range, v10);
            } else {
                put(TreeRangeMap.this.e(range, Preconditions.checkNotNull(v10)).intersection(this.f27241a), v10);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.w4
        public void remove(Range<K> range) {
            if (range.isConnected(this.f27241a)) {
                TreeRangeMap.this.remove(range.intersection(this.f27241a));
            }
        }

        @Override // com.google.common.collect.w4
        public Range<K> span() {
            Cut cut;
            Map.Entry entryFloorEntry = TreeRangeMap.this.f27236a.floorEntry(this.f27241a.lowerBound);
            if (entryFloorEntry == null || ((c) entryFloorEntry.getValue()).g().compareTo((Cut) this.f27241a.lowerBound) <= 0) {
                cut = (Cut) TreeRangeMap.this.f27236a.ceilingKey(this.f27241a.lowerBound);
                if (cut == null || cut.compareTo((Cut) this.f27241a.upperBound) >= 0) {
                    throw new NoSuchElementException();
                }
            } else {
                cut = this.f27241a.lowerBound;
            }
            Map.Entry entryLowerEntry = TreeRangeMap.this.f27236a.lowerEntry(this.f27241a.upperBound);
            if (entryLowerEntry != null) {
                return Range.b(cut, ((c) entryLowerEntry.getValue()).g().compareTo((Cut) this.f27241a.upperBound) >= 0 ? this.f27241a.upperBound : ((c) entryLowerEntry.getValue()).g());
            }
            throw new NoSuchElementException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.w4
        public w4 subRangeMap(Range<K> range) {
            return !range.isConnected(this.f27241a) ? TreeRangeMap.this.f() : TreeRangeMap.this.subRangeMap(range.intersection(this.f27241a));
        }

        @Override // com.google.common.collect.w4
        public String toString() {
            return asMapOfRanges().toString();
        }
    }

    private TreeRangeMap() {
    }

    public static <K extends Comparable, V> TreeRangeMap<K, V> create() {
        return new TreeRangeMap<>();
    }

    private static Range d(Range range, Object obj, Map.Entry entry) {
        return (entry != null && ((c) entry.getValue()).getKey().isConnected(range) && ((c) entry.getValue()).getValue().equals(obj)) ? range.span(((c) entry.getValue()).getKey()) : range;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Range e(Range range, Object obj) {
        return d(d(range, obj, this.f27236a.lowerEntry(range.lowerBound)), obj, this.f27236a.floorEntry(range.upperBound));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public w4 f() {
        return f27235b;
    }

    private void g(Cut cut, Cut cut2, Object obj) {
        this.f27236a.put(cut, new c(cut, cut2, obj));
    }

    @Override // com.google.common.collect.w4
    public Map<Range<K>, V> asDescendingMapOfRanges() {
        return new b(this.f27236a.descendingMap().values());
    }

    @Override // com.google.common.collect.w4
    public Map<Range<K>, V> asMapOfRanges() {
        return new b(this.f27236a.values());
    }

    @Override // com.google.common.collect.w4
    public void clear() {
        this.f27236a.clear();
    }

    @Override // com.google.common.collect.w4
    public boolean equals(Object obj) {
        if (obj instanceof w4) {
            return asMapOfRanges().equals(((w4) obj).asMapOfRanges());
        }
        return false;
    }

    @Override // com.google.common.collect.w4
    public V get(K k10) {
        Map.Entry<Range<K>, V> entry = getEntry(k10);
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    @Override // com.google.common.collect.w4
    public Map.Entry<Range<K>, V> getEntry(K k10) {
        Map.Entry entryFloorEntry = this.f27236a.floorEntry(Cut.h(k10));
        if (entryFloorEntry == null || !((c) entryFloorEntry.getValue()).contains(k10)) {
            return null;
        }
        return (Map.Entry) entryFloorEntry.getValue();
    }

    @Override // com.google.common.collect.w4
    public int hashCode() {
        return asMapOfRanges().hashCode();
    }

    @Override // com.google.common.collect.w4
    public void put(Range<K> range, V v10) {
        if (range.isEmpty()) {
            return;
        }
        Preconditions.checkNotNull(v10);
        remove(range);
        this.f27236a.put(range.lowerBound, new c(range, v10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.w4
    public void putAll(w4 w4Var) {
        for (Map.Entry<Range<Comparable>, Object> entry : w4Var.asMapOfRanges().entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.common.collect.w4
    public void putCoalescing(Range<K> range, V v10) {
        if (this.f27236a.isEmpty()) {
            put(range, v10);
        } else {
            put(e(range, Preconditions.checkNotNull(v10)), v10);
        }
    }

    @Override // com.google.common.collect.w4
    public void remove(Range<K> range) {
        if (range.isEmpty()) {
            return;
        }
        Map.Entry entryLowerEntry = this.f27236a.lowerEntry(range.lowerBound);
        if (entryLowerEntry != null) {
            c cVar = (c) entryLowerEntry.getValue();
            if (cVar.g().compareTo((Cut) range.lowerBound) > 0) {
                if (cVar.g().compareTo((Cut) range.upperBound) > 0) {
                    g(range.upperBound, cVar.g(), ((c) entryLowerEntry.getValue()).getValue());
                }
                g(cVar.d(), range.lowerBound, ((c) entryLowerEntry.getValue()).getValue());
            }
        }
        Map.Entry entryLowerEntry2 = this.f27236a.lowerEntry(range.upperBound);
        if (entryLowerEntry2 != null) {
            c cVar2 = (c) entryLowerEntry2.getValue();
            if (cVar2.g().compareTo((Cut) range.upperBound) > 0) {
                g(range.upperBound, cVar2.g(), ((c) entryLowerEntry2.getValue()).getValue());
            }
        }
        this.f27236a.subMap(range.lowerBound, range.upperBound).clear();
    }

    @Override // com.google.common.collect.w4
    public Range<K> span() {
        Map.Entry entryFirstEntry = this.f27236a.firstEntry();
        Map.Entry entryLastEntry = this.f27236a.lastEntry();
        if (entryFirstEntry == null || entryLastEntry == null) {
            throw new NoSuchElementException();
        }
        return Range.b(((c) entryFirstEntry.getValue()).getKey().lowerBound, ((c) entryLastEntry.getValue()).getKey().upperBound);
    }

    @Override // com.google.common.collect.w4
    public w4 subRangeMap(Range<K> range) {
        return range.equals(Range.all()) ? this : new d(range);
    }

    @Override // com.google.common.collect.w4
    public String toString() {
        return this.f27236a.values().toString();
    }
}
