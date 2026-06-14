package io.odeeo.internal.v0;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public abstract class q<T> implements Serializable {
    private static final long serialVersionUID = 0;

    public static class a implements Iterable<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Iterable f75496a;

        /* JADX INFO: renamed from: io.odeeo.internal.v0.q$a$a, reason: collision with other inner class name */
        public class C1023a extends b<T> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Iterator<? extends q<? extends T>> f75497c;

            public C1023a() {
                this.f75497c = (Iterator) u.checkNotNull(a.this.f75496a.iterator());
            }

            @Override // io.odeeo.internal.v0.b
            public T a() {
                while (this.f75497c.hasNext()) {
                    q<? extends T> next = this.f75497c.next();
                    if (next.isPresent()) {
                        return next.get();
                    }
                }
                return b();
            }
        }

        public a(Iterable iterable) {
            this.f75496a = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new C1023a();
        }
    }

    public static <T> q<T> absent() {
        return io.odeeo.internal.v0.a.a();
    }

    public static <T> q<T> fromNullable(T t10) {
        return t10 == null ? absent() : new x(t10);
    }

    public static <T> q<T> of(T t10) {
        return new x(u.checkNotNull(t10));
    }

    public static <T> Iterable<T> presentInstances(Iterable<? extends q<? extends T>> iterable) {
        u.checkNotNull(iterable);
        return new a(iterable);
    }

    public abstract Set<T> asSet();

    public abstract boolean equals(Object obj);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract q<T> or(q<? extends T> qVar);

    public abstract T or(b0<? extends T> b0Var);

    public abstract T or(T t10);

    public abstract T orNull();

    public abstract String toString();

    public abstract <V> q<V> transform(k<? super T, V> kVar);
}
