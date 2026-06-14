package dagger.internal;

/* JADX INFO: loaded from: classes8.dex */
public final class DoubleCheck<T> implements c, n6.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f54352c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile c f54353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f54354b = f54352c;

    private DoubleCheck(c cVar) {
        this.f54353a = cVar;
    }

    private synchronized Object a() {
        Object obj;
        obj = this.f54354b;
        if (obj == f54352c) {
            obj = this.f54353a.get();
            this.f54354b = b(this.f54354b, obj);
            this.f54353a = null;
        }
        return obj;
    }

    private static Object b(Object obj, Object obj2) {
        if (obj == f54352c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    public static <T> n6.a lazy(c cVar) {
        return cVar instanceof n6.a ? (n6.a) cVar : new DoubleCheck((c) Preconditions.checkNotNull(cVar));
    }

    public static <T> c provider(c cVar) {
        Preconditions.checkNotNull(cVar);
        return cVar instanceof DoubleCheck ? cVar : new DoubleCheck(cVar);
    }

    @Override // dagger.internal.c, gc.a
    public T get() {
        T t10 = (T) this.f54354b;
        return t10 == f54352c ? (T) a() : t10;
    }

    public static <P extends gc.a, T> n6.a lazy(P p10) {
        return lazy(Providers.asDaggerProvider(p10));
    }

    @Deprecated
    public static <P extends gc.a, T> gc.a provider(P p10) {
        return provider(Providers.asDaggerProvider(p10));
    }
}
