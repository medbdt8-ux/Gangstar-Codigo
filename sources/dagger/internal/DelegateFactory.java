package dagger.internal;

/* JADX INFO: loaded from: classes8.dex */
public final class DelegateFactory<T> implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f54351a;

    private static void b(DelegateFactory delegateFactory, c cVar) {
        Preconditions.checkNotNull(cVar);
        if (delegateFactory.f54351a != null) {
            throw new IllegalStateException();
        }
        delegateFactory.f54351a = cVar;
    }

    public static <T> void setDelegate(c cVar, c cVar2) {
        b((DelegateFactory) cVar, cVar2);
    }

    c a() {
        return (c) Preconditions.checkNotNull(this.f54351a);
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    public T get() {
        c cVar = this.f54351a;
        if (cVar != null) {
            return (T) cVar.get();
        }
        throw new IllegalStateException();
    }

    @Deprecated
    public void setDelegatedProvider(c cVar) {
        setDelegate((c) this, cVar);
    }

    @Deprecated
    public void setDelegatedProvider(gc.a aVar) {
        setDelegatedProvider(Providers.asDaggerProvider(aVar));
    }

    @Deprecated
    public static <T> void setDelegate(gc.a aVar, gc.a aVar2) {
        b((DelegateFactory) aVar, Providers.asDaggerProvider(aVar2));
    }
}
