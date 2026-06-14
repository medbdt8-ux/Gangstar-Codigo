package com.google.android.exoplayer2.analytics;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.analytics.a;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class PlaybackStats {
    public static final PlaybackStats O = merge(new PlaybackStats[0]);
    public final int A;
    public final long B;
    public final int C;
    public final long D;
    public final long E;
    public final long F;
    public final long G;
    public final long H;
    public final int I;
    public final int J;
    public final int K;
    public final List L;
    public final List M;
    private final long[] N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f21332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f21333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f21334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f21336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f21337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f21338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f21339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f21340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f21341k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f21342l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f21343m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f21344n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f21345o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f21346p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List f21347q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f21348r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f21349s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f21350t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f21351u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long f21352v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f21353w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f21354x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f21355y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f21356z;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a.C0302a f21357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21358b;

        public a(a.C0302a c0302a, int i10) {
            this.f21357a = c0302a;
            this.f21358b = i10;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f21358b != aVar.f21358b) {
                return false;
            }
            return this.f21357a.equals(aVar.f21357a);
        }

        public int hashCode() {
            return (this.f21357a.hashCode() * 31) + this.f21358b;
        }
    }

    PlaybackStats(int i10, long[] jArr, List list, List list2, long j10, int i11, int i12, int i13, int i14, long j11, int i15, int i16, int i17, int i18, int i19, long j12, int i20, List list3, List list4, long j13, long j14, long j15, long j16, long j17, long j18, int i21, int i22, int i23, long j19, int i24, long j20, long j21, long j22, long j23, long j24, int i25, int i26, int i27, List list5, List list6) {
        this.f21331a = i10;
        this.N = jArr;
        this.f21332b = Collections.unmodifiableList(list);
        this.f21333c = Collections.unmodifiableList(list2);
        this.f21334d = j10;
        this.f21335e = i11;
        this.f21336f = i12;
        this.f21337g = i13;
        this.f21338h = i14;
        this.f21339i = j11;
        this.f21340j = i15;
        this.f21341k = i16;
        this.f21342l = i17;
        this.f21343m = i18;
        this.f21344n = i19;
        this.f21345o = j12;
        this.f21346p = i20;
        this.f21347q = Collections.unmodifiableList(list3);
        this.f21348r = Collections.unmodifiableList(list4);
        this.f21349s = j13;
        this.f21350t = j14;
        this.f21351u = j15;
        this.f21352v = j16;
        this.f21353w = j17;
        this.f21354x = j18;
        this.f21355y = i21;
        this.f21356z = i22;
        this.A = i23;
        this.B = j19;
        this.C = i24;
        this.D = j20;
        this.E = j21;
        this.F = j22;
        this.G = j23;
        this.H = j24;
        this.I = i25;
        this.J = i26;
        this.K = i27;
        this.L = Collections.unmodifiableList(list5);
        this.M = Collections.unmodifiableList(list6);
    }

    public static PlaybackStats merge(PlaybackStats... playbackStatsArr) {
        int i10;
        int i11 = 16;
        long[] jArr = new long[16];
        int length = playbackStatsArr.length;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        long j19 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = -1;
        long jMax = -9223372036854775807L;
        long jMin = -9223372036854775807L;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        long j20 = -9223372036854775807L;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        long j21 = -1;
        int i27 = 0;
        long j22 = -1;
        int i28 = 0;
        int i29 = 0;
        int i30 = 0;
        while (i12 < length) {
            PlaybackStats playbackStats = playbackStatsArr[i12];
            i13 += playbackStats.f21331a;
            for (int i31 = 0; i31 < i11; i31++) {
                jArr[i31] = jArr[i31] + playbackStats.N[i31];
            }
            if (jMin == -9223372036854775807L) {
                jMin = playbackStats.f21334d;
                i10 = length;
            } else {
                i10 = length;
                long j23 = playbackStats.f21334d;
                if (j23 != -9223372036854775807L) {
                    jMin = Math.min(jMin, j23);
                }
            }
            i15 += playbackStats.f21335e;
            i16 += playbackStats.f21336f;
            i17 += playbackStats.f21337g;
            i18 += playbackStats.f21338h;
            if (j20 == -9223372036854775807L) {
                j20 = playbackStats.f21339i;
            } else {
                long j24 = playbackStats.f21339i;
                if (j24 != -9223372036854775807L) {
                    j20 += j24;
                }
            }
            i19 += playbackStats.f21340j;
            i20 += playbackStats.f21341k;
            i21 += playbackStats.f21342l;
            i22 += playbackStats.f21343m;
            i23 += playbackStats.f21344n;
            if (jMax == -9223372036854775807L) {
                jMax = playbackStats.f21345o;
            } else {
                long j25 = playbackStats.f21345o;
                if (j25 != -9223372036854775807L) {
                    jMax = Math.max(jMax, j25);
                }
            }
            i24 += playbackStats.f21346p;
            j10 += playbackStats.f21349s;
            j11 += playbackStats.f21350t;
            j12 += playbackStats.f21351u;
            j13 += playbackStats.f21352v;
            j14 += playbackStats.f21353w;
            j15 += playbackStats.f21354x;
            i25 += playbackStats.f21355y;
            i26 += playbackStats.f21356z;
            if (i14 == -1) {
                i14 = playbackStats.A;
            } else {
                int i32 = playbackStats.A;
                if (i32 != -1) {
                    i14 += i32;
                }
            }
            if (j21 == -1) {
                j21 = playbackStats.B;
            } else {
                long j26 = playbackStats.B;
                if (j26 != -1) {
                    j21 += j26;
                }
            }
            i27 += playbackStats.C;
            if (j22 == -1) {
                j22 = playbackStats.D;
            } else {
                long j27 = playbackStats.D;
                if (j27 != -1) {
                    j22 += j27;
                }
            }
            j16 += playbackStats.E;
            j17 += playbackStats.F;
            j18 += playbackStats.G;
            j19 += playbackStats.H;
            i28 += playbackStats.I;
            i29 += playbackStats.J;
            i30 += playbackStats.K;
            i12++;
            length = i10;
            i11 = 16;
        }
        return new PlaybackStats(i13, jArr, Collections.emptyList(), Collections.emptyList(), jMin, i15, i16, i17, i18, j20, i19, i20, i21, i22, i23, jMax, i24, Collections.emptyList(), Collections.emptyList(), j10, j11, j12, j13, j14, j15, i25, i26, i14, j21, i27, j22, j16, j17, j18, j19, i28, i29, i30, Collections.emptyList(), Collections.emptyList());
    }

    public float getAbandonedBeforeReadyRatio() {
        int i10 = this.f21336f;
        int i11 = this.f21331a;
        int i12 = this.f21335e;
        int i13 = i10 - (i11 - i12);
        if (i12 == 0) {
            return 0.0f;
        }
        return i13 / i12;
    }

    public float getAudioUnderrunRate() {
        long totalPlayTimeMs = getTotalPlayTimeMs();
        if (totalPlayTimeMs == 0) {
            return 0.0f;
        }
        return (this.H * 1000.0f) / totalPlayTimeMs;
    }

    public float getDroppedFramesRate() {
        long totalPlayTimeMs = getTotalPlayTimeMs();
        if (totalPlayTimeMs == 0) {
            return 0.0f;
        }
        return (this.G * 1000.0f) / totalPlayTimeMs;
    }

    public float getEndedRatio() {
        int i10 = this.f21335e;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.f21337g / i10;
    }

    public float getFatalErrorRate() {
        long totalPlayTimeMs = getTotalPlayTimeMs();
        if (totalPlayTimeMs == 0) {
            return 0.0f;
        }
        return (this.J * 1000.0f) / totalPlayTimeMs;
    }

    public float getFatalErrorRatio() {
        int i10 = this.f21335e;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.I / i10;
    }

    public float getJoinTimeRatio() {
        long totalPlayAndWaitTimeMs = getTotalPlayAndWaitTimeMs();
        if (totalPlayAndWaitTimeMs == 0) {
            return 0.0f;
        }
        return getTotalJoinTimeMs() / totalPlayAndWaitTimeMs;
    }

    public int getMeanAudioFormatBitrate() {
        long j10 = this.f21353w;
        if (j10 == 0) {
            return -1;
        }
        return (int) (this.f21354x / j10);
    }

    public int getMeanBandwidth() {
        long j10 = this.E;
        if (j10 == 0) {
            return -1;
        }
        return (int) ((this.F * 8000) / j10);
    }

    public long getMeanElapsedTimeMs() {
        if (this.f21331a == 0) {
            return -9223372036854775807L;
        }
        return getTotalElapsedTimeMs() / ((long) this.f21331a);
    }

    public int getMeanInitialAudioFormatBitrate() {
        int i10 = this.C;
        if (i10 == 0) {
            return -1;
        }
        return (int) (this.D / ((long) i10));
    }

    public int getMeanInitialVideoFormatBitrate() {
        int i10 = this.f21356z;
        if (i10 == 0) {
            return -1;
        }
        return (int) (this.B / ((long) i10));
    }

    public int getMeanInitialVideoFormatHeight() {
        int i10 = this.f21355y;
        if (i10 == 0) {
            return -1;
        }
        return this.A / i10;
    }

    public long getMeanJoinTimeMs() {
        int i10 = this.f21340j;
        if (i10 == 0) {
            return -9223372036854775807L;
        }
        return this.f21339i / ((long) i10);
    }

    public float getMeanNonFatalErrorCount() {
        int i10 = this.f21335e;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.K / i10;
    }

    public float getMeanPauseBufferCount() {
        int i10 = this.f21335e;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.f21342l / i10;
    }

    public float getMeanPauseCount() {
        int i10 = this.f21335e;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.f21341k / i10;
    }

    public long getMeanPausedTimeMs() {
        if (this.f21335e == 0) {
            return -9223372036854775807L;
        }
        return getTotalPausedTimeMs() / ((long) this.f21335e);
    }

    public long getMeanPlayAndWaitTimeMs() {
        if (this.f21335e == 0) {
            return -9223372036854775807L;
        }
        return getTotalPlayAndWaitTimeMs() / ((long) this.f21335e);
    }

    public long getMeanPlayTimeMs() {
        if (this.f21335e == 0) {
            return -9223372036854775807L;
        }
        return getTotalPlayTimeMs() / ((long) this.f21335e);
    }

    public float getMeanRebufferCount() {
        int i10 = this.f21335e;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.f21344n / i10;
    }

    public long getMeanRebufferTimeMs() {
        if (this.f21335e == 0) {
            return -9223372036854775807L;
        }
        return getTotalRebufferTimeMs() / ((long) this.f21335e);
    }

    public float getMeanSeekCount() {
        int i10 = this.f21335e;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.f21343m / i10;
    }

    public long getMeanSeekTimeMs() {
        if (this.f21335e == 0) {
            return -9223372036854775807L;
        }
        return getTotalSeekTimeMs() / ((long) this.f21335e);
    }

    public long getMeanSingleRebufferTimeMs() {
        if (this.f21344n == 0) {
            return -9223372036854775807L;
        }
        return (getPlaybackStateDurationMs(6) + getPlaybackStateDurationMs(7)) / ((long) this.f21344n);
    }

    public long getMeanSingleSeekTimeMs() {
        if (this.f21343m == 0) {
            return -9223372036854775807L;
        }
        return getTotalSeekTimeMs() / ((long) this.f21343m);
    }

    public float getMeanTimeBetweenFatalErrors() {
        return 1.0f / getFatalErrorRate();
    }

    public float getMeanTimeBetweenNonFatalErrors() {
        return 1.0f / getNonFatalErrorRate();
    }

    public float getMeanTimeBetweenRebuffers() {
        return 1.0f / getRebufferRate();
    }

    public int getMeanVideoFormatBitrate() {
        long j10 = this.f21351u;
        if (j10 == 0) {
            return -1;
        }
        return (int) (this.f21352v / j10);
    }

    public int getMeanVideoFormatHeight() {
        long j10 = this.f21349s;
        if (j10 == 0) {
            return -1;
        }
        return (int) (this.f21350t / j10);
    }

    public long getMeanWaitTimeMs() {
        if (this.f21335e == 0) {
            return -9223372036854775807L;
        }
        return getTotalWaitTimeMs() / ((long) this.f21335e);
    }

    public long getMediaTimeMsAtRealtimeMs(long j10) {
        if (this.f21333c.isEmpty()) {
            return -9223372036854775807L;
        }
        int i10 = 0;
        while (i10 < this.f21333c.size() && ((long[]) this.f21333c.get(i10))[0] <= j10) {
            i10++;
        }
        if (i10 == 0) {
            return ((long[]) this.f21333c.get(0))[1];
        }
        if (i10 == this.f21333c.size()) {
            List list = this.f21333c;
            return ((long[]) list.get(list.size() - 1))[1];
        }
        int i11 = i10 - 1;
        long j11 = ((long[]) this.f21333c.get(i11))[0];
        long j12 = ((long[]) this.f21333c.get(i11))[1];
        long j13 = ((long[]) this.f21333c.get(i10))[0];
        long j14 = ((long[]) this.f21333c.get(i10))[1];
        long j15 = j13 - j11;
        if (j15 == 0) {
            return j12;
        }
        return j12 + ((long) ((j14 - j12) * ((j10 - j11) / j15)));
    }

    public float getNonFatalErrorRate() {
        long totalPlayTimeMs = getTotalPlayTimeMs();
        if (totalPlayTimeMs == 0) {
            return 0.0f;
        }
        return (this.K * 1000.0f) / totalPlayTimeMs;
    }

    public int getPlaybackStateAtTime(long j10) {
        int i10 = 0;
        for (a aVar : this.f21332b) {
            if (aVar.f21357a.f21359a > j10) {
                break;
            }
            i10 = aVar.f21358b;
        }
        return i10;
    }

    public long getPlaybackStateDurationMs(int i10) {
        return this.N[i10];
    }

    public float getRebufferRate() {
        long totalPlayTimeMs = getTotalPlayTimeMs();
        if (totalPlayTimeMs == 0) {
            return 0.0f;
        }
        return (this.f21344n * 1000.0f) / totalPlayTimeMs;
    }

    public float getRebufferTimeRatio() {
        long totalPlayAndWaitTimeMs = getTotalPlayAndWaitTimeMs();
        if (totalPlayAndWaitTimeMs == 0) {
            return 0.0f;
        }
        return getTotalRebufferTimeMs() / totalPlayAndWaitTimeMs;
    }

    public float getSeekTimeRatio() {
        long totalPlayAndWaitTimeMs = getTotalPlayAndWaitTimeMs();
        if (totalPlayAndWaitTimeMs == 0) {
            return 0.0f;
        }
        return getTotalSeekTimeMs() / totalPlayAndWaitTimeMs;
    }

    public long getTotalElapsedTimeMs() {
        long j10 = 0;
        for (int i10 = 0; i10 < 16; i10++) {
            j10 += this.N[i10];
        }
        return j10;
    }

    public long getTotalJoinTimeMs() {
        return getPlaybackStateDurationMs(2);
    }

    public long getTotalPausedTimeMs() {
        return getPlaybackStateDurationMs(4) + getPlaybackStateDurationMs(7);
    }

    public long getTotalPlayAndWaitTimeMs() {
        return getTotalPlayTimeMs() + getTotalWaitTimeMs();
    }

    public long getTotalPlayTimeMs() {
        return getPlaybackStateDurationMs(3);
    }

    public long getTotalRebufferTimeMs() {
        return getPlaybackStateDurationMs(6);
    }

    public long getTotalSeekTimeMs() {
        return getPlaybackStateDurationMs(5);
    }

    public long getTotalWaitTimeMs() {
        return getPlaybackStateDurationMs(2) + getPlaybackStateDurationMs(6) + getPlaybackStateDurationMs(5);
    }

    public float getWaitTimeRatio() {
        long totalPlayAndWaitTimeMs = getTotalPlayAndWaitTimeMs();
        if (totalPlayAndWaitTimeMs == 0) {
            return 0.0f;
        }
        return getTotalWaitTimeMs() / totalPlayAndWaitTimeMs;
    }
}
