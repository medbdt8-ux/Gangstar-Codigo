package i2;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a3;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.upstream.b;
import com.google.android.exoplayer2.x3;
import com.google.android.exoplayer2.z2;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface a extends a3.d, com.google.android.exoplayer2.source.d0, b.a, com.google.android.exoplayer2.drm.p {
    void addListener(com.google.android.exoplayer2.analytics.a aVar);

    void notifySeekStarted();

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onAudioAttributesChanged(AudioAttributes audioAttributes) {
        super.onAudioAttributesChanged(audioAttributes);
    }

    void onAudioCodecError(Exception exc);

    void onAudioDecoderInitialized(String str, long j10, long j11);

    void onAudioDecoderReleased(String str);

    void onAudioDisabled(k2.e eVar);

    void onAudioEnabled(k2.e eVar);

    void onAudioInputFormatChanged(Format format, @Nullable k2.g gVar);

    void onAudioPositionAdvancing(long j10);

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onAudioSessionIdChanged(int i10) {
        super.onAudioSessionIdChanged(i10);
    }

    void onAudioSinkError(Exception exc);

    void onAudioUnderrun(int i10, long j10, long j11);

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onAvailableCommandsChanged(a3.b bVar) {
        super.onAvailableCommandsChanged(bVar);
    }

    /* synthetic */ void onBandwidthSample(int i10, long j10, long j11);

    @Override // com.google.android.exoplayer2.a3.d
    @Deprecated
    /* bridge */ /* synthetic */ default void onCues(List list) {
        super.onCues((List<z2.b>) list);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onDeviceInfoChanged(com.google.android.exoplayer2.m mVar) {
        super.onDeviceInfoChanged(mVar);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onDeviceVolumeChanged(int i10, boolean z10) {
        super.onDeviceVolumeChanged(i10, z10);
    }

    /* bridge */ /* synthetic */ default void onDownstreamFormatChanged(int i10, @Nullable w.b bVar, com.google.android.exoplayer2.source.t tVar) {
        super.onDownstreamFormatChanged(i10, bVar, tVar);
    }

    /* bridge */ /* synthetic */ default void onDrmKeysLoaded(int i10, @Nullable w.b bVar) {
        super.onDrmKeysLoaded(i10, bVar);
    }

    /* bridge */ /* synthetic */ default void onDrmKeysRemoved(int i10, @Nullable w.b bVar) {
        super.onDrmKeysRemoved(i10, bVar);
    }

    /* bridge */ /* synthetic */ default void onDrmKeysRestored(int i10, @Nullable w.b bVar) {
        super.onDrmKeysRestored(i10, bVar);
    }

    @Deprecated
    /* bridge */ /* synthetic */ default void onDrmSessionAcquired(int i10, @Nullable w.b bVar) {
        super.onDrmSessionAcquired(i10, bVar);
    }

    /* bridge */ /* synthetic */ default void onDrmSessionManagerError(int i10, @Nullable w.b bVar, Exception exc) {
        super.onDrmSessionManagerError(i10, bVar, exc);
    }

    /* bridge */ /* synthetic */ default void onDrmSessionReleased(int i10, @Nullable w.b bVar) {
        super.onDrmSessionReleased(i10, bVar);
    }

    void onDroppedFrames(int i10, long j10);

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onEvents(a3 a3Var, a3.c cVar) {
        super.onEvents(a3Var, cVar);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onIsLoadingChanged(boolean z10) {
        super.onIsLoadingChanged(z10);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onIsPlayingChanged(boolean z10) {
        super.onIsPlayingChanged(z10);
    }

    /* bridge */ /* synthetic */ default void onLoadCanceled(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, com.google.android.exoplayer2.source.t tVar) {
        super.onLoadCanceled(i10, bVar, loadEventInfo, tVar);
    }

    /* bridge */ /* synthetic */ default void onLoadCompleted(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, com.google.android.exoplayer2.source.t tVar) {
        super.onLoadCompleted(i10, bVar, loadEventInfo, tVar);
    }

    /* bridge */ /* synthetic */ default void onLoadError(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, com.google.android.exoplayer2.source.t tVar, IOException iOException, boolean z10) {
        super.onLoadError(i10, bVar, loadEventInfo, tVar, iOException, z10);
    }

    /* bridge */ /* synthetic */ default void onLoadStarted(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, com.google.android.exoplayer2.source.t tVar) {
        super.onLoadStarted(i10, bVar, loadEventInfo, tVar);
    }

    @Override // com.google.android.exoplayer2.a3.d
    @Deprecated
    /* bridge */ /* synthetic */ default void onLoadingChanged(boolean z10) {
        super.onLoadingChanged(z10);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onMaxSeekToPreviousPositionChanged(long j10) {
        super.onMaxSeekToPreviousPositionChanged(j10);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onMediaItemTransition(@Nullable MediaItem mediaItem, int i10) {
        super.onMediaItemTransition(mediaItem, i10);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onMediaMetadataChanged(n2 n2Var) {
        super.onMediaMetadataChanged(n2Var);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onMetadata(Metadata metadata) {
        super.onMetadata(metadata);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onPlayWhenReadyChanged(boolean z10, int i10) {
        super.onPlayWhenReadyChanged(z10, i10);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onPlaybackParametersChanged(z2 z2Var) {
        super.onPlaybackParametersChanged(z2Var);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onPlaybackStateChanged(int i10) {
        super.onPlaybackStateChanged(i10);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onPlaybackSuppressionReasonChanged(int i10) {
        super.onPlaybackSuppressionReasonChanged(i10);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onPlayerError(PlaybackException playbackException) {
        super.onPlayerError(playbackException);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onPlayerErrorChanged(@Nullable PlaybackException playbackException) {
        super.onPlayerErrorChanged(playbackException);
    }

    @Override // com.google.android.exoplayer2.a3.d
    @Deprecated
    /* bridge */ /* synthetic */ default void onPlayerStateChanged(boolean z10, int i10) {
        super.onPlayerStateChanged(z10, i10);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onPlaylistMetadataChanged(n2 n2Var) {
        super.onPlaylistMetadataChanged(n2Var);
    }

    @Override // com.google.android.exoplayer2.a3.d
    @Deprecated
    /* bridge */ /* synthetic */ default void onPositionDiscontinuity(int i10) {
        super.onPositionDiscontinuity(i10);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onRenderedFirstFrame() {
        super.onRenderedFirstFrame();
    }

    void onRenderedFirstFrame(Object obj, long j10);

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onRepeatModeChanged(int i10) {
        super.onRepeatModeChanged(i10);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onSeekBackIncrementChanged(long j10) {
        super.onSeekBackIncrementChanged(j10);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onSeekForwardIncrementChanged(long j10) {
        super.onSeekForwardIncrementChanged(j10);
    }

    @Override // com.google.android.exoplayer2.a3.d
    @Deprecated
    /* bridge */ /* synthetic */ default void onSeekProcessed() {
        super.onSeekProcessed();
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onShuffleModeEnabledChanged(boolean z10) {
        super.onShuffleModeEnabledChanged(z10);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onSkipSilenceEnabledChanged(boolean z10) {
        super.onSkipSilenceEnabledChanged(z10);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onSurfaceSizeChanged(int i10, int i11) {
        super.onSurfaceSizeChanged(i10, i11);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onTimelineChanged(s3 s3Var, int i10) {
        super.onTimelineChanged(s3Var, i10);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
        super.onTrackSelectionParametersChanged(trackSelectionParameters);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onTracksChanged(x3 x3Var) {
        super.onTracksChanged(x3Var);
    }

    /* bridge */ /* synthetic */ default void onUpstreamDiscarded(int i10, w.b bVar, com.google.android.exoplayer2.source.t tVar) {
        super.onUpstreamDiscarded(i10, bVar, tVar);
    }

    void onVideoCodecError(Exception exc);

    void onVideoDecoderInitialized(String str, long j10, long j11);

    void onVideoDecoderReleased(String str);

    void onVideoDisabled(k2.e eVar);

    void onVideoEnabled(k2.e eVar);

    void onVideoFrameProcessingOffset(long j10, int i10);

    void onVideoInputFormatChanged(Format format, @Nullable k2.g gVar);

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onVideoSizeChanged(com.google.android.exoplayer2.video.r rVar) {
        super.onVideoSizeChanged(rVar);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onVolumeChanged(float f10) {
        super.onVolumeChanged(f10);
    }

    void release();

    void removeListener(com.google.android.exoplayer2.analytics.a aVar);

    void setPlayer(a3 a3Var, Looper looper);

    void updateMediaPeriodQueueInfo(List<w.b> list, @Nullable w.b bVar);

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onCues(z2.f fVar) {
        super.onCues(fVar);
    }

    /* bridge */ /* synthetic */ default void onDrmSessionAcquired(int i10, @Nullable w.b bVar, int i11) {
        super.onDrmSessionAcquired(i10, bVar, i11);
    }

    @Override // com.google.android.exoplayer2.a3.d
    /* bridge */ /* synthetic */ default void onPositionDiscontinuity(a3.e eVar, a3.e eVar2, int i10) {
        super.onPositionDiscontinuity(eVar, eVar2, i10);
    }
}
