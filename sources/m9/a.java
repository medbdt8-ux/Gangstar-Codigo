package m9;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.DeviceInfo;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.PlaybackException;
import io.bidmachine.media3.common.PlaybackParameters;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.TrackSelectionParameters;
import io.bidmachine.media3.common.Tracks;
import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.exoplayer.ExoPlayer;
import io.bidmachine.media3.ui.PlayerView;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class a extends l9.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ExoPlayer f79942m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final PlayerView f79943n;

    /* JADX INFO: renamed from: m9.a$a, reason: collision with other inner class name */
    protected class C1085a implements Player.c {
        protected C1085a() {
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            super.onAudioAttributesChanged(audioAttributes);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i10) {
            super.onAudioSessionIdChanged(i10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
            super.onAvailableCommandsChanged(commands);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onCues(CueGroup cueGroup) {
            super.onCues(cueGroup);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            super.onDeviceInfoChanged(deviceInfo);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
            super.onDeviceVolumeChanged(i10, z10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onEvents(Player player, Player.b bVar) {
            super.onEvents(player, bVar);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z10) {
            super.onIsLoadingChanged(z10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public void onIsPlayingChanged(boolean z10) {
            if (z10) {
                a.this.b0();
            } else {
                a.this.a0();
            }
        }

        @Override // io.bidmachine.media3.common.Player.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z10) {
            super.onLoadingChanged(z10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
            super.onMaxSeekToPreviousPositionChanged(j10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onMediaItemTransition(@Nullable MediaItem mediaItem, int i10) {
            super.onMediaItemTransition(mediaItem, i10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            super.onMediaMetadataChanged(mediaMetadata);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onMetadata(r rVar) {
            super.onMetadata(rVar);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z10, int i10) {
            super.onPlayWhenReadyChanged(z10, i10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            super.onPlaybackParametersChanged(playbackParameters);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public void onPlaybackStateChanged(int i10) {
            if (i10 == 3) {
                a.this.c0();
            } else if (i10 == 4) {
                a.this.m();
            }
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
            super.onPlaybackSuppressionReasonChanged(i10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public void onPlayerError(PlaybackException playbackException) {
            a.this.z(playbackException);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onPlayerErrorChanged(@Nullable PlaybackException playbackException) {
            super.onPlayerErrorChanged(playbackException);
        }

        @Override // io.bidmachine.media3.common.Player.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z10, int i10) {
            super.onPlayerStateChanged(z10, i10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            super.onPlaylistMetadataChanged(mediaMetadata);
        }

        @Override // io.bidmachine.media3.common.Player.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i10) {
            super.onPositionDiscontinuity(i10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
            super.onRenderedFirstFrame();
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i10) {
            super.onRepeatModeChanged(i10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j10) {
            super.onSeekBackIncrementChanged(j10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
            super.onSeekForwardIncrementChanged(j10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z10) {
            super.onShuffleModeEnabledChanged(z10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
            super.onSkipSilenceEnabledChanged(z10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i10, int i11) {
            super.onSurfaceSizeChanged(i10, i11);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onTimelineChanged(Timeline timeline, int i10) {
            super.onTimelineChanged(timeline, i10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            super.onTrackSelectionParametersChanged(trackSelectionParameters);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onTracksChanged(Tracks tracks) {
            super.onTracksChanged(tracks);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            super.onVideoSizeChanged(videoSize);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public void onVolumeChanged(float f10) {
            a.this.F(f10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onCues(List list) {
            super.onCues((List<Cue>) list);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i10) {
            a.this.J(Long.valueOf(positionInfo2.f57615g));
        }
    }

    public a(Context context) {
        ExoPlayer exoPlayerBuild = new ExoPlayer.b(context).build();
        this.f79942m = exoPlayerBuild;
        exoPlayerBuild.addListener(new C1085a());
        PlayerView playerView = new PlayerView(context);
        this.f79943n = playerView;
        playerView.setPlayer(exoPlayerBuild);
        playerView.setUseController(false);
    }

    @Override // l9.a
    protected long C() {
        return this.f79942m.getCurrentPosition();
    }

    @Override // l9.a
    protected void H(Uri uri) {
        this.f79942m.setMediaItem(new MediaItem.b().setUri(uri).build());
    }

    @Override // l9.a
    protected long L() {
        return this.f79942m.getDuration();
    }

    @Override // l9.a
    protected boolean S() {
        return this.f79942m.isPlaying();
    }

    @Override // l9.a
    protected boolean T() {
        return false;
    }

    @Override // l9.a
    protected void U() {
        this.f79942m.pause();
    }

    @Override // l9.a
    protected void V() {
        this.f79942m.play();
    }

    @Override // l9.a
    protected void W() {
        this.f79942m.prepare();
    }

    @Override // l9.a
    protected void X() {
        this.f79942m.stop();
    }

    @Override // l9.a, l9.b
    public void a() {
        super.a();
        this.f79942m.release();
        this.f79943n.setPlayer(null);
    }

    @Override // l9.a
    public float d() {
        return this.f79942m.getVolume();
    }

    @Override // l9.a, l9.b
    public View n() {
        return this.f79943n;
    }

    @Override // l9.a
    protected void v(float f10) {
        this.f79942m.setVolume(f10);
    }

    @Override // l9.a
    protected void w(long j10) {
        this.f79942m.seekTo(j10);
    }
}
