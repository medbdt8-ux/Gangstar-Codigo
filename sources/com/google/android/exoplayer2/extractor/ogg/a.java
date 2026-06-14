package com.google.android.exoplayer2.extractor.ogg;

import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import l2.o;

/* JADX INFO: loaded from: classes5.dex */
final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f22441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f22442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f22443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f22444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f22446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f22447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f22448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f22449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f22450j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f22451k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f22452l;

    private final class b implements com.google.android.exoplayer2.extractor.g {
        private b() {
        }

        @Override // com.google.android.exoplayer2.extractor.g
        public long getDurationUs() {
            return a.this.f22444d.b(a.this.f22446f);
        }

        @Override // com.google.android.exoplayer2.extractor.g
        public g.a getSeekPoints(long j10) {
            return new g.a(new o(j10, Util.constrainValue((a.this.f22442b + ((a.this.f22444d.c(j10) * (a.this.f22443c - a.this.f22442b)) / a.this.f22446f)) - WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, a.this.f22442b, a.this.f22443c - 1)));
        }

        @Override // com.google.android.exoplayer2.extractor.g
        public boolean isSeekable() {
            return true;
        }
    }

    public a(g gVar, long j10, long j11, long j12, long j13, boolean z10) {
        Assertions.checkArgument(j10 >= 0 && j11 > j10);
        this.f22444d = gVar;
        this.f22442b = j10;
        this.f22443c = j11;
        if (j12 == j11 - j10 || z10) {
            this.f22446f = j13;
            this.f22445e = 4;
        } else {
            this.f22445e = 0;
        }
        this.f22441a = new e();
    }

    private long e(l2.g gVar) throws IOException {
        if (this.f22449i == this.f22450j) {
            return -1L;
        }
        long position = gVar.getPosition();
        if (!this.f22441a.skipToNextPage(gVar, this.f22450j)) {
            long j10 = this.f22449i;
            if (j10 != position) {
                return j10;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f22441a.populate(gVar, false);
        gVar.resetPeekPosition();
        long j11 = this.f22448h;
        e eVar = this.f22441a;
        long j12 = eVar.f22465c;
        long j13 = j11 - j12;
        int i10 = eVar.f22470h + eVar.f22471i;
        if (0 <= j13 && j13 < 72000) {
            return -1L;
        }
        if (j13 < 0) {
            this.f22450j = position;
            this.f22452l = j12;
        } else {
            this.f22449i = gVar.getPosition() + ((long) i10);
            this.f22451k = this.f22441a.f22465c;
        }
        long j14 = this.f22450j;
        long j15 = this.f22449i;
        if (j14 - j15 < 100000) {
            this.f22450j = j15;
            return j15;
        }
        long position2 = gVar.getPosition() - (((long) i10) * (j13 <= 0 ? 2L : 1L));
        long j16 = this.f22450j;
        long j17 = this.f22449i;
        return Util.constrainValue(position2 + ((j13 * (j16 - j17)) / (this.f22452l - this.f22451k)), j17, j16 - 1);
    }

    private void g(l2.g gVar) throws IOException {
        while (true) {
            this.f22441a.skipToNextPage(gVar);
            this.f22441a.populate(gVar, false);
            e eVar = this.f22441a;
            if (eVar.f22465c > this.f22448h) {
                gVar.resetPeekPosition();
                return;
            } else {
                gVar.skipFully(eVar.f22470h + eVar.f22471i);
                this.f22449i = gVar.getPosition();
                this.f22451k = this.f22441a.f22465c;
            }
        }
    }

    long f(l2.g gVar) throws IOException {
        this.f22441a.reset();
        if (!this.f22441a.skipToNextPage(gVar)) {
            throw new EOFException();
        }
        this.f22441a.populate(gVar, false);
        e eVar = this.f22441a;
        gVar.skipFully(eVar.f22470h + eVar.f22471i);
        long j10 = this.f22441a.f22465c;
        while (true) {
            e eVar2 = this.f22441a;
            if ((eVar2.f22464b & 4) == 4 || !eVar2.skipToNextPage(gVar) || gVar.getPosition() >= this.f22443c || !this.f22441a.populate(gVar, true)) {
                break;
            }
            e eVar3 = this.f22441a;
            if (!ExtractorUtil.skipFullyQuietly(gVar, eVar3.f22470h + eVar3.f22471i)) {
                break;
            }
            j10 = this.f22441a.f22465c;
        }
        return j10;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.f
    public long read(l2.g gVar) throws IOException {
        int i10 = this.f22445e;
        if (i10 == 0) {
            long position = gVar.getPosition();
            this.f22447g = position;
            this.f22445e = 1;
            long j10 = this.f22443c - 65307;
            if (j10 > position) {
                return j10;
            }
        } else if (i10 != 1) {
            if (i10 == 2) {
                long jE = e(gVar);
                if (jE != -1) {
                    return jE;
                }
                this.f22445e = 3;
            } else if (i10 != 3) {
                if (i10 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            g(gVar);
            this.f22445e = 4;
            return -(this.f22451k + 2);
        }
        this.f22446f = f(gVar);
        this.f22445e = 4;
        return this.f22447g;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.f
    public void startSeek(long j10) {
        this.f22448h = Util.constrainValue(j10, 0L, this.f22446f - 1);
        this.f22445e = 2;
        this.f22449i = this.f22442b;
        this.f22450j = this.f22443c;
        this.f22451k = 0L;
        this.f22452l = this.f22446f;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.f
    @Nullable
    public b createSeekMap() {
        if (this.f22446f != 0) {
            return new b();
        }
        return null;
    }
}
