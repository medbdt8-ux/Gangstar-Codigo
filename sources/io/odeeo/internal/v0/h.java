package io.odeeo.internal.v0;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public abstract class h<A, B> implements k<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f75458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient h<B, A> f75459b;

    public class a implements Iterable<B> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Iterable f75460a;

        /* JADX INFO: renamed from: io.odeeo.internal.v0.h$a$a, reason: collision with other inner class name */
        public class C1022a implements Iterator<B> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Iterator<? extends A> f75462a;

            public C1022a() {
                this.f75462a = a.this.f75460a.iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f75462a.hasNext();
            }

            @Override // java.util.Iterator
            public B next() {
                return (B) h.this.convert(this.f75462a.next());
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f75462a.remove();
            }
        }

        public a(Iterable iterable) {
            this.f75460a = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<B> iterator() {
            return new C1022a();
        }
    }

    public static final class b<A, B, C> extends h<A, C> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h<A, B> f75464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final h<B, C> f75465d;

        public b(h<A, B> hVar, h<B, C> hVar2) {
            this.f75464c = hVar;
            this.f75465d = hVar2;
        }

        @Override // io.odeeo.internal.v0.h
        public A a(C c10) {
            return (A) this.f75464c.a(this.f75465d.a(c10));
        }

        @Override // io.odeeo.internal.v0.h
        public C b(A a10) {
            return (C) this.f75465d.b(this.f75464c.b(a10));
        }

        @Override // io.odeeo.internal.v0.h
        public A c(C c10) {
            throw new AssertionError();
        }

        @Override // io.odeeo.internal.v0.h
        public C d(A a10) {
            throw new AssertionError();
        }

        @Override // io.odeeo.internal.v0.h, io.odeeo.internal.v0.k
        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f75464c.equals(bVar.f75464c) && this.f75465d.equals(bVar.f75465d);
        }

        public int hashCode() {
            return (this.f75464c.hashCode() * 31) + this.f75465d.hashCode();
        }

        public String toString() {
            return this.f75464c + ".andThen(" + this.f75465d + ")";
        }
    }

    public static final class c<A, B> extends h<A, B> implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final k<? super A, ? extends B> f75466c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final k<? super B, ? extends A> f75467d;

        public /* synthetic */ c(k kVar, k kVar2, a aVar) {
            this(kVar, kVar2);
        }

        @Override // io.odeeo.internal.v0.h
        public A c(B b10) {
            return this.f75467d.apply(b10);
        }

        @Override // io.odeeo.internal.v0.h
        public B d(A a10) {
            return this.f75466c.apply(a10);
        }

        @Override // io.odeeo.internal.v0.h, io.odeeo.internal.v0.k
        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f75466c.equals(cVar.f75466c) && this.f75467d.equals(cVar.f75467d);
        }

        public int hashCode() {
            return (this.f75466c.hashCode() * 31) + this.f75467d.hashCode();
        }

        public String toString() {
            return "Converter.from(" + this.f75466c + ", " + this.f75467d + ")";
        }

        public c(k<? super A, ? extends B> kVar, k<? super B, ? extends A> kVar2) {
            this.f75466c = (k) u.checkNotNull(kVar);
            this.f75467d = (k) u.checkNotNull(kVar2);
        }
    }

    public static final class d<T> extends h<T, T> implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f75468c = new d();
        private static final long serialVersionUID = 0;

        private Object readResolve() {
            return f75468c;
        }

        @Override // io.odeeo.internal.v0.h
        public <S> h<T, S> a(h<T, S> hVar) {
            return (h) u.checkNotNull(hVar, "otherConverter");
        }

        @Override // io.odeeo.internal.v0.h
        public T c(T t10) {
            return t10;
        }

        @Override // io.odeeo.internal.v0.h
        public T d(T t10) {
            return t10;
        }

        @Override // io.odeeo.internal.v0.h
        public d<T> reverse() {
            return this;
        }

        public String toString() {
            return "Converter.identity()";
        }
    }

    public static final class e<A, B> extends h<B, A> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h<A, B> f75469c;

        public e(h<A, B> hVar) {
            this.f75469c = hVar;
        }

        @Override // io.odeeo.internal.v0.h
        public B a(A a10) {
            return this.f75469c.b(a10);
        }

        @Override // io.odeeo.internal.v0.h
        public A b(B b10) {
            return this.f75469c.a(b10);
        }

        @Override // io.odeeo.internal.v0.h
        public B c(A a10) {
            throw new AssertionError();
        }

        @Override // io.odeeo.internal.v0.h
        public A d(B b10) {
            throw new AssertionError();
        }

        @Override // io.odeeo.internal.v0.h, io.odeeo.internal.v0.k
        public boolean equals(Object obj) {
            if (obj instanceof e) {
                return this.f75469c.equals(((e) obj).f75469c);
            }
            return false;
        }

        public int hashCode() {
            return ~this.f75469c.hashCode();
        }

        @Override // io.odeeo.internal.v0.h
        public h<A, B> reverse() {
            return this.f75469c;
        }

        public String toString() {
            return this.f75469c + ".reverse()";
        }
    }

    public h() {
        this(true);
    }

    public static <A, B> h<A, B> from(k<? super A, ? extends B> kVar, k<? super B, ? extends A> kVar2) {
        return new c(kVar, kVar2, null);
    }

    public static <T> h<T, T> identity() {
        return d.f75468c;
    }

    public A a(B b10) {
        if (!this.f75458a) {
            return c(b10);
        }
        if (b10 == null) {
            return null;
        }
        return (A) u.checkNotNull(c(b10));
    }

    public final <C> h<A, C> andThen(h<B, C> hVar) {
        return a((h) hVar);
    }

    @Override // io.odeeo.internal.v0.k
    @Deprecated
    public final B apply(A a10) {
        return convert(a10);
    }

    public B b(A a10) {
        if (!this.f75458a) {
            return d(a10);
        }
        if (a10 == null) {
            return null;
        }
        return (B) u.checkNotNull(d(a10));
    }

    public abstract A c(B b10);

    public final B convert(A a10) {
        return b(a10);
    }

    public Iterable<B> convertAll(Iterable<? extends A> iterable) {
        u.checkNotNull(iterable, "fromIterable");
        return new a(iterable);
    }

    public abstract B d(A a10);

    @Override // io.odeeo.internal.v0.k
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public h<B, A> reverse() {
        h<B, A> hVar = this.f75459b;
        if (hVar != null) {
            return hVar;
        }
        e eVar = new e(this);
        this.f75459b = eVar;
        return eVar;
    }

    public h(boolean z10) {
        this.f75458a = z10;
    }

    public <C> h<A, C> a(h<B, C> hVar) {
        return new b(this, (h) u.checkNotNull(hVar));
    }
}
