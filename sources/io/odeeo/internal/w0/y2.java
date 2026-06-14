package io.odeeo.internal.w0;

/* JADX INFO: loaded from: classes10.dex */
public final class y2<E> extends q1<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final y2<Object> f76241h = new y2<>(new Object[0], 0, null, 0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f76242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f76243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f76244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f76245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f76246g;

    public y2(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f76242c = objArr;
        this.f76243d = objArr2;
        this.f76244e = i11;
        this.f76245f = i10;
        this.f76246g = i12;
    }

    @Override // io.odeeo.internal.w0.d1
    public Object[] a() {
        return this.f76242c;
    }

    @Override // io.odeeo.internal.w0.d1
    public int b() {
        return this.f76246g;
    }

    @Override // io.odeeo.internal.w0.d1
    public int c() {
        return 0;
    }

    @Override // io.odeeo.internal.w0.d1, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        Object[] objArr = this.f76243d;
        if (obj == null || objArr == null) {
            return false;
        }
        int iA = b1.a(obj);
        while (true) {
            int i10 = iA & this.f76244e;
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iA = i10 + 1;
        }
    }

    @Override // io.odeeo.internal.w0.q1
    public h1<E> d() {
        return h1.b(this.f76242c, this.f76246g);
    }

    @Override // io.odeeo.internal.w0.q1
    public boolean e() {
        return true;
    }

    @Override // io.odeeo.internal.w0.q1, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f76245f;
    }

    @Override // io.odeeo.internal.w0.d1
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f76246g;
    }

    @Override // io.odeeo.internal.w0.d1
    public int a(Object[] objArr, int i10) {
        System.arraycopy(this.f76242c, 0, objArr, i10, this.f76246g);
        return i10 + this.f76246g;
    }

    @Override // io.odeeo.internal.w0.q1, io.odeeo.internal.w0.d1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public q3<E> iterator() {
        return asList().iterator();
    }
}
