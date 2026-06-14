package io.bidmachine.media3.extractor;

import android.support.v4.media.session.PlaybackStateCompat;
import e8.n;
import e8.o;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.h;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public abstract class BinarySearchSeeker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f61504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final e f61505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected c f61506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f61507d;

    public static final class TimestampSearchResult {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final TimestampSearchResult f61508d = new TimestampSearchResult(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f61509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f61510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f61511c;

        private TimestampSearchResult(int i10, long j10, long j11) {
            this.f61509a = i10;
            this.f61510b = j10;
            this.f61511c = j11;
        }

        public static TimestampSearchResult overestimatedResult(long j10, long j11) {
            return new TimestampSearchResult(-1, j10, j11);
        }

        public static TimestampSearchResult targetFoundResult(long j10) {
            return new TimestampSearchResult(0, -9223372036854775807L, j10);
        }

        public static TimestampSearchResult underestimatedResult(long j10, long j11) {
            return new TimestampSearchResult(-2, j10, j11);
        }
    }

    public static class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f61512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f61513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f61514c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f61515d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f61516e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f61517f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f61518g;

        public a(d dVar, long j10, long j11, long j12, long j13, long j14, long j15) {
            this.f61512a = dVar;
            this.f61513b = j10;
            this.f61514c = j11;
            this.f61515d = j12;
            this.f61516e = j13;
            this.f61517f = j14;
            this.f61518g = j15;
        }

        @Override // io.bidmachine.media3.extractor.h
        public long getDurationUs() {
            return this.f61513b;
        }

        @Override // io.bidmachine.media3.extractor.h
        public h.a getSeekPoints(long j10) {
            return new h.a(new o(j10, c.h(this.f61512a.timeUsToTargetTime(j10), this.f61514c, this.f61515d, this.f61516e, this.f61517f, this.f61518g)));
        }

        @Override // io.bidmachine.media3.extractor.h
        public boolean isSeekable() {
            return true;
        }

        public long timeUsToTargetTime(long j10) {
            return this.f61512a.timeUsToTargetTime(j10);
        }
    }

    public static final class b implements d {
        @Override // io.bidmachine.media3.extractor.BinarySearchSeeker.d
        public long timeUsToTargetTime(long j10) {
            return j10;
        }
    }

    protected static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f61519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f61520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f61521c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f61522d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f61523e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f61524f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f61525g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f61526h;

        protected c(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
            this.f61519a = j10;
            this.f61520b = j11;
            this.f61522d = j12;
            this.f61523e = j13;
            this.f61524f = j14;
            this.f61525g = j15;
            this.f61521c = j16;
            this.f61526h = h(j11, j12, j13, j14, j15, j16);
        }

        protected static long h(long j10, long j11, long j12, long j13, long j14, long j15) {
            if (j13 + 1 >= j14 || j11 + 1 >= j12) {
                return j13;
            }
            long j16 = (long) ((j10 - j11) * ((j14 - j13) / (j12 - j11)));
            return Util.constrainValue(((j16 + j13) - j15) - (j16 / 20), j13, j14 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long i() {
            return this.f61525g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long j() {
            return this.f61524f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long k() {
            return this.f61526h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long l() {
            return this.f61519a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long m() {
            return this.f61520b;
        }

        private void n() {
            this.f61526h = h(this.f61520b, this.f61522d, this.f61523e, this.f61524f, this.f61525g, this.f61521c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(long j10, long j11) {
            this.f61523e = j10;
            this.f61525g = j11;
            n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(long j10, long j11) {
            this.f61522d = j10;
            this.f61524f = j11;
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public interface d {
        long timeUsToTargetTime(long j10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public interface e {
        default void onSeekFinished() {
        }

        TimestampSearchResult searchForTimestamp(e8.f fVar, long j10) throws IOException;
    }

    protected BinarySearchSeeker(d dVar, e eVar, long j10, long j11, long j12, long j13, long j14, long j15, int i10) {
        this.f61505b = eVar;
        this.f61507d = i10;
        this.f61504a = new a(dVar, j10, j11, j12, j13, j14, j15);
    }

    protected c a(long j10) {
        return new c(j10, this.f61504a.timeUsToTargetTime(j10), this.f61504a.f61514c, this.f61504a.f61515d, this.f61504a.f61516e, this.f61504a.f61517f, this.f61504a.f61518g);
    }

    protected final void b(boolean z10, long j10) {
        this.f61506c = null;
        this.f61505b.onSeekFinished();
        c(z10, j10);
    }

    protected void c(boolean z10, long j10) {
    }

    protected final int d(e8.f fVar, long j10, n nVar) {
        if (j10 == fVar.getPosition()) {
            return 0;
        }
        nVar.f54617a = j10;
        return 1;
    }

    protected final boolean e(e8.f fVar, long j10) throws IOException {
        long position = j10 - fVar.getPosition();
        if (position < 0 || position > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        fVar.skipFully((int) position);
        return true;
    }

    public final h getSeekMap() {
        return this.f61504a;
    }

    public int handlePendingSeek(e8.f fVar, n nVar) throws IOException {
        while (true) {
            c cVar = (c) Assertions.checkStateNotNull(this.f61506c);
            long j10 = cVar.j();
            long jI = cVar.i();
            long jK = cVar.k();
            if (jI - j10 <= this.f61507d) {
                b(false, j10);
                return d(fVar, j10, nVar);
            }
            if (!e(fVar, jK)) {
                return d(fVar, jK, nVar);
            }
            fVar.resetPeekPosition();
            TimestampSearchResult timestampSearchResultSearchForTimestamp = this.f61505b.searchForTimestamp(fVar, cVar.m());
            int i10 = timestampSearchResultSearchForTimestamp.f61509a;
            if (i10 == -3) {
                b(false, jK);
                return d(fVar, jK, nVar);
            }
            if (i10 == -2) {
                cVar.p(timestampSearchResultSearchForTimestamp.f61510b, timestampSearchResultSearchForTimestamp.f61511c);
            } else {
                if (i10 != -1) {
                    if (i10 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    e(fVar, timestampSearchResultSearchForTimestamp.f61511c);
                    b(true, timestampSearchResultSearchForTimestamp.f61511c);
                    return d(fVar, timestampSearchResultSearchForTimestamp.f61511c, nVar);
                }
                cVar.o(timestampSearchResultSearchForTimestamp.f61510b, timestampSearchResultSearchForTimestamp.f61511c);
            }
        }
    }

    public final boolean isSeeking() {
        return this.f61506c != null;
    }

    public final void setSeekTargetUs(long j10) {
        c cVar = this.f61506c;
        if (cVar == null || cVar.l() != j10) {
            this.f61506c = a(j10);
        }
    }
}
