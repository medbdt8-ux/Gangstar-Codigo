package com.explorestack.protobuf;

import com.explorestack.protobuf.Internal;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class LongArrayList extends c implements Internal.i, RandomAccess, b1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final LongArrayList f14333e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f14334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14335c;

    static {
        LongArrayList longArrayList = new LongArrayList(new long[0], 0);
        f14333e = longArrayList;
        longArrayList.makeImmutable();
    }

    LongArrayList() {
        this(new long[10], 0);
    }

    private void d(int i10, long j10) {
        int i11;
        c();
        if (i10 < 0 || i10 > (i11 = this.f14335c)) {
            throw new IndexOutOfBoundsException(f(i10));
        }
        long[] jArr = this.f14334b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[((i11 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f14334b, i10, jArr2, i10 + 1, this.f14335c - i10);
            this.f14334b = jArr2;
        }
        this.f14334b[i10] = j10;
        this.f14335c++;
        ((AbstractList) this).modCount++;
    }

    private void e(int i10) {
        if (i10 < 0 || i10 >= this.f14335c) {
            throw new IndexOutOfBoundsException(f(i10));
        }
    }

    public static LongArrayList emptyList() {
        return f14333e;
    }

    private String f(int i10) {
        return "Index:" + i10 + ", Size:" + this.f14335c;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        c();
        Internal.a(collection);
        if (!(collection instanceof LongArrayList)) {
            return super.addAll(collection);
        }
        LongArrayList longArrayList = (LongArrayList) collection;
        int i10 = longArrayList.f14335c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f14335c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f14334b;
        if (i12 > jArr.length) {
            this.f14334b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(longArrayList.f14334b, 0, this.f14334b, this.f14335c, longArrayList.f14335c);
        this.f14335c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.explorestack.protobuf.Internal.i
    public void addLong(long j10) {
        c();
        int i10 = this.f14335c;
        long[] jArr = this.f14334b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f14334b = jArr2;
        }
        long[] jArr3 = this.f14334b;
        int i11 = this.f14335c;
        this.f14335c = i11 + 1;
        jArr3[i11] = j10;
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
        if (!(obj instanceof LongArrayList)) {
            return super.equals(obj);
        }
        LongArrayList longArrayList = (LongArrayList) obj;
        if (this.f14335c != longArrayList.f14335c) {
            return false;
        }
        long[] jArr = longArrayList.f14334b;
        for (int i10 = 0; i10 < this.f14335c; i10++) {
            if (this.f14334b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.explorestack.protobuf.Internal.i
    public long getLong(int i10) {
        e(i10);
        return this.f14334b[i10];
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashLong = 1;
        for (int i10 = 0; i10 < this.f14335c; i10++) {
            iHashLong = (iHashLong * 31) + Internal.hashLong(this.f14334b[i10]);
        }
        return iHashLong;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f14334b[i10] == jLongValue) {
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
        long[] jArr = this.f14334b;
        System.arraycopy(jArr, i11, jArr, i10, this.f14335c - i11);
        this.f14335c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.explorestack.protobuf.Internal.i
    public long setLong(int i10, long j10) {
        c();
        e(i10);
        long[] jArr = this.f14334b;
        long j11 = jArr[i10];
        jArr[i10] = j10;
        return j11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f14335c;
    }

    private LongArrayList(long[] jArr, int i10) {
        this.f14334b = jArr;
        this.f14335c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Long get(int i10) {
        return Long.valueOf(getLong(i10));
    }

    @Override // com.explorestack.protobuf.c, com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
    public Internal.i mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f14335c) {
            return new LongArrayList(Arrays.copyOf(this.f14334b, i10), this.f14335c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public Long remove(int i10) {
        c();
        e(i10);
        long[] jArr = this.f14334b;
        long j10 = jArr[i10];
        if (i10 < this.f14335c - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (r3 - i10) - 1);
        }
        this.f14335c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public Long set(int i10, Long l10) {
        return Long.valueOf(setLong(i10, l10.longValue()));
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Long l10) {
        addLong(l10.longValue());
        return true;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public void add(int i10, Long l10) {
        d(i10, l10.longValue());
    }
}
