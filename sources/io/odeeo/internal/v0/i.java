package io.odeeo.internal.v0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class i<T> {

    public static final class b extends i<Object> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f75470a = new b();
        private static final long serialVersionUID = 1;

        private Object readResolve() {
            return f75470a;
        }

        @Override // io.odeeo.internal.v0.i
        public boolean a(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // io.odeeo.internal.v0.i
        public int a(Object obj) {
            return obj.hashCode();
        }
    }

    public static final class c<T> implements v<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i<T> f75471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f75472b;

        public c(i<T> iVar, T t10) {
            this.f75471a = (i) u.checkNotNull(iVar);
            this.f75472b = t10;
        }

        @Override // io.odeeo.internal.v0.v
        public boolean apply(T t10) {
            return this.f75471a.equivalent(t10, this.f75472b);
        }

        @Override // io.odeeo.internal.v0.v
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f75471a.equals(cVar.f75471a) && p.equal(this.f75472b, cVar.f75472b);
        }

        public int hashCode() {
            return p.hashCode(this.f75471a, this.f75472b);
        }

        public String toString() {
            return this.f75471a + ".equivalentTo(" + this.f75472b + ")";
        }
    }

    public static final class d extends i<Object> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f75473a = new d();
        private static final long serialVersionUID = 1;

        private Object readResolve() {
            return f75473a;
        }

        @Override // io.odeeo.internal.v0.i
        public boolean a(Object obj, Object obj2) {
            return false;
        }

        @Override // io.odeeo.internal.v0.i
        public int a(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    public static final class e<T> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i<? super T> f75474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f75475b;

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (this.f75474a.equals(eVar.f75474a)) {
                return this.f75474a.equivalent(this.f75475b, eVar.f75475b);
            }
            return false;
        }

        public T get() {
            return this.f75475b;
        }

        public int hashCode() {
            return this.f75474a.hash(this.f75475b);
        }

        public String toString() {
            return this.f75474a + ".wrap(" + this.f75475b + ")";
        }

        public e(i<? super T> iVar, T t10) {
            this.f75474a = (i) u.checkNotNull(iVar);
            this.f75475b = t10;
        }
    }

    public static i<Object> equals() {
        return b.f75470a;
    }

    public static i<Object> identity() {
        return d.f75473a;
    }

    public abstract int a(T t10);

    public abstract boolean a(T t10, T t11);

    public final boolean equivalent(T t10, T t11) {
        if (t10 == t11) {
            return true;
        }
        if (t10 == null || t11 == null) {
            return false;
        }
        return a(t10, t11);
    }

    public final v<T> equivalentTo(T t10) {
        return new c(this, t10);
    }

    public final int hash(T t10) {
        if (t10 == null) {
            return 0;
        }
        return a(t10);
    }

    public final <F> i<F> onResultOf(k<F, ? extends T> kVar) {
        return new l(kVar, this);
    }

    public final <S extends T> i<Iterable<S>> pairwise() {
        return new r(this);
    }

    public final <S extends T> e<S> wrap(S s10) {
        return new e<>(s10);
    }
}
