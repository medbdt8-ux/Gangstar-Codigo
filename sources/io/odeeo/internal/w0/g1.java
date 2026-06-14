package io.odeeo.internal.w0;

import java.io.Serializable;
import java.lang.Enum;
import java.util.Collection;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes10.dex */
public final class g1<E extends Enum<E>> extends q1<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient EnumSet<E> f75861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient int f75862d;

    public static class b<E extends Enum<E>> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final EnumSet<E> f75863a;

        public b(EnumSet<E> enumSet) {
            this.f75863a = enumSet;
        }

        public Object readResolve() {
            return new g1(this.f75863a.clone());
        }
    }

    public static q1 a(EnumSet enumSet) {
        int size = enumSet.size();
        return size != 0 ? size != 1 ? new g1(enumSet) : q1.of(v1.getOnlyElement(enumSet)) : q1.of();
    }

    @Override // io.odeeo.internal.w0.d1, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f75861c.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof g1) {
            collection = ((g1) collection).f75861c;
        }
        return this.f75861c.containsAll(collection);
    }

    @Override // io.odeeo.internal.w0.q1
    public boolean e() {
        return true;
    }

    @Override // io.odeeo.internal.w0.q1, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g1) {
            obj = ((g1) obj).f75861c;
        }
        return this.f75861c.equals(obj);
    }

    @Override // io.odeeo.internal.w0.q1, java.util.Collection, java.util.Set
    public int hashCode() {
        int i10 = this.f75862d;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = this.f75861c.hashCode();
        this.f75862d = iHashCode;
        return iHashCode;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f75861c.isEmpty();
    }

    @Override // io.odeeo.internal.w0.d1
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f75861c.size();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return this.f75861c.toString();
    }

    @Override // io.odeeo.internal.w0.q1, io.odeeo.internal.w0.d1
    public Object writeReplace() {
        return new b(this.f75861c);
    }

    public g1(EnumSet<E> enumSet) {
        this.f75861c = enumSet;
    }

    @Override // io.odeeo.internal.w0.q1, io.odeeo.internal.w0.d1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public q3<E> iterator() {
        return w1.unmodifiableIterator(this.f75861c.iterator());
    }
}
