package com.explorestack.protobuf;

import com.explorestack.protobuf.Internal;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class DoubleArrayList extends c implements Internal.b, RandomAccess, b1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final DoubleArrayList f13960e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f13961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13962c;

    static {
        DoubleArrayList doubleArrayList = new DoubleArrayList(new double[0], 0);
        f13960e = doubleArrayList;
        doubleArrayList.makeImmutable();
    }

    DoubleArrayList() {
        this(new double[10], 0);
    }

    private void d(int i10, double d10) {
        int i11;
        c();
        if (i10 < 0 || i10 > (i11 = this.f13962c)) {
            throw new IndexOutOfBoundsException(f(i10));
        }
        double[] dArr = this.f13961b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[((i11 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f13961b, i10, dArr2, i10 + 1, this.f13962c - i10);
            this.f13961b = dArr2;
        }
        this.f13961b[i10] = d10;
        this.f13962c++;
        ((AbstractList) this).modCount++;
    }

    private void e(int i10) {
        if (i10 < 0 || i10 >= this.f13962c) {
            throw new IndexOutOfBoundsException(f(i10));
        }
    }

    public static DoubleArrayList emptyList() {
        return f13960e;
    }

    private String f(int i10) {
        return "Index:" + i10 + ", Size:" + this.f13962c;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        c();
        Internal.a(collection);
        if (!(collection instanceof DoubleArrayList)) {
            return super.addAll(collection);
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) collection;
        int i10 = doubleArrayList.f13962c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f13962c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f13961b;
        if (i12 > dArr.length) {
            this.f13961b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(doubleArrayList.f13961b, 0, this.f13961b, this.f13962c, doubleArrayList.f13962c);
        this.f13962c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.explorestack.protobuf.Internal.b
    public void addDouble(double d10) {
        c();
        int i10 = this.f13962c;
        double[] dArr = this.f13961b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[((i10 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f13961b = dArr2;
        }
        double[] dArr3 = this.f13961b;
        int i11 = this.f13962c;
        this.f13962c = i11 + 1;
        dArr3[i11] = d10;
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
        if (!(obj instanceof DoubleArrayList)) {
            return super.equals(obj);
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) obj;
        if (this.f13962c != doubleArrayList.f13962c) {
            return false;
        }
        double[] dArr = doubleArrayList.f13961b;
        for (int i10 = 0; i10 < this.f13962c; i10++) {
            if (Double.doubleToLongBits(this.f13961b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.explorestack.protobuf.Internal.b
    public double getDouble(int i10) {
        e(i10);
        return this.f13961b[i10];
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashLong = 1;
        for (int i10 = 0; i10 < this.f13962c; i10++) {
            iHashLong = (iHashLong * 31) + Internal.hashLong(Double.doubleToLongBits(this.f13961b[i10]));
        }
        return iHashLong;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f13961b[i10] == dDoubleValue) {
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
        double[] dArr = this.f13961b;
        System.arraycopy(dArr, i11, dArr, i10, this.f13962c - i11);
        this.f13962c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.explorestack.protobuf.Internal.b
    public double setDouble(int i10, double d10) {
        c();
        e(i10);
        double[] dArr = this.f13961b;
        double d11 = dArr[i10];
        dArr[i10] = d10;
        return d11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f13962c;
    }

    private DoubleArrayList(double[] dArr, int i10) {
        this.f13961b = dArr;
        this.f13962c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Double get(int i10) {
        return Double.valueOf(getDouble(i10));
    }

    @Override // com.explorestack.protobuf.c, com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
    public Internal.b mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f13962c) {
            return new DoubleArrayList(Arrays.copyOf(this.f13961b, i10), this.f13962c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public Double remove(int i10) {
        c();
        e(i10);
        double[] dArr = this.f13961b;
        double d10 = dArr[i10];
        if (i10 < this.f13962c - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (r3 - i10) - 1);
        }
        this.f13962c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public Double set(int i10, Double d10) {
        return Double.valueOf(setDouble(i10, d10.doubleValue()));
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Double d10) {
        addDouble(d10.doubleValue());
        return true;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public void add(int i10, Double d10) {
        d(i10, d10.doubleValue());
    }
}
