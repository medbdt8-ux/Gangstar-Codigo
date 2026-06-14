package io.odeeo.internal.t0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f75161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f75162d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f75164f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f75159a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f75160b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f75163e = -9223372036854775807L;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f75165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f75166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f75167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f75168d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f75169e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f75170f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean[] f75171g = new boolean[15];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f75172h;

        public static int a(long j10) {
            return (int) (j10 % 15);
        }

        public long getFrameDurationNs() {
            long j10 = this.f75169e;
            if (j10 == 0) {
                return 0L;
            }
            return this.f75170f / j10;
        }

        public long getMatchingFrameDurationSumNs() {
            return this.f75170f;
        }

        public boolean isLastFrameOutlier() {
            long j10 = this.f75168d;
            if (j10 == 0) {
                return false;
            }
            return this.f75171g[a(j10 - 1)];
        }

        public boolean isSynced() {
            return this.f75168d > 15 && this.f75172h == 0;
        }

        public void onNextFrame(long j10) {
            long j11 = this.f75168d;
            if (j11 == 0) {
                this.f75165a = j10;
            } else if (j11 == 1) {
                long j12 = j10 - this.f75165a;
                this.f75166b = j12;
                this.f75170f = j12;
                this.f75169e = 1L;
            } else {
                long j13 = j10 - this.f75167c;
                int iA = a(j11);
                if (Math.abs(j13 - this.f75166b) <= 1000000) {
                    this.f75169e++;
                    this.f75170f += j13;
                    boolean[] zArr = this.f75171g;
                    if (zArr[iA]) {
                        zArr[iA] = false;
                        this.f75172h--;
                    }
                } else {
                    boolean[] zArr2 = this.f75171g;
                    if (!zArr2[iA]) {
                        zArr2[iA] = true;
                        this.f75172h++;
                    }
                }
            }
            this.f75168d++;
            this.f75167c = j10;
        }

        public void reset() {
            this.f75168d = 0L;
            this.f75169e = 0L;
            this.f75170f = 0L;
            this.f75172h = 0;
            Arrays.fill(this.f75171g, false);
        }
    }

    public long getFrameDurationNs() {
        if (isSynced()) {
            return this.f75159a.getFrameDurationNs();
        }
        return -9223372036854775807L;
    }

    public float getFrameRate() {
        if (isSynced()) {
            return (float) (1.0E9d / this.f75159a.getFrameDurationNs());
        }
        return -1.0f;
    }

    public int getFramesWithoutSyncCount() {
        return this.f75164f;
    }

    public long getMatchingFrameDurationSumNs() {
        if (isSynced()) {
            return this.f75159a.getMatchingFrameDurationSumNs();
        }
        return -9223372036854775807L;
    }

    public boolean isSynced() {
        return this.f75159a.isSynced();
    }

    public void onNextFrame(long j10) {
        this.f75159a.onNextFrame(j10);
        if (this.f75159a.isSynced() && !this.f75162d) {
            this.f75161c = false;
        } else if (this.f75163e != -9223372036854775807L) {
            if (!this.f75161c || this.f75160b.isLastFrameOutlier()) {
                this.f75160b.reset();
                this.f75160b.onNextFrame(this.f75163e);
            }
            this.f75161c = true;
            this.f75160b.onNextFrame(j10);
        }
        if (this.f75161c && this.f75160b.isSynced()) {
            a aVar = this.f75159a;
            this.f75159a = this.f75160b;
            this.f75160b = aVar;
            this.f75161c = false;
            this.f75162d = false;
        }
        this.f75163e = j10;
        this.f75164f = this.f75159a.isSynced() ? 0 : this.f75164f + 1;
    }

    public void reset() {
        this.f75159a.reset();
        this.f75160b.reset();
        this.f75161c = false;
        this.f75163e = -9223372036854775807L;
        this.f75164f = 0;
    }
}
