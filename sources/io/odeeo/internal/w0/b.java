package io.odeeo.internal.w0;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b<T> extends q3<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EnumC1027b f75568a = EnumC1027b.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f75569b;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75570a;

        static {
            int[] iArr = new int[EnumC1027b.values().length];
            f75570a = iArr;
            try {
                iArr[EnumC1027b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f75570a[EnumC1027b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.w0.b$b, reason: collision with other inner class name */
    public enum EnumC1027b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    public final T a() {
        this.f75568a = EnumC1027b.DONE;
        return null;
    }

    public final boolean b() {
        this.f75568a = EnumC1027b.FAILED;
        this.f75569b = computeNext();
        if (this.f75568a == EnumC1027b.DONE) {
            return false;
        }
        this.f75568a = EnumC1027b.READY;
        return true;
    }

    public abstract T computeNext();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        io.odeeo.internal.v0.u.checkState(this.f75568a != EnumC1027b.FAILED);
        int i10 = a.f75570a[this.f75568a.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            return b();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f75568a = EnumC1027b.NOT_READY;
        T t10 = this.f75569b;
        this.f75569b = null;
        return t10;
    }

    public final T peek() {
        if (hasNext()) {
            return this.f75569b;
        }
        throw new NoSuchElementException();
    }
}
