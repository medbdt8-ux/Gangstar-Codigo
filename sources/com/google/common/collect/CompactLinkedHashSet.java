package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
class CompactLinkedHashSet<E> extends CompactHashSet<E> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient int[] f26497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient int[] f26498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient int f26499i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private transient int f26500j;

    CompactLinkedHashSet() {
    }

    private int C(int i10) {
        return D()[i10] - 1;
    }

    private int[] D() {
        int[] iArr = this.f26497g;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private int[] E() {
        int[] iArr = this.f26498h;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private void F(int i10, int i11) {
        D()[i10] = i11 + 1;
    }

    private void G(int i10, int i11) {
        if (i10 == -2) {
            this.f26499i = i11;
        } else {
            H(i10, i11);
        }
        if (i11 == -2) {
            this.f26500j = i10;
        } else {
            F(i11, i10);
        }
    }

    private void H(int i10, int i11) {
        E()[i10] = i11 + 1;
    }

    public static <E> CompactLinkedHashSet<E> create() {
        return new CompactLinkedHashSet<>();
    }

    public static <E> CompactLinkedHashSet<E> createWithExpectedSize(int i10) {
        return new CompactLinkedHashSet<>(i10);
    }

    @Override // com.google.common.collect.CompactHashSet
    int c(int i10, int i11) {
        return i10 >= size() ? i11 : i10;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (s()) {
            return;
        }
        this.f26499i = -2;
        this.f26500j = -2;
        int[] iArr = this.f26497g;
        if (iArr != null && this.f26498h != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.f26498h, 0, size(), 0);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashSet
    int d() {
        int iD = super.d();
        this.f26497g = new int[iD];
        this.f26498h = new int[iD];
        return iD;
    }

    @Override // com.google.common.collect.CompactHashSet
    Set g() {
        Set setG = super.g();
        this.f26497g = null;
        this.f26498h = null;
        return setG;
    }

    @Override // com.google.common.collect.CompactHashSet
    int l() {
        return this.f26499i;
    }

    @Override // com.google.common.collect.CompactHashSet
    int m(int i10) {
        return E()[i10] - 1;
    }

    @Override // com.google.common.collect.CompactHashSet
    void p(int i10) {
        super.p(i10);
        this.f26499i = -2;
        this.f26500j = -2;
    }

    @Override // com.google.common.collect.CompactHashSet
    void q(int i10, Object obj, int i11, int i12) {
        super.q(i10, obj, i11, i12);
        G(this.f26500j, i10);
        G(i10, -2);
    }

    @Override // com.google.common.collect.CompactHashSet
    void r(int i10, int i11) {
        int size = size() - 1;
        super.r(i10, i11);
        G(C(i10), m(i10));
        if (i10 < size) {
            G(C(size), i10);
            G(i10, m(size));
        }
        D()[size] = 0;
        E()[size] = 0;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return ObjectArrays.e(this);
    }

    @Override // com.google.common.collect.CompactHashSet
    void w(int i10) {
        super.w(i10);
        this.f26497g = Arrays.copyOf(D(), i10);
        this.f26498h = Arrays.copyOf(E(), i10);
    }

    CompactLinkedHashSet(int i10) {
        super(i10);
    }

    public static <E> CompactLinkedHashSet<E> create(Collection<? extends E> collection) {
        CompactLinkedHashSet<E> compactLinkedHashSetCreateWithExpectedSize = createWithExpectedSize(collection.size());
        compactLinkedHashSetCreateWithExpectedSize.addAll(collection);
        return compactLinkedHashSetCreateWithExpectedSize;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) ObjectArrays.f(this, tArr);
    }

    @SafeVarargs
    public static <E> CompactLinkedHashSet<E> create(E... eArr) {
        CompactLinkedHashSet<E> compactLinkedHashSetCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(compactLinkedHashSetCreateWithExpectedSize, eArr);
        return compactLinkedHashSetCreateWithExpectedSize;
    }
}
