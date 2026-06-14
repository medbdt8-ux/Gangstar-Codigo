package dagger.internal;

/* JADX INFO: loaded from: classes8.dex */
public final class ProviderOfLazy<T> implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f54366a;

    private ProviderOfLazy(c cVar) {
        this.f54366a = cVar;
    }

    public static <T> c create(c cVar) {
        return new ProviderOfLazy((c) Preconditions.checkNotNull(cVar));
    }

    @Deprecated
    public static <T> c create(gc.a aVar) {
        return create(Providers.asDaggerProvider(aVar));
    }

    @Override // dagger.internal.c, gc.a
    public n6.a get() {
        return DoubleCheck.lazy(this.f54366a);
    }
}
