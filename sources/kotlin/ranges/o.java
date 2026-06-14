package kotlin.ranges;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.UInt;

/* JADX INFO: loaded from: classes10.dex */
final class o implements Iterator, pc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f78020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f78021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f78022c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f78023e;

    public /* synthetic */ o(int i10, int i11, int i12, kotlin.jvm.internal.l lVar) {
        this(i10, i11, i12);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f78021b;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return UInt.m8265boximpl(m8670nextpVg5ArA());
    }

    /* JADX INFO: renamed from: next-pVg5ArA, reason: not valid java name */
    public int m8670nextpVg5ArA() {
        int i10 = this.f78023e;
        if (i10 != this.f78020a) {
            this.f78023e = UInt.m8266constructorimpl(this.f78022c + i10);
        } else {
            if (!this.f78021b) {
                throw new NoSuchElementException();
            }
            this.f78021b = false;
        }
        return i10;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    private o(int i10, int i11, int i12) {
        this.f78020a = i11;
        boolean z10 = false;
        int iCompare = Integer.compare(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE);
        if (i12 <= 0 ? iCompare >= 0 : iCompare <= 0) {
            z10 = true;
        }
        this.f78021b = z10;
        this.f78022c = UInt.m8266constructorimpl(i12);
        this.f78023e = this.f78021b ? i10 : i11;
    }
}
