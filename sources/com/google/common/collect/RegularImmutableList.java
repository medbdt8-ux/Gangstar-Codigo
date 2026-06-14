package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
class RegularImmutableList<E> extends ImmutableList<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final ImmutableList f27042f = new RegularImmutableList(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f27043c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f27044e;

    RegularImmutableList(Object[] objArr, int i10) {
        this.f27043c = objArr;
        this.f27044e = i10;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    int a(Object[] objArr, int i10) {
        System.arraycopy(this.f27043c, 0, objArr, i10, this.f27044e);
        return i10 + this.f27044e;
    }

    @Override // com.google.common.collect.ImmutableCollection
    Object[] d() {
        return this.f27043c;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int g() {
        return this.f27044e;
    }

    @Override // java.util.List
    public E get(int i10) {
        Preconditions.checkElementIndex(i10, this.f27044e);
        E e10 = (E) this.f27043c[i10];
        Objects.requireNonNull(e10);
        return e10;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int h() {
        return 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f27044e;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return super.writeReplace();
    }
}
