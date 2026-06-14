package io.odeeo.internal.w0;

import java.lang.Comparable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes10.dex */
public final class s2<C extends Comparable> extends t2 implements io.odeeo.internal.v0.v<C> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s2<Comparable> f76101c = new s2<>(b0.b(), b0.a());
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0<C> f76102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0<C> f76103b;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76104a;

        static {
            int[] iArr = new int[o.values().length];
            f76104a = iArr;
            try {
                iArr[o.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f76104a[o.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public s2(b0<C> b0Var, b0<C> b0Var2) {
        this.f76102a = (b0) io.odeeo.internal.v0.u.checkNotNull(b0Var);
        this.f76103b = (b0) io.odeeo.internal.v0.u.checkNotNull(b0Var2);
        if (b0Var.compareTo((b0) b0Var2) > 0 || b0Var == b0.a() || b0Var2 == b0.b()) {
            throw new IllegalArgumentException("Invalid range: " + b(b0Var, b0Var2));
        }
    }

    public static <C extends Comparable<?>> s2<C> a(b0<C> b0Var, b0<C> b0Var2) {
        return new s2<>(b0Var, b0Var2);
    }

    public static <C extends Comparable<?>> s2<C> all() {
        return (s2<C>) f76101c;
    }

    public static <C extends Comparable<?>> s2<C> atLeast(C c10) {
        return a(b0.b(c10), b0.a());
    }

    public static <C extends Comparable<?>> s2<C> atMost(C c10) {
        return a(b0.b(), b0.a(c10));
    }

    public static String b(b0<?> b0Var, b0<?> b0Var2) {
        StringBuilder sb2 = new StringBuilder(16);
        b0Var.a(sb2);
        sb2.append("..");
        b0Var2.b(sb2);
        return sb2.toString();
    }

    public static <C extends Comparable<?>> s2<C> closed(C c10, C c11) {
        return a(b0.b(c10), b0.a(c11));
    }

    public static <C extends Comparable<?>> s2<C> closedOpen(C c10, C c11) {
        return a(b0.b(c10), b0.b(c11));
    }

    public static <C extends Comparable<?>> s2<C> downTo(C c10, o oVar) {
        int i10 = a.f76104a[oVar.ordinal()];
        if (i10 == 1) {
            return greaterThan(c10);
        }
        if (i10 == 2) {
            return atLeast(c10);
        }
        throw new AssertionError();
    }

    public static <C extends Comparable<?>> s2<C> encloseAll(Iterable<C> iterable) {
        io.odeeo.internal.v0.u.checkNotNull(iterable);
        if (iterable instanceof SortedSet) {
            SortedSet sortedSetA = a(iterable);
            Comparator comparator = sortedSetA.comparator();
            if (p2.natural().equals(comparator) || comparator == null) {
                return closed((Comparable) sortedSetA.first(), (Comparable) sortedSetA.last());
            }
        }
        Iterator<C> it = iterable.iterator();
        Comparable comparable = (Comparable) io.odeeo.internal.v0.u.checkNotNull(it.next());
        Comparable comparable2 = comparable;
        while (it.hasNext()) {
            Comparable comparable3 = (Comparable) io.odeeo.internal.v0.u.checkNotNull(it.next());
            comparable = (Comparable) p2.natural().min(comparable, comparable3);
            comparable2 = (Comparable) p2.natural().max(comparable2, comparable3);
        }
        return closed(comparable, comparable2);
    }

    public static <C extends Comparable<?>> s2<C> greaterThan(C c10) {
        return a(b0.a(c10), b0.a());
    }

    public static <C extends Comparable<?>> s2<C> lessThan(C c10) {
        return a(b0.b(), b0.b(c10));
    }

    public static <C extends Comparable<?>> s2<C> open(C c10, C c11) {
        return a(b0.a(c10), b0.b(c11));
    }

    public static <C extends Comparable<?>> s2<C> openClosed(C c10, C c11) {
        return a(b0.a(c10), b0.a(c11));
    }

    public static <C extends Comparable<?>> s2<C> range(C c10, o oVar, C c11, o oVar2) {
        io.odeeo.internal.v0.u.checkNotNull(oVar);
        io.odeeo.internal.v0.u.checkNotNull(oVar2);
        o oVar3 = o.OPEN;
        return a(oVar == oVar3 ? b0.a(c10) : b0.b(c10), oVar2 == oVar3 ? b0.b(c11) : b0.a(c11));
    }

    public static <C extends Comparable<?>> s2<C> singleton(C c10) {
        return closed(c10, c10);
    }

    public static <C extends Comparable<?>> s2<C> upTo(C c10, o oVar) {
        int i10 = a.f76104a[oVar.ordinal()];
        if (i10 == 1) {
            return lessThan(c10);
        }
        if (i10 == 2) {
            return atMost(c10);
        }
        throw new AssertionError();
    }

    public s2<C> canonical(c0<C> c0Var) {
        io.odeeo.internal.v0.u.checkNotNull(c0Var);
        b0<C> b0VarA = this.f76102a.a(c0Var);
        b0<C> b0VarA2 = this.f76103b.a(c0Var);
        return (b0VarA == this.f76102a && b0VarA2 == this.f76103b) ? this : a((b0) b0VarA, (b0) b0VarA2);
    }

    public boolean contains(C c10) {
        io.odeeo.internal.v0.u.checkNotNull(c10);
        return this.f76102a.c(c10) && !this.f76103b.c(c10);
    }

    public boolean containsAll(Iterable<? extends C> iterable) {
        if (v1.isEmpty(iterable)) {
            return true;
        }
        if (iterable instanceof SortedSet) {
            SortedSet sortedSetA = a(iterable);
            Comparator comparator = sortedSetA.comparator();
            if (p2.natural().equals(comparator) || comparator == null) {
                return contains((Comparable) sortedSetA.first()) && contains((Comparable) sortedSetA.last());
            }
        }
        Iterator<? extends C> it = iterable.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public boolean encloses(s2<C> s2Var) {
        return this.f76102a.compareTo((b0) s2Var.f76102a) <= 0 && this.f76103b.compareTo((b0) s2Var.f76103b) >= 0;
    }

    @Override // io.odeeo.internal.v0.v
    public boolean equals(Object obj) {
        if (!(obj instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) obj;
        return this.f76102a.equals(s2Var.f76102a) && this.f76103b.equals(s2Var.f76103b);
    }

    public s2<C> gap(s2<C> s2Var) {
        boolean z10 = this.f76102a.compareTo((b0) s2Var.f76102a) < 0;
        s2<C> s2Var2 = z10 ? this : s2Var;
        if (!z10) {
            s2Var = this;
        }
        return a((b0) s2Var2.f76103b, (b0) s2Var.f76102a);
    }

    public boolean hasLowerBound() {
        return this.f76102a != b0.b();
    }

    public boolean hasUpperBound() {
        return this.f76103b != b0.a();
    }

    public int hashCode() {
        return (this.f76102a.hashCode() * 31) + this.f76103b.hashCode();
    }

    public s2<C> intersection(s2<C> s2Var) {
        int iCompareTo = this.f76102a.compareTo((b0) s2Var.f76102a);
        int iCompareTo2 = this.f76103b.compareTo((b0) s2Var.f76103b);
        if (iCompareTo >= 0 && iCompareTo2 <= 0) {
            return this;
        }
        if (iCompareTo > 0 || iCompareTo2 < 0) {
            return a((b0) (iCompareTo >= 0 ? this.f76102a : s2Var.f76102a), (b0) (iCompareTo2 <= 0 ? this.f76103b : s2Var.f76103b));
        }
        return s2Var;
    }

    public boolean isConnected(s2<C> s2Var) {
        return this.f76102a.compareTo((b0) s2Var.f76103b) <= 0 && s2Var.f76102a.compareTo((b0) this.f76103b) <= 0;
    }

    public boolean isEmpty() {
        return this.f76102a.equals(this.f76103b);
    }

    public o lowerBoundType() {
        return this.f76102a.d();
    }

    public C lowerEndpoint() {
        return (C) this.f76102a.c();
    }

    public Object readResolve() {
        return equals(f76101c) ? all() : this;
    }

    public s2<C> span(s2<C> s2Var) {
        int iCompareTo = this.f76102a.compareTo((b0) s2Var.f76102a);
        int iCompareTo2 = this.f76103b.compareTo((b0) s2Var.f76103b);
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return this;
        }
        if (iCompareTo < 0 || iCompareTo2 > 0) {
            return a((b0) (iCompareTo <= 0 ? this.f76102a : s2Var.f76102a), (b0) (iCompareTo2 >= 0 ? this.f76103b : s2Var.f76103b));
        }
        return s2Var;
    }

    public String toString() {
        return b(this.f76102a, this.f76103b);
    }

    public o upperBoundType() {
        return this.f76103b.e();
    }

    public C upperEndpoint() {
        return (C) this.f76103b.c();
    }

    public static <T> SortedSet<T> a(Iterable<T> iterable) {
        return (SortedSet) iterable;
    }

    @Override // io.odeeo.internal.v0.v
    @Deprecated
    public boolean apply(C c10) {
        return contains(c10);
    }

    public static int a(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }
}
