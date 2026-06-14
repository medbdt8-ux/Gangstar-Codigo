package com.google.android.exoplayer2.video;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f25491d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f25493f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f25488a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f25489b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f25492e = -9223372036854775807L;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f25494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f25495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f25496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f25497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f25498e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f25499f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean[] f25500g = new boolean[15];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f25501h;

        private static int a(long j10) {
            return (int) (j10 % 15);
        }

        public long getFrameDurationNs() {
            long j10 = this.f25498e;
            if (j10 == 0) {
                return 0L;
            }
            return this.f25499f / j10;
        }

        public long getMatchingFrameDurationSumNs() {
            return this.f25499f;
        }

        public boolean isLastFrameOutlier() {
            long j10 = this.f25497d;
            if (j10 == 0) {
                return false;
            }
            return this.f25500g[a(j10 - 1)];
        }

        public boolean isSynced() {
            return this.f25497d > 15 && this.f25501h == 0;
        }

        public void onNextFrame(long j10) {
            long j11 = this.f25497d;
            if (j11 == 0) {
                this.f25494a = j10;
            } else if (j11 == 1) {
                long j12 = j10 - this.f25494a;
                this.f25495b = j12;
                this.f25499f = j12;
                this.f25498e = 1L;
            } else {
                long j13 = j10 - this.f25496c;
                int iA = a(j11);
                if (Math.abs(j13 - this.f25495b) <= 1000000) {
                    this.f25498e++;
                    this.f25499f += j13;
                    boolean[] zArr = this.f25500g;
                    if (zArr[iA]) {
                        zArr[iA] = false;
                        this.f25501h--;
                    }
                } else {
                    boolean[] zArr2 = this.f25500g;
                    if (!zArr2[iA]) {
                        zArr2[iA] = true;
                        this.f25501h++;
                    }
                }
            }
            this.f25497d++;
            this.f25496c = j10;
        }

        public void reset() {
            this.f25497d = 0L;
            this.f25498e = 0L;
            this.f25499f = 0L;
            this.f25501h = 0;
            Arrays.fill(this.f25500g, false);
        }
    }

    public long getFrameDurationNs() {
        if (isSynced()) {
            return this.f25488a.getFrameDurationNs();
        }
        return -9223372036854775807L;
    }

    public float getFrameRate() {
        if (isSynced()) {
            return (float) (1.0E9d / this.f25488a.getFrameDurationNs());
        }
        return -1.0f;
    }

    public int getFramesWithoutSyncCount() {
        return this.f25493f;
    }

    public long getMatchingFrameDurationSumNs() {
        if (isSynced()) {
            return this.f25488a.getMatchingFrameDurationSumNs();
        }
        return -9223372036854775807L;
    }

    public boolean isSynced() {
        return this.f25488a.isSynced();
    }

    public void onNextFrame(long j10) {
        this.f25488a.onNextFrame(j10);
        if (this.f25488a.isSynced() && !this.f25491d) {
            this.f25490c = false;
        } else if (this.f25492e != -9223372036854775807L) {
            if (!this.f25490c || this.f25489b.isLastFrameOutlier()) {
                this.f25489b.reset();
                this.f25489b.onNextFrame(this.f25492e);
            }
            this.f25490c = true;
            this.f25489b.onNextFrame(j10);
        }
        if (this.f25490c && this.f25489b.isSynced()) {
            a aVar = this.f25488a;
            this.f25488a = this.f25489b;
            this.f25489b = aVar;
            this.f25490c = false;
            this.f25491d = false;
        }
        this.f25492e = j10;
        this.f25493f = this.f25488a.isSynced() ? 0 : this.f25493f + 1;
    }

    public void reset() {
        this.f25488a.reset();
        this.f25489b.reset();
        this.f25490c = false;
        this.f25492e = -9223372036854775807L;
        this.f25493f = 0;
    }
}
