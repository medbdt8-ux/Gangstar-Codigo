package io.odeeo.internal.d;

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
import io.odeeo.internal.d.g;
import io.odeeo.internal.d.l0;
import io.odeeo.internal.s0.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public interface l0 {

    public static final class b implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f71073b = new a().build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g.a<b> f71074c = new g.a() { // from class: za.h
            @Override // io.odeeo.internal.d.g.a
            public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
                return l0.b.a(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.s0.l f71075a;

        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int[] f71076b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30};

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final l.b f71077a;

            public a add(int i10) {
                this.f71077a.add(i10);
                return this;
            }

            public a addAll(int... iArr) {
                this.f71077a.addAll(iArr);
                return this;
            }

            public a addAllCommands() {
                this.f71077a.addAll(f71076b);
                return this;
            }

            public a addIf(int i10, boolean z10) {
                this.f71077a.addIf(i10, z10);
                return this;
            }

            public b build() {
                return new b(this.f71077a.build());
            }

            public a remove(int i10) {
                this.f71077a.remove(i10);
                return this;
            }

            public a removeAll(int... iArr) {
                this.f71077a.removeAll(iArr);
                return this;
            }

            public a removeIf(int i10, boolean z10) {
                this.f71077a.removeIf(i10, z10);
                return this;
            }

            public a() {
                this.f71077a = new l.b();
            }

            public a addAll(b bVar) {
                this.f71077a.addAll(bVar.f71075a);
                return this;
            }

            public a(b bVar) {
                l.b bVar2 = new l.b();
                this.f71077a = bVar2;
                bVar2.addAll(bVar.f71075a);
            }
        }

        public a buildUpon() {
            return new a();
        }

        public boolean contains(int i10) {
            return this.f71075a.contains(i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f71075a.equals(((b) obj).f71075a);
            }
            return false;
        }

        public int get(int i10) {
            return this.f71075a.get(i10);
        }

        public int hashCode() {
            return this.f71075a.hashCode();
        }

        public int size() {
            return this.f71075a.size();
        }

        @Override // io.odeeo.internal.d.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i10 = 0; i10 < this.f71075a.size(); i10++) {
                arrayList.add(Integer.valueOf(this.f71075a.get(i10)));
            }
            bundle.putIntegerArrayList(a(0), arrayList);
            return bundle;
        }

        public b(io.odeeo.internal.s0.l lVar) {
            this.f71075a = lVar;
        }

        public static b a(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(a(0));
            if (integerArrayList == null) {
                return f71073b;
            }
            a aVar = new a();
            for (int i10 = 0; i10 < integerArrayList.size(); i10++) {
                aVar.add(integerArrayList.get(i10).intValue());
            }
            return aVar.build();
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }
    }

    @Deprecated
    public interface c {
        default void onAvailableCommandsChanged(b bVar) {
        }

        default void onEvents(l0 l0Var, d dVar) {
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

        default void onMediaItemTransition(@Nullable z zVar, int i10) {
        }

        default void onMediaMetadataChanged(a0 a0Var) {
        }

        default void onPlayWhenReadyChanged(boolean z10, int i10) {
        }

        default void onPlaybackParametersChanged(k0 k0Var) {
        }

        default void onPlaybackStateChanged(int i10) {
        }

        default void onPlaybackSuppressionReasonChanged(int i10) {
        }

        default void onPlayerError(i0 i0Var) {
        }

        default void onPlayerErrorChanged(@Nullable i0 i0Var) {
        }

        @Deprecated
        default void onPlayerStateChanged(boolean z10, int i10) {
        }

        default void onPlaylistMetadataChanged(a0 a0Var) {
        }

        @Deprecated
        default void onPositionDiscontinuity(int i10) {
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

        default void onTimelineChanged(y0 y0Var, int i10) {
        }

        default void onTrackSelectionParametersChanged(io.odeeo.internal.p0.j jVar) {
        }

        @Deprecated
        default void onTracksChanged(io.odeeo.internal.c0.l0 l0Var, io.odeeo.internal.p0.h hVar) {
        }

        default void onTracksInfoChanged(z0 z0Var) {
        }

        default void onPositionDiscontinuity(f fVar, f fVar2, int i10) {
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.s0.l f71078a;

        public d(io.odeeo.internal.s0.l lVar) {
            this.f71078a = lVar;
        }

        public boolean contains(int i10) {
            return this.f71078a.contains(i10);
        }

        public boolean containsAny(int... iArr) {
            return this.f71078a.containsAny(iArr);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof d) {
                return this.f71078a.equals(((d) obj).f71078a);
            }
            return false;
        }

        public int get(int i10) {
            return this.f71078a.get(i10);
        }

        public int hashCode() {
            return this.f71078a.hashCode();
        }

        public int size() {
            return this.f71078a.size();
        }
    }

    public interface e extends c {
        default void onAudioAttributesChanged(io.odeeo.internal.f.d dVar) {
        }

        default void onAudioSessionIdChanged(int i10) {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onAvailableCommandsChanged(b bVar) {
        }

        default void onCues(List<io.odeeo.internal.f0.a> list) {
        }

        default void onDeviceInfoChanged(m mVar) {
        }

        default void onDeviceVolumeChanged(int i10, boolean z10) {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onEvents(l0 l0Var, d dVar) {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onIsLoadingChanged(boolean z10) {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onIsPlayingChanged(boolean z10) {
        }

        @Override // io.odeeo.internal.d.l0.c
        @Deprecated
        /* bridge */ /* synthetic */ default void onLoadingChanged(boolean z10) {
            super.onLoadingChanged(z10);
        }

        @Override // io.odeeo.internal.d.l0.c
        /* bridge */ /* synthetic */ default void onMaxSeekToPreviousPositionChanged(long j10) {
            super.onMaxSeekToPreviousPositionChanged(j10);
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onMediaItemTransition(@Nullable z zVar, int i10) {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onMediaMetadataChanged(a0 a0Var) {
        }

        default void onMetadata(io.odeeo.internal.u.a aVar) {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onPlayWhenReadyChanged(boolean z10, int i10) {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onPlaybackParametersChanged(k0 k0Var) {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onPlaybackStateChanged(int i10) {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onPlaybackSuppressionReasonChanged(int i10) {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onPlayerError(i0 i0Var) {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onPlayerErrorChanged(@Nullable i0 i0Var) {
        }

        @Override // io.odeeo.internal.d.l0.c
        @Deprecated
        /* bridge */ /* synthetic */ default void onPlayerStateChanged(boolean z10, int i10) {
            super.onPlayerStateChanged(z10, i10);
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onPlaylistMetadataChanged(a0 a0Var) {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onPositionDiscontinuity(f fVar, f fVar2, int i10) {
        }

        default void onRenderedFirstFrame() {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onRepeatModeChanged(int i10) {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onSeekBackIncrementChanged(long j10) {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onSeekForwardIncrementChanged(long j10) {
        }

        @Override // io.odeeo.internal.d.l0.c
        @Deprecated
        /* bridge */ /* synthetic */ default void onSeekProcessed() {
            super.onSeekProcessed();
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onShuffleModeEnabledChanged(boolean z10) {
        }

        default void onSkipSilenceEnabledChanged(boolean z10) {
        }

        default void onSurfaceSizeChanged(int i10, int i11) {
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onTimelineChanged(y0 y0Var, int i10) {
        }

        @Override // io.odeeo.internal.d.l0.c
        /* bridge */ /* synthetic */ default void onTrackSelectionParametersChanged(io.odeeo.internal.p0.j jVar) {
            super.onTrackSelectionParametersChanged(jVar);
        }

        @Override // io.odeeo.internal.d.l0.c
        @Deprecated
        /* bridge */ /* synthetic */ default void onTracksChanged(io.odeeo.internal.c0.l0 l0Var, io.odeeo.internal.p0.h hVar) {
            super.onTracksChanged(l0Var, hVar);
        }

        @Override // io.odeeo.internal.d.l0.c
        default void onTracksInfoChanged(z0 z0Var) {
        }

        default void onVideoSizeChanged(io.odeeo.internal.t0.m mVar) {
        }

        default void onVolumeChanged(float f10) {
        }

        @Override // io.odeeo.internal.d.l0.c
        @Deprecated
        /* bridge */ /* synthetic */ default void onPositionDiscontinuity(int i10) {
            super.onPositionDiscontinuity(i10);
        }
    }

    public static final class f implements g {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final g.a<f> f71079k = new g.a() { // from class: za.i
            @Override // io.odeeo.internal.d.g.a
            public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
                return l0.f.a(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Object f71080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public final int f71081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f71082c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final z f71083d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final Object f71084e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f71085f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f71086g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f71087h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f71088i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f71089j;

        @Deprecated
        public f(@Nullable Object obj, int i10, @Nullable Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this(obj, i10, z.f71384h, obj2, i11, j10, j11, i12, i13);
        }

        public static f a(Bundle bundle) {
            return new f(null, bundle.getInt(a(0), -1), (z) io.odeeo.internal.s0.c.fromNullableBundle(z.f71385i, bundle.getBundle(a(1))), null, bundle.getInt(a(2), -1), bundle.getLong(a(3), -9223372036854775807L), bundle.getLong(a(4), -9223372036854775807L), bundle.getInt(a(5), -1), bundle.getInt(a(6), -1));
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || f.class != obj.getClass()) {
                return false;
            }
            f fVar = (f) obj;
            return this.f71082c == fVar.f71082c && this.f71085f == fVar.f71085f && this.f71086g == fVar.f71086g && this.f71087h == fVar.f71087h && this.f71088i == fVar.f71088i && this.f71089j == fVar.f71089j && io.odeeo.internal.v0.p.equal(this.f71080a, fVar.f71080a) && io.odeeo.internal.v0.p.equal(this.f71084e, fVar.f71084e) && io.odeeo.internal.v0.p.equal(this.f71083d, fVar.f71083d);
        }

        public int hashCode() {
            return io.odeeo.internal.v0.p.hashCode(this.f71080a, Integer.valueOf(this.f71082c), this.f71083d, this.f71084e, Integer.valueOf(this.f71085f), Long.valueOf(this.f71086g), Long.valueOf(this.f71087h), Integer.valueOf(this.f71088i), Integer.valueOf(this.f71089j));
        }

        @Override // io.odeeo.internal.d.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(a(0), this.f71082c);
            bundle.putBundle(a(1), io.odeeo.internal.s0.c.toNullableBundle(this.f71083d));
            bundle.putInt(a(2), this.f71085f);
            bundle.putLong(a(3), this.f71086g);
            bundle.putLong(a(4), this.f71087h);
            bundle.putInt(a(5), this.f71088i);
            bundle.putInt(a(6), this.f71089j);
            return bundle;
        }

        public f(@Nullable Object obj, int i10, @Nullable z zVar, @Nullable Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this.f71080a = obj;
            this.f71081b = i10;
            this.f71082c = i10;
            this.f71083d = zVar;
            this.f71084e = obj2;
            this.f71085f = i11;
            this.f71086g = j10;
            this.f71087h = j11;
            this.f71088i = i12;
            this.f71089j = i13;
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }
    }

    void addListener(e eVar);

    void addMediaItem(int i10, z zVar);

    void addMediaItem(z zVar);

    void addMediaItems(int i10, List<z> list);

    void addMediaItems(List<z> list);

    boolean canAdvertiseSession();

    void clearMediaItems();

    void clearVideoSurface();

    void clearVideoSurface(@Nullable Surface surface);

    void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    void clearVideoSurfaceView(@Nullable SurfaceView surfaceView);

    void clearVideoTextureView(@Nullable TextureView textureView);

    void decreaseDeviceVolume();

    Looper getApplicationLooper();

    io.odeeo.internal.f.d getAudioAttributes();

    b getAvailableCommands();

    @IntRange(from = 0, to = AndroidComposeViewAccessibilityDelegateCompat.SendRecurringAccessibilityEventsIntervalMillis)
    int getBufferedPercentage();

    long getBufferedPosition();

    long getContentBufferedPosition();

    long getContentDuration();

    long getContentPosition();

    int getCurrentAdGroupIndex();

    int getCurrentAdIndexInAdGroup();

    List<io.odeeo.internal.f0.a> getCurrentCues();

    long getCurrentLiveOffset();

    @Nullable
    Object getCurrentManifest();

    @Nullable
    z getCurrentMediaItem();

    int getCurrentMediaItemIndex();

    int getCurrentPeriodIndex();

    long getCurrentPosition();

    y0 getCurrentTimeline();

    @Deprecated
    io.odeeo.internal.c0.l0 getCurrentTrackGroups();

    @Deprecated
    io.odeeo.internal.p0.h getCurrentTrackSelections();

    z0 getCurrentTracksInfo();

    @Deprecated
    int getCurrentWindowIndex();

    m getDeviceInfo();

    @IntRange(from = 0)
    int getDeviceVolume();

    long getDuration();

    long getMaxSeekToPreviousPosition();

    z getMediaItemAt(int i10);

    int getMediaItemCount();

    a0 getMediaMetadata();

    int getNextMediaItemIndex();

    @Deprecated
    int getNextWindowIndex();

    boolean getPlayWhenReady();

    k0 getPlaybackParameters();

    int getPlaybackState();

    int getPlaybackSuppressionReason();

    @Nullable
    i0 getPlayerError();

    a0 getPlaylistMetadata();

    int getPreviousMediaItemIndex();

    @Deprecated
    int getPreviousWindowIndex();

    int getRepeatMode();

    long getSeekBackIncrement();

    long getSeekForwardIncrement();

    boolean getShuffleModeEnabled();

    long getTotalBufferedDuration();

    io.odeeo.internal.p0.j getTrackSelectionParameters();

    io.odeeo.internal.t0.m getVideoSize();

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

    void removeListener(e eVar);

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

    void setMediaItem(z zVar);

    void setMediaItem(z zVar, long j10);

    void setMediaItem(z zVar, boolean z10);

    void setMediaItems(List<z> list);

    void setMediaItems(List<z> list, int i10, long j10);

    void setMediaItems(List<z> list, boolean z10);

    void setPlayWhenReady(boolean z10);

    void setPlaybackParameters(k0 k0Var);

    void setPlaybackSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f10);

    void setPlaylistMetadata(a0 a0Var);

    void setRepeatMode(int i10);

    void setShuffleModeEnabled(boolean z10);

    void setTrackSelectionParameters(io.odeeo.internal.p0.j jVar);

    void setVideoSurface(@Nullable Surface surface);

    void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    void setVideoSurfaceView(@Nullable SurfaceView surfaceView);

    void setVideoTextureView(@Nullable TextureView textureView);

    void setVolume(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10);

    void stop();

    @Deprecated
    void stop(boolean z10);
}
