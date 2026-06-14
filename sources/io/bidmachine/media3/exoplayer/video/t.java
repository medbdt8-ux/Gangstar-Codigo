package io.bidmachine.media3.exoplayer.video;

import android.content.Context;
import android.view.Surface;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.unity3d.services.core.di.ServiceProvider;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;

/* JADX INFO: loaded from: classes9.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f61396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final VideoFrameReleaseHelper f61397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f61398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f61399d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f61402g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f61405j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f61408m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f61409n;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f61400e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f61401f = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f61403h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f61404i = -9223372036854775807L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f61406k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private io.bidmachine.media3.common.util.f f61407l = io.bidmachine.media3.common.util.f.f58065a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f61410a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f61411b = -9223372036854775807L;

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            this.f61410a = -9223372036854775807L;
            this.f61411b = -9223372036854775807L;
        }

        public long getEarlyUs() {
            return this.f61410a;
        }

        public long getReleaseTimeNs() {
            return this.f61411b;
        }
    }

    public interface b {
        boolean shouldDropFrame(long j10, long j11, boolean z10);

        boolean shouldForceReleaseFrame(long j10, long j11);

        boolean shouldIgnoreFrame(long j10, long j11, long j12, boolean z10, boolean z11) throws ExoPlaybackException;
    }

    public t(Context context, b bVar, long j10) {
        this.f61396a = bVar;
        this.f61398c = j10;
        this.f61397b = new VideoFrameReleaseHelper(context);
    }

    private long a(long j10, long j11, long j12) {
        long j13 = (long) ((j12 - j10) / ((double) this.f61406k));
        return this.f61399d ? j13 - (Util.msToUs(this.f61407l.elapsedRealtime()) - j11) : j13;
    }

    private void b(int i10) {
        this.f61400e = Math.min(this.f61400e, i10);
    }

    private boolean c(long j10, long j11, long j12) {
        if (this.f61404i != -9223372036854775807L && !this.f61405j) {
            return false;
        }
        int i10 = this.f61400e;
        if (i10 == 0) {
            return this.f61399d;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return j10 >= j12;
        }
        if (i10 == 3) {
            return this.f61399d && this.f61396a.shouldForceReleaseFrame(j11, Util.msToUs(this.f61407l.elapsedRealtime()) - this.f61402g);
        }
        throw new IllegalStateException();
    }

    public void allowReleaseFirstFrameBeforeStarted() {
        if (this.f61400e == 0) {
            this.f61400e = 1;
        }
    }

    public int getFrameReleaseAction(long j10, long j11, long j12, long j13, boolean z10, boolean z11, a aVar) throws ExoPlaybackException {
        aVar.f();
        if (this.f61401f == -9223372036854775807L) {
            this.f61401f = j11;
        }
        if (this.f61403h != j10) {
            this.f61397b.onNextFrame(j10);
            this.f61403h = j10;
        }
        aVar.f61410a = a(j11, j12, j10);
        if (z10 && !z11) {
            return 3;
        }
        if (!this.f61408m) {
            this.f61409n = true;
            if (this.f61396a.shouldIgnoreFrame(aVar.f61410a, j11, j12, z11, true)) {
                return 4;
            }
            return (!this.f61399d || aVar.f61410a >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) ? 5 : 3;
        }
        if (c(j11, aVar.f61410a, j13)) {
            return 0;
        }
        if (!this.f61399d || j11 == this.f61401f) {
            return 5;
        }
        long jNanoTime = this.f61407l.nanoTime();
        aVar.f61411b = this.f61397b.adjustReleaseTime((aVar.f61410a * 1000) + jNanoTime);
        aVar.f61410a = (aVar.f61411b - jNanoTime) / 1000;
        boolean z12 = (this.f61404i == -9223372036854775807L || this.f61405j) ? false : true;
        if (this.f61396a.shouldIgnoreFrame(aVar.f61410a, j11, j12, z11, z12)) {
            return 4;
        }
        return this.f61396a.shouldDropFrame(aVar.f61410a, j12, z11) ? z12 ? 3 : 2 : aVar.f61410a > ServiceProvider.SCAR_SIGNALS_FETCH_TIMEOUT ? 5 : 1;
    }

    public boolean isReady(boolean z10) {
        if (z10 && (this.f61400e == 3 || (!this.f61408m && this.f61409n))) {
            this.f61404i = -9223372036854775807L;
            return true;
        }
        if (this.f61404i == -9223372036854775807L) {
            return false;
        }
        if (this.f61407l.elapsedRealtime() < this.f61404i) {
            return true;
        }
        this.f61404i = -9223372036854775807L;
        return false;
    }

    public void join(boolean z10) {
        this.f61405j = z10;
        this.f61404i = this.f61398c > 0 ? this.f61407l.elapsedRealtime() + this.f61398c : -9223372036854775807L;
    }

    public void onDisabled() {
        b(0);
    }

    public void onEnabled(boolean z10) {
        this.f61400e = z10 ? 1 : 0;
    }

    public boolean onFrameReleasedIsFirstFrame() {
        boolean z10 = this.f61400e != 3;
        this.f61400e = 3;
        this.f61402g = Util.msToUs(this.f61407l.elapsedRealtime());
        return z10;
    }

    public void onProcessedStreamChange() {
        b(2);
    }

    public void onStarted() {
        this.f61399d = true;
        this.f61402g = Util.msToUs(this.f61407l.elapsedRealtime());
        this.f61397b.onStarted();
    }

    public void onStopped() {
        this.f61399d = false;
        this.f61404i = -9223372036854775807L;
        this.f61397b.onStopped();
    }

    public void reset() {
        this.f61397b.onPositionReset();
        this.f61403h = -9223372036854775807L;
        this.f61401f = -9223372036854775807L;
        b(1);
        this.f61404i = -9223372036854775807L;
    }

    public void setChangeFrameRateStrategy(int i10) {
        this.f61397b.setChangeFrameRateStrategy(i10);
    }

    public void setClock(io.bidmachine.media3.common.util.f fVar) {
        this.f61407l = fVar;
    }

    public void setFrameRate(float f10) {
        this.f61397b.onFormatChanged(f10);
    }

    public void setOutputSurface(@Nullable Surface surface) {
        this.f61408m = surface != null;
        this.f61409n = false;
        this.f61397b.onSurfaceChanged(surface);
        b(1);
    }

    public void setPlaybackSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        Assertions.checkArgument(f10 > 0.0f);
        if (f10 == this.f61406k) {
            return;
        }
        this.f61406k = f10;
        this.f61397b.onPlaybackSpeed(f10);
    }
}
