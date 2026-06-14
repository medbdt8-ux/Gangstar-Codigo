package com.google.android.exoplayer2;

import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.a3;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.Util;
import com.google.android.material.color.utilities.Contrast;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e implements a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final s3.d f21930a = new s3.d();

    protected e() {
    }

    private int a() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    private void c(long j10) {
        long currentPosition = getCurrentPosition() + j10;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        seekTo(Math.max(currentPosition, 0L));
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void addListener(a3.d dVar);

    @Override // com.google.android.exoplayer2.a3
    public final void addMediaItem(int i10, MediaItem mediaItem) {
        addMediaItems(i10, ImmutableList.of(mediaItem));
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void addMediaItems(int i10, List list);

    @Override // com.google.android.exoplayer2.a3
    public final void addMediaItems(List<MediaItem> list) {
        addMediaItems(Integer.MAX_VALUE, list);
    }

    protected abstract void b();

    @Override // com.google.android.exoplayer2.a3
    public final boolean canAdvertiseSession() {
        return true;
    }

    @Override // com.google.android.exoplayer2.a3
    public final void clearMediaItems() {
        removeMediaItems(0, Integer.MAX_VALUE);
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public abstract /* synthetic */ void clearVideoSurface();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public abstract /* synthetic */ void clearVideoSurface(@Nullable Surface surface);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public abstract /* synthetic */ void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public abstract /* synthetic */ void clearVideoSurfaceView(@Nullable SurfaceView surfaceView);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public abstract /* synthetic */ void clearVideoTextureView(@Nullable TextureView textureView);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.d
    public abstract /* synthetic */ void decreaseDeviceVolume();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ Looper getApplicationLooper();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.a
    public abstract /* synthetic */ AudioAttributes getAudioAttributes();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ a3.b getAvailableCommands();

    @Override // com.google.android.exoplayer2.a3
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

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ long getBufferedPosition();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ long getContentBufferedPosition();

    @Override // com.google.android.exoplayer2.a3
    public final long getContentDuration() {
        s3 currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return -9223372036854775807L;
        }
        return currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f21930a).getDurationMs();
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ long getContentPosition();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ int getCurrentAdGroupIndex();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ int getCurrentAdIndexInAdGroup();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.e
    public abstract /* synthetic */ z2.f getCurrentCues();

    @Override // com.google.android.exoplayer2.a3
    public final long getCurrentLiveOffset() {
        s3 currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty() || currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f21930a).f23567g == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (this.f21930a.getCurrentUnixTimeMs() - this.f21930a.f23567g) - getContentPosition();
    }

    @Override // com.google.android.exoplayer2.a3
    @Nullable
    public final Object getCurrentManifest() {
        s3 currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return null;
        }
        return currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f21930a).f23565e;
    }

    @Override // com.google.android.exoplayer2.a3
    @Nullable
    public final MediaItem getCurrentMediaItem() {
        s3 currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return null;
        }
        return currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f21930a).f23564c;
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ int getCurrentMediaItemIndex();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ int getCurrentPeriodIndex();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ long getCurrentPosition();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ s3 getCurrentTimeline();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ x3 getCurrentTracks();

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    public final int getCurrentWindowIndex() {
        return getCurrentMediaItemIndex();
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.d
    public abstract /* synthetic */ m getDeviceInfo();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.d
    @IntRange(from = 0)
    public abstract /* synthetic */ int getDeviceVolume();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ long getDuration();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ long getMaxSeekToPreviousPosition();

    @Override // com.google.android.exoplayer2.a3
    public final MediaItem getMediaItemAt(int i10) {
        return getCurrentTimeline().getWindow(i10, this.f21930a).f23564c;
    }

    @Override // com.google.android.exoplayer2.a3
    public final int getMediaItemCount() {
        return getCurrentTimeline().getWindowCount();
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ n2 getMediaMetadata();

    @Override // com.google.android.exoplayer2.a3
    public final int getNextMediaItemIndex() {
        s3 currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return -1;
        }
        return currentTimeline.getNextWindowIndex(getCurrentMediaItemIndex(), a(), getShuffleModeEnabled());
    }

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    public final int getNextWindowIndex() {
        return getNextMediaItemIndex();
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ boolean getPlayWhenReady();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ z2 getPlaybackParameters();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ int getPlaybackState();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ int getPlaybackSuppressionReason();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    @Nullable
    public abstract /* synthetic */ PlaybackException getPlayerError();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ n2 getPlaylistMetadata();

    @Override // com.google.android.exoplayer2.a3
    public final int getPreviousMediaItemIndex() {
        s3 currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return -1;
        }
        return currentTimeline.getPreviousWindowIndex(getCurrentMediaItemIndex(), a(), getShuffleModeEnabled());
    }

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    public final int getPreviousWindowIndex() {
        return getPreviousMediaItemIndex();
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ int getRepeatMode();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ long getSeekBackIncrement();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ long getSeekForwardIncrement();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ boolean getShuffleModeEnabled();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ com.google.android.exoplayer2.util.t getSurfaceSize();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ long getTotalBufferedDuration();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ TrackSelectionParameters getTrackSelectionParameters();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public abstract /* synthetic */ com.google.android.exoplayer2.video.r getVideoSize();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.a
    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    public abstract /* synthetic */ float getVolume();

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    public final boolean hasNext() {
        return hasNextMediaItem();
    }

    @Override // com.google.android.exoplayer2.a3
    public final boolean hasNextMediaItem() {
        return getNextMediaItemIndex() != -1;
    }

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    public final boolean hasNextWindow() {
        return hasNextMediaItem();
    }

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    public final boolean hasPrevious() {
        return hasPreviousMediaItem();
    }

    @Override // com.google.android.exoplayer2.a3
    public final boolean hasPreviousMediaItem() {
        return getPreviousMediaItemIndex() != -1;
    }

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    public final boolean hasPreviousWindow() {
        return hasPreviousMediaItem();
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.d
    public abstract /* synthetic */ void increaseDeviceVolume();

    @Override // com.google.android.exoplayer2.a3
    public final boolean isCommandAvailable(int i10) {
        return getAvailableCommands().contains(i10);
    }

    @Override // com.google.android.exoplayer2.a3
    public final boolean isCurrentMediaItemDynamic() {
        s3 currentTimeline = getCurrentTimeline();
        return !currentTimeline.isEmpty() && currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f21930a).f23570j;
    }

    @Override // com.google.android.exoplayer2.a3
    public final boolean isCurrentMediaItemLive() {
        s3 currentTimeline = getCurrentTimeline();
        return !currentTimeline.isEmpty() && currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f21930a).isLive();
    }

    @Override // com.google.android.exoplayer2.a3
    public final boolean isCurrentMediaItemSeekable() {
        s3 currentTimeline = getCurrentTimeline();
        return !currentTimeline.isEmpty() && currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f21930a).f23569i;
    }

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    public final boolean isCurrentWindowDynamic() {
        return isCurrentMediaItemDynamic();
    }

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    public final boolean isCurrentWindowLive() {
        return isCurrentMediaItemLive();
    }

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    public final boolean isCurrentWindowSeekable() {
        return isCurrentMediaItemSeekable();
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.d
    public abstract /* synthetic */ boolean isDeviceMuted();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ boolean isLoading();

    @Override // com.google.android.exoplayer2.a3
    public final boolean isPlaying() {
        return getPlaybackState() == 3 && getPlayWhenReady() && getPlaybackSuppressionReason() == 0;
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ boolean isPlayingAd();

    @Override // com.google.android.exoplayer2.a3
    public final void moveMediaItem(int i10, int i11) {
        if (i10 != i11) {
            moveMediaItems(i10, i10 + 1, i11);
        }
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void moveMediaItems(int i10, int i11, int i12);

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    public final void next() {
        seekToNextMediaItem();
    }

    @Override // com.google.android.exoplayer2.a3
    public final void pause() {
        setPlayWhenReady(false);
    }

    @Override // com.google.android.exoplayer2.a3
    public final void play() {
        setPlayWhenReady(true);
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void prepare();

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    public final void previous() {
        seekToPreviousMediaItem();
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void release();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void removeListener(a3.d dVar);

    @Override // com.google.android.exoplayer2.a3
    public final void removeMediaItem(int i10) {
        removeMediaItems(i10, i10 + 1);
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void removeMediaItems(int i10, int i11);

    @Override // com.google.android.exoplayer2.a3
    public final void seekBack() {
        c(-getSeekBackIncrement());
    }

    @Override // com.google.android.exoplayer2.a3
    public final void seekForward() {
        c(getSeekForwardIncrement());
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void seekTo(int i10, long j10);

    @Override // com.google.android.exoplayer2.a3
    public final void seekTo(long j10) {
        seekTo(getCurrentMediaItemIndex(), j10);
    }

    @Override // com.google.android.exoplayer2.a3
    public final void seekToDefaultPosition() {
        seekToDefaultPosition(getCurrentMediaItemIndex());
    }

    @Override // com.google.android.exoplayer2.a3
    public final void seekToNext() {
        if (getCurrentTimeline().isEmpty() || isPlayingAd()) {
            return;
        }
        if (hasNextMediaItem()) {
            seekToNextMediaItem();
        } else if (isCurrentMediaItemLive() && isCurrentMediaItemDynamic()) {
            seekToDefaultPosition();
        }
    }

    @Override // com.google.android.exoplayer2.a3
    public final void seekToNextMediaItem() {
        int nextMediaItemIndex = getNextMediaItemIndex();
        if (nextMediaItemIndex == -1) {
            return;
        }
        if (nextMediaItemIndex == getCurrentMediaItemIndex()) {
            b();
        } else {
            seekToDefaultPosition(nextMediaItemIndex);
        }
    }

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    public final void seekToNextWindow() {
        seekToNextMediaItem();
    }

    @Override // com.google.android.exoplayer2.a3
    public final void seekToPrevious() {
        if (getCurrentTimeline().isEmpty() || isPlayingAd()) {
            return;
        }
        boolean zHasPreviousMediaItem = hasPreviousMediaItem();
        if (isCurrentMediaItemLive() && !isCurrentMediaItemSeekable()) {
            if (zHasPreviousMediaItem) {
                seekToPreviousMediaItem();
            }
        } else if (!zHasPreviousMediaItem || getCurrentPosition() > getMaxSeekToPreviousPosition()) {
            seekTo(0L);
        } else {
            seekToPreviousMediaItem();
        }
    }

    @Override // com.google.android.exoplayer2.a3
    public final void seekToPreviousMediaItem() {
        int previousMediaItemIndex = getPreviousMediaItemIndex();
        if (previousMediaItemIndex == -1) {
            return;
        }
        if (previousMediaItemIndex == getCurrentMediaItemIndex()) {
            b();
        } else {
            seekToDefaultPosition(previousMediaItemIndex);
        }
    }

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    public final void seekToPreviousWindow() {
        seekToPreviousMediaItem();
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.d
    public abstract /* synthetic */ void setDeviceMuted(boolean z10);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.d
    public abstract /* synthetic */ void setDeviceVolume(@IntRange(from = 0) int i10);

    @Override // com.google.android.exoplayer2.a3
    public final void setMediaItem(MediaItem mediaItem) {
        setMediaItems(ImmutableList.of(mediaItem));
    }

    @Override // com.google.android.exoplayer2.a3
    public final void setMediaItems(List<MediaItem> list) {
        setMediaItems(list, true);
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void setMediaItems(List list, int i10, long j10);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void setMediaItems(List list, boolean z10);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void setPlayWhenReady(boolean z10);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void setPlaybackParameters(z2 z2Var);

    @Override // com.google.android.exoplayer2.a3
    public final void setPlaybackSpeed(float f10) {
        setPlaybackParameters(getPlaybackParameters().withSpeed(f10));
    }

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void setPlaylistMetadata(n2 n2Var);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void setRepeatMode(int i10);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void setShuffleModeEnabled(boolean z10);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public abstract /* synthetic */ void setVideoSurface(@Nullable Surface surface);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public abstract /* synthetic */ void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public abstract /* synthetic */ void setVideoSurfaceView(@Nullable SurfaceView surfaceView);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public abstract /* synthetic */ void setVideoTextureView(@Nullable TextureView textureView);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.a
    public abstract /* synthetic */ void setVolume(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10);

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public abstract /* synthetic */ void stop();

    @Override // com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    @Deprecated
    public abstract /* synthetic */ void stop(boolean z10);

    @Override // com.google.android.exoplayer2.a3
    public final void addMediaItem(MediaItem mediaItem) {
        addMediaItems(ImmutableList.of(mediaItem));
    }

    @Override // com.google.android.exoplayer2.a3
    public final void seekToDefaultPosition(int i10) {
        seekTo(i10, -9223372036854775807L);
    }

    @Override // com.google.android.exoplayer2.a3
    public final void setMediaItem(MediaItem mediaItem, long j10) {
        setMediaItems(ImmutableList.of(mediaItem), 0, j10);
    }

    @Override // com.google.android.exoplayer2.a3
    public final void setMediaItem(MediaItem mediaItem, boolean z10) {
        setMediaItems(ImmutableList.of(mediaItem), z10);
    }
}
