package io.bidmachine.media3.common;

import android.os.Bundle;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import com.google.android.material.color.utilities.Contrast;
import io.bidmachine.media3.common.j;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public interface Player {

    public static final class Commands {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Commands f57597b = new a().build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f57598c = Util.intToStringMaxRadix(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f57599a;

        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final int[] f57600b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final j.b f57601a;

            public a add(int i10) {
                this.f57601a.add(i10);
                return this;
            }

            public a addAll(int... iArr) {
                this.f57601a.addAll(iArr);
                return this;
            }

            public a addAllCommands() {
                this.f57601a.addAll(f57600b);
                return this;
            }

            public a addIf(int i10, boolean z10) {
                this.f57601a.addIf(i10, z10);
                return this;
            }

            public Commands build() {
                return new Commands(this.f57601a.build());
            }

            public a remove(int i10) {
                this.f57601a.remove(i10);
                return this;
            }

            public a removeAll(int... iArr) {
                this.f57601a.removeAll(iArr);
                return this;
            }

            public a removeIf(int i10, boolean z10) {
                this.f57601a.removeIf(i10, z10);
                return this;
            }

            public a() {
                this.f57601a = new j.b();
            }

            public a addAll(Commands commands) {
                this.f57601a.addAll(commands.f57599a);
                return this;
            }

            private a(Commands commands) {
                j.b bVar = new j.b();
                this.f57601a = bVar;
                bVar.addAll(commands.f57599a);
            }
        }

        public static Commands fromBundle(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(f57598c);
            if (integerArrayList == null) {
                return f57597b;
            }
            a aVar = new a();
            for (int i10 = 0; i10 < integerArrayList.size(); i10++) {
                aVar.add(integerArrayList.get(i10).intValue());
            }
            return aVar.build();
        }

        public a buildUpon() {
            return new a();
        }

        public boolean contains(int i10) {
            return this.f57599a.contains(i10);
        }

        public boolean containsAny(int... iArr) {
            return this.f57599a.containsAny(iArr);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Commands) {
                return this.f57599a.equals(((Commands) obj).f57599a);
            }
            return false;
        }

        public int get(int i10) {
            return this.f57599a.get(i10);
        }

        public int hashCode() {
            return this.f57599a.hashCode();
        }

        public int size() {
            return this.f57599a.size();
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i10 = 0; i10 < this.f57599a.size(); i10++) {
                arrayList.add(Integer.valueOf(this.f57599a.get(i10)));
            }
            bundle.putIntegerArrayList(f57598c, arrayList);
            return bundle;
        }

        private Commands(j jVar) {
            this.f57599a = jVar;
        }
    }

    public static final class PositionInfo {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final String f57602k = Util.intToStringMaxRadix(0);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f57603l = Util.intToStringMaxRadix(1);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final String f57604m = Util.intToStringMaxRadix(2);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String f57605n = Util.intToStringMaxRadix(3);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String f57606o = Util.intToStringMaxRadix(4);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f57607p = Util.intToStringMaxRadix(5);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f57608q = Util.intToStringMaxRadix(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f57609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f57611c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final MediaItem f57612d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f57613e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f57614f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f57615g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f57616h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f57617i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f57618j;

        @Deprecated
        public PositionInfo(@Nullable Object obj, int i10, @Nullable Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this(obj, i10, MediaItem.f57355i, obj2, i11, j10, j11, i12, i13);
        }

        public static PositionInfo fromBundle(Bundle bundle) {
            int i10 = bundle.getInt(f57602k, 0);
            Bundle bundle2 = bundle.getBundle(f57603l);
            return new PositionInfo(null, i10, bundle2 == null ? null : MediaItem.fromBundle(bundle2), null, bundle.getInt(f57604m, 0), bundle.getLong(f57605n, 0L), bundle.getLong(f57606o, 0L), bundle.getInt(f57607p, -1), bundle.getInt(f57608q, -1));
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || PositionInfo.class != obj.getClass()) {
                return false;
            }
            PositionInfo positionInfo = (PositionInfo) obj;
            return equalsForBundling(positionInfo) && Objects.equals(this.f57609a, positionInfo.f57609a) && Objects.equals(this.f57613e, positionInfo.f57613e);
        }

        public boolean equalsForBundling(PositionInfo positionInfo) {
            return this.f57611c == positionInfo.f57611c && this.f57614f == positionInfo.f57614f && this.f57615g == positionInfo.f57615g && this.f57616h == positionInfo.f57616h && this.f57617i == positionInfo.f57617i && this.f57618j == positionInfo.f57618j && Objects.equals(this.f57612d, positionInfo.f57612d);
        }

        public PositionInfo filterByAvailableCommands(boolean z10, boolean z11) {
            if (z10 && z11) {
                return this;
            }
            return new PositionInfo(this.f57609a, z11 ? this.f57611c : 0, z10 ? this.f57612d : null, this.f57613e, z11 ? this.f57614f : 0, z10 ? this.f57615g : 0L, z10 ? this.f57616h : 0L, z10 ? this.f57617i : -1, z10 ? this.f57618j : -1);
        }

        public int hashCode() {
            return Objects.hash(this.f57609a, Integer.valueOf(this.f57611c), this.f57612d, this.f57613e, Integer.valueOf(this.f57614f), Long.valueOf(this.f57615g), Long.valueOf(this.f57616h), Integer.valueOf(this.f57617i), Integer.valueOf(this.f57618j));
        }

        public Bundle toBundle(int i10) {
            Bundle bundle = new Bundle();
            if (i10 < 3 || this.f57611c != 0) {
                bundle.putInt(f57602k, this.f57611c);
            }
            MediaItem mediaItem = this.f57612d;
            if (mediaItem != null) {
                bundle.putBundle(f57603l, mediaItem.toBundle());
            }
            if (i10 < 3 || this.f57614f != 0) {
                bundle.putInt(f57604m, this.f57614f);
            }
            if (i10 < 3 || this.f57615g != 0) {
                bundle.putLong(f57605n, this.f57615g);
            }
            if (i10 < 3 || this.f57616h != 0) {
                bundle.putLong(f57606o, this.f57616h);
            }
            int i11 = this.f57617i;
            if (i11 != -1) {
                bundle.putInt(f57607p, i11);
            }
            int i12 = this.f57618j;
            if (i12 != -1) {
                bundle.putInt(f57608q, i12);
            }
            return bundle;
        }

        public PositionInfo(@Nullable Object obj, int i10, @Nullable MediaItem mediaItem, @Nullable Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this.f57609a = obj;
            this.f57610b = i10;
            this.f57611c = i10;
            this.f57612d = mediaItem;
            this.f57613e = obj2;
            this.f57614f = i11;
            this.f57615g = j10;
            this.f57616h = j11;
            this.f57617i = i12;
            this.f57618j = i13;
        }

        @Deprecated
        public Bundle toBundle() {
            return toBundle(Integer.MAX_VALUE);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f57619a;

        public b(j jVar) {
            this.f57619a = jVar;
        }

        public boolean contains(int i10) {
            return this.f57619a.contains(i10);
        }

        public boolean containsAny(int... iArr) {
            return this.f57619a.containsAny(iArr);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f57619a.equals(((b) obj).f57619a);
            }
            return false;
        }

        public int get(int i10) {
            return this.f57619a.get(i10);
        }

        public int hashCode() {
            return this.f57619a.hashCode();
        }

        public int size() {
            return this.f57619a.size();
        }
    }

    public interface c {
        default void onAudioAttributesChanged(AudioAttributes audioAttributes) {
        }

        default void onAudioSessionIdChanged(int i10) {
        }

        default void onAvailableCommandsChanged(Commands commands) {
        }

        default void onCues(CueGroup cueGroup) {
        }

        default void onDeviceInfoChanged(DeviceInfo deviceInfo) {
        }

        default void onDeviceVolumeChanged(int i10, boolean z10) {
        }

        default void onEvents(Player player, b bVar) {
        }

        default void onIsLoadingChanged(boolean z10) {
        }

        default void onIsPlayingChanged(boolean z10) {
        }

        @Deprecated
        default void onLoadingChanged(boolean z10) {
        }

        default void onMaxSeekToPreviousPositionChanged(long j10) {
        }

        default void onMediaItemTransition(@Nullable MediaItem mediaItem, int i10) {
        }

        default void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
        }

        default void onMetadata(r rVar) {
        }

        default void onPlayWhenReadyChanged(boolean z10, int i10) {
        }

        default void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        }

        default void onPlaybackStateChanged(int i10) {
        }

        default void onPlaybackSuppressionReasonChanged(int i10) {
        }

        default void onPlayerError(PlaybackException playbackException) {
        }

        default void onPlayerErrorChanged(@Nullable PlaybackException playbackException) {
        }

        @Deprecated
        default void onPlayerStateChanged(boolean z10, int i10) {
        }

        default void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
        }

        @Deprecated
        default void onPositionDiscontinuity(int i10) {
        }

        default void onRenderedFirstFrame() {
        }

        default void onRepeatModeChanged(int i10) {
        }

        default void onSeekBackIncrementChanged(long j10) {
        }

        default void onSeekForwardIncrementChanged(long j10) {
        }

        default void onShuffleModeEnabledChanged(boolean z10) {
        }

        default void onSkipSilenceEnabledChanged(boolean z10) {
        }

        default void onSurfaceSizeChanged(int i10, int i11) {
        }

        default void onTimelineChanged(Timeline timeline, int i10) {
        }

        default void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
        }

        default void onTracksChanged(Tracks tracks) {
        }

        default void onVideoSizeChanged(VideoSize videoSize) {
        }

        default void onVolumeChanged(float f10) {
        }

        @Deprecated
        default void onCues(List<Cue> list) {
        }

        default void onPositionDiscontinuity(PositionInfo positionInfo, PositionInfo positionInfo2, int i10) {
        }
    }

    void addListener(c cVar);

    void addMediaItem(int i10, MediaItem mediaItem);

    void addMediaItem(MediaItem mediaItem);

    void addMediaItems(int i10, List<MediaItem> list);

    void addMediaItems(List<MediaItem> list);

    boolean canAdvertiseSession();

    void clearMediaItems();

    void clearVideoSurface();

    void clearVideoSurface(@Nullable Surface surface);

    void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    void clearVideoSurfaceView(@Nullable SurfaceView surfaceView);

    void clearVideoTextureView(@Nullable TextureView textureView);

    @Deprecated
    void decreaseDeviceVolume();

    void decreaseDeviceVolume(int i10);

    Looper getApplicationLooper();

    AudioAttributes getAudioAttributes();

    Commands getAvailableCommands();

    @IntRange(from = 0, to = AndroidComposeViewAccessibilityDelegateCompat.SendRecurringAccessibilityEventsIntervalMillis)
    int getBufferedPercentage();

    long getBufferedPosition();

    long getContentBufferedPosition();

    long getContentDuration();

    long getContentPosition();

    int getCurrentAdGroupIndex();

    int getCurrentAdIndexInAdGroup();

    CueGroup getCurrentCues();

    long getCurrentLiveOffset();

    @Nullable
    Object getCurrentManifest();

    @Nullable
    MediaItem getCurrentMediaItem();

    int getCurrentMediaItemIndex();

    int getCurrentPeriodIndex();

    long getCurrentPosition();

    Timeline getCurrentTimeline();

    Tracks getCurrentTracks();

    @Deprecated
    int getCurrentWindowIndex();

    DeviceInfo getDeviceInfo();

    @IntRange(from = 0)
    int getDeviceVolume();

    long getDuration();

    long getMaxSeekToPreviousPosition();

    MediaItem getMediaItemAt(int i10);

    int getMediaItemCount();

    MediaMetadata getMediaMetadata();

    int getNextMediaItemIndex();

    @Deprecated
    int getNextWindowIndex();

    boolean getPlayWhenReady();

    PlaybackParameters getPlaybackParameters();

    int getPlaybackState();

    int getPlaybackSuppressionReason();

    @Nullable
    PlaybackException getPlayerError();

    MediaMetadata getPlaylistMetadata();

    int getPreviousMediaItemIndex();

    @Deprecated
    int getPreviousWindowIndex();

    int getRepeatMode();

    long getSeekBackIncrement();

    long getSeekForwardIncrement();

    boolean getShuffleModeEnabled();

    io.bidmachine.media3.common.util.x getSurfaceSize();

    long getTotalBufferedDuration();

    TrackSelectionParameters getTrackSelectionParameters();

    VideoSize getVideoSize();

    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    float getVolume();

    @Deprecated
    boolean hasNext();

    boolean hasNextMediaItem();

    @Deprecated
    boolean hasNextWindow();

    boolean hasPreviousMediaItem();

    @Deprecated
    void increaseDeviceVolume();

    void increaseDeviceVolume(int i10);

    boolean isCommandAvailable(int i10);

    boolean isCurrentMediaItemDynamic();

    boolean isCurrentMediaItemLive();

    boolean isCurrentMediaItemSeekable();

    @Deprecated
    boolean isCurrentWindowDynamic();

    @Deprecated
    boolean isCurrentWindowLive();

    @Deprecated
    boolean isCurrentWindowSeekable();

    boolean isDeviceMuted();

    boolean isLoading();

    boolean isPlaying();

    boolean isPlayingAd();

    void moveMediaItem(int i10, int i11);

    void moveMediaItems(int i10, int i11, int i12);

    @Deprecated
    void next();

    void pause();

    void play();

    void prepare();

    void release();

    void removeListener(c cVar);

    void removeMediaItem(int i10);

    void removeMediaItems(int i10, int i11);

    void replaceMediaItem(int i10, MediaItem mediaItem);

    void replaceMediaItems(int i10, int i11, List<MediaItem> list);

    void seekBack();

    void seekForward();

    void seekTo(int i10, long j10);

    void seekTo(long j10);

    void seekToDefaultPosition();

    void seekToDefaultPosition(int i10);

    void seekToNext();

    void seekToNextMediaItem();

    @Deprecated
    void seekToNextWindow();

    void seekToPrevious();

    void seekToPreviousMediaItem();

    @Deprecated
    void seekToPreviousWindow();

    void setAudioAttributes(AudioAttributes audioAttributes, boolean z10);

    @Deprecated
    void setDeviceMuted(boolean z10);

    void setDeviceMuted(boolean z10, int i10);

    @Deprecated
    void setDeviceVolume(@IntRange(from = 0) int i10);

    void setDeviceVolume(@IntRange(from = 0) int i10, int i11);

    void setMediaItem(MediaItem mediaItem);

    void setMediaItem(MediaItem mediaItem, long j10);

    void setMediaItem(MediaItem mediaItem, boolean z10);

    void setMediaItems(List<MediaItem> list);

    void setMediaItems(List<MediaItem> list, int i10, long j10);

    void setMediaItems(List<MediaItem> list, boolean z10);

    void setPlayWhenReady(boolean z10);

    void setPlaybackParameters(PlaybackParameters playbackParameters);

    void setPlaybackSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f10);

    void setPlaylistMetadata(MediaMetadata mediaMetadata);

    void setRepeatMode(int i10);

    void setShuffleModeEnabled(boolean z10);

    void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters);

    void setVideoSurface(@Nullable Surface surface);

    void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    void setVideoSurfaceView(@Nullable SurfaceView surfaceView);

    void setVideoTextureView(@Nullable TextureView textureView);

    void setVolume(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10);

    void stop();
}
