package io.odeeo.internal.w0;

/* JADX INFO: loaded from: classes10.dex */
public class v2<E> extends h1<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h1<Object> f76173e = new v2(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f76174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f76175d;

    public v2(Object[] objArr, int i10) {
        this.f76174c = objArr;
        this.f76175d = i10;
    }

    @Override // io.odeeo.internal.w0.d1
    public Object[] a() {
        return this.f76174c;
    }

    @Override // io.odeeo.internal.w0.d1
    public int b() {
        return this.f76175d;
    }

    @Override // io.odeeo.internal.w0.d1
    public int c() {
        return 0;
    }

    @Override // java.util.List
    public E get(int i10) {
        io.odeeo.internal.v0.u.checkElementIndex(i10, this.f76175d);
        return (E) this.f76174c[i10];
    }

    @Override // io.odeeo.internal.w0.d1
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f76175d;
    }

    @Override // io.odeeo.internal.w0.h1, io.odeeo.internal.w0.d1
    public int a(Object[] objArr, int i10) {
        System.arraycopy(this.f76174c, 0, objArr, i10, this.f76175d);
        return i10 + this.f76175d;
    }
}
