package io.odeeo.internal.h1;

/* JADX INFO: loaded from: classes10.dex */
public final class d<T> implements k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f72410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f72411b;

    public d(T t10) {
        this.f72410a = t10;
    }

    @Override // io.odeeo.internal.h1.k
    public T getValue() {
        return this.f72410a;
    }

    @Override // io.odeeo.internal.h1.k
    public boolean isSetByUser() {
        return this.f72411b;
    }
}
