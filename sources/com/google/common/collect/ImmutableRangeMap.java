package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SortedLists;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public class ImmutableRangeMap<K extends Comparable<?>, V> implements w4, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ImmutableRangeMap f26643c = new ImmutableRangeMap(ImmutableList.of(), ImmutableList.of());
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient ImmutableList f26644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient ImmutableList f26645b;

    private static class SerializedForm<K extends Comparable<?>, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final ImmutableMap<Range<K>, V> mapOfRanges;

        SerializedForm(ImmutableMap immutableMap) {
            this.mapOfRanges = immutableMap;
        }

        Object d() {
            a aVar = new a();
            z5 it = this.mapOfRanges.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                aVar.put((Range) entry.getKey(), entry.getValue());
            }
            return aVar.build();
        }

        Object readResolve() {
            return this.mapOfRanges.isEmpty() ? ImmutableRangeMap.of() : d();
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f26646a = Lists.newArrayList();

        a a(a aVar) {
            this.f26646a.addAll(aVar.f26646a);
            return this;
        }

        public ImmutableRangeMap<Comparable<?>, Object> build() {
            Collections.sort(this.f26646a, Range.g().d());
            ImmutableList.a aVar = new ImmutableList.a(this.f26646a.size());
            ImmutableList.a aVar2 = new ImmutableList.a(this.f26646a.size());
            for (int i10 = 0; i10 < this.f26646a.size(); i10++) {
                Range range = (Range) ((Map.Entry) this.f26646a.get(i10)).getKey();
                if (i10 > 0) {
                    Range range2 = (Range) ((Map.Entry) this.f26646a.get(i10 - 1)).getKey();
                    if (range.isConnected(range2) && !range.intersection(range2).isEmpty()) {
                        throw new IllegalArgumentException("Overlapping ranges: range " + range2 + " overlaps with entry " + range);
                    }
                }
                aVar.add((Object) range);
                aVar2.add(((Map.Entry) this.f26646a.get(i10)).getValue());
            }
            return new ImmutableRangeMap<>(aVar.build(), aVar2.build());
        }

        public a put(Range<Comparable<?>> range, Object obj) {
            Preconditions.checkNotNull(range);
            Preconditions.checkNotNull(obj);
            Preconditions.checkArgument(!range.isEmpty(), "Range must not be empty, but was %s", range);
            this.f26646a.add(Maps.immutableEntry(range, obj));
            return this;
        }

        public a putAll(w4 w4Var) {
            for (Map.Entry<Range<Comparable>, Object> entry : w4Var.asMapOfRanges().entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
            return this;
        }
    }

    ImmutableRangeMap(ImmutableList immutableList, ImmutableList immutableList2) {
        this.f26644a = immutableList;
        this.f26645b = immutableList2;
    }

    public static <K extends Comparable<?>, V> a builder() {
        return new a();
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> copyOf(w4 w4Var) {
        if (w4Var instanceof ImmutableRangeMap) {
            return (ImmutableRangeMap) w4Var;
        }
        Map<Range<Comparable>, Object> mapAsMapOfRanges = w4Var.asMapOfRanges();
        ImmutableList.a aVar = new ImmutableList.a(mapAsMapOfRanges.size());
        ImmutableList.a aVar2 = new ImmutableList.a(mapAsMapOfRanges.size());
        for (Map.Entry<Range<Comparable>, Object> entry : mapAsMapOfRanges.entrySet()) {
            aVar.add((Object) entry.getKey());
            aVar2.add(entry.getValue());
        }
        return new ImmutableRangeMap<>(aVar.build(), aVar2.build());
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> of() {
        return f26643c;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, K extends Comparable<? super K>, V> Collector<T, ?, ImmutableRangeMap<K, V>> toImmutableRangeMap(Function<? super T, Range<K>> function, Function<? super T, ? extends V> function2) {
        return j2.s0(function, function2);
    }

    @Override // com.google.common.collect.w4
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.w4
    public boolean equals(Object obj) {
        if (obj instanceof w4) {
            return asMapOfRanges().equals(((w4) obj).asMapOfRanges());
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.w4
    public V get(K k10) {
        int iBinarySearch = SortedLists.binarySearch(this.f26644a, new v3(), Cut.h(k10), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if (iBinarySearch != -1 && ((Range) this.f26644a.get(iBinarySearch)).contains(k10)) {
            return (V) this.f26645b.get(iBinarySearch);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.w4
    public Map.Entry<Range<K>, V> getEntry(K k10) {
        int iBinarySearch = SortedLists.binarySearch(this.f26644a, new v3(), Cut.h(k10), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if (iBinarySearch == -1) {
            return null;
        }
        Range range = (Range) this.f26644a.get(iBinarySearch);
        if (range.contains(k10)) {
            return Maps.immutableEntry(range, this.f26645b.get(iBinarySearch));
        }
        return null;
    }

    @Override // com.google.common.collect.w4
    public int hashCode() {
        return asMapOfRanges().hashCode();
    }

    @Override // com.google.common.collect.w4
    @Deprecated
    public final void put(Range<K> range, V v10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.w4
    @Deprecated
    public final void putAll(w4 w4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.w4
    @Deprecated
    public final void putCoalescing(Range<K> range, V v10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.w4
    @Deprecated
    public final void remove(Range<K> range) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.w4
    public Range<K> span() {
        if (this.f26644a.isEmpty()) {
            throw new NoSuchElementException();
        }
        return Range.b(((Range) this.f26644a.get(0)).lowerBound, ((Range) this.f26644a.get(r1.size() - 1)).upperBound);
    }

    @Override // com.google.common.collect.w4
    public String toString() {
        return asMapOfRanges().toString();
    }

    Object writeReplace() {
        return new SerializedForm(asMapOfRanges());
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> of(Range<K> range, V v10) {
        return new ImmutableRangeMap<>(ImmutableList.of(range), ImmutableList.of(v10));
    }

    @Override // com.google.common.collect.w4
    public ImmutableMap<Range<K>, V> asDescendingMapOfRanges() {
        return this.f26644a.isEmpty() ? ImmutableMap.of() : new ImmutableSortedMap(new RegularImmutableSortedSet(this.f26644a.reverse(), Range.g().reverse()), this.f26645b.reverse());
    }

    @Override // com.google.common.collect.w4
    public ImmutableMap<Range<K>, V> asMapOfRanges() {
        return this.f26644a.isEmpty() ? ImmutableMap.of() : new ImmutableSortedMap(new RegularImmutableSortedSet(this.f26644a, Range.g()), this.f26645b);
    }

    @Override // com.google.common.collect.w4
    public ImmutableRangeMap<K, V> subRangeMap(final Range<K> range) {
        if (((Range) Preconditions.checkNotNull(range)).isEmpty()) {
            return of();
        }
        if (this.f26644a.isEmpty() || range.encloses(span())) {
            return this;
        }
        ImmutableList immutableList = this.f26644a;
        u3 u3Var = new u3();
        Comparable comparable = range.lowerBound;
        SortedLists.KeyPresentBehavior keyPresentBehavior = SortedLists.KeyPresentBehavior.FIRST_AFTER;
        SortedLists.KeyAbsentBehavior keyAbsentBehavior = SortedLists.KeyAbsentBehavior.NEXT_HIGHER;
        final int iBinarySearch = SortedLists.binarySearch(immutableList, u3Var, comparable, keyPresentBehavior, keyAbsentBehavior);
        int iBinarySearch2 = SortedLists.binarySearch(this.f26644a, new v3(), range.upperBound, SortedLists.KeyPresentBehavior.ANY_PRESENT, keyAbsentBehavior);
        if (iBinarySearch >= iBinarySearch2) {
            return of();
        }
        final int i10 = iBinarySearch2 - iBinarySearch;
        return (ImmutableRangeMap<K, V>) new ImmutableRangeMap<K, V>(this, new ImmutableList<Range<K>>(this) { // from class: com.google.common.collect.ImmutableRangeMap.1
            final /* synthetic */ ImmutableRangeMap this$0;

            {
                this.this$0 = this;
            }

            @Override // com.google.common.collect.ImmutableCollection
            boolean isPartialView() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return i10;
            }

            @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
            Object writeReplace() {
                return super.writeReplace();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.List
            public Range<K> get(int i11) {
                Preconditions.checkElementIndex(i11, i10);
                return (i11 == 0 || i11 == i10 + (-1)) ? ((Range) this.this$0.f26644a.get(i11 + iBinarySearch)).intersection(range) : (Range) this.this$0.f26644a.get(i11 + iBinarySearch);
            }
        }, this.f26645b.subList(iBinarySearch, iBinarySearch2)) { // from class: com.google.common.collect.ImmutableRangeMap.2
            final /* synthetic */ ImmutableRangeMap this$0;

            {
                this.this$0 = this;
            }

            @Override // com.google.common.collect.ImmutableRangeMap, com.google.common.collect.w4
            public /* bridge */ /* synthetic */ Map asDescendingMapOfRanges() {
                return super.asDescendingMapOfRanges();
            }

            @Override // com.google.common.collect.ImmutableRangeMap, com.google.common.collect.w4
            public /* bridge */ /* synthetic */ Map asMapOfRanges() {
                return super.asMapOfRanges();
            }

            @Override // com.google.common.collect.ImmutableRangeMap
            Object writeReplace() {
                return super.writeReplace();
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
            @Override // com.google.common.collect.ImmutableRangeMap, com.google.common.collect.w4
            public ImmutableRangeMap<K, V> subRangeMap(Range<K> range2) {
                return range.isConnected(range2) ? this.subRangeMap((Range) range2.intersection(range)) : ImmutableRangeMap.of();
            }
        };
    }
}
