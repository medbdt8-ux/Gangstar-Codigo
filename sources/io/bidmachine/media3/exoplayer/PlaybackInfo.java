package io.bidmachine.media3.exoplayer;

import android.os.SystemClock;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.PlaybackParameters;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.source.TrackGroupArray;
import io.bidmachine.media3.exoplayer.source.z;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class PlaybackInfo {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final z.b f58568u = new z.b(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Timeline f58569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z.b f58570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f58571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f58572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f58573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ExoPlaybackException f58574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f58575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TrackGroupArray f58576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.bidmachine.media3.exoplayer.trackselection.z f58577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f58578j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final z.b f58579k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f58580l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f58581m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f58582n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final PlaybackParameters f58583o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f58584p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f58585q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f58586r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f58587s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile long f58588t;

    public PlaybackInfo(Timeline timeline, z.b bVar, long j10, long j11, int i10, @Nullable ExoPlaybackException exoPlaybackException, boolean z10, TrackGroupArray trackGroupArray, io.bidmachine.media3.exoplayer.trackselection.z zVar, List<io.bidmachine.media3.common.r> list, z.b bVar2, boolean z11, int i11, int i12, PlaybackParameters playbackParameters, long j12, long j13, long j14, long j15, boolean z12) {
        this.f58569a = timeline;
        this.f58570b = bVar;
        this.f58571c = j10;
        this.f58572d = j11;
        this.f58573e = i10;
        this.f58574f = exoPlaybackException;
        this.f58575g = z10;
        this.f58576h = trackGroupArray;
        this.f58577i = zVar;
        this.f58578j = list;
        this.f58579k = bVar2;
        this.f58580l = z11;
        this.f58581m = i11;
        this.f58582n = i12;
        this.f58583o = playbackParameters;
        this.f58585q = j12;
        this.f58586r = j13;
        this.f58587s = j14;
        this.f58588t = j15;
        this.f58584p = z12;
    }

    public static PlaybackInfo createDummy(io.bidmachine.media3.exoplayer.trackselection.z zVar) {
        Timeline timeline = Timeline.f57639a;
        z.b bVar = f58568u;
        return new PlaybackInfo(timeline, bVar, -9223372036854775807L, 0L, 1, null, false, TrackGroupArray.f60508d, zVar, ImmutableList.of(), bVar, false, 1, 0, PlaybackParameters.f57591d, 0L, 0L, 0L, 0L, false);
    }

    public static z.b getDummyPeriodForEmptyTimeline() {
        return f58568u;
    }

    @CheckResult
    public PlaybackInfo copyWithEstimatedPosition() {
        return new PlaybackInfo(this.f58569a, this.f58570b, this.f58571c, this.f58572d, this.f58573e, this.f58574f, this.f58575g, this.f58576h, this.f58577i, this.f58578j, this.f58579k, this.f58580l, this.f58581m, this.f58582n, this.f58583o, this.f58585q, this.f58586r, getEstimatedPositionUs(), SystemClock.elapsedRealtime(), this.f58584p);
    }

    @CheckResult
    public PlaybackInfo copyWithIsLoading(boolean z10) {
        return new PlaybackInfo(this.f58569a, this.f58570b, this.f58571c, this.f58572d, this.f58573e, this.f58574f, z10, this.f58576h, this.f58577i, this.f58578j, this.f58579k, this.f58580l, this.f58581m, this.f58582n, this.f58583o, this.f58585q, this.f58586r, this.f58587s, this.f58588t, this.f58584p);
    }

    @CheckResult
    public PlaybackInfo copyWithLoadingMediaPeriodId(z.b bVar) {
        return new PlaybackInfo(this.f58569a, this.f58570b, this.f58571c, this.f58572d, this.f58573e, this.f58574f, this.f58575g, this.f58576h, this.f58577i, this.f58578j, bVar, this.f58580l, this.f58581m, this.f58582n, this.f58583o, this.f58585q, this.f58586r, this.f58587s, this.f58588t, this.f58584p);
    }

    @CheckResult
    public PlaybackInfo copyWithNewPosition(z.b bVar, long j10, long j11, long j12, long j13, TrackGroupArray trackGroupArray, io.bidmachine.media3.exoplayer.trackselection.z zVar, List<io.bidmachine.media3.common.r> list) {
        return new PlaybackInfo(this.f58569a, bVar, j11, j12, this.f58573e, this.f58574f, this.f58575g, trackGroupArray, zVar, list, this.f58579k, this.f58580l, this.f58581m, this.f58582n, this.f58583o, this.f58585q, j13, j10, SystemClock.elapsedRealtime(), this.f58584p);
    }

    @CheckResult
    public PlaybackInfo copyWithPlayWhenReady(boolean z10, int i10, int i11) {
        return new PlaybackInfo(this.f58569a, this.f58570b, this.f58571c, this.f58572d, this.f58573e, this.f58574f, this.f58575g, this.f58576h, this.f58577i, this.f58578j, this.f58579k, z10, i10, i11, this.f58583o, this.f58585q, this.f58586r, this.f58587s, this.f58588t, this.f58584p);
    }

    @CheckResult
    public PlaybackInfo copyWithPlaybackError(@Nullable ExoPlaybackException exoPlaybackException) {
        return new PlaybackInfo(this.f58569a, this.f58570b, this.f58571c, this.f58572d, this.f58573e, exoPlaybackException, this.f58575g, this.f58576h, this.f58577i, this.f58578j, this.f58579k, this.f58580l, this.f58581m, this.f58582n, this.f58583o, this.f58585q, this.f58586r, this.f58587s, this.f58588t, this.f58584p);
    }

    @CheckResult
    public PlaybackInfo copyWithPlaybackParameters(PlaybackParameters playbackParameters) {
        return new PlaybackInfo(this.f58569a, this.f58570b, this.f58571c, this.f58572d, this.f58573e, this.f58574f, this.f58575g, this.f58576h, this.f58577i, this.f58578j, this.f58579k, this.f58580l, this.f58581m, this.f58582n, playbackParameters, this.f58585q, this.f58586r, this.f58587s, this.f58588t, this.f58584p);
    }

    @CheckResult
    public PlaybackInfo copyWithPlaybackState(int i10) {
        return new PlaybackInfo(this.f58569a, this.f58570b, this.f58571c, this.f58572d, i10, this.f58574f, this.f58575g, this.f58576h, this.f58577i, this.f58578j, this.f58579k, this.f58580l, this.f58581m, this.f58582n, this.f58583o, this.f58585q, this.f58586r, this.f58587s, this.f58588t, this.f58584p);
    }

    @CheckResult
    public PlaybackInfo copyWithSleepingForOffload(boolean z10) {
        return new PlaybackInfo(this.f58569a, this.f58570b, this.f58571c, this.f58572d, this.f58573e, this.f58574f, this.f58575g, this.f58576h, this.f58577i, this.f58578j, this.f58579k, this.f58580l, this.f58581m, this.f58582n, this.f58583o, this.f58585q, this.f58586r, this.f58587s, this.f58588t, z10);
    }

    @CheckResult
    public PlaybackInfo copyWithTimeline(Timeline timeline) {
        return new PlaybackInfo(timeline, this.f58570b, this.f58571c, this.f58572d, this.f58573e, this.f58574f, this.f58575g, this.f58576h, this.f58577i, this.f58578j, this.f58579k, this.f58580l, this.f58581m, this.f58582n, this.f58583o, this.f58585q, this.f58586r, this.f58587s, this.f58588t, this.f58584p);
    }

    public long getEstimatedPositionUs() {
        long j10;
        long j11;
        if (!isPlaying()) {
            return this.f58587s;
        }
        do {
            j10 = this.f58588t;
            j11 = this.f58587s;
        } while (j10 != this.f58588t);
        return Util.msToUs(Util.usToMs(j11) + ((long) ((SystemClock.elapsedRealtime() - j10) * this.f58583o.f57594a)));
    }

    public boolean isPlaying() {
        return this.f58573e == 3 && this.f58580l && this.f58582n == 0;
    }

    public void updatePositionUs(long j10) {
        this.f58587s = j10;
        this.f58588t = SystemClock.elapsedRealtime();
    }
}
