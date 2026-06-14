package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
abstract class Cut<C extends Comparable> implements Comparable<Cut<C>>, Serializable {
    private static final long serialVersionUID = 0;
    final C endpoint;

    private static final class AboveAll extends Cut<Comparable<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final AboveAll f26515a = new AboveAll();
        private static final long serialVersionUID = 0;

        private AboveAll() {
            super("");
        }

        private Object readResolve() {
            return f26515a;
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public int compareTo(Cut<Comparable<?>> cut) {
            return cut == this ? 0 : 1;
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.Cut
        void j(StringBuilder sb2) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        void k(StringBuilder sb2) {
            sb2.append("+∞)");
        }

        @Override // com.google.common.collect.Cut
        Comparable l() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.Cut
        Comparable m(DiscreteDomain discreteDomain) {
            return discreteDomain.maxValue();
        }

        @Override // com.google.common.collect.Cut
        boolean n(Comparable comparable) {
            return false;
        }

        @Override // com.google.common.collect.Cut
        Comparable o(DiscreteDomain discreteDomain) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        BoundType p() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        BoundType q() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        Cut r(BoundType boundType, DiscreteDomain discreteDomain) {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        Cut s(BoundType boundType, DiscreteDomain discreteDomain) {
            throw new IllegalStateException();
        }

        public String toString() {
            return "+∞";
        }
    }

    private static final class AboveValue<C extends Comparable> extends Cut<C> {
        private static final long serialVersionUID = 0;

        AboveValue(Comparable comparable) {
            super((Comparable) Preconditions.checkNotNull(comparable));
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((Cut) obj);
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return ~this.endpoint.hashCode();
        }

        @Override // com.google.common.collect.Cut
        Cut i(DiscreteDomain discreteDomain) {
            Comparable comparableO = o(discreteDomain);
            return comparableO != null ? Cut.h(comparableO) : Cut.d();
        }

        @Override // com.google.common.collect.Cut
        void j(StringBuilder sb2) {
            sb2.append('(');
            sb2.append(this.endpoint);
        }

        @Override // com.google.common.collect.Cut
        void k(StringBuilder sb2) {
            sb2.append(this.endpoint);
            sb2.append(']');
        }

        @Override // com.google.common.collect.Cut
        Comparable m(DiscreteDomain discreteDomain) {
            return this.endpoint;
        }

        @Override // com.google.common.collect.Cut
        boolean n(Comparable comparable) {
            return Range.a(this.endpoint, comparable) < 0;
        }

        @Override // com.google.common.collect.Cut
        Comparable o(DiscreteDomain discreteDomain) {
            return discreteDomain.next(this.endpoint);
        }

        @Override // com.google.common.collect.Cut
        BoundType p() {
            return BoundType.OPEN;
        }

        @Override // com.google.common.collect.Cut
        BoundType q() {
            return BoundType.CLOSED;
        }

        @Override // com.google.common.collect.Cut
        Cut r(BoundType boundType, DiscreteDomain discreteDomain) {
            int i10 = a.f26517a[boundType.ordinal()];
            if (i10 == 1) {
                Comparable next = discreteDomain.next(this.endpoint);
                return next == null ? Cut.g() : Cut.h(next);
            }
            if (i10 == 2) {
                return this;
            }
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        Cut s(BoundType boundType, DiscreteDomain discreteDomain) {
            int i10 = a.f26517a[boundType.ordinal()];
            if (i10 == 1) {
                return this;
            }
            if (i10 != 2) {
                throw new AssertionError();
            }
            Comparable next = discreteDomain.next(this.endpoint);
            return next == null ? Cut.d() : Cut.h(next);
        }

        public String toString() {
            return "/" + this.endpoint + "\\";
        }
    }

    private static final class BelowAll extends Cut<Comparable<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final BelowAll f26516a = new BelowAll();
        private static final long serialVersionUID = 0;

        private BelowAll() {
            super("");
        }

        private Object readResolve() {
            return f26516a;
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public int compareTo(Cut<Comparable<?>> cut) {
            return cut == this ? 0 : -1;
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.Cut
        Cut i(DiscreteDomain discreteDomain) {
            try {
                return Cut.h(discreteDomain.minValue());
            } catch (NoSuchElementException unused) {
                return this;
            }
        }

        @Override // com.google.common.collect.Cut
        void j(StringBuilder sb2) {
            sb2.append("(-∞");
        }

        @Override // com.google.common.collect.Cut
        void k(StringBuilder sb2) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        Comparable l() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.Cut
        Comparable m(DiscreteDomain discreteDomain) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        boolean n(Comparable comparable) {
            return true;
        }

        @Override // com.google.common.collect.Cut
        Comparable o(DiscreteDomain discreteDomain) {
            return discreteDomain.minValue();
        }

        @Override // com.google.common.collect.Cut
        BoundType p() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        BoundType q() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        Cut r(BoundType boundType, DiscreteDomain discreteDomain) {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        Cut s(BoundType boundType, DiscreteDomain discreteDomain) {
            throw new AssertionError("this statement should be unreachable");
        }

        public String toString() {
            return "-∞";
        }
    }

    private static final class BelowValue<C extends Comparable> extends Cut<C> {
        private static final long serialVersionUID = 0;

        BelowValue(Comparable comparable) {
            super((Comparable) Preconditions.checkNotNull(comparable));
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((Cut) obj);
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return this.endpoint.hashCode();
        }

        @Override // com.google.common.collect.Cut
        void j(StringBuilder sb2) {
            sb2.append('[');
            sb2.append(this.endpoint);
        }

        @Override // com.google.common.collect.Cut
        void k(StringBuilder sb2) {
            sb2.append(this.endpoint);
            sb2.append(')');
        }

        @Override // com.google.common.collect.Cut
        Comparable m(DiscreteDomain discreteDomain) {
            return discreteDomain.previous(this.endpoint);
        }

        @Override // com.google.common.collect.Cut
        boolean n(Comparable comparable) {
            return Range.a(this.endpoint, comparable) <= 0;
        }

        @Override // com.google.common.collect.Cut
        Comparable o(DiscreteDomain discreteDomain) {
            return this.endpoint;
        }

        @Override // com.google.common.collect.Cut
        BoundType p() {
            return BoundType.CLOSED;
        }

        @Override // com.google.common.collect.Cut
        BoundType q() {
            return BoundType.OPEN;
        }

        @Override // com.google.common.collect.Cut
        Cut r(BoundType boundType, DiscreteDomain discreteDomain) {
            int i10 = a.f26517a[boundType.ordinal()];
            if (i10 == 1) {
                return this;
            }
            if (i10 != 2) {
                throw new AssertionError();
            }
            Comparable comparablePrevious = discreteDomain.previous(this.endpoint);
            return comparablePrevious == null ? Cut.g() : new AboveValue(comparablePrevious);
        }

        @Override // com.google.common.collect.Cut
        Cut s(BoundType boundType, DiscreteDomain discreteDomain) {
            int i10 = a.f26517a[boundType.ordinal()];
            if (i10 == 1) {
                Comparable comparablePrevious = discreteDomain.previous(this.endpoint);
                return comparablePrevious == null ? Cut.d() : new AboveValue(comparablePrevious);
            }
            if (i10 == 2) {
                return this;
            }
            throw new AssertionError();
        }

        public String toString() {
            return "\\" + this.endpoint + "/";
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26517a;

        static {
            int[] iArr = new int[BoundType.values().length];
            f26517a = iArr;
            try {
                iArr[BoundType.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26517a[BoundType.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    Cut(Comparable comparable) {
        this.endpoint = comparable;
    }

    static Cut d() {
        return AboveAll.f26515a;
    }

    static Cut e(Comparable comparable) {
        return new AboveValue(comparable);
    }

    static Cut g() {
        return BelowAll.f26516a;
    }

    static Cut h(Comparable comparable) {
        return new BelowValue(comparable);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Cut)) {
            return false;
        }
        try {
            return compareTo((Cut) obj) == 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public abstract int hashCode();

    Cut i(DiscreteDomain discreteDomain) {
        return this;
    }

    abstract void j(StringBuilder sb2);

    abstract void k(StringBuilder sb2);

    Comparable l() {
        return this.endpoint;
    }

    abstract Comparable m(DiscreteDomain discreteDomain);

    abstract boolean n(Comparable comparable);

    abstract Comparable o(DiscreteDomain discreteDomain);

    abstract BoundType p();

    abstract BoundType q();

    abstract Cut r(BoundType boundType, DiscreteDomain discreteDomain);

    abstract Cut s(BoundType boundType, DiscreteDomain discreteDomain);

    @Override // java.lang.Comparable
    public int compareTo(Cut<C> cut) {
        if (cut == g()) {
            return 1;
        }
        if (cut == d()) {
            return -1;
        }
        int iA = Range.a(this.endpoint, cut.endpoint);
        return iA != 0 ? iA : Boolean.compare(this instanceof AboveValue, cut instanceof AboveValue);
    }
}
