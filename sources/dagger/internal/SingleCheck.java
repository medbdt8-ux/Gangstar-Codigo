package dagger.internal;

/* JADX INFO: loaded from: classes8.dex */
public final class SingleCheck<T> implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f54374c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile c f54375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f54376b = f54374c;

    private SingleCheck(c cVar) {
        this.f54375a = cVar;
    }

    public static <T> c provider(c cVar) {
        return ((cVar instanceof SingleCheck) || (cVar instanceof DoubleCheck)) ? cVar : new SingleCheck((c) Preconditions.checkNotNull(cVar));
    }

    @Override // dagger.internal.c, gc.a
    public T get() {
        T t10 = (T) this.f54376b;
        if (t10 != f54374c) {
            return t10;
        }
        c cVar = this.f54375a;
        if (cVar == null) {
            return (T) this.f54376b;
        }
        T t11 = (T) cVar.get();
        this.f54376b = t11;
        this.f54375a = null;
        return t11;
    }

    public static <P extends gc.a, T> gc.a provider(P p10) {
        return provider(Providers.asDaggerProvider(p10));
    }
}
