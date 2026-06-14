package com.google.android.exoplayer2;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.w;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class PlaybackInfo {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final w.b f21254s = new w.b(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s3 f21255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w.b f21256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f21257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f21258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ExoPlaybackException f21260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f21261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.b1 f21262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.exoplayer2.trackselection.z f21263i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f21264j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final w.b f21265k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f21266l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f21267m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final z2 f21268n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f21269o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile long f21270p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f21271q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f21272r;

    public PlaybackInfo(s3 s3Var, w.b bVar, long j10, long j11, int i10, @Nullable ExoPlaybackException exoPlaybackException, boolean z10, com.google.android.exoplayer2.source.b1 b1Var, com.google.android.exoplayer2.trackselection.z zVar, List<Metadata> list, w.b bVar2, boolean z11, int i11, z2 z2Var, long j12, long j13, long j14, boolean z12) {
        this.f21255a = s3Var;
        this.f21256b = bVar;
        this.f21257c = j10;
        this.f21258d = j11;
        this.f21259e = i10;
        this.f21260f = exoPlaybackException;
        this.f21261g = z10;
        this.f21262h = b1Var;
        this.f21263i = zVar;
        this.f21264j = list;
        this.f21265k = bVar2;
        this.f21266l = z11;
        this.f21267m = i11;
        this.f21268n = z2Var;
        this.f21270p = j12;
        this.f21271q = j13;
        this.f21272r = j14;
        this.f21269o = z12;
    }

    public static PlaybackInfo createDummy(com.google.android.exoplayer2.trackselection.z zVar) {
        s3 s3Var = s3.f23544a;
        w.b bVar = f21254s;
        return new PlaybackInfo(s3Var, bVar, -9223372036854775807L, 0L, 1, null, false, com.google.android.exoplayer2.source.b1.f23696e, zVar, ImmutableList.of(), bVar, false, 0, z2.f25654e, 0L, 0L, 0L, false);
    }

    public static w.b getDummyPeriodForEmptyTimeline() {
        return f21254s;
    }

    @CheckResult
    public PlaybackInfo copyWithIsLoading(boolean z10) {
        return new PlaybackInfo(this.f21255a, this.f21256b, this.f21257c, this.f21258d, this.f21259e, this.f21260f, z10, this.f21262h, this.f21263i, this.f21264j, this.f21265k, this.f21266l, this.f21267m, this.f21268n, this.f21270p, this.f21271q, this.f21272r, this.f21269o);
    }

    @CheckResult
    public PlaybackInfo copyWithLoadingMediaPeriodId(w.b bVar) {
        return new PlaybackInfo(this.f21255a, this.f21256b, this.f21257c, this.f21258d, this.f21259e, this.f21260f, this.f21261g, this.f21262h, this.f21263i, this.f21264j, bVar, this.f21266l, this.f21267m, this.f21268n, this.f21270p, this.f21271q, this.f21272r, this.f21269o);
    }

    @CheckResult
    public PlaybackInfo copyWithNewPosition(w.b bVar, long j10, long j11, long j12, long j13, com.google.android.exoplayer2.source.b1 b1Var, com.google.android.exoplayer2.trackselection.z zVar, List<Metadata> list) {
        return new PlaybackInfo(this.f21255a, bVar, j11, j12, this.f21259e, this.f21260f, this.f21261g, b1Var, zVar, list, this.f21265k, this.f21266l, this.f21267m, this.f21268n, this.f21270p, j13, j10, this.f21269o);
    }

    @CheckResult
    public PlaybackInfo copyWithPlayWhenReady(boolean z10, int i10) {
        return new PlaybackInfo(this.f21255a, this.f21256b, this.f21257c, this.f21258d, this.f21259e, this.f21260f, this.f21261g, this.f21262h, this.f21263i, this.f21264j, this.f21265k, z10, i10, this.f21268n, this.f21270p, this.f21271q, this.f21272r, this.f21269o);
    }

    @CheckResult
    public PlaybackInfo copyWithPlaybackError(@Nullable ExoPlaybackException exoPlaybackException) {
        return new PlaybackInfo(this.f21255a, this.f21256b, this.f21257c, this.f21258d, this.f21259e, exoPlaybackException, this.f21261g, this.f21262h, this.f21263i, this.f21264j, this.f21265k, this.f21266l, this.f21267m, this.f21268n, this.f21270p, this.f21271q, this.f21272r, this.f21269o);
    }

    @CheckResult
    public PlaybackInfo copyWithPlaybackParameters(z2 z2Var) {
        return new PlaybackInfo(this.f21255a, this.f21256b, this.f21257c, this.f21258d, this.f21259e, this.f21260f, this.f21261g, this.f21262h, this.f21263i, this.f21264j, this.f21265k, this.f21266l, this.f21267m, z2Var, this.f21270p, this.f21271q, this.f21272r, this.f21269o);
    }

    @CheckResult
    public PlaybackInfo copyWithPlaybackState(int i10) {
        return new PlaybackInfo(this.f21255a, this.f21256b, this.f21257c, this.f21258d, i10, this.f21260f, this.f21261g, this.f21262h, this.f21263i, this.f21264j, this.f21265k, this.f21266l, this.f21267m, this.f21268n, this.f21270p, this.f21271q, this.f21272r, this.f21269o);
    }

    @CheckResult
    public PlaybackInfo copyWithSleepingForOffload(boolean z10) {
        return new PlaybackInfo(this.f21255a, this.f21256b, this.f21257c, this.f21258d, this.f21259e, this.f21260f, this.f21261g, this.f21262h, this.f21263i, this.f21264j, this.f21265k, this.f21266l, this.f21267m, this.f21268n, this.f21270p, this.f21271q, this.f21272r, z10);
    }

    @CheckResult
    public PlaybackInfo copyWithTimeline(s3 s3Var) {
        return new PlaybackInfo(s3Var, this.f21256b, this.f21257c, this.f21258d, this.f21259e, this.f21260f, this.f21261g, this.f21262h, this.f21263i, this.f21264j, this.f21265k, this.f21266l, this.f21267m, this.f21268n, this.f21270p, this.f21271q, this.f21272r, this.f21269o);
    }
}
