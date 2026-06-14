package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.l0;

/* JADX INFO: loaded from: classes10.dex */
public final class j extends l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f78008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f78009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f78010c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f78011e;

    public j(long j10, long j11, long j12) {
        this.f78008a = j12;
        this.f78009b = j11;
        boolean z10 = false;
        if (j12 <= 0 ? j10 >= j11 : j10 <= j11) {
            z10 = true;
        }
        this.f78010c = z10;
        this.f78011e = z10 ? j10 : j11;
    }

    public final long getStep() {
        return this.f78008a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f78010c;
    }

    @Override // kotlin.collections.l0
    public long nextLong() {
        long j10 = this.f78011e;
        if (j10 != this.f78009b) {
            this.f78011e = this.f78008a + j10;
        } else {
            if (!this.f78010c) {
                throw new NoSuchElementException();
            }
            this.f78010c = false;
        }
        return j10;
    }
}
