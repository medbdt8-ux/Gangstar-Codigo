package io.odeeo.internal.w0;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes10.dex */
public class w<E> extends u<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int[] f76176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient int[] f76177i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient int f76178j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient int f76179k;

    public w() {
    }

    public static <E> w<E> create() {
        return new w<>();
    }

    public static <E> w<E> createWithExpectedSize(int i10) {
        return new w<>(i10);
    }

    @Override // io.odeeo.internal.w0.u
    public void a(int i10, float f10) {
        super.a(i10, f10);
        int[] iArr = new int[i10];
        this.f76176h = iArr;
        this.f76177i = new int[i10];
        Arrays.fill(iArr, -1);
        Arrays.fill(this.f76177i, -1);
        this.f76178j = -2;
        this.f76179k = -2;
    }

    public final void b(int i10, int i11) {
        if (i10 == -2) {
            this.f76178j = i11;
        } else {
            this.f76177i[i10] = i11;
        }
        if (i11 == -2) {
            this.f76179k = i10;
        } else {
            this.f76176h[i11] = i10;
        }
    }

    @Override // io.odeeo.internal.w0.u, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        super.clear();
        this.f76178j = -2;
        this.f76179k = -2;
        Arrays.fill(this.f76176h, -1);
        Arrays.fill(this.f76177i, -1);
    }

    @Override // io.odeeo.internal.w0.u
    public void e(int i10) {
        super.e(i10);
        int[] iArr = this.f76176h;
        int length = iArr.length;
        this.f76176h = Arrays.copyOf(iArr, i10);
        this.f76177i = Arrays.copyOf(this.f76177i, i10);
        if (length < i10) {
            Arrays.fill(this.f76176h, length, i10, -1);
            Arrays.fill(this.f76177i, length, i10, -1);
        }
    }

    @Override // io.odeeo.internal.w0.u, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return m2.a(this);
    }

    public w(int i10) {
        super(i10);
    }

    public static <E> w<E> create(Collection<? extends E> collection) {
        w<E> wVarCreateWithExpectedSize = createWithExpectedSize(collection.size());
        wVarCreateWithExpectedSize.addAll(collection);
        return wVarCreateWithExpectedSize;
    }

    @Override // io.odeeo.internal.w0.u, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) m2.a((Collection<?>) this, (Object[]) tArr);
    }

    public static <E> w<E> create(E... eArr) {
        w<E> wVarCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(wVarCreateWithExpectedSize, eArr);
        return wVarCreateWithExpectedSize;
    }

    @Override // io.odeeo.internal.w0.u
    public void b(int i10) {
        int size = size() - 1;
        super.b(i10);
        b(this.f76176h[i10], this.f76177i[i10]);
        if (size != i10) {
            b(this.f76176h[size], i10);
            b(i10, this.f76177i[size]);
        }
        this.f76176h[size] = -1;
        this.f76177i[size] = -1;
    }

    @Override // io.odeeo.internal.w0.u
    public void a(int i10, E e10, int i11) {
        super.a(i10, e10, i11);
        b(this.f76179k, i10);
        b(i10, -2);
    }

    @Override // io.odeeo.internal.w0.u
    public int a() {
        return this.f76178j;
    }

    @Override // io.odeeo.internal.w0.u
    public int a(int i10, int i11) {
        return i10 == size() ? i11 : i10;
    }

    @Override // io.odeeo.internal.w0.u
    public int a(int i10) {
        return this.f76177i[i10];
    }
}
