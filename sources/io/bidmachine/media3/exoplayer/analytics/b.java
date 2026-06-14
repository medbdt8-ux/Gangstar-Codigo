package io.bidmachine.media3.exoplayer.analytics;

import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.DeviceInfo;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.PlaybackException;
import io.bidmachine.media3.common.PlaybackParameters;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.TrackSelectionParameters;
import io.bidmachine.media3.common.Tracks;
import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.common.j;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.f;
import io.bidmachine.media3.common.util.l;
import io.bidmachine.media3.common.util.o;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.analytics.a;
import io.bidmachine.media3.exoplayer.audio.AudioSink;
import io.bidmachine.media3.exoplayer.i;
import io.bidmachine.media3.exoplayer.source.LoadEventInfo;
import io.bidmachine.media3.exoplayer.source.x;
import io.bidmachine.media3.exoplayer.source.z;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public class b implements r7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f58674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Timeline.Period f58675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Timeline.Window f58676c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f58677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseArray f58678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private o f58679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Player f58680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l f58681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f58682j;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Timeline.Period f58683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImmutableList f58684b = ImmutableList.of();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImmutableMap f58685c = ImmutableMap.of();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private z.b f58686d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private z.b f58687e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private z.b f58688f;

        public a(Timeline.Period period) {
            this.f58683a = period;
        }

        private void b(ImmutableMap.b bVar, z.b bVar2, Timeline timeline) {
            if (bVar2 == null) {
                return;
            }
            if (timeline.getIndexOfPeriod(bVar2.f60800a) != -1) {
                bVar.put(bVar2, timeline);
                return;
            }
            Timeline timeline2 = (Timeline) this.f58685c.get(bVar2);
            if (timeline2 != null) {
                bVar.put(bVar2, timeline2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static z.b c(Player player, ImmutableList immutableList, z.b bVar, Timeline.Period period) {
            Timeline currentTimeline = player.getCurrentTimeline();
            int currentPeriodIndex = player.getCurrentPeriodIndex();
            Object uidOfPeriod = currentTimeline.isEmpty() ? null : currentTimeline.getUidOfPeriod(currentPeriodIndex);
            int adGroupIndexAfterPositionUs = (player.isPlayingAd() || currentTimeline.isEmpty()) ? -1 : currentTimeline.getPeriod(currentPeriodIndex, period).getAdGroupIndexAfterPositionUs(Util.msToUs(player.getCurrentPosition()) - period.getPositionInWindowUs());
            for (int i10 = 0; i10 < immutableList.size(); i10++) {
                z.b bVar2 = (z.b) immutableList.get(i10);
                if (d(bVar2, uidOfPeriod, player.isPlayingAd(), player.getCurrentAdGroupIndex(), player.getCurrentAdIndexInAdGroup(), adGroupIndexAfterPositionUs)) {
                    return bVar2;
                }
            }
            if (immutableList.isEmpty() && bVar != null) {
                if (d(bVar, uidOfPeriod, player.isPlayingAd(), player.getCurrentAdGroupIndex(), player.getCurrentAdIndexInAdGroup(), adGroupIndexAfterPositionUs)) {
                    return bVar;
                }
            }
            return null;
        }

        private static boolean d(z.b bVar, Object obj, boolean z10, int i10, int i11, int i12) {
            if (bVar.f60800a.equals(obj)) {
                return (z10 && bVar.f60801b == i10 && bVar.f60802c == i11) || (!z10 && bVar.f60801b == -1 && bVar.f60804e == i12);
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void e(Timeline timeline) {
            ImmutableMap.b bVarBuilder = ImmutableMap.builder();
            if (this.f58684b.isEmpty()) {
                b(bVarBuilder, this.f58687e, timeline);
                if (!Objects.equals(this.f58688f, this.f58687e)) {
                    b(bVarBuilder, this.f58688f, timeline);
                }
                if (!Objects.equals(this.f58686d, this.f58687e) && !Objects.equals(this.f58686d, this.f58688f)) {
                    b(bVarBuilder, this.f58686d, timeline);
                }
            } else {
                for (int i10 = 0; i10 < this.f58684b.size(); i10++) {
                    b(bVarBuilder, (z.b) this.f58684b.get(i10), timeline);
                }
                if (!this.f58684b.contains(this.f58686d)) {
                    b(bVarBuilder, this.f58686d, timeline);
                }
            }
            this.f58685c = bVarBuilder.buildOrThrow();
        }

        @Nullable
        public z.b getCurrentPlayerMediaPeriod() {
            return this.f58686d;
        }

        @Nullable
        public z.b getLoadingMediaPeriod() {
            if (this.f58684b.isEmpty()) {
                return null;
            }
            return (z.b) Iterables.getLast(this.f58684b);
        }

        @Nullable
        public Timeline getMediaPeriodIdTimeline(z.b bVar) {
            return (Timeline) this.f58685c.get(bVar);
        }

        @Nullable
        public z.b getPlayingMediaPeriod() {
            return this.f58687e;
        }

        @Nullable
        public z.b getReadingMediaPeriod() {
            return this.f58688f;
        }

        public void onPositionDiscontinuity(Player player) {
            this.f58686d = c(player, this.f58684b, this.f58687e, this.f58683a);
        }

        public void onQueueUpdated(List<z.b> list, @Nullable z.b bVar, Player player) {
            this.f58684b = ImmutableList.copyOf((Collection) list);
            if (!list.isEmpty()) {
                this.f58687e = list.get(0);
                this.f58688f = (z.b) Assertions.checkNotNull(bVar);
            }
            if (this.f58686d == null) {
                this.f58686d = c(player, this.f58684b, this.f58687e, this.f58683a);
            }
            e(player.getCurrentTimeline());
        }

        public void onTimelineChanged(Player player) {
            this.f58686d = c(player, this.f58684b, this.f58687e, this.f58683a);
            e(player.getCurrentTimeline());
        }
    }

    public b(f fVar) {
        this.f58674a = (f) Assertions.checkNotNull(fVar);
        this.f58679g = new o(Util.getCurrentOrMainLooper(), fVar, new o.b() { // from class: r7.f0
            @Override // io.bidmachine.media3.common.util.o.b
            public final void invoke(Object obj, io.bidmachine.media3.common.j jVar) {
                io.bidmachine.media3.exoplayer.analytics.b.C0((io.bidmachine.media3.exoplayer.analytics.a) obj, jVar);
            }
        });
        Timeline.Period period = new Timeline.Period();
        this.f58675b = period;
        this.f58676c = new Timeline.Window();
        this.f58677e = new a(period);
        this.f58678f = new SparseArray();
    }

    private a.C0837a A0() {
        return w0(this.f58677e.getReadingMediaPeriod());
    }

    private a.C0837a B0(PlaybackException playbackException) {
        z.b bVar;
        return (!(playbackException instanceof ExoPlaybackException) || (bVar = ((ExoPlaybackException) playbackException).mediaPeriodId) == null) ? u0() : w0(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C0(io.bidmachine.media3.exoplayer.analytics.a aVar, j jVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void G0(a.C0837a c0837a, String str, long j10, long j11, io.bidmachine.media3.exoplayer.analytics.a aVar) {
        aVar.onAudioDecoderInitialized(c0837a, str, j10);
        aVar.onAudioDecoderInitialized(c0837a, str, j11, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L1(a.C0837a c0837a, String str, long j10, long j11, io.bidmachine.media3.exoplayer.analytics.a aVar) {
        aVar.onVideoDecoderInitialized(c0837a, str, j10);
        aVar.onVideoDecoderInitialized(c0837a, str, j11, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void R1(a.C0837a c0837a, VideoSize videoSize, io.bidmachine.media3.exoplayer.analytics.a aVar) {
        aVar.onVideoSizeChanged(c0837a, videoSize);
        aVar.onVideoSizeChanged(c0837a, videoSize.f57789a, videoSize.f57790b, 0, videoSize.f57792d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U1(Player player, io.bidmachine.media3.exoplayer.analytics.a aVar, j jVar) {
        aVar.onEvents(player, new a.b(jVar, this.f58678f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V1() {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 1028, new o.a() { // from class: r7.r1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onPlayerReleased(c0837aU0);
            }
        });
        this.f58679g.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b1(a.C0837a c0837a, int i10, io.bidmachine.media3.exoplayer.analytics.a aVar) {
        aVar.onDrmSessionAcquired(c0837a);
        aVar.onDrmSessionAcquired(c0837a, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f1(a.C0837a c0837a, boolean z10, io.bidmachine.media3.exoplayer.analytics.a aVar) {
        aVar.onLoadingChanged(c0837a, z10);
        aVar.onIsLoadingChanged(c0837a, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k1(a.C0837a c0837a, LoadEventInfo loadEventInfo, x xVar, int i10, io.bidmachine.media3.exoplayer.analytics.a aVar) {
        aVar.onLoadStarted(c0837a, loadEventInfo, xVar);
        aVar.onLoadStarted(c0837a, loadEventInfo, xVar, i10);
    }

    private a.C0837a w0(z.b bVar) {
        Assertions.checkNotNull(this.f58680h);
        Timeline mediaPeriodIdTimeline = bVar == null ? null : this.f58677e.getMediaPeriodIdTimeline(bVar);
        if (bVar != null && mediaPeriodIdTimeline != null) {
            return v0(mediaPeriodIdTimeline, mediaPeriodIdTimeline.getPeriodByUid(bVar.f60800a, this.f58675b).f57650c, bVar);
        }
        int currentMediaItemIndex = this.f58680h.getCurrentMediaItemIndex();
        Timeline currentTimeline = this.f58680h.getCurrentTimeline();
        if (currentMediaItemIndex >= currentTimeline.getWindowCount()) {
            currentTimeline = Timeline.f57639a;
        }
        return v0(currentTimeline, currentMediaItemIndex, null);
    }

    private a.C0837a x0() {
        return w0(this.f58677e.getLoadingMediaPeriod());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x1(a.C0837a c0837a, int i10, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, io.bidmachine.media3.exoplayer.analytics.a aVar) {
        aVar.onPositionDiscontinuity(c0837a, i10);
        aVar.onPositionDiscontinuity(c0837a, positionInfo, positionInfo2, i10);
    }

    private a.C0837a y0(int i10, z.b bVar) {
        Assertions.checkNotNull(this.f58680h);
        if (bVar != null) {
            return this.f58677e.getMediaPeriodIdTimeline(bVar) != null ? w0(bVar) : v0(Timeline.f57639a, i10, bVar);
        }
        Timeline currentTimeline = this.f58680h.getCurrentTimeline();
        if (i10 >= currentTimeline.getWindowCount()) {
            currentTimeline = Timeline.f57639a;
        }
        return v0(currentTimeline, i10, null);
    }

    private a.C0837a z0() {
        return w0(this.f58677e.getPlayingMediaPeriod());
    }

    protected final void W1(a.C0837a c0837a, int i10, o.a aVar) {
        this.f58678f.put(i10, c0837a);
        this.f58679g.sendEvent(i10, aVar);
    }

    @Override // r7.a
    @CallSuper
    public void addListener(io.bidmachine.media3.exoplayer.analytics.a aVar) {
        Assertions.checkNotNull(aVar);
        this.f58679g.add(aVar);
    }

    @Override // r7.a
    public final void notifySeekStarted() {
        if (this.f58682j) {
            return;
        }
        final a.C0837a c0837aU0 = u0();
        this.f58682j = true;
        W1(c0837aU0, -1, new o.a() { // from class: r7.r0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onSeekStarted(c0837aU0);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onAudioAttributesChanged(final AudioAttributes audioAttributes) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 20, new o.a() { // from class: r7.j1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onAudioAttributesChanged(c0837aA0, audioAttributes);
            }
        });
    }

    @Override // r7.a
    public final void onAudioCodecError(final Exception exc) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 1029, new o.a() { // from class: r7.e0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onAudioCodecError(c0837aA0, exc);
            }
        });
    }

    @Override // r7.a
    public final void onAudioDecoderInitialized(final String str, final long j10, final long j11) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 1008, new o.a() { // from class: r7.s0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                io.bidmachine.media3.exoplayer.analytics.b.G0(c0837aA0, str, j11, j10, (io.bidmachine.media3.exoplayer.analytics.a) obj);
            }
        });
    }

    @Override // r7.a
    public final void onAudioDecoderReleased(final String str) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 1012, new o.a() { // from class: r7.t
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onAudioDecoderReleased(c0837aA0, str);
            }
        });
    }

    @Override // r7.a
    public final void onAudioDisabled(final i iVar) {
        final a.C0837a c0837aZ0 = z0();
        W1(c0837aZ0, 1013, new o.a() { // from class: r7.s1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onAudioDisabled(c0837aZ0, iVar);
            }
        });
    }

    @Override // r7.a
    public final void onAudioEnabled(final i iVar) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 1007, new o.a() { // from class: r7.c1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onAudioEnabled(c0837aA0, iVar);
            }
        });
    }

    @Override // r7.a
    public final void onAudioInputFormatChanged(final Format format, @Nullable final io.bidmachine.media3.exoplayer.j jVar) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 1009, new o.a() { // from class: r7.c
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onAudioInputFormatChanged(c0837aA0, format, jVar);
            }
        });
    }

    @Override // r7.a
    public final void onAudioPositionAdvancing(final long j10) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 1010, new o.a() { // from class: r7.p0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onAudioPositionAdvancing(c0837aA0, j10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onAudioSessionIdChanged(final int i10) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 21, new o.a() { // from class: r7.t1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onAudioSessionIdChanged(c0837aA0, i10);
            }
        });
    }

    @Override // r7.a
    public final void onAudioSinkError(final Exception exc) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 1014, new o.a() { // from class: r7.n0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onAudioSinkError(c0837aA0, exc);
            }
        });
    }

    @Override // r7.a
    public void onAudioTrackInitialized(final AudioSink.a aVar) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, IronSourceError.ERROR_RV_LOAD_FAIL_WRONG_AUCTION_ID, new o.a() { // from class: r7.o0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onAudioTrackInitialized(c0837aA0, aVar);
            }
        });
    }

    @Override // r7.a
    public void onAudioTrackReleased(final AudioSink.a aVar) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, new o.a() { // from class: r7.y
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onAudioTrackReleased(c0837aA0, aVar);
            }
        });
    }

    @Override // r7.a
    public final void onAudioUnderrun(final int i10, final long j10, final long j11) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 1011, new o.a() { // from class: r7.l
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onAudioUnderrun(c0837aA0, i10, j10, j11);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onAvailableCommandsChanged(final Player.Commands commands) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 13, new o.a() { // from class: r7.u1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onAvailableCommandsChanged(c0837aU0, commands);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.exoplayer.upstream.b.a
    public final void onBandwidthSample(final int i10, final long j10, final long j11) {
        final a.C0837a c0837aX0 = x0();
        W1(c0837aX0, 1006, new o.a() { // from class: r7.o1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onBandwidthEstimate(c0837aX0, i10, j10, j11);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onCues(final List<Cue> list) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 27, new o.a() { // from class: r7.p1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onCues(c0837aU0, (List<Cue>) list);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onDeviceInfoChanged(final DeviceInfo deviceInfo) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 29, new o.a() { // from class: r7.u0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onDeviceInfoChanged(c0837aU0, deviceInfo);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onDeviceVolumeChanged(final int i10, final boolean z10) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 30, new o.a() { // from class: r7.p
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onDeviceVolumeChanged(c0837aU0, i10, z10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.exoplayer.source.h0
    public final void onDownstreamFormatChanged(int i10, @Nullable z.b bVar, final x xVar) {
        final a.C0837a c0837aY0 = y0(i10, bVar);
        W1(c0837aY0, 1004, new o.a() { // from class: r7.i
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onDownstreamFormatChanged(c0837aY0, xVar);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.exoplayer.drm.p
    public final void onDrmKeysLoaded(int i10, @Nullable z.b bVar) {
        final a.C0837a c0837aY0 = y0(i10, bVar);
        W1(c0837aY0, 1023, new o.a() { // from class: r7.q1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onDrmKeysLoaded(c0837aY0);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.exoplayer.drm.p
    public final void onDrmKeysRemoved(int i10, @Nullable z.b bVar) {
        final a.C0837a c0837aY0 = y0(i10, bVar);
        W1(c0837aY0, 1026, new o.a() { // from class: r7.f1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onDrmKeysRemoved(c0837aY0);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.exoplayer.drm.p
    public final void onDrmKeysRestored(int i10, @Nullable z.b bVar) {
        final a.C0837a c0837aY0 = y0(i10, bVar);
        W1(c0837aY0, 1025, new o.a() { // from class: r7.j
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onDrmKeysRestored(c0837aY0);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.exoplayer.drm.p
    public final void onDrmSessionAcquired(int i10, @Nullable z.b bVar, final int i11) {
        final a.C0837a c0837aY0 = y0(i10, bVar);
        W1(c0837aY0, 1022, new o.a() { // from class: r7.a0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                io.bidmachine.media3.exoplayer.analytics.b.b1(c0837aY0, i11, (io.bidmachine.media3.exoplayer.analytics.a) obj);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.exoplayer.drm.p
    public final void onDrmSessionManagerError(int i10, @Nullable z.b bVar, final Exception exc) {
        final a.C0837a c0837aY0 = y0(i10, bVar);
        W1(c0837aY0, 1024, new o.a() { // from class: r7.q0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onDrmSessionManagerError(c0837aY0, exc);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.exoplayer.drm.p
    public final void onDrmSessionReleased(int i10, @Nullable z.b bVar) {
        final a.C0837a c0837aY0 = y0(i10, bVar);
        W1(c0837aY0, 1027, new o.a() { // from class: r7.g0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onDrmSessionReleased(c0837aY0);
            }
        });
    }

    @Override // r7.a
    public final void onDroppedFrames(final int i10, final long j10) {
        final a.C0837a c0837aZ0 = z0();
        W1(c0837aZ0, 1018, new o.a() { // from class: r7.m0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onDroppedVideoFrames(c0837aZ0, i10, j10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onEvents(Player player, Player.b bVar) {
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onIsLoadingChanged(final boolean z10) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 3, new o.a() { // from class: r7.h1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                io.bidmachine.media3.exoplayer.analytics.b.f1(c0837aU0, z10, (io.bidmachine.media3.exoplayer.analytics.a) obj);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onIsPlayingChanged(final boolean z10) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 7, new o.a() { // from class: r7.n1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onIsPlayingChanged(c0837aU0, z10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.exoplayer.source.h0
    public final void onLoadCanceled(int i10, @Nullable z.b bVar, final LoadEventInfo loadEventInfo, final x xVar) {
        final a.C0837a c0837aY0 = y0(i10, bVar);
        W1(c0837aY0, 1002, new o.a() { // from class: r7.v
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onLoadCanceled(c0837aY0, loadEventInfo, xVar);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.exoplayer.source.h0
    public final void onLoadCompleted(int i10, @Nullable z.b bVar, final LoadEventInfo loadEventInfo, final x xVar) {
        final a.C0837a c0837aY0 = y0(i10, bVar);
        W1(c0837aY0, 1001, new o.a() { // from class: r7.i0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onLoadCompleted(c0837aY0, loadEventInfo, xVar);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.exoplayer.source.h0
    public final void onLoadError(int i10, @Nullable z.b bVar, final LoadEventInfo loadEventInfo, final x xVar, final IOException iOException, final boolean z10) {
        final a.C0837a c0837aY0 = y0(i10, bVar);
        W1(c0837aY0, 1003, new o.a() { // from class: r7.n
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onLoadError(c0837aY0, loadEventInfo, xVar, iOException, z10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.exoplayer.source.h0
    public final void onLoadStarted(int i10, @Nullable z.b bVar, final LoadEventInfo loadEventInfo, final x xVar, final int i11) {
        final a.C0837a c0837aY0 = y0(i10, bVar);
        W1(c0837aY0, 1000, new o.a() { // from class: r7.k
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                io.bidmachine.media3.exoplayer.analytics.b.k1(c0837aY0, loadEventInfo, xVar, i11, (io.bidmachine.media3.exoplayer.analytics.a) obj);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onLoadingChanged(boolean z10) {
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onMaxSeekToPreviousPositionChanged(final long j10) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 18, new o.a() { // from class: r7.k0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onMaxSeekToPreviousPositionChanged(c0837aU0, j10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onMediaItemTransition(@Nullable final MediaItem mediaItem, final int i10) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 1, new o.a() { // from class: r7.l1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onMediaItemTransition(c0837aU0, mediaItem, i10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onMediaMetadataChanged(final MediaMetadata mediaMetadata) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 14, new o.a() { // from class: r7.b
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onMediaMetadataChanged(c0837aU0, mediaMetadata);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onMetadata(final r rVar) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 28, new o.a() { // from class: r7.t0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onMetadata(c0837aU0, rVar);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onPlayWhenReadyChanged(final boolean z10, final int i10) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 5, new o.a() { // from class: r7.h0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onPlayWhenReadyChanged(c0837aU0, z10, i10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onPlaybackParametersChanged(final PlaybackParameters playbackParameters) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 12, new o.a() { // from class: r7.d0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onPlaybackParametersChanged(c0837aU0, playbackParameters);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onPlaybackStateChanged(final int i10) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 4, new o.a() { // from class: r7.z0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onPlaybackStateChanged(c0837aU0, i10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onPlaybackSuppressionReasonChanged(final int i10) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 6, new o.a() { // from class: r7.b1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onPlaybackSuppressionReasonChanged(c0837aU0, i10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onPlayerError(final PlaybackException playbackException) {
        final a.C0837a c0837aB0 = B0(playbackException);
        W1(c0837aB0, 10, new o.a() { // from class: r7.e1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onPlayerError(c0837aB0, playbackException);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onPlayerErrorChanged(@Nullable final PlaybackException playbackException) {
        final a.C0837a c0837aB0 = B0(playbackException);
        W1(c0837aB0, 10, new o.a() { // from class: r7.e
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onPlayerErrorChanged(c0837aB0, playbackException);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onPlayerStateChanged(final boolean z10, final int i10) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, -1, new o.a() { // from class: r7.a1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onPlayerStateChanged(c0837aU0, z10, i10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onPlaylistMetadataChanged(final MediaMetadata mediaMetadata) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 15, new o.a() { // from class: r7.w
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onPlaylistMetadataChanged(c0837aU0, mediaMetadata);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onPositionDiscontinuity(int i10) {
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onRenderedFirstFrame() {
    }

    @Override // r7.a
    public void onRendererReadyChanged(final int i10, final int i11, final boolean z10) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT, new o.a() { // from class: r7.b0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onRendererReadyChanged(c0837aA0, i10, i11, z10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onRepeatModeChanged(final int i10) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 8, new o.a() { // from class: r7.x
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onRepeatModeChanged(c0837aU0, i10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onSeekBackIncrementChanged(final long j10) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 16, new o.a() { // from class: r7.m1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onSeekBackIncrementChanged(c0837aU0, j10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onSeekForwardIncrementChanged(final long j10) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 17, new o.a() { // from class: r7.x0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onSeekForwardIncrementChanged(c0837aU0, j10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onShuffleModeEnabledChanged(final boolean z10) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 9, new o.a() { // from class: r7.l0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onShuffleModeChanged(c0837aU0, z10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onSkipSilenceEnabledChanged(final boolean z10) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 23, new o.a() { // from class: r7.g1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onSkipSilenceEnabledChanged(c0837aA0, z10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onSurfaceSizeChanged(final int i10, final int i11) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 24, new o.a() { // from class: r7.d
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onSurfaceSizeChanged(c0837aA0, i10, i11);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onTimelineChanged(Timeline timeline, final int i10) {
        this.f58677e.onTimelineChanged((Player) Assertions.checkNotNull(this.f58680h));
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 0, new o.a() { // from class: r7.s
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onTimelineChanged(c0837aU0, i10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onTrackSelectionParametersChanged(final TrackSelectionParameters trackSelectionParameters) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 19, new o.a() { // from class: r7.i1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onTrackSelectionParametersChanged(c0837aU0, trackSelectionParameters);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onTracksChanged(final Tracks tracks) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 2, new o.a() { // from class: r7.j0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onTracksChanged(c0837aU0, tracks);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.exoplayer.source.h0
    public final void onUpstreamDiscarded(int i10, @Nullable z.b bVar, final x xVar) {
        final a.C0837a c0837aY0 = y0(i10, bVar);
        W1(c0837aY0, 1005, new o.a() { // from class: r7.h
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onUpstreamDiscarded(c0837aY0, xVar);
            }
        });
    }

    @Override // r7.a
    public final void onVideoCodecError(final Exception exc) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 1030, new o.a() { // from class: r7.u
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onVideoCodecError(c0837aA0, exc);
            }
        });
    }

    @Override // r7.a
    public final void onVideoDecoderInitialized(final String str, final long j10, final long j11) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 1016, new o.a() { // from class: r7.w0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                io.bidmachine.media3.exoplayer.analytics.b.L1(c0837aA0, str, j11, j10, (io.bidmachine.media3.exoplayer.analytics.a) obj);
            }
        });
    }

    @Override // r7.a
    public final void onVideoDecoderReleased(final String str) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 1019, new o.a() { // from class: r7.y0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onVideoDecoderReleased(c0837aA0, str);
            }
        });
    }

    @Override // r7.a
    public final void onVideoDisabled(final i iVar) {
        final a.C0837a c0837aZ0 = z0();
        W1(c0837aZ0, 1020, new o.a() { // from class: r7.z
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onVideoDisabled(c0837aZ0, iVar);
            }
        });
    }

    @Override // r7.a
    public final void onVideoEnabled(final i iVar) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 1015, new o.a() { // from class: r7.r
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onVideoEnabled(c0837aA0, iVar);
            }
        });
    }

    @Override // r7.a
    public final void onVideoFrameProcessingOffset(final long j10, final int i10) {
        final a.C0837a c0837aZ0 = z0();
        W1(c0837aZ0, 1021, new o.a() { // from class: r7.g
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onVideoFrameProcessingOffset(c0837aZ0, j10, i10);
            }
        });
    }

    @Override // r7.a
    public final void onVideoInputFormatChanged(final Format format, @Nullable final io.bidmachine.media3.exoplayer.j jVar) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 1017, new o.a() { // from class: r7.f
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onVideoInputFormatChanged(c0837aA0, format, jVar);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onVideoSizeChanged(final VideoSize videoSize) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 25, new o.a() { // from class: r7.o
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                io.bidmachine.media3.exoplayer.analytics.b.R1(c0837aA0, videoSize, (io.bidmachine.media3.exoplayer.analytics.a) obj);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onVolumeChanged(final float f10) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 22, new o.a() { // from class: r7.d1
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onVolumeChanged(c0837aA0, f10);
            }
        });
    }

    @Override // r7.a
    @CallSuper
    public void release() {
        ((l) Assertions.checkStateNotNull(this.f58681i)).post(new Runnable() { // from class: r7.k1
            @Override // java.lang.Runnable
            public final void run() {
                this.f82232a.V1();
            }
        });
    }

    @Override // r7.a
    @CallSuper
    public void removeListener(io.bidmachine.media3.exoplayer.analytics.a aVar) {
        this.f58679g.remove(aVar);
    }

    @Override // r7.a
    @CallSuper
    public void setPlayer(final Player player, Looper looper) {
        Assertions.checkState(this.f58680h == null || this.f58677e.f58684b.isEmpty());
        this.f58680h = (Player) Assertions.checkNotNull(player);
        this.f58681i = this.f58674a.createHandler(looper, null);
        this.f58679g = this.f58679g.copy(looper, new o.b() { // from class: r7.q
            @Override // io.bidmachine.media3.common.util.o.b
            public final void invoke(Object obj, io.bidmachine.media3.common.j jVar) {
                this.f82273a.U1(player, (io.bidmachine.media3.exoplayer.analytics.a) obj, jVar);
            }
        });
    }

    @Deprecated
    public void setThrowsWhenUsingWrongThread(boolean z10) {
        this.f58679g.setThrowsWhenUsingWrongThread(z10);
    }

    protected final a.C0837a u0() {
        return w0(this.f58677e.getCurrentPlayerMediaPeriod());
    }

    @Override // r7.a
    public final void updateMediaPeriodQueueInfo(List<z.b> list, @Nullable z.b bVar) {
        this.f58677e.onQueueUpdated(list, bVar, (Player) Assertions.checkNotNull(this.f58680h));
    }

    protected final a.C0837a v0(Timeline timeline, int i10, z.b bVar) {
        z.b bVar2 = timeline.isEmpty() ? null : bVar;
        long jElapsedRealtime = this.f58674a.elapsedRealtime();
        boolean z10 = timeline.equals(this.f58680h.getCurrentTimeline()) && i10 == this.f58680h.getCurrentMediaItemIndex();
        long defaultPositionMs = 0;
        if (bVar2 == null || !bVar2.isAd()) {
            if (z10) {
                defaultPositionMs = this.f58680h.getContentPosition();
            } else if (!timeline.isEmpty()) {
                defaultPositionMs = timeline.getWindow(i10, this.f58676c).getDefaultPositionMs();
            }
        } else if (z10 && this.f58680h.getCurrentAdGroupIndex() == bVar2.f60801b && this.f58680h.getCurrentAdIndexInAdGroup() == bVar2.f60802c) {
            defaultPositionMs = this.f58680h.getCurrentPosition();
        }
        return new a.C0837a(jElapsedRealtime, timeline, i10, bVar2, defaultPositionMs, this.f58680h.getCurrentTimeline(), this.f58680h.getCurrentMediaItemIndex(), this.f58677e.getCurrentPlayerMediaPeriod(), this.f58680h.getCurrentPosition(), this.f58680h.getTotalBufferedDuration());
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public final void onPositionDiscontinuity(final Player.PositionInfo positionInfo, final Player.PositionInfo positionInfo2, final int i10) {
        if (i10 == 1) {
            this.f58682j = false;
        }
        this.f58677e.onPositionDiscontinuity((Player) Assertions.checkNotNull(this.f58680h));
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 11, new o.a() { // from class: r7.v0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                io.bidmachine.media3.exoplayer.analytics.b.x1(c0837aU0, i10, positionInfo, positionInfo2, (io.bidmachine.media3.exoplayer.analytics.a) obj);
            }
        });
    }

    @Override // r7.a
    public final void onRenderedFirstFrame(final Object obj, final long j10) {
        final a.C0837a c0837aA0 = A0();
        W1(c0837aA0, 26, new o.a() { // from class: r7.c0
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj2) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj2).onRenderedFirstFrame(c0837aA0, obj, j10);
            }
        });
    }

    @Override // r7.a, io.bidmachine.media3.common.Player.c
    public void onCues(final CueGroup cueGroup) {
        final a.C0837a c0837aU0 = u0();
        W1(c0837aU0, 27, new o.a() { // from class: r7.m
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((io.bidmachine.media3.exoplayer.analytics.a) obj).onCues(c0837aU0, cueGroup);
            }
        });
    }
}
