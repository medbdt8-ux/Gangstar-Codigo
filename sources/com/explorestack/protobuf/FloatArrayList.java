package com.explorestack.protobuf;

import com.explorestack.protobuf.Internal;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class FloatArrayList extends c implements Internal.f, RandomAccess, b1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final FloatArrayList f14122e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f14123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14124c;

    static {
        FloatArrayList floatArrayList = new FloatArrayList(new float[0], 0);
        f14122e = floatArrayList;
        floatArrayList.makeImmutable();
    }

    FloatArrayList() {
        this(new float[10], 0);
    }

    private void d(int i10, float f10) {
        int i11;
        c();
        if (i10 < 0 || i10 > (i11 = this.f14124c)) {
            throw new IndexOutOfBoundsException(f(i10));
        }
        float[] fArr = this.f14123b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[((i11 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f14123b, i10, fArr2, i10 + 1, this.f14124c - i10);
            this.f14123b = fArr2;
        }
        this.f14123b[i10] = f10;
        this.f14124c++;
        ((AbstractList) this).modCount++;
    }

    private void e(int i10) {
        if (i10 < 0 || i10 >= this.f14124c) {
            throw new IndexOutOfBoundsException(f(i10));
        }
    }

    public static FloatArrayList emptyList() {
        return f14122e;
    }

    private String f(int i10) {
        return "Index:" + i10 + ", Size:" + this.f14124c;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        c();
        Internal.a(collection);
        if (!(collection instanceof FloatArrayList)) {
            return super.addAll(collection);
        }
        FloatArrayList floatArrayList = (FloatArrayList) collection;
        int i10 = floatArrayList.f14124c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f14124c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f14123b;
        if (i12 > fArr.length) {
            this.f14123b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(floatArrayList.f14123b, 0, this.f14123b, this.f14124c, floatArrayList.f14124c);
        this.f14124c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.explorestack.protobuf.Internal.f
    public void addFloat(float f10) {
        c();
        int i10 = this.f14124c;
        float[] fArr = this.f14123b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[((i10 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f14123b = fArr2;
        }
        float[] fArr3 = this.f14123b;
        int i11 = this.f14124c;
        this.f14124c = i11 + 1;
        fArr3[i11] = f10;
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
        if (!(obj instanceof FloatArrayList)) {
            return super.equals(obj);
        }
        FloatArrayList floatArrayList = (FloatArrayList) obj;
        if (this.f14124c != floatArrayList.f14124c) {
            return false;
        }
        float[] fArr = floatArrayList.f14123b;
        for (int i10 = 0; i10 < this.f14124c; i10++) {
            if (Float.floatToIntBits(this.f14123b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.explorestack.protobuf.Internal.f
    public float getFloat(int i10) {
        e(i10);
        return this.f14123b[i10];
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f14124c; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f14123b[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f14123b[i10] == fFloatValue) {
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
        float[] fArr = this.f14123b;
        System.arraycopy(fArr, i11, fArr, i10, this.f14124c - i11);
        this.f14124c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // com.explorestack.protobuf.Internal.f
    public float setFloat(int i10, float f10) {
        c();
        e(i10);
        float[] fArr = this.f14123b;
        float f11 = fArr[i10];
        fArr[i10] = f10;
        return f11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f14124c;
    }

    private FloatArrayList(float[] fArr, int i10) {
        this.f14123b = fArr;
        this.f14124c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Float get(int i10) {
        return Float.valueOf(getFloat(i10));
    }

    @Override // com.explorestack.protobuf.c, com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
    public Internal.f mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f14124c) {
            return new FloatArrayList(Arrays.copyOf(this.f14123b, i10), this.f14124c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public Float remove(int i10) {
        c();
        e(i10);
        float[] fArr = this.f14123b;
        float f10 = fArr[i10];
        if (i10 < this.f14124c - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (r2 - i10) - 1);
        }
        this.f14124c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public Float set(int i10, Float f10) {
        return Float.valueOf(setFloat(i10, f10.floatValue()));
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Float f10) {
        addFloat(f10.floatValue());
        return true;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public void add(int i10, Float f10) {
        d(i10, f10.floatValue());
    }
}
