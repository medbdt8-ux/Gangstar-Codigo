package io.odeeo.internal.v0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EnumC1020b f75409a = EnumC1020b.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f75410b;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75411a;

        static {
            int[] iArr = new int[EnumC1020b.values().length];
            f75411a = iArr;
            try {
                iArr[EnumC1020b.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f75411a[EnumC1020b.DONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.v0.b$b, reason: collision with other inner class name */
    public enum EnumC1020b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    public abstract T a();

    public final T b() {
        this.f75409a = EnumC1020b.DONE;
        return null;
    }

    public final boolean c() {
        this.f75409a = EnumC1020b.FAILED;
        this.f75410b = a();
        if (this.f75409a == EnumC1020b.DONE) {
            return false;
        }
        this.f75409a = EnumC1020b.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        u.checkState(this.f75409a != EnumC1020b.FAILED);
        int i10 = a.f75411a[this.f75409a.ordinal()];
        if (i10 == 1) {
            return true;
        }
        if (i10 != 2) {
            return c();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f75409a = EnumC1020b.NOT_READY;
        T t10 = this.f75410b;
        this.f75410b = null;
        return t10;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
