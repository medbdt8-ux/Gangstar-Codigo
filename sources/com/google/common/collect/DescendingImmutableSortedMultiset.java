package com.google.common.collect;

import com.google.common.collect.q4;

/* JADX INFO: loaded from: classes6.dex */
final class DescendingImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient ImmutableSortedMultiset f26521f;

    DescendingImmutableSortedMultiset(ImmutableSortedMultiset immutableSortedMultiset) {
        this.f26521f = immutableSortedMultiset;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.q4
    public int count(Object obj) {
        return this.f26521f.count(obj);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.e5
    public q4.a firstEntry() {
        return this.f26521f.lastEntry();
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean isPartialView() {
        return this.f26521f.isPartialView();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.e5
    public q4.a lastEntry() {
        return this.f26521f.firstEntry();
    }

    @Override // com.google.common.collect.ImmutableMultiset
    q4.a m(int i10) {
        return this.f26521f.entrySet().asList().reverse().get(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
    public int size() {
        return this.f26521f.size();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.e5
    public ImmutableSortedMultiset<E> descendingMultiset() {
        return this.f26521f;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.e5
    public ImmutableSortedMultiset<E> headMultiset(E e10, BoundType boundType) {
        return this.f26521f.tailMultiset((Object) e10, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.e5
    public ImmutableSortedMultiset<E> tailMultiset(E e10, BoundType boundType) {
        return this.f26521f.headMultiset((Object) e10, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.q4
    public ImmutableSortedSet<E> elementSet() {
        return this.f26521f.elementSet().descendingSet();
    }
}
