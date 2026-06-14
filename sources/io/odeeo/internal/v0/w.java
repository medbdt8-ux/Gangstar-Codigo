package io.odeeo.internal.v0;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public final class w {

    public static class b<T> implements v<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<? extends v<? super T>> f75502a;

        @Override // io.odeeo.internal.v0.v
        public boolean apply(T t10) {
            for (int i10 = 0; i10 < this.f75502a.size(); i10++) {
                if (!this.f75502a.get(i10).apply(t10)) {
                    return false;
                }
            }
            return true;
        }

        @Override // io.odeeo.internal.v0.v
        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f75502a.equals(((b) obj).f75502a);
            }
            return false;
        }

        public int hashCode() {
            return this.f75502a.hashCode() + 306654252;
        }

        public String toString() {
            return w.b("and", this.f75502a);
        }

        public b(List<? extends v<? super T>> list) {
            this.f75502a = list;
        }
    }

    public static class c<A, B> implements v<A>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v<B> f75503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.v0.k<A, ? extends B> f75504b;

        @Override // io.odeeo.internal.v0.v
        public boolean apply(A a10) {
            return this.f75503a.apply(this.f75504b.apply(a10));
        }

        @Override // io.odeeo.internal.v0.v
        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f75504b.equals(cVar.f75504b) && this.f75503a.equals(cVar.f75503a);
        }

        public int hashCode() {
            return this.f75504b.hashCode() ^ this.f75503a.hashCode();
        }

        public String toString() {
            return this.f75503a + "(" + this.f75504b + ")";
        }

        public c(v<B> vVar, io.odeeo.internal.v0.k<A, ? extends B> kVar) {
            this.f75503a = (v) u.checkNotNull(vVar);
            this.f75504b = (io.odeeo.internal.v0.k) u.checkNotNull(kVar);
        }
    }

    public static class d extends e {
        private static final long serialVersionUID = 0;

        public d(String str) {
            super(t.a(str));
        }

        @Override // io.odeeo.internal.v0.w.e
        public String toString() {
            return "Predicates.containsPattern(" + this.f75505a.pattern() + ")";
        }
    }

    public static class e implements v<CharSequence>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.v0.g f75505a;

        public e(io.odeeo.internal.v0.g gVar) {
            this.f75505a = (io.odeeo.internal.v0.g) u.checkNotNull(gVar);
        }

        @Override // io.odeeo.internal.v0.v
        public boolean equals(Object obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return p.equal(this.f75505a.pattern(), eVar.f75505a.pattern()) && this.f75505a.flags() == eVar.f75505a.flags();
        }

        public int hashCode() {
            return p.hashCode(this.f75505a.pattern(), Integer.valueOf(this.f75505a.flags()));
        }

        public String toString() {
            return "Predicates.contains(" + o.toStringHelper(this.f75505a).add("pattern", this.f75505a.pattern()).add("pattern.flags", this.f75505a.flags()).toString() + ")";
        }

        @Override // io.odeeo.internal.v0.v
        public boolean apply(CharSequence charSequence) {
            return this.f75505a.matcher(charSequence).find();
        }
    }

    public static class f<T> implements v<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Collection<?> f75506a;

        @Override // io.odeeo.internal.v0.v
        public boolean apply(T t10) {
            try {
                return this.f75506a.contains(t10);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // io.odeeo.internal.v0.v
        public boolean equals(Object obj) {
            if (obj instanceof f) {
                return this.f75506a.equals(((f) obj).f75506a);
            }
            return false;
        }

        public int hashCode() {
            return this.f75506a.hashCode();
        }

        public String toString() {
            return "Predicates.in(" + this.f75506a + ")";
        }

        public f(Collection<?> collection) {
            this.f75506a = (Collection) u.checkNotNull(collection);
        }
    }

    public static class g implements v<Object>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f75507a;

        @Override // io.odeeo.internal.v0.v
        public boolean apply(Object obj) {
            return this.f75507a.isInstance(obj);
        }

        @Override // io.odeeo.internal.v0.v
        public boolean equals(Object obj) {
            return (obj instanceof g) && this.f75507a == ((g) obj).f75507a;
        }

        public int hashCode() {
            return this.f75507a.hashCode();
        }

        public String toString() {
            return "Predicates.instanceOf(" + this.f75507a.getName() + ")";
        }

        public g(Class<?> cls) {
            this.f75507a = (Class) u.checkNotNull(cls);
        }
    }

    public static class h<T> implements v<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f75508a;

        @Override // io.odeeo.internal.v0.v
        public boolean apply(T t10) {
            return this.f75508a.equals(t10);
        }

        @Override // io.odeeo.internal.v0.v
        public boolean equals(Object obj) {
            if (obj instanceof h) {
                return this.f75508a.equals(((h) obj).f75508a);
            }
            return false;
        }

        public int hashCode() {
            return this.f75508a.hashCode();
        }

        public String toString() {
            return "Predicates.equalTo(" + this.f75508a + ")";
        }

        public h(T t10) {
            this.f75508a = t10;
        }
    }

    public static class i<T> implements v<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v<T> f75509a;

        public i(v<T> vVar) {
            this.f75509a = (v) u.checkNotNull(vVar);
        }

        @Override // io.odeeo.internal.v0.v
        public boolean apply(T t10) {
            return !this.f75509a.apply(t10);
        }

        @Override // io.odeeo.internal.v0.v
        public boolean equals(Object obj) {
            if (obj instanceof i) {
                return this.f75509a.equals(((i) obj).f75509a);
            }
            return false;
        }

        public int hashCode() {
            return ~this.f75509a.hashCode();
        }

        public String toString() {
            return "Predicates.not(" + this.f75509a + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class j implements v<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f75510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f75511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final j f75512c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final j f75513d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ j[] f75514e;

        public enum a extends j {
            public a(String str, int i10) {
                super(str, i10);
            }

            @Override // io.odeeo.internal.v0.w.j, io.odeeo.internal.v0.v
            public boolean apply(Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        }

        public enum b extends j {
            public b(String str, int i10) {
                super(str, i10);
            }

            @Override // io.odeeo.internal.v0.w.j, io.odeeo.internal.v0.v
            public boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        }

        public enum c extends j {
            public c(String str, int i10) {
                super(str, i10);
            }

            @Override // io.odeeo.internal.v0.w.j, io.odeeo.internal.v0.v
            public boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        }

        public enum d extends j {
            public d(String str, int i10) {
                super(str, i10);
            }

            @Override // io.odeeo.internal.v0.w.j, io.odeeo.internal.v0.v
            public boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        }

        static {
            a aVar = new a("ALWAYS_TRUE", 0);
            f75510a = aVar;
            b bVar = new b("ALWAYS_FALSE", 1);
            f75511b = bVar;
            c cVar = new c("IS_NULL", 2);
            f75512c = cVar;
            d dVar = new d("NOT_NULL", 3);
            f75513d = dVar;
            f75514e = new j[]{aVar, bVar, cVar, dVar};
        }

        public j(String str, int i10) {
        }

        public static j valueOf(String str) {
            return (j) Enum.valueOf(j.class, str);
        }

        public static j[] values() {
            return (j[]) f75514e.clone();
        }

        public <T> v<T> a() {
            return this;
        }

        @Override // io.odeeo.internal.v0.v
        public abstract /* synthetic */ boolean apply(Object obj);
    }

    public static class k<T> implements v<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<? extends v<? super T>> f75515a;

        @Override // io.odeeo.internal.v0.v
        public boolean apply(T t10) {
            for (int i10 = 0; i10 < this.f75515a.size(); i10++) {
                if (this.f75515a.get(i10).apply(t10)) {
                    return true;
                }
            }
            return false;
        }

        @Override // io.odeeo.internal.v0.v
        public boolean equals(Object obj) {
            if (obj instanceof k) {
                return this.f75515a.equals(((k) obj).f75515a);
            }
            return false;
        }

        public int hashCode() {
            return this.f75515a.hashCode() + 87855567;
        }

        public String toString() {
            return w.b("or", this.f75515a);
        }

        public k(List<? extends v<? super T>> list) {
            this.f75515a = list;
        }
    }

    public static class l implements v<Class<?>>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f75516a;

        @Override // io.odeeo.internal.v0.v
        public boolean equals(Object obj) {
            return (obj instanceof l) && this.f75516a == ((l) obj).f75516a;
        }

        public int hashCode() {
            return this.f75516a.hashCode();
        }

        public String toString() {
            return "Predicates.subtypeOf(" + this.f75516a.getName() + ")";
        }

        public l(Class<?> cls) {
            this.f75516a = (Class) u.checkNotNull(cls);
        }

        @Override // io.odeeo.internal.v0.v
        public boolean apply(Class<?> cls) {
            return this.f75516a.isAssignableFrom(cls);
        }
    }

    public static <T> v<T> alwaysFalse() {
        return j.f75511b.a();
    }

    public static <T> v<T> alwaysTrue() {
        return j.f75510a.a();
    }

    public static <T> v<T> and(Iterable<? extends v<? super T>> iterable) {
        return new b(a(iterable));
    }

    public static String b(String str, Iterable<?> iterable) {
        StringBuilder sb2 = new StringBuilder("Predicates.");
        sb2.append(str);
        sb2.append('(');
        boolean z10 = true;
        for (Object obj : iterable) {
            if (!z10) {
                sb2.append(',');
            }
            sb2.append(obj);
            z10 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static <A, B> v<A> compose(v<B> vVar, io.odeeo.internal.v0.k<A, ? extends B> kVar) {
        return new c(vVar, kVar);
    }

    public static v<CharSequence> contains(Pattern pattern) {
        return new e(new m(pattern));
    }

    public static v<CharSequence> containsPattern(String str) {
        return new d(str);
    }

    public static <T> v<T> equalTo(T t10) {
        return t10 == null ? isNull() : new h(t10);
    }

    public static <T> v<T> in(Collection<? extends T> collection) {
        return new f(collection);
    }

    public static v<Object> instanceOf(Class<?> cls) {
        return new g(cls);
    }

    public static <T> v<T> isNull() {
        return j.f75512c.a();
    }

    public static <T> v<T> not(v<T> vVar) {
        return new i(vVar);
    }

    public static <T> v<T> notNull() {
        return j.f75513d.a();
    }

    public static <T> v<T> or(Iterable<? extends v<? super T>> iterable) {
        return new k(a(iterable));
    }

    public static v<Class<?>> subtypeOf(Class<?> cls) {
        return new l(cls);
    }

    public static <T> List<v<? super T>> a(v<? super T> vVar, v<? super T> vVar2) {
        return Arrays.asList(vVar, vVar2);
    }

    @SafeVarargs
    public static <T> v<T> and(v<? super T>... vVarArr) {
        return new b(a(vVarArr));
    }

    @SafeVarargs
    public static <T> v<T> or(v<? super T>... vVarArr) {
        return new k(a(vVarArr));
    }

    public static <T> List<T> a(T... tArr) {
        return a(Arrays.asList(tArr));
    }

    public static <T> v<T> and(v<? super T> vVar, v<? super T> vVar2) {
        return new b(a((v) u.checkNotNull(vVar), (v) u.checkNotNull(vVar2)));
    }

    public static <T> v<T> or(v<? super T> vVar, v<? super T> vVar2) {
        return new k(a((v) u.checkNotNull(vVar), (v) u.checkNotNull(vVar2)));
    }

    public static <T> List<T> a(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(u.checkNotNull(it.next()));
        }
        return arrayList;
    }
}
