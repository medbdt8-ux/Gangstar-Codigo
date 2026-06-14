package io.odeeo.internal.q;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.work.WorkRequest;
import io.odeeo.internal.i.k;
import io.odeeo.internal.i.v;
import io.odeeo.internal.i.w;
import io.odeeo.internal.s0.g0;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f73957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f73958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f73959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f73960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f73961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f73962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f73963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f73964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f73965i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f73966j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f73967k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f73968l;

    public final class b implements v {
        public b() {
        }

        @Override // io.odeeo.internal.i.v
        public long getDurationUs() {
            return a.this.f73960d.a(a.this.f73962f);
        }

        @Override // io.odeeo.internal.i.v
        public v.a getSeekPoints(long j10) {
            return new v.a(new w(j10, g0.constrainValue((a.this.f73958b + ((a.this.f73960d.b(j10) * (a.this.f73959c - a.this.f73958b)) / a.this.f73962f)) - WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, a.this.f73958b, a.this.f73959c - 1)));
        }

        @Override // io.odeeo.internal.i.v
        public boolean isSeekable() {
            return true;
        }
    }

    public a(h hVar, long j10, long j11, long j12, long j13, boolean z10) {
        io.odeeo.internal.s0.a.checkArgument(j10 >= 0 && j11 > j10);
        this.f73960d = hVar;
        this.f73958b = j10;
        this.f73959c = j11;
        if (j12 == j11 - j10 || z10) {
            this.f73962f = j13;
            this.f73961e = 4;
        } else {
            this.f73961e = 0;
        }
        this.f73957a = new e();
    }

    @Override // io.odeeo.internal.q.f
    public long read(io.odeeo.internal.i.i iVar) throws IOException {
        int i10 = this.f73961e;
        if (i10 == 0) {
            long position = iVar.getPosition();
            this.f73963g = position;
            this.f73961e = 1;
            long j10 = this.f73959c - 65307;
            if (j10 > position) {
                return j10;
            }
        } else if (i10 != 1) {
            if (i10 == 2) {
                long jA = a(iVar);
                if (jA != -1) {
                    return jA;
                }
                this.f73961e = 3;
            } else if (i10 != 3) {
                if (i10 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            c(iVar);
            this.f73961e = 4;
            return -(this.f73967k + 2);
        }
        this.f73962f = b(iVar);
        this.f73961e = 4;
        return this.f73963g;
    }

    @Override // io.odeeo.internal.q.f
    public void startSeek(long j10) {
        this.f73964h = g0.constrainValue(j10, 0L, this.f73962f - 1);
        this.f73961e = 2;
        this.f73965i = this.f73958b;
        this.f73966j = this.f73959c;
        this.f73967k = 0L;
        this.f73968l = this.f73962f;
    }

    public final long a(io.odeeo.internal.i.i iVar) throws IOException {
        if (this.f73965i == this.f73966j) {
            return -1L;
        }
        long position = iVar.getPosition();
        if (!this.f73957a.skipToNextPage(iVar, this.f73966j)) {
            long j10 = this.f73965i;
            if (j10 != position) {
                return j10;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f73957a.populate(iVar, false);
        iVar.resetPeekPosition();
        long j11 = this.f73964h;
        e eVar = this.f73957a;
        long j12 = eVar.f73987c;
        long j13 = j11 - j12;
        int i10 = eVar.f73992h + eVar.f73993i;
        if (0 <= j13 && j13 < 72000) {
            return -1L;
        }
        if (j13 < 0) {
            this.f73966j = position;
            this.f73968l = j12;
        } else {
            this.f73965i = iVar.getPosition() + ((long) i10);
            this.f73967k = this.f73957a.f73987c;
        }
        long j14 = this.f73966j;
        long j15 = this.f73965i;
        if (j14 - j15 < 100000) {
            this.f73966j = j15;
            return j15;
        }
        long position2 = iVar.getPosition() - (((long) i10) * (j13 <= 0 ? 2L : 1L));
        long j16 = this.f73966j;
        long j17 = this.f73965i;
        return g0.constrainValue(position2 + ((j13 * (j16 - j17)) / (this.f73968l - this.f73967k)), j17, j16 - 1);
    }

    @VisibleForTesting
    public long b(io.odeeo.internal.i.i iVar) throws IOException {
        this.f73957a.reset();
        if (!this.f73957a.skipToNextPage(iVar)) {
            throw new EOFException();
        }
        this.f73957a.populate(iVar, false);
        e eVar = this.f73957a;
        iVar.skipFully(eVar.f73992h + eVar.f73993i);
        long j10 = this.f73957a.f73987c;
        while (true) {
            e eVar2 = this.f73957a;
            if ((eVar2.f73986b & 4) == 4 || !eVar2.skipToNextPage(iVar) || iVar.getPosition() >= this.f73959c || !this.f73957a.populate(iVar, true)) {
                break;
            }
            e eVar3 = this.f73957a;
            if (!k.skipFullyQuietly(iVar, eVar3.f73992h + eVar3.f73993i)) {
                break;
            }
            j10 = this.f73957a.f73987c;
        }
        return j10;
    }

    public final void c(io.odeeo.internal.i.i iVar) throws IOException {
        while (true) {
            this.f73957a.skipToNextPage(iVar);
            this.f73957a.populate(iVar, false);
            e eVar = this.f73957a;
            if (eVar.f73987c > this.f73964h) {
                iVar.resetPeekPosition();
                return;
            } else {
                iVar.skipFully(eVar.f73992h + eVar.f73993i);
                this.f73965i = iVar.getPosition();
                this.f73967k = this.f73957a.f73987c;
            }
        }
    }

    @Override // io.odeeo.internal.q.f
    @Nullable
    public b createSeekMap() {
        if (this.f73962f != 0) {
            return new b();
        }
        return null;
    }
}
