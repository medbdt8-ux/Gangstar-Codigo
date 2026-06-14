package io.odeeo.internal.h1;

/* JADX INFO: loaded from: classes10.dex */
public final class l<T> implements k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f72439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f72440b = true;

    public l(T t10) {
        this.f72439a = t10;
    }

    @Override // io.odeeo.internal.h1.k
    public T getValue() {
        return this.f72439a;
    }

    @Override // io.odeeo.internal.h1.k
    public boolean isSetByUser() {
        return this.f72440b;
    }
}
