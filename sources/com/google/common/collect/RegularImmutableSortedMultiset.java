package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.q4;
import com.google.common.primitives.Ints;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
final class RegularImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long[] f27069j = {0};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final ImmutableSortedMultiset f27070k = new RegularImmutableSortedMultiset(Ordering.natural());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient RegularImmutableSortedSet f27071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient long[] f27072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient int f27073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final transient int f27074i;

    RegularImmutableSortedMultiset(Comparator comparator) {
        this.f27071f = ImmutableSortedSet.r(comparator);
        this.f27072g = f27069j;
        this.f27073h = 0;
        this.f27074i = 0;
    }

    private int B(int i10) {
        long[] jArr = this.f27072g;
        int i11 = this.f27073h;
        return (int) (jArr[(i11 + i10) + 1] - jArr[i11 + i10]);
    }

    ImmutableSortedMultiset C(int i10, int i11) {
        Preconditions.checkPositionIndexes(i10, i11, this.f27074i);
        return i10 == i11 ? ImmutableSortedMultiset.u(comparator()) : (i10 == 0 && i11 == this.f27074i) ? this : new RegularImmutableSortedMultiset(this.f27071f.x(i10, i11), this.f27072g, this.f27073h + i10, i11 - i10);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.q4
    public int count(Object obj) {
        int iIndexOf = this.f27071f.indexOf(obj);
        if (iIndexOf >= 0) {
            return B(iIndexOf);
        }
        return 0;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.e5
    public q4.a firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return m(0);
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean isPartialView() {
        return this.f27073h > 0 || this.f27074i < this.f27072g.length - 1;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.e5
    public q4.a lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return m(this.f27074i - 1);
    }

    @Override // com.google.common.collect.ImmutableMultiset
    q4.a m(int i10) {
        return Multisets.immutableEntry(this.f27071f.asList().get(i10), B(i10));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
    public int size() {
        long[] jArr = this.f27072g;
        int i10 = this.f27073h;
        return Ints.saturatedCast(jArr[this.f27074i + i10] - jArr[i10]);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.e5
    public ImmutableSortedMultiset<E> headMultiset(E e10, BoundType boundType) {
        return C(0, this.f27071f.y(e10, Preconditions.checkNotNull(boundType) == BoundType.CLOSED));
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.e5
    public ImmutableSortedMultiset<E> tailMultiset(E e10, BoundType boundType) {
        return C(this.f27071f.z(e10, Preconditions.checkNotNull(boundType) == BoundType.CLOSED), this.f27074i);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.q4
    public ImmutableSortedSet<E> elementSet() {
        return this.f27071f;
    }

    RegularImmutableSortedMultiset(RegularImmutableSortedSet regularImmutableSortedSet, long[] jArr, int i10, int i11) {
        this.f27071f = regularImmutableSortedSet;
        this.f27072g = jArr;
        this.f27073h = i10;
        this.f27074i = i11;
    }
}
