package io.bidmachine.media3.extractor.ogg;

import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import e8.o;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.ExtractorUtil;
import io.bidmachine.media3.extractor.h;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes9.dex */
final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f62118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f62119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f62120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f62121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f62122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f62123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f62124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f62125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f62126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f62127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f62128k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f62129l;

    private final class b implements h {
        private b() {
        }

        @Override // io.bidmachine.media3.extractor.h
        public long getDurationUs() {
            return a.this.f62121d.b(a.this.f62123f);
        }

        @Override // io.bidmachine.media3.extractor.h
        public h.a getSeekPoints(long j10) {
            return new h.a(new o(j10, Util.constrainValue((a.this.f62119b + BigInteger.valueOf(a.this.f62121d.c(j10)).multiply(BigInteger.valueOf(a.this.f62120c - a.this.f62119b)).divide(BigInteger.valueOf(a.this.f62123f)).longValue()) - WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, a.this.f62119b, a.this.f62120c - 1)));
        }

        @Override // io.bidmachine.media3.extractor.h
        public boolean isSeekable() {
            return true;
        }
    }

    public a(g gVar, long j10, long j11, long j12, long j13, boolean z10) {
        Assertions.checkArgument(j10 >= 0 && j11 > j10);
        this.f62121d = gVar;
        this.f62119b = j10;
        this.f62120c = j11;
        if (j12 == j11 - j10 || z10) {
            this.f62123f = j13;
            this.f62122e = 4;
        } else {
            this.f62122e = 0;
        }
        this.f62118a = new e();
    }

    private long e(e8.f fVar) throws IOException {
        if (this.f62126i == this.f62127j) {
            return -1L;
        }
        long position = fVar.getPosition();
        if (!this.f62118a.skipToNextPage(fVar, this.f62127j)) {
            long j10 = this.f62126i;
            if (j10 != position) {
                return j10;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f62118a.populate(fVar, false);
        fVar.resetPeekPosition();
        long j11 = this.f62125h;
        e eVar = this.f62118a;
        long j12 = eVar.f62142c;
        long j13 = j11 - j12;
        int i10 = eVar.f62147h + eVar.f62148i;
        if (0 <= j13 && j13 < 72000) {
            return -1L;
        }
        if (j13 < 0) {
            this.f62127j = position;
            this.f62129l = j12;
        } else {
            this.f62126i = fVar.getPosition() + ((long) i10);
            this.f62128k = this.f62118a.f62142c;
        }
        long j14 = this.f62127j;
        long j15 = this.f62126i;
        if (j14 - j15 < 100000) {
            this.f62127j = j15;
            return j15;
        }
        long position2 = fVar.getPosition() - (((long) i10) * (j13 <= 0 ? 2L : 1L));
        long j16 = this.f62127j;
        long j17 = this.f62126i;
        return Util.constrainValue(position2 + ((j13 * (j16 - j17)) / (this.f62129l - this.f62128k)), j17, j16 - 1);
    }

    private void g(e8.f fVar) throws IOException {
        while (true) {
            this.f62118a.skipToNextPage(fVar);
            this.f62118a.populate(fVar, false);
            e eVar = this.f62118a;
            if (eVar.f62142c > this.f62125h) {
                fVar.resetPeekPosition();
                return;
            } else {
                fVar.skipFully(eVar.f62147h + eVar.f62148i);
                this.f62126i = fVar.getPosition();
                this.f62128k = this.f62118a.f62142c;
            }
        }
    }

    long f(e8.f fVar) throws IOException {
        this.f62118a.reset();
        if (!this.f62118a.skipToNextPage(fVar)) {
            throw new EOFException();
        }
        this.f62118a.populate(fVar, false);
        e eVar = this.f62118a;
        fVar.skipFully(eVar.f62147h + eVar.f62148i);
        long j10 = this.f62118a.f62142c;
        while (true) {
            e eVar2 = this.f62118a;
            if ((eVar2.f62141b & 4) == 4 || !eVar2.skipToNextPage(fVar) || fVar.getPosition() >= this.f62120c || !this.f62118a.populate(fVar, true)) {
                break;
            }
            e eVar3 = this.f62118a;
            if (!ExtractorUtil.skipFullyQuietly(fVar, eVar3.f62147h + eVar3.f62148i)) {
                break;
            }
            j10 = this.f62118a.f62142c;
        }
        return j10;
    }

    @Override // io.bidmachine.media3.extractor.ogg.f
    public long read(e8.f fVar) throws IOException {
        int i10 = this.f62122e;
        if (i10 == 0) {
            long position = fVar.getPosition();
            this.f62124g = position;
            this.f62122e = 1;
            long j10 = this.f62120c - 65307;
            if (j10 > position) {
                return j10;
            }
        } else if (i10 != 1) {
            if (i10 == 2) {
                long jE = e(fVar);
                if (jE != -1) {
                    return jE;
                }
                this.f62122e = 3;
            } else if (i10 != 3) {
                if (i10 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            g(fVar);
            this.f62122e = 4;
            return -(this.f62128k + 2);
        }
        this.f62123f = f(fVar);
        this.f62122e = 4;
        return this.f62124g;
    }

    @Override // io.bidmachine.media3.extractor.ogg.f
    public void startSeek(long j10) {
        this.f62125h = Util.constrainValue(j10, 0L, this.f62123f - 1);
        this.f62122e = 2;
        this.f62126i = this.f62119b;
        this.f62127j = this.f62120c;
        this.f62128k = 0L;
        this.f62129l = this.f62123f;
    }

    @Override // io.bidmachine.media3.extractor.ogg.f
    @Nullable
    public b createSeekMap() {
        if (this.f62123f != 0) {
            return new b();
        }
        return null;
    }
}
