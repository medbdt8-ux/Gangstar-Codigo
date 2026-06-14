package kotlin.ranges;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.ULong;

/* JADX INFO: loaded from: classes10.dex */
final class q implements Iterator, pc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f78028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f78029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f78030c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f78031e;

    public /* synthetic */ q(long j10, long j11, long j12, kotlin.jvm.internal.l lVar) {
        this(j10, j11, j12);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f78029b;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return ULong.m8290boximpl(m8674nextsVKNKU());
    }

    /* JADX INFO: renamed from: next-s-VKNKU, reason: not valid java name */
    public long m8674nextsVKNKU() {
        long j10 = this.f78031e;
        if (j10 != this.f78028a) {
            this.f78031e = ULong.m8291constructorimpl(this.f78030c + j10);
        } else {
            if (!this.f78029b) {
                throw new NoSuchElementException();
            }
            this.f78029b = false;
        }
        return j10;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    private q(long j10, long j11, long j12) {
        this.f78028a = j11;
        boolean z10 = false;
        if (j12 <= 0 ? Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) >= 0 : Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) <= 0) {
            z10 = true;
        }
        this.f78029b = z10;
        this.f78030c = ULong.m8291constructorimpl(j12);
        this.f78031e = this.f78029b ? j10 : j11;
    }
}
