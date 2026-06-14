package io.odeeo.internal.a1;

/* JADX INFO: loaded from: classes10.dex */
public final class b<T> implements io.odeeo.internal.n2.a<T>, io.odeeo.internal.z0.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f70291c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ boolean f70292d = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile io.odeeo.internal.n2.a<T> f70293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f70294b = f70291c;

    public b(io.odeeo.internal.n2.a<T> aVar) {
        if (!f70292d && aVar == null) {
            throw new AssertionError();
        }
        this.f70293a = aVar;
    }

    public static Object a(Object obj, Object obj2) {
        if (obj == f70291c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    public static <P extends io.odeeo.internal.n2.a<T>, T> io.odeeo.internal.z0.a<T> lazy(P p10) {
        return p10 instanceof io.odeeo.internal.z0.a ? (io.odeeo.internal.z0.a) p10 : new b((io.odeeo.internal.n2.a) e.checkNotNull(p10));
    }

    public static <P extends io.odeeo.internal.n2.a<T>, T> io.odeeo.internal.n2.a<T> provider(P p10) {
        e.checkNotNull(p10);
        return p10 instanceof b ? p10 : new b(p10);
    }

    @Override // io.odeeo.internal.n2.a
    public T get() {
        T t10 = (T) this.f70294b;
        Object obj = f70291c;
        if (t10 == obj) {
            synchronized (this) {
                try {
                    t10 = (T) this.f70294b;
                    if (t10 == obj) {
                        t10 = this.f70293a.get();
                        this.f70294b = a(this.f70294b, t10);
                        this.f70293a = null;
                    }
                } finally {
                }
            }
        }
        return t10;
    }
}
