package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.q4;
import java.util.Comparator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: classes6.dex */
final class UnmodifiableSortedMultiset<E> extends Multisets.UnmodifiableMultiset<E> implements e5 {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient UnmodifiableSortedMultiset f27298c;

    UnmodifiableSortedMultiset(e5 e5Var) {
        super(e5Var);
    }

    @Override // com.google.common.collect.e5, com.google.common.collect.c5
    public Comparator<? super E> comparator() {
        return d().comparator();
    }

    @Override // com.google.common.collect.e5
    public e5 descendingMultiset() {
        UnmodifiableSortedMultiset unmodifiableSortedMultiset = this.f27298c;
        if (unmodifiableSortedMultiset != null) {
            return unmodifiableSortedMultiset;
        }
        UnmodifiableSortedMultiset unmodifiableSortedMultiset2 = new UnmodifiableSortedMultiset(d().descendingMultiset());
        unmodifiableSortedMultiset2.f27298c = this;
        this.f27298c = unmodifiableSortedMultiset2;
        return unmodifiableSortedMultiset2;
    }

    @Override // com.google.common.collect.e5
    public q4.a firstEntry() {
        return d().firstEntry();
    }

    @Override // com.google.common.collect.e5
    public e5 headMultiset(E e10, BoundType boundType) {
        return Multisets.unmodifiableSortedMultiset(d().headMultiset(e10, boundType));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public NavigableSet k() {
        return Sets.unmodifiableNavigableSet(d().elementSet());
    }

    @Override // com.google.common.collect.e5
    public q4.a lastEntry() {
        return d().lastEntry();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.k3
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public e5 d() {
        return (e5) super.d();
    }

    @Override // com.google.common.collect.e5
    public q4.a pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.e5
    public q4.a pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.e5
    public e5 subMultiset(E e10, BoundType boundType, E e11, BoundType boundType2) {
        return Multisets.unmodifiableSortedMultiset(d().subMultiset(e10, boundType, e11, boundType2));
    }

    @Override // com.google.common.collect.e5
    public e5 tailMultiset(E e10, BoundType boundType) {
        return Multisets.unmodifiableSortedMultiset(d().tailMultiset(e10, boundType));
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.k3, com.google.common.collect.q4
    public NavigableSet<E> elementSet() {
        return (NavigableSet) super.elementSet();
    }
}
