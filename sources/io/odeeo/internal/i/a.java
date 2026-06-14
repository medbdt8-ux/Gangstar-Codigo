package io.odeeo.internal.i;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import io.odeeo.internal.i.v;
import io.odeeo.internal.s0.g0;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0974a f72454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f72455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public c f72456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f72457d;

    /* JADX INFO: renamed from: io.odeeo.internal.i.a$a, reason: collision with other inner class name */
    public static class C0974a implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f72458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f72459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f72460c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f72461d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f72462e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f72463f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f72464g;

        public C0974a(d dVar, long j10, long j11, long j12, long j13, long j14, long j15) {
            this.f72458a = dVar;
            this.f72459b = j10;
            this.f72460c = j11;
            this.f72461d = j12;
            this.f72462e = j13;
            this.f72463f = j14;
            this.f72464g = j15;
        }

        @Override // io.odeeo.internal.i.v
        public long getDurationUs() {
            return this.f72459b;
        }

        @Override // io.odeeo.internal.i.v
        public v.a getSeekPoints(long j10) {
            return new v.a(new w(j10, c.a(this.f72458a.timeUsToTargetTime(j10), this.f72460c, this.f72461d, this.f72462e, this.f72463f, this.f72464g)));
        }

        @Override // io.odeeo.internal.i.v
        public boolean isSeekable() {
            return true;
        }

        public long timeUsToTargetTime(long j10) {
            return this.f72458a.timeUsToTargetTime(j10);
        }
    }

    public static final class b implements d {
        @Override // io.odeeo.internal.i.a.d
        public long timeUsToTargetTime(long j10) {
            return j10;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f72465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f72466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f72467c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f72468d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f72469e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f72470f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f72471g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f72472h;

        public c(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
            this.f72465a = j10;
            this.f72466b = j11;
            this.f72468d = j12;
            this.f72469e = j13;
            this.f72470f = j14;
            this.f72471g = j15;
            this.f72467c = j16;
            this.f72472h = a(j11, j12, j13, j14, j15, j16);
        }

        public final void f() {
            this.f72472h = a(this.f72466b, this.f72468d, this.f72469e, this.f72470f, this.f72471g, this.f72467c);
        }

        public final long c() {
            return this.f72472h;
        }

        public final long d() {
            return this.f72465a;
        }

        public final long e() {
            return this.f72466b;
        }

        public static long a(long j10, long j11, long j12, long j13, long j14, long j15) {
            if (j13 + 1 >= j14 || j11 + 1 >= j12) {
                return j13;
            }
            long j16 = (long) ((j10 - j11) * ((j14 - j13) / (j12 - j11)));
            return g0.constrainValue(((j16 + j13) - j15) - (j16 / 20), j13, j14 - 1);
        }

        public final long b() {
            return this.f72470f;
        }

        public final void b(long j10, long j11) {
            this.f72468d = j10;
            this.f72470f = j11;
            f();
        }

        public final long a() {
            return this.f72471g;
        }

        public final void a(long j10, long j11) {
            this.f72469e = j10;
            this.f72471g = j11;
            f();
        }
    }

    public interface d {
        long timeUsToTargetTime(long j10);
    }

    public static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f72473d = new e(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f72475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f72476c;

        public e(int i10, long j10, long j11) {
            this.f72474a = i10;
            this.f72475b = j10;
            this.f72476c = j11;
        }

        public static e overestimatedResult(long j10, long j11) {
            return new e(-1, j10, j11);
        }

        public static e targetFoundResult(long j10) {
            return new e(0, -9223372036854775807L, j10);
        }

        public static e underestimatedResult(long j10, long j11) {
            return new e(-2, j10, j11);
        }
    }

    public interface f {
        default void onSeekFinished() {
        }

        e searchForTimestamp(i iVar, long j10) throws IOException;
    }

    public a(d dVar, f fVar, long j10, long j11, long j12, long j13, long j14, long j15, int i10) {
        this.f72455b = fVar;
        this.f72457d = i10;
        this.f72454a = new C0974a(dVar, j10, j11, j12, j13, j14, j15);
    }

    public c a(long j10) {
        return new c(j10, this.f72454a.timeUsToTargetTime(j10), this.f72454a.f72460c, this.f72454a.f72461d, this.f72454a.f72462e, this.f72454a.f72463f, this.f72454a.f72464g);
    }

    public void b(boolean z10, long j10) {
    }

    public final v getSeekMap() {
        return this.f72454a;
    }

    public int handlePendingSeek(i iVar, u uVar) throws IOException {
        while (true) {
            c cVar = (c) io.odeeo.internal.s0.a.checkStateNotNull(this.f72456c);
            long jB = cVar.b();
            long jA = cVar.a();
            long jC = cVar.c();
            if (jA - jB <= this.f72457d) {
                a(false, jB);
                return a(iVar, jB, uVar);
            }
            if (!a(iVar, jC)) {
                return a(iVar, jC, uVar);
            }
            iVar.resetPeekPosition();
            e eVarSearchForTimestamp = this.f72455b.searchForTimestamp(iVar, cVar.e());
            int i10 = eVarSearchForTimestamp.f72474a;
            if (i10 == -3) {
                a(false, jC);
                return a(iVar, jC, uVar);
            }
            if (i10 == -2) {
                cVar.b(eVarSearchForTimestamp.f72475b, eVarSearchForTimestamp.f72476c);
            } else {
                if (i10 != -1) {
                    if (i10 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    a(iVar, eVarSearchForTimestamp.f72476c);
                    a(true, eVarSearchForTimestamp.f72476c);
                    return a(iVar, eVarSearchForTimestamp.f72476c, uVar);
                }
                cVar.a(eVarSearchForTimestamp.f72475b, eVarSearchForTimestamp.f72476c);
            }
        }
    }

    public final boolean isSeeking() {
        return this.f72456c != null;
    }

    public final void setSeekTargetUs(long j10) {
        c cVar = this.f72456c;
        if (cVar == null || cVar.d() != j10) {
            this.f72456c = a(j10);
        }
    }

    public final void a(boolean z10, long j10) {
        this.f72456c = null;
        this.f72455b.onSeekFinished();
        b(z10, j10);
    }

    public final boolean a(i iVar, long j10) throws IOException {
        long position = j10 - iVar.getPosition();
        if (position < 0 || position > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        iVar.skipFully((int) position);
        return true;
    }

    public final int a(i iVar, long j10, u uVar) {
        if (j10 == iVar.getPosition()) {
            return 0;
        }
        uVar.f72565a = j10;
        return 1;
    }
}
