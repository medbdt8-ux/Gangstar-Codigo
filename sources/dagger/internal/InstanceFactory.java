package dagger.internal;

/* JADX INFO: loaded from: classes8.dex */
public final class InstanceFactory<T> implements b, n6.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InstanceFactory f54355b = new InstanceFactory(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f54356a;

    private InstanceFactory(Object obj) {
        this.f54356a = obj;
    }

    private static InstanceFactory a() {
        return f54355b;
    }

    public static <T> b create(T t10) {
        return new InstanceFactory(Preconditions.checkNotNull(t10, "instance cannot be null"));
    }

    public static <T> b createNullable(T t10) {
        return t10 == null ? a() : new InstanceFactory(t10);
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    public T get() {
        return (T) this.f54356a;
    }
}
