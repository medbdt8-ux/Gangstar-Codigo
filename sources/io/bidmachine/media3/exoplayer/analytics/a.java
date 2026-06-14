package io.bidmachine.media3.exoplayer.analytics;

import android.util.SparseArray;
import androidx.annotation.Nullable;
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
import io.bidmachine.media3.exoplayer.audio.AudioSink;
import io.bidmachine.media3.exoplayer.i;
import io.bidmachine.media3.exoplayer.source.LoadEventInfo;
import io.bidmachine.media3.exoplayer.source.x;
import io.bidmachine.media3.exoplayer.source.z;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public interface a {

    /* JADX INFO: renamed from: io.bidmachine.media3.exoplayer.analytics.a$a, reason: collision with other inner class name */
    public static final class C0837a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f58662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Timeline f58663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58664c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final z.b f58665d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f58666e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Timeline f58667f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f58668g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final z.b f58669h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f58670i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f58671j;

        public C0837a(long j10, Timeline timeline, int i10, @Nullable z.b bVar, long j11, Timeline timeline2, int i11, @Nullable z.b bVar2, long j12, long j13) {
            this.f58662a = j10;
            this.f58663b = timeline;
            this.f58664c = i10;
            this.f58665d = bVar;
            this.f58666e = j11;
            this.f58667f = timeline2;
            this.f58668g = i11;
            this.f58669h = bVar2;
            this.f58670i = j12;
            this.f58671j = j13;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0837a.class != obj.getClass()) {
                return false;
            }
            C0837a c0837a = (C0837a) obj;
            return this.f58662a == c0837a.f58662a && this.f58664c == c0837a.f58664c && this.f58666e == c0837a.f58666e && this.f58668g == c0837a.f58668g && this.f58670i == c0837a.f58670i && this.f58671j == c0837a.f58671j && Objects.equals(this.f58663b, c0837a.f58663b) && Objects.equals(this.f58665d, c0837a.f58665d) && Objects.equals(this.f58667f, c0837a.f58667f) && Objects.equals(this.f58669h, c0837a.f58669h);
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.f58662a), this.f58663b, Integer.valueOf(this.f58664c), this.f58665d, Long.valueOf(this.f58666e), this.f58667f, Integer.valueOf(this.f58668g), this.f58669h, Long.valueOf(this.f58670i), Long.valueOf(this.f58671j));
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f58672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray f58673b;

        public b(j jVar, SparseArray<C0837a> sparseArray) {
            this.f58672a = jVar;
            SparseArray sparseArray2 = new SparseArray(jVar.size());
            for (int i10 = 0; i10 < jVar.size(); i10++) {
                int i11 = jVar.get(i10);
                sparseArray2.append(i11, (C0837a) Assertions.checkNotNull(sparseArray.get(i11)));
            }
            this.f58673b = sparseArray2;
        }

        public boolean contains(int i10) {
            return this.f58672a.contains(i10);
        }

        public boolean containsAny(int... iArr) {
            return this.f58672a.containsAny(iArr);
        }

        public int get(int i10) {
            return this.f58672a.get(i10);
        }

        public C0837a getEventTime(int i10) {
            return (C0837a) Assertions.checkNotNull((C0837a) this.f58673b.get(i10));
        }

        public int size() {
            return this.f58672a.size();
        }
    }

    default void onAudioAttributesChanged(C0837a c0837a, AudioAttributes audioAttributes) {
    }

    default void onAudioCodecError(C0837a c0837a, Exception exc) {
    }

    @Deprecated
    default void onAudioDecoderInitialized(C0837a c0837a, String str, long j10) {
    }

    default void onAudioDecoderReleased(C0837a c0837a, String str) {
    }

    default void onAudioDisabled(C0837a c0837a, i iVar) {
    }

    default void onAudioEnabled(C0837a c0837a, i iVar) {
    }

    default void onAudioInputFormatChanged(C0837a c0837a, Format format, @Nullable io.bidmachine.media3.exoplayer.j jVar) {
    }

    default void onAudioPositionAdvancing(C0837a c0837a, long j10) {
    }

    default void onAudioSessionIdChanged(C0837a c0837a, int i10) {
    }

    default void onAudioSinkError(C0837a c0837a, Exception exc) {
    }

    default void onAudioTrackInitialized(C0837a c0837a, AudioSink.a aVar) {
    }

    default void onAudioTrackReleased(C0837a c0837a, AudioSink.a aVar) {
    }

    default void onAudioUnderrun(C0837a c0837a, int i10, long j10, long j11) {
    }

    default void onAvailableCommandsChanged(C0837a c0837a, Player.Commands commands) {
    }

    default void onBandwidthEstimate(C0837a c0837a, int i10, long j10, long j11) {
    }

    default void onCues(C0837a c0837a, CueGroup cueGroup) {
    }

    default void onDeviceInfoChanged(C0837a c0837a, DeviceInfo deviceInfo) {
    }

    default void onDeviceVolumeChanged(C0837a c0837a, int i10, boolean z10) {
    }

    default void onDownstreamFormatChanged(C0837a c0837a, x xVar) {
    }

    default void onDrmKeysLoaded(C0837a c0837a) {
    }

    default void onDrmKeysRemoved(C0837a c0837a) {
    }

    default void onDrmKeysRestored(C0837a c0837a) {
    }

    @Deprecated
    default void onDrmSessionAcquired(C0837a c0837a) {
    }

    default void onDrmSessionManagerError(C0837a c0837a, Exception exc) {
    }

    default void onDrmSessionReleased(C0837a c0837a) {
    }

    default void onDroppedVideoFrames(C0837a c0837a, int i10, long j10) {
    }

    default void onEvents(Player player, b bVar) {
    }

    default void onIsLoadingChanged(C0837a c0837a, boolean z10) {
    }

    default void onIsPlayingChanged(C0837a c0837a, boolean z10) {
    }

    default void onLoadCanceled(C0837a c0837a, LoadEventInfo loadEventInfo, x xVar) {
    }

    default void onLoadCompleted(C0837a c0837a, LoadEventInfo loadEventInfo, x xVar) {
    }

    default void onLoadError(C0837a c0837a, LoadEventInfo loadEventInfo, x xVar, IOException iOException, boolean z10) {
    }

    @Deprecated
    default void onLoadStarted(C0837a c0837a, LoadEventInfo loadEventInfo, x xVar) {
    }

    @Deprecated
    default void onLoadingChanged(C0837a c0837a, boolean z10) {
    }

    default void onMaxSeekToPreviousPositionChanged(C0837a c0837a, long j10) {
    }

    default void onMediaItemTransition(C0837a c0837a, @Nullable MediaItem mediaItem, int i10) {
    }

    default void onMediaMetadataChanged(C0837a c0837a, MediaMetadata mediaMetadata) {
    }

    default void onMetadata(C0837a c0837a, r rVar) {
    }

    default void onPlayWhenReadyChanged(C0837a c0837a, boolean z10, int i10) {
    }

    default void onPlaybackParametersChanged(C0837a c0837a, PlaybackParameters playbackParameters) {
    }

    default void onPlaybackStateChanged(C0837a c0837a, int i10) {
    }

    default void onPlaybackSuppressionReasonChanged(C0837a c0837a, int i10) {
    }

    default void onPlayerError(C0837a c0837a, PlaybackException playbackException) {
    }

    default void onPlayerErrorChanged(C0837a c0837a, @Nullable PlaybackException playbackException) {
    }

    default void onPlayerReleased(C0837a c0837a) {
    }

    @Deprecated
    default void onPlayerStateChanged(C0837a c0837a, boolean z10, int i10) {
    }

    default void onPlaylistMetadataChanged(C0837a c0837a, MediaMetadata mediaMetadata) {
    }

    @Deprecated
    default void onPositionDiscontinuity(C0837a c0837a, int i10) {
    }

    default void onRenderedFirstFrame(C0837a c0837a, Object obj, long j10) {
    }

    default void onRendererReadyChanged(C0837a c0837a, int i10, int i11, boolean z10) {
    }

    default void onRepeatModeChanged(C0837a c0837a, int i10) {
    }

    default void onSeekBackIncrementChanged(C0837a c0837a, long j10) {
    }

    default void onSeekForwardIncrementChanged(C0837a c0837a, long j10) {
    }

    @Deprecated
    default void onSeekStarted(C0837a c0837a) {
    }

    default void onShuffleModeChanged(C0837a c0837a, boolean z10) {
    }

    default void onSkipSilenceEnabledChanged(C0837a c0837a, boolean z10) {
    }

    default void onSurfaceSizeChanged(C0837a c0837a, int i10, int i11) {
    }

    default void onTimelineChanged(C0837a c0837a, int i10) {
    }

    default void onTrackSelectionParametersChanged(C0837a c0837a, TrackSelectionParameters trackSelectionParameters) {
    }

    default void onTracksChanged(C0837a c0837a, Tracks tracks) {
    }

    default void onUpstreamDiscarded(C0837a c0837a, x xVar) {
    }

    default void onVideoCodecError(C0837a c0837a, Exception exc) {
    }

    @Deprecated
    default void onVideoDecoderInitialized(C0837a c0837a, String str, long j10) {
    }

    default void onVideoDecoderReleased(C0837a c0837a, String str) {
    }

    default void onVideoDisabled(C0837a c0837a, i iVar) {
    }

    default void onVideoEnabled(C0837a c0837a, i iVar) {
    }

    default void onVideoFrameProcessingOffset(C0837a c0837a, long j10, int i10) {
    }

    default void onVideoInputFormatChanged(C0837a c0837a, Format format, @Nullable io.bidmachine.media3.exoplayer.j jVar) {
    }

    @Deprecated
    default void onVideoSizeChanged(C0837a c0837a, int i10, int i11, int i12, float f10) {
    }

    default void onVolumeChanged(C0837a c0837a, float f10) {
    }

    default void onAudioDecoderInitialized(C0837a c0837a, String str, long j10, long j11) {
    }

    @Deprecated
    default void onCues(C0837a c0837a, List<Cue> list) {
    }

    default void onDrmSessionAcquired(C0837a c0837a, int i10) {
    }

    default void onLoadStarted(C0837a c0837a, LoadEventInfo loadEventInfo, x xVar, int i10) {
    }

    default void onPositionDiscontinuity(C0837a c0837a, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i10) {
    }

    default void onVideoDecoderInitialized(C0837a c0837a, String str, long j10, long j11) {
    }

    default void onVideoSizeChanged(C0837a c0837a, VideoSize videoSize) {
    }
}
