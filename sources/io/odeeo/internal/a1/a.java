package io.odeeo.internal.a1;

/* JADX INFO: loaded from: classes10.dex */
public final class a<T> implements c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public io.odeeo.internal.n2.a<T> f70290a;

    public static <T> void setDelegate(io.odeeo.internal.n2.a<T> aVar, io.odeeo.internal.n2.a<T> aVar2) {
        e.checkNotNull(aVar2);
        a aVar3 = (a) aVar;
        if (aVar3.f70290a != null) {
            throw new IllegalStateException();
        }
        aVar3.f70290a = aVar2;
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public T get() {
        io.odeeo.internal.n2.a<T> aVar = this.f70290a;
        if (aVar != null) {
            return aVar.get();
        }
        throw new IllegalStateException();
    }

    @Deprecated
    public void setDelegatedProvider(io.odeeo.internal.n2.a<T> aVar) {
        setDelegate(this, aVar);
    }
}
