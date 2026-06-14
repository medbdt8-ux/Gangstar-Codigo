package io.bidmachine.media3.common;

import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.material.color.utilities.Contrast;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.common.util.Util;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public abstract class e implements Player {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Timeline.Window f57899a = new Timeline.Window();

    protected e() {
    }

    private int a() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    private void b(int i10) {
        d(-1, -9223372036854775807L, i10, false);
    }

    private void c(int i10) {
        d(getCurrentMediaItemIndex(), -9223372036854775807L, i10, true);
    }

    private void e(long j10, int i10) {
        d(getCurrentMediaItemIndex(), j10, i10, false);
    }

    private void f(int i10, int i11) {
        d(i10, -9223372036854775807L, i11, false);
    }

    private void g(int i10) {
        int nextMediaItemIndex = getNextMediaItemIndex();
        if (nextMediaItemIndex == -1) {
            b(i10);
        } else if (nextMediaItemIndex == getCurrentMediaItemIndex()) {
            c(i10);
        } else {
            f(nextMediaItemIndex, i10);
        }
    }

    private void h(long j10, int i10) {
        long currentPosition = getCurrentPosition() + j10;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        e(Math.max(currentPosition, 0L), i10);
    }

    private void i(int i10) {
        int previousMediaItemIndex = getPreviousMediaItemIndex();
        if (previousMediaItemIndex == -1) {
            b(i10);
        } else if (previousMediaItemIndex == getCurrentMediaItemIndex()) {
            c(i10);
        } else {
            f(previousMediaItemIndex, i10);
        }
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void addListener(Player.c cVar);

    @Override // io.bidmachine.media3.common.Player
    public final void addMediaItem(int i10, MediaItem mediaItem) {
        addMediaItems(i10, ImmutableList.of(mediaItem));
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void addMediaItems(int i10, List list);

    @Override // io.bidmachine.media3.common.Player
    public final void addMediaItems(List<MediaItem> list) {
        addMediaItems(Integer.MAX_VALUE, list);
    }

    @Override // io.bidmachine.media3.common.Player
    public final boolean canAdvertiseSession() {
        return true;
    }

    @Override // io.bidmachine.media3.common.Player
    public final void clearMediaItems() {
        removeMediaItems(0, Integer.MAX_VALUE);
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void clearVideoSurface();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void clearVideoSurface(@Nullable Surface surface);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void clearVideoSurfaceView(@Nullable SurfaceView surfaceView);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void clearVideoTextureView(@Nullable TextureView textureView);

    protected abstract void d(int i10, long j10, int i11, boolean z10);

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    public abstract /* synthetic */ void decreaseDeviceVolume();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void decreaseDeviceVolume(int i10);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ Looper getApplicationLooper();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ AudioAttributes getAudioAttributes();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ Player.Commands getAvailableCommands();

    @Override // io.bidmachine.media3.common.Player
    public final int getBufferedPercentage() {
        long bufferedPosition = getBufferedPosition();
        long duration = getDuration();
        if (bufferedPosition == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return Util.constrainValue((int) ((bufferedPosition * 100) / duration), 0, 100);
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ long getBufferedPosition();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ long getContentBufferedPosition();

    @Override // io.bidmachine.media3.common.Player
    public final long getContentDuration() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return -9223372036854775807L;
        }
        return currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f57899a).getDurationMs();
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ long getContentPosition();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ int getCurrentAdGroupIndex();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ int getCurrentAdIndexInAdGroup();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ CueGroup getCurrentCues();

    @Override // io.bidmachine.media3.common.Player
    public final long getCurrentLiveOffset() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty() || currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f57899a).f57670f == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (this.f57899a.getCurrentUnixTimeMs() - this.f57899a.f57670f) - getContentPosition();
    }

    @Override // io.bidmachine.media3.common.Player
    @Nullable
    public final Object getCurrentManifest() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return null;
        }
        return currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f57899a).f57668d;
    }

    @Override // io.bidmachine.media3.common.Player
    @Nullable
    public final MediaItem getCurrentMediaItem() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return null;
        }
        return currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f57899a).f57667c;
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ int getCurrentMediaItemIndex();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ int getCurrentPeriodIndex();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ long getCurrentPosition();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ Timeline getCurrentTimeline();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ Tracks getCurrentTracks();

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    public final int getCurrentWindowIndex() {
        return getCurrentMediaItemIndex();
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ DeviceInfo getDeviceInfo();

    @Override // io.bidmachine.media3.common.Player
    @IntRange(from = 0)
    public abstract /* synthetic */ int getDeviceVolume();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ long getDuration();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ long getMaxSeekToPreviousPosition();

    @Override // io.bidmachine.media3.common.Player
    public final MediaItem getMediaItemAt(int i10) {
        return getCurrentTimeline().getWindow(i10, this.f57899a).f57667c;
    }

    @Override // io.bidmachine.media3.common.Player
    public final int getMediaItemCount() {
        return getCurrentTimeline().getWindowCount();
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ MediaMetadata getMediaMetadata();

    @Override // io.bidmachine.media3.common.Player
    public final int getNextMediaItemIndex() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return -1;
        }
        return currentTimeline.getNextWindowIndex(getCurrentMediaItemIndex(), a(), getShuffleModeEnabled());
    }

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    public final int getNextWindowIndex() {
        return getNextMediaItemIndex();
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ boolean getPlayWhenReady();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ PlaybackParameters getPlaybackParameters();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ int getPlaybackState();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ int getPlaybackSuppressionReason();

    @Override // io.bidmachine.media3.common.Player
    @Nullable
    public abstract /* synthetic */ PlaybackException getPlayerError();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ MediaMetadata getPlaylistMetadata();

    @Override // io.bidmachine.media3.common.Player
    public final int getPreviousMediaItemIndex() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return -1;
        }
        return currentTimeline.getPreviousWindowIndex(getCurrentMediaItemIndex(), a(), getShuffleModeEnabled());
    }

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    public final int getPreviousWindowIndex() {
        return getPreviousMediaItemIndex();
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ int getRepeatMode();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ long getSeekBackIncrement();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ long getSeekForwardIncrement();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ boolean getShuffleModeEnabled();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ io.bidmachine.media3.common.util.x getSurfaceSize();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ long getTotalBufferedDuration();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ TrackSelectionParameters getTrackSelectionParameters();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ VideoSize getVideoSize();

    @Override // io.bidmachine.media3.common.Player
    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    public abstract /* synthetic */ float getVolume();

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    public final boolean hasNext() {
        return hasNextMediaItem();
    }

    @Override // io.bidmachine.media3.common.Player
    public final boolean hasNextMediaItem() {
        return getNextMediaItemIndex() != -1;
    }

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    public final boolean hasNextWindow() {
        return hasNextMediaItem();
    }

    @Override // io.bidmachine.media3.common.Player
    public final boolean hasPreviousMediaItem() {
        return getPreviousMediaItemIndex() != -1;
    }

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    public abstract /* synthetic */ void increaseDeviceVolume();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void increaseDeviceVolume(int i10);

    @Override // io.bidmachine.media3.common.Player
    public final boolean isCommandAvailable(int i10) {
        return getAvailableCommands().contains(i10);
    }

    @Override // io.bidmachine.media3.common.Player
    public final boolean isCurrentMediaItemDynamic() {
        Timeline currentTimeline = getCurrentTimeline();
        return !currentTimeline.isEmpty() && currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f57899a).f57673i;
    }

    @Override // io.bidmachine.media3.common.Player
    public final boolean isCurrentMediaItemLive() {
        Timeline currentTimeline = getCurrentTimeline();
        return !currentTimeline.isEmpty() && currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f57899a).isLive();
    }

    @Override // io.bidmachine.media3.common.Player
    public final boolean isCurrentMediaItemSeekable() {
        Timeline currentTimeline = getCurrentTimeline();
        return !currentTimeline.isEmpty() && currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f57899a).f57672h;
    }

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    public final boolean isCurrentWindowDynamic() {
        return isCurrentMediaItemDynamic();
    }

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    public final boolean isCurrentWindowLive() {
        return isCurrentMediaItemLive();
    }

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    public final boolean isCurrentWindowSeekable() {
        return isCurrentMediaItemSeekable();
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ boolean isDeviceMuted();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ boolean isLoading();

    @Override // io.bidmachine.media3.common.Player
    public final boolean isPlaying() {
        return getPlaybackState() == 3 && getPlayWhenReady() && getPlaybackSuppressionReason() == 0;
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ boolean isPlayingAd();

    @Override // io.bidmachine.media3.common.Player
    public final void moveMediaItem(int i10, int i11) {
        if (i10 != i11) {
            moveMediaItems(i10, i10 + 1, i11);
        }
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void moveMediaItems(int i10, int i11, int i12);

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    public final void next() {
        seekToNextMediaItem();
    }

    @Override // io.bidmachine.media3.common.Player
    public final void pause() {
        setPlayWhenReady(false);
    }

    @Override // io.bidmachine.media3.common.Player
    public final void play() {
        setPlayWhenReady(true);
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void prepare();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void release();

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void removeListener(Player.c cVar);

    @Override // io.bidmachine.media3.common.Player
    public final void removeMediaItem(int i10) {
        removeMediaItems(i10, i10 + 1);
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void removeMediaItems(int i10, int i11);

    @Override // io.bidmachine.media3.common.Player
    public final void replaceMediaItem(int i10, MediaItem mediaItem) {
        replaceMediaItems(i10, i10 + 1, ImmutableList.of(mediaItem));
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void replaceMediaItems(int i10, int i11, List list);

    @Override // io.bidmachine.media3.common.Player
    public final void seekBack() {
        h(-getSeekBackIncrement(), 11);
    }

    @Override // io.bidmachine.media3.common.Player
    public final void seekForward() {
        h(getSeekForwardIncrement(), 12);
    }

    @Override // io.bidmachine.media3.common.Player
    public final void seekTo(long j10) {
        e(j10, 5);
    }

    @Override // io.bidmachine.media3.common.Player
    public final void seekToDefaultPosition() {
        f(getCurrentMediaItemIndex(), 4);
    }

    @Override // io.bidmachine.media3.common.Player
    public final void seekToNext() {
        if (getCurrentTimeline().isEmpty() || isPlayingAd()) {
            b(9);
            return;
        }
        if (hasNextMediaItem()) {
            g(9);
        } else if (isCurrentMediaItemLive() && isCurrentMediaItemDynamic()) {
            f(getCurrentMediaItemIndex(), 9);
        } else {
            b(9);
        }
    }

    @Override // io.bidmachine.media3.common.Player
    public final void seekToNextMediaItem() {
        g(8);
    }

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    public final void seekToNextWindow() {
        seekToNextMediaItem();
    }

    @Override // io.bidmachine.media3.common.Player
    public final void seekToPrevious() {
        if (getCurrentTimeline().isEmpty() || isPlayingAd()) {
            b(7);
            return;
        }
        boolean zHasPreviousMediaItem = hasPreviousMediaItem();
        if (isCurrentMediaItemLive() && !isCurrentMediaItemSeekable()) {
            if (zHasPreviousMediaItem) {
                i(7);
                return;
            } else {
                b(7);
                return;
            }
        }
        if (!zHasPreviousMediaItem || getCurrentPosition() > getMaxSeekToPreviousPosition()) {
            e(0L, 7);
        } else {
            i(7);
        }
    }

    @Override // io.bidmachine.media3.common.Player
    public final void seekToPreviousMediaItem() {
        i(6);
    }

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    public final void seekToPreviousWindow() {
        seekToPreviousMediaItem();
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setAudioAttributes(AudioAttributes audioAttributes, boolean z10);

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    public abstract /* synthetic */ void setDeviceMuted(boolean z10);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setDeviceMuted(boolean z10, int i10);

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    public abstract /* synthetic */ void setDeviceVolume(@IntRange(from = 0) int i10);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setDeviceVolume(@IntRange(from = 0) int i10, int i11);

    @Override // io.bidmachine.media3.common.Player
    public final void setMediaItem(MediaItem mediaItem) {
        setMediaItems(ImmutableList.of(mediaItem));
    }

    @Override // io.bidmachine.media3.common.Player
    public final void setMediaItems(List<MediaItem> list) {
        setMediaItems(list, true);
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setMediaItems(List list, int i10, long j10);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setMediaItems(List list, boolean z10);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setPlayWhenReady(boolean z10);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setPlaybackParameters(PlaybackParameters playbackParameters);

    @Override // io.bidmachine.media3.common.Player
    public final void setPlaybackSpeed(float f10) {
        setPlaybackParameters(getPlaybackParameters().withSpeed(f10));
    }

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setPlaylistMetadata(MediaMetadata mediaMetadata);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setRepeatMode(int i10);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setShuffleModeEnabled(boolean z10);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setVideoSurface(@Nullable Surface surface);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setVideoSurfaceView(@Nullable SurfaceView surfaceView);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setVideoTextureView(@Nullable TextureView textureView);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void setVolume(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10);

    @Override // io.bidmachine.media3.common.Player
    public abstract /* synthetic */ void stop();

    @Override // io.bidmachine.media3.common.Player
    public final void addMediaItem(MediaItem mediaItem) {
        addMediaItems(ImmutableList.of(mediaItem));
    }

    @Override // io.bidmachine.media3.common.Player
    public final void seekTo(int i10, long j10) {
        d(i10, j10, 10, false);
    }

    @Override // io.bidmachine.media3.common.Player
    public final void setMediaItem(MediaItem mediaItem, long j10) {
        setMediaItems(ImmutableList.of(mediaItem), 0, j10);
    }

    @Override // io.bidmachine.media3.common.Player
    public final void seekToDefaultPosition(int i10) {
        f(i10, 10);
    }

    @Override // io.bidmachine.media3.common.Player
    public final void setMediaItem(MediaItem mediaItem, boolean z10) {
        setMediaItems(ImmutableList.of(mediaItem), z10);
    }
}
