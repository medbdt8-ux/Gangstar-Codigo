package io.odeeo.internal.w0;

/* JADX INFO: loaded from: classes10.dex */
public final class f3<E> extends q1<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient E f75837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient int f75838d;

    public f3(E e10) {
        this.f75837c = (E) io.odeeo.internal.v0.u.checkNotNull(e10);
    }

    @Override // io.odeeo.internal.w0.d1
    public int a(Object[] objArr, int i10) {
        objArr[i10] = this.f75837c;
        return i10 + 1;
    }

    @Override // io.odeeo.internal.w0.d1, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f75837c.equals(obj);
    }

    @Override // io.odeeo.internal.w0.q1
    public h1<E> d() {
        return h1.of((Object) this.f75837c);
    }

    @Override // io.odeeo.internal.w0.q1
    public boolean e() {
        return this.f75838d != 0;
    }

    @Override // io.odeeo.internal.w0.q1, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i10 = this.f75838d;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = this.f75837c.hashCode();
        this.f75838d = iHashCode;
        return iHashCode;
    }

    @Override // io.odeeo.internal.w0.d1
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f75837c.toString() + ']';
    }

    @Override // io.odeeo.internal.w0.q1, io.odeeo.internal.w0.d1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public q3<E> iterator() {
        return w1.singletonIterator(this.f75837c);
    }

    public f3(E e10, int i10) {
        this.f75837c = e10;
        this.f75838d = i10;
    }
}
