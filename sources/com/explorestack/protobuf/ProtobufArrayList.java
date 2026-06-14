package com.explorestack.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class ProtobufArrayList<E> extends c implements RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ProtobufArrayList f14409e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f14410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14411c;

    static {
        ProtobufArrayList protobufArrayList = new ProtobufArrayList(new Object[0], 0);
        f14409e = protobufArrayList;
        protobufArrayList.makeImmutable();
    }

    private ProtobufArrayList(Object[] objArr, int i10) {
        this.f14410b = objArr;
        this.f14411c = i10;
    }

    private static Object[] d(int i10) {
        return new Object[i10];
    }

    private void e(int i10) {
        if (i10 < 0 || i10 >= this.f14411c) {
            throw new IndexOutOfBoundsException(f(i10));
        }
    }

    public static <E> ProtobufArrayList<E> emptyList() {
        return f14409e;
    }

    private String f(int i10) {
        return "Index:" + i10 + ", Size:" + this.f14411c;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        c();
        int i10 = this.f14411c;
        Object[] objArr = this.f14410b;
        if (i10 == objArr.length) {
            this.f14410b = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f14410b;
        int i11 = this.f14411c;
        this.f14411c = i11 + 1;
        objArr2[i11] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        e(i10);
        return (E) this.f14410b[i10];
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public E remove(int i10) {
        c();
        e(i10);
        Object[] objArr = this.f14410b;
        E e10 = (E) objArr[i10];
        if (i10 < this.f14411c - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (r2 - i10) - 1);
        }
        this.f14411c--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        c();
        e(i10);
        Object[] objArr = this.f14410b;
        E e11 = (E) objArr[i10];
        objArr[i10] = e10;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f14411c;
    }

    @Override // com.explorestack.protobuf.c, com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
    public ProtobufArrayList<E> mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f14411c) {
            return new ProtobufArrayList<>(Arrays.copyOf(this.f14410b, i10), this.f14411c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        int i11;
        c();
        if (i10 >= 0 && i10 <= (i11 = this.f14411c)) {
            Object[] objArr = this.f14410b;
            if (i11 < objArr.length) {
                System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
            } else {
                Object[] objArrD = d(((i11 * 3) / 2) + 1);
                System.arraycopy(this.f14410b, 0, objArrD, 0, i10);
                System.arraycopy(this.f14410b, i10, objArrD, i10 + 1, this.f14411c - i10);
                this.f14410b = objArrD;
            }
            this.f14410b[i10] = e10;
            this.f14411c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(f(i10));
    }
}
