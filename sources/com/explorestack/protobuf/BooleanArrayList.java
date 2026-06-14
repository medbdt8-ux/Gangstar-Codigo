package com.explorestack.protobuf;

import com.explorestack.protobuf.Internal;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class BooleanArrayList extends c implements Internal.a, RandomAccess, b1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BooleanArrayList f13584e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f13585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13586c;

    static {
        BooleanArrayList booleanArrayList = new BooleanArrayList(new boolean[0], 0);
        f13584e = booleanArrayList;
        booleanArrayList.makeImmutable();
    }

    BooleanArrayList() {
        this(new boolean[10], 0);
    }

    private void d(int i10, boolean z10) {
        int i11;
        c();
        if (i10 < 0 || i10 > (i11 = this.f13586c)) {
            throw new IndexOutOfBoundsException(f(i10));
        }
        boolean[] zArr = this.f13585b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[((i11 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f13585b, i10, zArr2, i10 + 1, this.f13586c - i10);
            this.f13585b = zArr2;
        }
        this.f13585b[i10] = z10;
        this.f13586c++;
        ((AbstractList) this).modCount++;
    }

    private void e(int i10) {
        if (i10 < 0 || i10 >= this.f13586c) {
            throw new IndexOutOfBoundsException(f(i10));
        }
    }

    public static BooleanArrayList emptyList() {
        return f13584e;
    }

    private String f(int i10) {
        return "Index:" + i10 + ", Size:" + this.f13586c;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        c();
        Internal.a(collection);
        if (!(collection instanceof BooleanArrayList)) {
            return super.addAll(collection);
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) collection;
        int i10 = booleanArrayList.f13586c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f13586c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f13585b;
        if (i12 > zArr.length) {
            this.f13585b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(booleanArrayList.f13585b, 0, this.f13585b, this.f13586c, booleanArrayList.f13586c);
        this.f13586c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.explorestack.protobuf.Internal.a
    public void addBoolean(boolean z10) {
        c();
        int i10 = this.f13586c;
        boolean[] zArr = this.f13585b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[((i10 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f13585b = zArr2;
        }
        boolean[] zArr3 = this.f13585b;
        int i11 = this.f13586c;
        this.f13586c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BooleanArrayList)) {
            return super.equals(obj);
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) obj;
        if (this.f13586c != booleanArrayList.f13586c) {
            return false;
        }
        boolean[] zArr = booleanArrayList.f13585b;
        for (int i10 = 0; i10 < this.f13586c; i10++) {
            if (this.f13585b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.explorestack.protobuf.Internal.a
    public boolean getBoolean(int i10) {
        e(i10);
        return this.f13585b[i10];
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashBoolean = 1;
        for (int i10 = 0; i10 < this.f13586c; i10++) {
            iHashBoolean = (iHashBoolean * 31) + Internal.hashBoolean(this.f13585b[i10]);
        }
        return iHashBoolean;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f13585b[i10] == zBooleanValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        c();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f13585b;
        System.arraycopy(zArr, i11, zArr, i10, this.f13586c - i11);
        this.f13586c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.explorestack.protobuf.Internal.a
    public boolean setBoolean(int i10, boolean z10) {
        c();
        e(i10);
        boolean[] zArr = this.f13585b;
        boolean z11 = zArr[i10];
        zArr[i10] = z10;
        return z11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f13586c;
    }

    private BooleanArrayList(boolean[] zArr, int i10) {
        this.f13585b = zArr;
        this.f13586c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Boolean get(int i10) {
        return Boolean.valueOf(getBoolean(i10));
    }

    @Override // com.explorestack.protobuf.c, com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
    public Internal.a mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f13586c) {
            return new BooleanArrayList(Arrays.copyOf(this.f13585b, i10), this.f13586c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public Boolean remove(int i10) {
        c();
        e(i10);
        boolean[] zArr = this.f13585b;
        boolean z10 = zArr[i10];
        if (i10 < this.f13586c - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (r2 - i10) - 1);
        }
        this.f13586c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public Boolean set(int i10, Boolean bool) {
        return Boolean.valueOf(setBoolean(i10, bool.booleanValue()));
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Boolean bool) {
        addBoolean(bool.booleanValue());
        return true;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public void add(int i10, Boolean bool) {
        d(i10, bool.booleanValue());
    }
}
