package io.odeeo.internal.f1;

import io.odeeo.internal.d.a0;
import io.odeeo.internal.d.i0;
import io.odeeo.internal.d.k0;
import io.odeeo.internal.d.l0;
import io.odeeo.internal.d.m;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.d.z;
import io.odeeo.internal.d.z0;
import io.odeeo.internal.p0.h;
import io.odeeo.internal.p0.j;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a implements l0.e {
    @Override // io.odeeo.internal.d.l0.e
    public void onAudioAttributesChanged(@NotNull io.odeeo.internal.f.d audioAttributes) {
        Intrinsics.checkNotNullParameter(audioAttributes, "audioAttributes");
    }

    @Override // io.odeeo.internal.d.l0.e
    public void onAudioSessionIdChanged(int i10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onAvailableCommandsChanged(@NotNull l0.b availableCommands) {
        Intrinsics.checkNotNullParameter(availableCommands, "availableCommands");
    }

    @Override // io.odeeo.internal.d.l0.e
    public void onCues(@NotNull List<io.odeeo.internal.f0.a> cues) {
        Intrinsics.checkNotNullParameter(cues, "cues");
    }

    @Override // io.odeeo.internal.d.l0.e
    public void onDeviceInfoChanged(@NotNull m deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
    }

    @Override // io.odeeo.internal.d.l0.e
    public void onDeviceVolumeChanged(int i10, boolean z10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onEvents(@NotNull l0 player, @NotNull l0.d events) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(events, "events");
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onIsLoadingChanged(boolean z10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onIsPlayingChanged(boolean z10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onLoadingChanged(boolean z10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onMaxSeekToPreviousPositionChanged(long j10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onMediaItemTransition(@Nullable z zVar, int i10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onMediaMetadataChanged(@NotNull a0 mediaMetadata) {
        Intrinsics.checkNotNullParameter(mediaMetadata, "mediaMetadata");
    }

    @Override // io.odeeo.internal.d.l0.e
    public void onMetadata(@NotNull io.odeeo.internal.u.a metadata) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onPlayWhenReadyChanged(boolean z10, int i10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onPlaybackParametersChanged(@NotNull k0 playbackParameters) {
        Intrinsics.checkNotNullParameter(playbackParameters, "playbackParameters");
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onPlaybackStateChanged(int i10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onPlaybackSuppressionReasonChanged(int i10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onPlayerError(@NotNull i0 error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onPlayerErrorChanged(@Nullable i0 i0Var) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onPlayerStateChanged(boolean z10, int i10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onPlaylistMetadataChanged(@NotNull a0 mediaMetadata) {
        Intrinsics.checkNotNullParameter(mediaMetadata, "mediaMetadata");
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onPositionDiscontinuity(int i10) {
    }

    @Override // io.odeeo.internal.d.l0.e
    public void onRenderedFirstFrame() {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onRepeatModeChanged(int i10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onSeekBackIncrementChanged(long j10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onSeekForwardIncrementChanged(long j10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onSeekProcessed() {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onShuffleModeEnabledChanged(boolean z10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.f.g
    public void onSkipSilenceEnabledChanged(boolean z10) {
    }

    @Override // io.odeeo.internal.d.l0.e
    public void onSurfaceSizeChanged(int i10, int i11) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onTimelineChanged(@NotNull y0 timeline, int i10) {
        Intrinsics.checkNotNullParameter(timeline, "timeline");
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onTrackSelectionParametersChanged(@NotNull j parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onTracksChanged(@NotNull io.odeeo.internal.c0.l0 trackGroups, @NotNull h trackSelections) {
        Intrinsics.checkNotNullParameter(trackGroups, "trackGroups");
        Intrinsics.checkNotNullParameter(trackSelections, "trackSelections");
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onTracksInfoChanged(@NotNull z0 tracksInfo) {
        Intrinsics.checkNotNullParameter(tracksInfo, "tracksInfo");
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.t0.l
    public void onVideoSizeChanged(@NotNull io.odeeo.internal.t0.m videoSize) {
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
    }

    @Override // io.odeeo.internal.d.l0.e
    public void onVolumeChanged(float f10) {
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onPositionDiscontinuity(@NotNull l0.f oldPosition, @NotNull l0.f newPosition, int i10) {
        Intrinsics.checkNotNullParameter(oldPosition, "oldPosition");
        Intrinsics.checkNotNullParameter(newPosition, "newPosition");
    }
}
