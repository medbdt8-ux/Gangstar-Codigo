package com.google.android.exoplayer2.extractor;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import l2.n;
import l2.o;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BinarySearchSeeker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f21939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final e f21940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected c f21941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21942d;

    public static final class TimestampSearchResult {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final TimestampSearchResult f21943d = new TimestampSearchResult(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f21944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f21945b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f21946c;

        private TimestampSearchResult(int i10, long j10, long j11) {
            this.f21944a = i10;
            this.f21945b = j10;
            this.f21946c = j11;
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

    public static class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f21947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f21948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f21949c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f21950d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f21951e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f21952f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f21953g;

        public a(d dVar, long j10, long j11, long j12, long j13, long j14, long j15) {
            this.f21947a = dVar;
            this.f21948b = j10;
            this.f21949c = j11;
            this.f21950d = j12;
            this.f21951e = j13;
            this.f21952f = j14;
            this.f21953g = j15;
        }

        @Override // com.google.android.exoplayer2.extractor.g
        public long getDurationUs() {
            return this.f21948b;
        }

        @Override // com.google.android.exoplayer2.extractor.g
        public g.a getSeekPoints(long j10) {
            return new g.a(new o(j10, c.h(this.f21947a.timeUsToTargetTime(j10), this.f21949c, this.f21950d, this.f21951e, this.f21952f, this.f21953g)));
        }

        @Override // com.google.android.exoplayer2.extractor.g
        public boolean isSeekable() {
            return true;
        }

        public long timeUsToTargetTime(long j10) {
            return this.f21947a.timeUsToTargetTime(j10);
        }
    }

    public static final class b implements d {
        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.d
        public long timeUsToTargetTime(long j10) {
            return j10;
        }
    }

    protected static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f21954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f21955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f21956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f21957d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f21958e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f21959f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f21960g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f21961h;

        protected c(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
            this.f21954a = j10;
            this.f21955b = j11;
            this.f21957d = j12;
            this.f21958e = j13;
            this.f21959f = j14;
            this.f21960g = j15;
            this.f21956c = j16;
            this.f21961h = h(j11, j12, j13, j14, j15, j16);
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
            return this.f21960g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long j() {
            return this.f21959f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long k() {
            return this.f21961h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long l() {
            return this.f21954a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long m() {
            return this.f21955b;
        }

        private void n() {
            this.f21961h = h(this.f21955b, this.f21957d, this.f21958e, this.f21959f, this.f21960g, this.f21956c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(long j10, long j11) {
            this.f21958e = j10;
            this.f21960g = j11;
            n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(long j10, long j11) {
            this.f21957d = j10;
            this.f21959f = j11;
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

        TimestampSearchResult searchForTimestamp(l2.g gVar, long j10) throws IOException;
    }

    protected BinarySearchSeeker(d dVar, e eVar, long j10, long j11, long j12, long j13, long j14, long j15, int i10) {
        this.f21940b = eVar;
        this.f21942d = i10;
        this.f21939a = new a(dVar, j10, j11, j12, j13, j14, j15);
    }

    protected c a(long j10) {
        return new c(j10, this.f21939a.timeUsToTargetTime(j10), this.f21939a.f21949c, this.f21939a.f21950d, this.f21939a.f21951e, this.f21939a.f21952f, this.f21939a.f21953g);
    }

    protected final void b(boolean z10, long j10) {
        this.f21941c = null;
        this.f21940b.onSeekFinished();
        c(z10, j10);
    }

    protected void c(boolean z10, long j10) {
    }

    protected final int d(l2.g gVar, long j10, n nVar) {
        if (j10 == gVar.getPosition()) {
            return 0;
        }
        nVar.f79715a = j10;
        return 1;
    }

    protected final boolean e(l2.g gVar, long j10) throws IOException {
        long position = j10 - gVar.getPosition();
        if (position < 0 || position > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        gVar.skipFully((int) position);
        return true;
    }

    public final g getSeekMap() {
        return this.f21939a;
    }

    public int handlePendingSeek(l2.g gVar, n nVar) throws IOException {
        while (true) {
            c cVar = (c) Assertions.checkStateNotNull(this.f21941c);
            long j10 = cVar.j();
            long jI = cVar.i();
            long jK = cVar.k();
            if (jI - j10 <= this.f21942d) {
                b(false, j10);
                return d(gVar, j10, nVar);
            }
            if (!e(gVar, jK)) {
                return d(gVar, jK, nVar);
            }
            gVar.resetPeekPosition();
            TimestampSearchResult timestampSearchResultSearchForTimestamp = this.f21940b.searchForTimestamp(gVar, cVar.m());
            int i10 = timestampSearchResultSearchForTimestamp.f21944a;
            if (i10 == -3) {
                b(false, jK);
                return d(gVar, jK, nVar);
            }
            if (i10 == -2) {
                cVar.p(timestampSearchResultSearchForTimestamp.f21945b, timestampSearchResultSearchForTimestamp.f21946c);
            } else {
                if (i10 != -1) {
                    if (i10 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    e(gVar, timestampSearchResultSearchForTimestamp.f21946c);
                    b(true, timestampSearchResultSearchForTimestamp.f21946c);
                    return d(gVar, timestampSearchResultSearchForTimestamp.f21946c, nVar);
                }
                cVar.o(timestampSearchResultSearchForTimestamp.f21945b, timestampSearchResultSearchForTimestamp.f21946c);
            }
        }
    }

    public final boolean isSeeking() {
        return this.f21941c != null;
    }

    public final void setSeekTargetUs(long j10) {
        c cVar = this.f21941c;
        if (cVar == null || cVar.l() != j10) {
            this.f21941c = a(j10);
        }
    }
}
