package com.google.common.collect;

/* JADX INFO: loaded from: classes6.dex */
final class RegularImmutableSet<E> extends ImmutableSet<E> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object[] f27062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final RegularImmutableSet f27063j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f27064c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f27065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient Object[] f27066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient int f27067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient int f27068h;

    static {
        Object[] objArr = new Object[0];
        f27062i = objArr;
        f27063j = new RegularImmutableSet(objArr, 0, objArr, 0, 0);
    }

    RegularImmutableSet(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f27064c = objArr;
        this.f27065e = i10;
        this.f27066f = objArr2;
        this.f27067g = i11;
        this.f27068h = i12;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int a(Object[] objArr, int i10) {
        System.arraycopy(this.f27064c, 0, objArr, i10, this.f27068h);
        return i10 + this.f27068h;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.f27066f;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iD = s3.d(obj);
        while (true) {
            int i10 = iD & this.f27067g;
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iD = i10 + 1;
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    Object[] d() {
        return this.f27064c;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int g() {
        return this.f27068h;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int h() {
        return 0;
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f27065e;
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableSet
    ImmutableList m() {
        return ImmutableList.j(this.f27064c, this.f27068h);
    }

    @Override // com.google.common.collect.ImmutableSet
    boolean n() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f27068h;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.c5
    public z5 iterator() {
        return asList().iterator();
    }
}
