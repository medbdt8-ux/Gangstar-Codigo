package com.google.android.exoplayer2;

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
import com.google.android.exoplayer2.a3;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.h;
import com.google.android.material.color.utilities.Contrast;
import com.google.common.base.Objects;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface a3 {

    public static final class b implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f21283b = new a().build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g.a f21284c = new g.a() { // from class: com.google.android.exoplayer2.b3
            @Override // com.google.android.exoplayer2.g.a
            public final g fromBundle(Bundle bundle) {
                return a3.b.c(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.h f21285a;

        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final int[] f21286b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30};

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final h.b f21287a;

            public a add(int i10) {
                this.f21287a.add(i10);
                return this;
            }

            public a addAll(int... iArr) {
                this.f21287a.addAll(iArr);
                return this;
            }

            public a addAllCommands() {
                this.f21287a.addAll(f21286b);
                return this;
            }

            public a addIf(int i10, boolean z10) {
                this.f21287a.addIf(i10, z10);
                return this;
            }

            public b build() {
                return new b(this.f21287a.build());
            }

            public a remove(int i10) {
                this.f21287a.remove(i10);
                return this;
            }

            public a removeAll(int... iArr) {
                this.f21287a.removeAll(iArr);
                return this;
            }

            public a removeIf(int i10, boolean z10) {
                this.f21287a.removeIf(i10, z10);
                return this;
            }

            public a() {
                this.f21287a = new h.b();
            }

            public a addAll(b bVar) {
                this.f21287a.addAll(bVar.f21285a);
                return this;
            }

            private a(b bVar) {
                h.b bVar2 = new h.b();
                this.f21287a = bVar2;
                bVar2.addAll(bVar.f21285a);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b c(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(d(0));
            if (integerArrayList == null) {
                return f21283b;
            }
            a aVar = new a();
            for (int i10 = 0; i10 < integerArrayList.size(); i10++) {
                aVar.add(integerArrayList.get(i10).intValue());
            }
            return aVar.build();
        }

        private static String d(int i10) {
            return Integer.toString(i10, 36);
        }

        public a buildUpon() {
            return new a();
        }

        public boolean contains(int i10) {
            return this.f21285a.contains(i10);
        }

        public boolean containsAny(int... iArr) {
            return this.f21285a.containsAny(iArr);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f21285a.equals(((b) obj).f21285a);
            }
            return false;
        }

        public int get(int i10) {
            return this.f21285a.get(i10);
        }

        public int hashCode() {
            return this.f21285a.hashCode();
        }

        public int size() {
            return this.f21285a.size();
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i10 = 0; i10 < this.f21285a.size(); i10++) {
                arrayList.add(Integer.valueOf(this.f21285a.get(i10)));
            }
            bundle.putIntegerArrayList(d(0), arrayList);
            return bundle;
        }

        private b(com.google.android.exoplayer2.util.h hVar) {
            this.f21285a = hVar;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.h f21288a;

        public c(com.google.android.exoplayer2.util.h hVar) {
            this.f21288a = hVar;
        }

        public boolean contains(int i10) {
            return this.f21288a.contains(i10);
        }

        public boolean containsAny(int... iArr) {
            return this.f21288a.containsAny(iArr);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f21288a.equals(((c) obj).f21288a);
            }
            return false;
        }

        public int get(int i10) {
            return this.f21288a.get(i10);
        }

        public int hashCode() {
            return this.f21288a.hashCode();
        }

        public int size() {
            return this.f21288a.size();
        }
    }

    public interface d {
        default void onAudioAttributesChanged(AudioAttributes audioAttributes) {
        }

        default void onAudioSessionIdChanged(int i10) {
        }

        default void onAvailableCommandsChanged(b bVar) {
        }

        @Deprecated
        default void onCues(List<z2.b> list) {
        }

        default void onDeviceInfoChanged(m mVar) {
        }

        default void onDeviceVolumeChanged(int i10, boolean z10) {
        }

        default void onEvents(a3 a3Var, c cVar) {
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

        default void onMediaMetadataChanged(n2 n2Var) {
        }

        default void onMetadata(Metadata metadata) {
        }

        default void onPlayWhenReadyChanged(boolean z10, int i10) {
        }

        default void onPlaybackParametersChanged(z2 z2Var) {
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

        default void onPlaylistMetadataChanged(n2 n2Var) {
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

        @Deprecated
        default void onSeekProcessed() {
        }

        default void onShuffleModeEnabledChanged(boolean z10) {
        }

        default void onSkipSilenceEnabledChanged(boolean z10) {
        }

        default void onSurfaceSizeChanged(int i10, int i11) {
        }

        default void onTimelineChanged(s3 s3Var, int i10) {
        }

        default void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
        }

        default void onTracksChanged(x3 x3Var) {
        }

        default void onVideoSizeChanged(com.google.android.exoplayer2.video.r rVar) {
        }

        default void onVolumeChanged(float f10) {
        }

        default void onCues(z2.f fVar) {
        }

        default void onPositionDiscontinuity(e eVar, e eVar2, int i10) {
        }
    }

    public static final class e implements g {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final g.a f21289l = new g.a() { // from class: com.google.android.exoplayer2.c3
            @Override // com.google.android.exoplayer2.g.a
            public final g fromBundle(Bundle bundle) {
                return a3.e.b(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f21290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21292c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final MediaItem f21293e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Object f21294f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f21295g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f21296h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f21297i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f21298j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f21299k;

        @Deprecated
        public e(@Nullable Object obj, int i10, @Nullable Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this(obj, i10, MediaItem.f21138j, obj2, i11, j10, j11, i12, i13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static e b(Bundle bundle) {
            int i10 = bundle.getInt(c(0), -1);
            Bundle bundle2 = bundle.getBundle(c(1));
            return new e(null, i10, bundle2 == null ? null : (MediaItem) MediaItem.f21139k.fromBundle(bundle2), null, bundle.getInt(c(2), -1), bundle.getLong(c(3), -9223372036854775807L), bundle.getLong(c(4), -9223372036854775807L), bundle.getInt(c(5), -1), bundle.getInt(c(6), -1));
        }

        private static String c(int i10) {
            return Integer.toString(i10, 36);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.f21292c == eVar.f21292c && this.f21295g == eVar.f21295g && this.f21296h == eVar.f21296h && this.f21297i == eVar.f21297i && this.f21298j == eVar.f21298j && this.f21299k == eVar.f21299k && Objects.equal(this.f21290a, eVar.f21290a) && Objects.equal(this.f21294f, eVar.f21294f) && Objects.equal(this.f21293e, eVar.f21293e);
        }

        public int hashCode() {
            return Objects.hashCode(this.f21290a, Integer.valueOf(this.f21292c), this.f21293e, this.f21294f, Integer.valueOf(this.f21295g), Long.valueOf(this.f21296h), Long.valueOf(this.f21297i), Integer.valueOf(this.f21298j), Integer.valueOf(this.f21299k));
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(c(0), this.f21292c);
            if (this.f21293e != null) {
                bundle.putBundle(c(1), this.f21293e.toBundle());
            }
            bundle.putInt(c(2), this.f21295g);
            bundle.putLong(c(3), this.f21296h);
            bundle.putLong(c(4), this.f21297i);
            bundle.putInt(c(5), this.f21298j);
            bundle.putInt(c(6), this.f21299k);
            return bundle;
        }

        public e(@Nullable Object obj, int i10, @Nullable MediaItem mediaItem, @Nullable Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this.f21290a = obj;
            this.f21291b = i10;
            this.f21292c = i10;
            this.f21293e = mediaItem;
            this.f21294f = obj2;
            this.f21295g = i11;
            this.f21296h = j10;
            this.f21297i = j11;
            this.f21298j = i12;
            this.f21299k = i13;
        }
    }

    void addListener(d dVar);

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

    void decreaseDeviceVolume();

    Looper getApplicationLooper();

    AudioAttributes getAudioAttributes();

    b getAvailableCommands();

    @IntRange(from = 0, to = AndroidComposeViewAccessibilityDelegateCompat.SendRecurringAccessibilityEventsIntervalMillis)
    int getBufferedPercentage();

    long getBufferedPosition();

    long getContentBufferedPosition();

    long getContentDuration();

    long getContentPosition();

    int getCurrentAdGroupIndex();

    int getCurrentAdIndexInAdGroup();

    z2.f getCurrentCues();

    long getCurrentLiveOffset();

    @Nullable
    Object getCurrentManifest();

    @Nullable
    MediaItem getCurrentMediaItem();

    int getCurrentMediaItemIndex();

    int getCurrentPeriodIndex();

    long getCurrentPosition();

    s3 getCurrentTimeline();

    x3 getCurrentTracks();

    @Deprecated
    int getCurrentWindowIndex();

    m getDeviceInfo();

    @IntRange(from = 0)
    int getDeviceVolume();

    long getDuration();

    long getMaxSeekToPreviousPosition();

    MediaItem getMediaItemAt(int i10);

    int getMediaItemCount();

    n2 getMediaMetadata();

    int getNextMediaItemIndex();

    @Deprecated
    int getNextWindowIndex();

    boolean getPlayWhenReady();

    z2 getPlaybackParameters();

    int getPlaybackState();

    int getPlaybackSuppressionReason();

    @Nullable
    PlaybackException getPlayerError();

    n2 getPlaylistMetadata();

    int getPreviousMediaItemIndex();

    @Deprecated
    int getPreviousWindowIndex();

    int getRepeatMode();

    long getSeekBackIncrement();

    long getSeekForwardIncrement();

    boolean getShuffleModeEnabled();

    com.google.android.exoplayer2.util.t getSurfaceSize();

    long getTotalBufferedDuration();

    TrackSelectionParameters getTrackSelectionParameters();

    com.google.android.exoplayer2.video.r getVideoSize();

    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    float getVolume();

    @Deprecated
    boolean hasNext();

    boolean hasNextMediaItem();

    @Deprecated
    boolean hasNextWindow();

    @Deprecated
    boolean hasPrevious();

    boolean hasPreviousMediaItem();

    @Deprecated
    boolean hasPreviousWindow();

    void increaseDeviceVolume();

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

    @Deprecated
    void previous();

    void release();

    void removeListener(d dVar);

    void removeMediaItem(int i10);

    void removeMediaItems(int i10, int i11);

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

    void setDeviceMuted(boolean z10);

    void setDeviceVolume(@IntRange(from = 0) int i10);

    void setMediaItem(MediaItem mediaItem);

    void setMediaItem(MediaItem mediaItem, long j10);

    void setMediaItem(MediaItem mediaItem, boolean z10);

    void setMediaItems(List<MediaItem> list);

    void setMediaItems(List<MediaItem> list, int i10, long j10);

    void setMediaItems(List<MediaItem> list, boolean z10);

    void setPlayWhenReady(boolean z10);

    void setPlaybackParameters(z2 z2Var);

    void setPlaybackSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f10);

    void setPlaylistMetadata(n2 n2Var);

    void setRepeatMode(int i10);

    void setShuffleModeEnabled(boolean z10);

    void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters);

    void setVideoSurface(@Nullable Surface surface);

    void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    void setVideoSurfaceView(@Nullable SurfaceView surfaceView);

    void setVideoTextureView(@Nullable TextureView textureView);

    void setVolume(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10);

    void stop();

    @Deprecated
    void stop(boolean z10);
}
