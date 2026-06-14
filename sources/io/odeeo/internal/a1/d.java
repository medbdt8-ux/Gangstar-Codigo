package io.odeeo.internal.a1;

/* JADX INFO: loaded from: classes10.dex */
public final class d<T> implements c<T>, io.odeeo.internal.z0.a<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d<Object> f70295b = new d<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f70296a;

    public d(T t10) {
        this.f70296a = t10;
    }

    public static <T> d<T> a() {
        return (d<T>) f70295b;
    }

    public static <T> c<T> create(T t10) {
        return new d(e.checkNotNull(t10, "instance cannot be null"));
    }

    public static <T> c<T> createNullable(T t10) {
        return t10 == null ? a() : new d(t10);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public T get() {
        return this.f70296a;
    }
}
