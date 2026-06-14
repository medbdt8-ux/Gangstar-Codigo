package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SortedLists;
import com.google.common.primitives.Ints;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public final class ImmutableRangeSet<C extends Comparable> extends f implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ImmutableRangeSet f26647c = new ImmutableRangeSet(ImmutableList.of());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ImmutableRangeSet f26648e = new ImmutableRangeSet(ImmutableList.of(Range.all()));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient ImmutableList f26649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient ImmutableRangeSet f26650b;

    private final class AsSet extends ImmutableSortedSet<C> {
        private final DiscreteDomain<C> domain;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private transient Integer f26651f;

        class a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final Iterator f26652c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Iterator f26653e = Iterators.e();

            a() {
                this.f26652c = ImmutableRangeSet.this.f26649a.iterator();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Comparable computeNext() {
                while (!this.f26653e.hasNext()) {
                    if (!this.f26652c.hasNext()) {
                        return (Comparable) a();
                    }
                    this.f26653e = ContiguousSet.create((Range) this.f26652c.next(), AsSet.this.domain).iterator();
                }
                return (Comparable) this.f26653e.next();
            }
        }

        class b extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final Iterator f26655c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Iterator f26656e = Iterators.e();

            b() {
                this.f26655c = ImmutableRangeSet.this.f26649a.reverse().iterator();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Comparable computeNext() {
                while (!this.f26656e.hasNext()) {
                    if (!this.f26655c.hasNext()) {
                        return (Comparable) a();
                    }
                    this.f26656e = ContiguousSet.create((Range) this.f26655c.next(), AsSet.this.domain).descendingIterator();
                }
                return (Comparable) this.f26656e.next();
            }
        }

        AsSet(DiscreteDomain discreteDomain) {
            super(Ordering.natural());
            this.domain = discreteDomain;
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use SerializedForm");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ImmutableSortedSet
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedSet t(Comparable comparable, boolean z10, Comparable comparable2, boolean z11) {
            return (z10 || z11 || Range.a(comparable, comparable2) != 0) ? z(Range.range(comparable, BoundType.e(z10), comparable2, BoundType.e(z11))) : ImmutableSortedSet.of();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ImmutableSortedSet
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedSet u(Comparable comparable, boolean z10) {
            return z(Range.downTo(comparable, BoundType.e(z10)));
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                return ImmutableRangeSet.this.contains((Comparable) obj);
            } catch (ClassCastException unused) {
                return false;
            }
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return ImmutableRangeSet.this.f26649a.isPartialView();
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        ImmutableSortedSet q() {
            return new DescendingImmutableSortedSet(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Integer numValueOf = this.f26651f;
            if (numValueOf == null) {
                z5 it = ImmutableRangeSet.this.f26649a.iterator();
                long size = 0;
                while (it.hasNext()) {
                    size += (long) ContiguousSet.create((Range) it.next(), this.domain).size();
                    if (size >= 2147483647L) {
                        break;
                    }
                }
                numValueOf = Integer.valueOf(Ints.saturatedCast(size));
                this.f26651f = numValueOf;
            }
            return numValueOf.intValue();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return ImmutableRangeSet.this.f26649a.toString();
        }

        @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        Object writeReplace() {
            return new AsSetSerializedForm(ImmutableRangeSet.this.f26649a, this.domain);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ImmutableSortedSet
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedSet s(Comparable comparable, boolean z10) {
            return z(Range.upTo(comparable, BoundType.e(z10)));
        }

        ImmutableSortedSet z(Range range) {
            return ImmutableRangeSet.this.subRangeSet(range).asSet(this.domain);
        }

        @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
        public z5 descendingIterator() {
            return new b();
        }

        @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.c5
        public z5 iterator() {
            return new a();
        }
    }

    private static class AsSetSerializedForm<C extends Comparable> implements Serializable {
        private final DiscreteDomain<C> domain;
        private final ImmutableList<Range<C>> ranges;

        AsSetSerializedForm(ImmutableList immutableList, DiscreteDomain discreteDomain) {
            this.ranges = immutableList;
            this.domain = discreteDomain;
        }

        Object readResolve() {
            return new ImmutableRangeSet(this.ranges).asSet(this.domain);
        }
    }

    private final class ComplementRanges extends ImmutableList<Range<C>> {
        private final boolean positiveBoundedAbove;
        private final boolean positiveBoundedBelow;
        private final int size;

        /* JADX WARN: Multi-variable type inference failed */
        ComplementRanges() {
            boolean zHasLowerBound = ((Range) ImmutableRangeSet.this.f26649a.get(0)).hasLowerBound();
            this.positiveBoundedBelow = zHasLowerBound;
            boolean zHasUpperBound = ((Range) Iterables.getLast(ImmutableRangeSet.this.f26649a)).hasUpperBound();
            this.positiveBoundedAbove = zHasUpperBound;
            int size = ImmutableRangeSet.this.f26649a.size();
            size = zHasLowerBound ? size : size - 1;
            this.size = zHasUpperBound ? size + 1 : size;
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.size;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        Object writeReplace() {
            return super.writeReplace();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public Range<C> get(int i10) {
            Preconditions.checkElementIndex(i10, this.size);
            return Range.b(this.positiveBoundedBelow ? i10 == 0 ? Cut.g() : ((Range) ImmutableRangeSet.this.f26649a.get(i10 - 1)).upperBound : ((Range) ImmutableRangeSet.this.f26649a.get(i10)).upperBound, (this.positiveBoundedAbove && i10 == this.size + (-1)) ? Cut.d() : ((Range) ImmutableRangeSet.this.f26649a.get(i10 + (!this.positiveBoundedBelow ? 1 : 0))).lowerBound);
        }
    }

    private static final class SerializedForm<C extends Comparable> implements Serializable {
        private final ImmutableList<Range<C>> ranges;

        SerializedForm(ImmutableList immutableList) {
            this.ranges = immutableList;
        }

        Object readResolve() {
            return this.ranges.isEmpty() ? ImmutableRangeSet.of() : this.ranges.equals(ImmutableList.of(Range.all())) ? ImmutableRangeSet.d() : new ImmutableRangeSet(this.ranges);
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f26658a = Lists.newArrayList();

        a a(a aVar) {
            addAll(aVar.f26658a);
            return this;
        }

        public a add(Range<Comparable<?>> range) {
            Preconditions.checkArgument(!range.isEmpty(), "range must not be empty, but was %s", range);
            this.f26658a.add(range);
            return this;
        }

        public a addAll(x4 x4Var) {
            return addAll(x4Var.asRanges());
        }

        public ImmutableRangeSet<Comparable<?>> build() {
            ImmutableList.a aVar = new ImmutableList.a(this.f26658a.size());
            Collections.sort(this.f26658a, Range.g());
            u4 u4VarPeekingIterator = Iterators.peekingIterator(this.f26658a.iterator());
            while (u4VarPeekingIterator.hasNext()) {
                Range rangeSpan = (Range) u4VarPeekingIterator.next();
                while (u4VarPeekingIterator.hasNext()) {
                    Range<C> range = (Range) u4VarPeekingIterator.peek();
                    if (rangeSpan.isConnected(range)) {
                        Preconditions.checkArgument(rangeSpan.intersection(range).isEmpty(), "Overlapping ranges not permitted but found %s overlapping %s", rangeSpan, range);
                        rangeSpan = rangeSpan.span((Range) u4VarPeekingIterator.next());
                    }
                }
                aVar.add((Object) rangeSpan);
            }
            ImmutableList<Object> immutableListBuild = aVar.build();
            return immutableListBuild.isEmpty() ? ImmutableRangeSet.of() : (immutableListBuild.size() == 1 && ((Range) Iterables.getOnlyElement(immutableListBuild)).equals(Range.all())) ? ImmutableRangeSet.d() : new ImmutableRangeSet<>(immutableListBuild);
        }

        public a addAll(Iterable<Range<Comparable<?>>> iterable) {
            Iterator<Range<Comparable<?>>> it = iterable.iterator();
            while (it.hasNext()) {
                add(it.next());
            }
            return this;
        }
    }

    ImmutableRangeSet(ImmutableList immutableList) {
        this.f26649a = immutableList;
    }

    public static <C extends Comparable<?>> a builder() {
        return new a();
    }

    public static <C extends Comparable> ImmutableRangeSet<C> copyOf(x4 x4Var) {
        Preconditions.checkNotNull(x4Var);
        if (x4Var.isEmpty()) {
            return of();
        }
        if (x4Var.encloses(Range.all())) {
            return d();
        }
        if (x4Var instanceof ImmutableRangeSet) {
            ImmutableRangeSet<C> immutableRangeSet = (ImmutableRangeSet) x4Var;
            if (!immutableRangeSet.g()) {
                return immutableRangeSet;
            }
        }
        return new ImmutableRangeSet<>(ImmutableList.copyOf((Collection) x4Var.asRanges()));
    }

    static ImmutableRangeSet d() {
        return f26648e;
    }

    private ImmutableList e(final Range range) {
        if (this.f26649a.isEmpty() || range.isEmpty()) {
            return ImmutableList.of();
        }
        if (range.encloses(span())) {
            return this.f26649a;
        }
        final int iBinarySearch = range.hasLowerBound() ? SortedLists.binarySearch(this.f26649a, new u3(), range.lowerBound, SortedLists.KeyPresentBehavior.FIRST_AFTER, SortedLists.KeyAbsentBehavior.NEXT_HIGHER) : 0;
        final int iBinarySearch2 = (range.hasUpperBound() ? SortedLists.binarySearch(this.f26649a, new v3(), range.upperBound, SortedLists.KeyPresentBehavior.FIRST_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER) : this.f26649a.size()) - iBinarySearch;
        return iBinarySearch2 == 0 ? ImmutableList.of() : new ImmutableList<Range<C>>(this) { // from class: com.google.common.collect.ImmutableRangeSet.1
            final /* synthetic */ ImmutableRangeSet this$0;

            {
                this.this$0 = this;
            }

            @Override // com.google.common.collect.ImmutableCollection
            boolean isPartialView() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return iBinarySearch2;
            }

            @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
            Object writeReplace() {
                return super.writeReplace();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.List
            public Range<C> get(int i10) {
                Preconditions.checkElementIndex(i10, iBinarySearch2);
                return (i10 == 0 || i10 == iBinarySearch2 + (-1)) ? ((Range) this.this$0.f26649a.get(i10 + iBinarySearch)).intersection(range) : (Range) this.this$0.f26649a.get(i10 + iBinarySearch);
            }
        };
    }

    public static <C extends Comparable> ImmutableRangeSet<C> of() {
        return f26647c;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<? super E>> Collector<Range<E>, ?, ImmutableRangeSet<E>> toImmutableRangeSet() {
        return j2.t0();
    }

    public static <C extends Comparable<?>> ImmutableRangeSet<C> unionOf(Iterable<Range<C>> iterable) {
        return copyOf(TreeRangeSet.create(iterable));
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    @Deprecated
    public void add(Range<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    @Deprecated
    public void addAll(x4 x4Var) {
        throw new UnsupportedOperationException();
    }

    public ImmutableSortedSet<C> asSet(DiscreteDomain<C> discreteDomain) {
        Preconditions.checkNotNull(discreteDomain);
        if (isEmpty()) {
            return ImmutableSortedSet.of();
        }
        Range<C> rangeCanonical = span().canonical(discreteDomain);
        if (!rangeCanonical.hasLowerBound()) {
            throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded below");
        }
        if (!rangeCanonical.hasUpperBound()) {
            try {
                discreteDomain.maxValue();
            } catch (NoSuchElementException unused) {
                throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded above");
            }
        }
        return new AsSet(discreteDomain);
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return super.contains(comparable);
    }

    public ImmutableRangeSet<C> difference(x4 x4Var) {
        TreeRangeSet treeRangeSetCreate = TreeRangeSet.create(this);
        treeRangeSetCreate.removeAll(x4Var);
        return copyOf(treeRangeSetCreate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public boolean encloses(Range<C> range) {
        int iBinarySearch = SortedLists.binarySearch(this.f26649a, new v3(), range.lowerBound, Ordering.natural(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        return iBinarySearch != -1 && ((Range) this.f26649a.get(iBinarySearch)).encloses(range);
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public /* bridge */ /* synthetic */ boolean enclosesAll(x4 x4Var) {
        return super.enclosesAll(x4Var);
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    boolean g() {
        return this.f26649a.isPartialView();
    }

    public ImmutableRangeSet<C> intersection(x4 x4Var) {
        TreeRangeSet treeRangeSetCreate = TreeRangeSet.create(this);
        treeRangeSetCreate.removeAll(x4Var.complement());
        return copyOf(treeRangeSetCreate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public boolean intersects(Range<C> range) {
        int iBinarySearch = SortedLists.binarySearch(this.f26649a, new v3(), range.lowerBound, Ordering.natural(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
        if (iBinarySearch < this.f26649a.size() && ((Range) this.f26649a.get(iBinarySearch)).isConnected(range) && !((Range) this.f26649a.get(iBinarySearch)).intersection(range).isEmpty()) {
            return true;
        }
        if (iBinarySearch > 0) {
            int i10 = iBinarySearch - 1;
            if (((Range) this.f26649a.get(i10)).isConnected(range) && !((Range) this.f26649a.get(i10)).intersection(range).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public boolean isEmpty() {
        return this.f26649a.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public Range<C> rangeContaining(C c10) {
        int iBinarySearch = SortedLists.binarySearch(this.f26649a, new v3(), Cut.h(c10), Ordering.natural(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if (iBinarySearch == -1) {
            return null;
        }
        Range<C> range = (Range) this.f26649a.get(iBinarySearch);
        if (range.contains(c10)) {
            return range;
        }
        return null;
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    @Deprecated
    public void remove(Range<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    @Deprecated
    public void removeAll(x4 x4Var) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public Range<C> span() {
        if (this.f26649a.isEmpty()) {
            throw new NoSuchElementException();
        }
        return Range.b(((Range) this.f26649a.get(0)).lowerBound, ((Range) this.f26649a.get(r1.size() - 1)).upperBound);
    }

    public ImmutableRangeSet<C> union(x4 x4Var) {
        return unionOf(Iterables.concat(asRanges(), x4Var.asRanges()));
    }

    Object writeReplace() {
        return new SerializedForm(this.f26649a);
    }

    public static <C extends Comparable> ImmutableRangeSet<C> of(Range<C> range) {
        Preconditions.checkNotNull(range);
        return range.isEmpty() ? of() : range.equals(Range.all()) ? d() : new ImmutableRangeSet<>(ImmutableList.of(range));
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    @Deprecated
    public void addAll(Iterable<Range<C>> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public ImmutableSet<Range<C>> asDescendingSetOfRanges() {
        return this.f26649a.isEmpty() ? ImmutableSet.of() : new RegularImmutableSortedSet(this.f26649a.reverse(), Range.g().reverse());
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public ImmutableSet<Range<C>> asRanges() {
        return this.f26649a.isEmpty() ? ImmutableSet.of() : new RegularImmutableSortedSet(this.f26649a, Range.g());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public ImmutableRangeSet<C> complement() {
        ImmutableRangeSet<C> immutableRangeSet = this.f26650b;
        if (immutableRangeSet != null) {
            return immutableRangeSet;
        }
        if (this.f26649a.isEmpty()) {
            ImmutableRangeSet<C> immutableRangeSetD = d();
            this.f26650b = immutableRangeSetD;
            return immutableRangeSetD;
        }
        if (this.f26649a.size() == 1 && ((Range) this.f26649a.get(0)).equals(Range.all())) {
            ImmutableRangeSet<C> immutableRangeSetOf = of();
            this.f26650b = immutableRangeSetOf;
            return immutableRangeSetOf;
        }
        ImmutableRangeSet<C> immutableRangeSet2 = new ImmutableRangeSet<>(new ComplementRanges(), this);
        this.f26650b = immutableRangeSet2;
        return immutableRangeSet2;
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public /* bridge */ /* synthetic */ boolean enclosesAll(Iterable iterable) {
        return super.enclosesAll((Iterable<Range<Comparable>>) iterable);
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    @Deprecated
    public void removeAll(Iterable<Range<C>> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public ImmutableRangeSet<C> subRangeSet(Range<C> range) {
        if (!isEmpty()) {
            Range<C> rangeSpan = span();
            if (range.encloses(rangeSpan)) {
                return this;
            }
            if (range.isConnected(rangeSpan)) {
                return new ImmutableRangeSet<>(e(range));
            }
        }
        return of();
    }

    private ImmutableRangeSet(ImmutableList immutableList, ImmutableRangeSet immutableRangeSet) {
        this.f26649a = immutableList;
        this.f26650b = immutableRangeSet;
    }

    public static <C extends Comparable<?>> ImmutableRangeSet<C> copyOf(Iterable<Range<C>> iterable) {
        return new a().addAll((Iterable<Range<Comparable<?>>>) iterable).build();
    }
}
