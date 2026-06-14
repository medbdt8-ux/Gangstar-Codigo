package io.bidmachine.media3.exoplayer.video;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f61235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f61236d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f61238f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f61233a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f61234b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f61237e = -9223372036854775807L;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f61239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f61240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f61241c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f61242d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f61243e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f61244f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean[] f61245g = new boolean[15];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f61246h;

        private static int a(long j10) {
            return (int) (j10 % 15);
        }

        public long getFrameDurationNs() {
            long j10 = this.f61243e;
            if (j10 == 0) {
                return 0L;
            }
            return this.f61244f / j10;
        }

        public long getMatchingFrameDurationSumNs() {
            return this.f61244f;
        }

        public boolean isLastFrameOutlier() {
            long j10 = this.f61242d;
            if (j10 == 0) {
                return false;
            }
            return this.f61245g[a(j10 - 1)];
        }

        public boolean isSynced() {
            return this.f61242d > 15 && this.f61246h == 0;
        }

        public void onNextFrame(long j10) {
            long j11 = this.f61242d;
            if (j11 == 0) {
                this.f61239a = j10;
            } else if (j11 == 1) {
                long j12 = j10 - this.f61239a;
                this.f61240b = j12;
                this.f61244f = j12;
                this.f61243e = 1L;
            } else {
                long j13 = j10 - this.f61241c;
                int iA = a(j11);
                if (Math.abs(j13 - this.f61240b) <= 1000000) {
                    this.f61243e++;
                    this.f61244f += j13;
                    boolean[] zArr = this.f61245g;
                    if (zArr[iA]) {
                        zArr[iA] = false;
                        this.f61246h--;
                    }
                } else {
                    boolean[] zArr2 = this.f61245g;
                    if (!zArr2[iA]) {
                        zArr2[iA] = true;
                        this.f61246h++;
                    }
                }
            }
            this.f61242d++;
            this.f61241c = j10;
        }

        public void reset() {
            this.f61242d = 0L;
            this.f61243e = 0L;
            this.f61244f = 0L;
            this.f61246h = 0;
            Arrays.fill(this.f61245g, false);
        }
    }

    public long getFrameDurationNs() {
        if (isSynced()) {
            return this.f61233a.getFrameDurationNs();
        }
        return -9223372036854775807L;
    }

    public float getFrameRate() {
        if (isSynced()) {
            return (float) (1.0E9d / this.f61233a.getFrameDurationNs());
        }
        return -1.0f;
    }

    public int getFramesWithoutSyncCount() {
        return this.f61238f;
    }

    public long getMatchingFrameDurationSumNs() {
        if (isSynced()) {
            return this.f61233a.getMatchingFrameDurationSumNs();
        }
        return -9223372036854775807L;
    }

    public boolean isSynced() {
        return this.f61233a.isSynced();
    }

    public void onNextFrame(long j10) {
        this.f61233a.onNextFrame(j10);
        if (this.f61233a.isSynced() && !this.f61236d) {
            this.f61235c = false;
        } else if (this.f61237e != -9223372036854775807L) {
            if (!this.f61235c || this.f61234b.isLastFrameOutlier()) {
                this.f61234b.reset();
                this.f61234b.onNextFrame(this.f61237e);
            }
            this.f61235c = true;
            this.f61234b.onNextFrame(j10);
        }
        if (this.f61235c && this.f61234b.isSynced()) {
            a aVar = this.f61233a;
            this.f61233a = this.f61234b;
            this.f61234b = aVar;
            this.f61235c = false;
            this.f61236d = false;
        }
        this.f61237e = j10;
        this.f61238f = this.f61233a.isSynced() ? 0 : this.f61238f + 1;
    }

    public void reset() {
        this.f61233a.reset();
        this.f61234b.reset();
        this.f61235c = false;
        this.f61237e = -9223372036854775807L;
        this.f61238f = 0;
    }
}
