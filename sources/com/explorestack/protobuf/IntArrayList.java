package com.explorestack.protobuf;

import com.explorestack.protobuf.Internal;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class IntArrayList extends c implements Internal.g, RandomAccess, b1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final IntArrayList f14297e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f14298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14299c;

    static {
        IntArrayList intArrayList = new IntArrayList(new int[0], 0);
        f14297e = intArrayList;
        intArrayList.makeImmutable();
    }

    IntArrayList() {
        this(new int[10], 0);
    }

    private void d(int i10, int i11) {
        int i12;
        c();
        if (i10 < 0 || i10 > (i12 = this.f14299c)) {
            throw new IndexOutOfBoundsException(f(i10));
        }
        int[] iArr = this.f14298b;
        if (i12 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i12 - i10);
        } else {
            int[] iArr2 = new int[((i12 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f14298b, i10, iArr2, i10 + 1, this.f14299c - i10);
            this.f14298b = iArr2;
        }
        this.f14298b[i10] = i11;
        this.f14299c++;
        ((AbstractList) this).modCount++;
    }

    private void e(int i10) {
        if (i10 < 0 || i10 >= this.f14299c) {
            throw new IndexOutOfBoundsException(f(i10));
        }
    }

    public static IntArrayList emptyList() {
        return f14297e;
    }

    private String f(int i10) {
        return "Index:" + i10 + ", Size:" + this.f14299c;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        c();
        Internal.a(collection);
        if (!(collection instanceof IntArrayList)) {
            return super.addAll(collection);
        }
        IntArrayList intArrayList = (IntArrayList) collection;
        int i10 = intArrayList.f14299c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f14299c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f14298b;
        if (i12 > iArr.length) {
            this.f14298b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(intArrayList.f14298b, 0, this.f14298b, this.f14299c, intArrayList.f14299c);
        this.f14299c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.explorestack.protobuf.Internal.g
    public void addInt(int i10) {
        c();
        int i11 = this.f14299c;
        int[] iArr = this.f14298b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f14298b = iArr2;
        }
        int[] iArr3 = this.f14298b;
        int i12 = this.f14299c;
        this.f14299c = i12 + 1;
        iArr3[i12] = i10;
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
        if (!(obj instanceof IntArrayList)) {
            return super.equals(obj);
        }
        IntArrayList intArrayList = (IntArrayList) obj;
        if (this.f14299c != intArrayList.f14299c) {
            return false;
        }
        int[] iArr = intArrayList.f14298b;
        for (int i10 = 0; i10 < this.f14299c; i10++) {
            if (this.f14298b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.explorestack.protobuf.Internal.g
    public int getInt(int i10) {
        e(i10);
        return this.f14298b[i10];
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f14299c; i11++) {
            i10 = (i10 * 31) + this.f14298b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f14298b[i10] == iIntValue) {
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
        int[] iArr = this.f14298b;
        System.arraycopy(iArr, i11, iArr, i10, this.f14299c - i11);
        this.f14299c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.explorestack.protobuf.Internal.g
    public int setInt(int i10, int i11) {
        c();
        e(i10);
        int[] iArr = this.f14298b;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f14299c;
    }

    private IntArrayList(int[] iArr, int i10) {
        this.f14298b = iArr;
        this.f14299c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Integer get(int i10) {
        return Integer.valueOf(getInt(i10));
    }

    @Override // com.explorestack.protobuf.c, com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
    public Internal.g mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f14299c) {
            return new IntArrayList(Arrays.copyOf(this.f14298b, i10), this.f14299c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public Integer remove(int i10) {
        c();
        e(i10);
        int[] iArr = this.f14298b;
        int i11 = iArr[i10];
        if (i10 < this.f14299c - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (r2 - i10) - 1);
        }
        this.f14299c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public Integer set(int i10, Integer num) {
        return Integer.valueOf(setInt(i10, num.intValue()));
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Integer num) {
        addInt(num.intValue());
        return true;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public void add(int i10, Integer num) {
        d(i10, num.intValue());
    }
}
