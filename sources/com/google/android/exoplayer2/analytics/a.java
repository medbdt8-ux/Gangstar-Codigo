package com.google.android.exoplayer2.analytics;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a3;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.m;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.h;
import com.google.android.exoplayer2.video.r;
import com.google.android.exoplayer2.x3;
import com.google.android.exoplayer2.z2;
import com.google.common.base.Objects;
import java.io.IOException;
import java.util.List;
import k2.e;
import k2.g;
import z2.f;

/* JADX INFO: loaded from: classes5.dex */
public interface a {

    /* JADX INFO: renamed from: com.google.android.exoplayer2.analytics.a$a, reason: collision with other inner class name */
    public static final class C0302a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f21359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final s3 f21360b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21361c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final w.b f21362d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f21363e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final s3 f21364f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f21365g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final w.b f21366h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f21367i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f21368j;

        public C0302a(long j10, s3 s3Var, int i10, @Nullable w.b bVar, long j11, s3 s3Var2, int i11, @Nullable w.b bVar2, long j12, long j13) {
            this.f21359a = j10;
            this.f21360b = s3Var;
            this.f21361c = i10;
            this.f21362d = bVar;
            this.f21363e = j11;
            this.f21364f = s3Var2;
            this.f21365g = i11;
            this.f21366h = bVar2;
            this.f21367i = j12;
            this.f21368j = j13;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0302a.class != obj.getClass()) {
                return false;
            }
            C0302a c0302a = (C0302a) obj;
            return this.f21359a == c0302a.f21359a && this.f21361c == c0302a.f21361c && this.f21363e == c0302a.f21363e && this.f21365g == c0302a.f21365g && this.f21367i == c0302a.f21367i && this.f21368j == c0302a.f21368j && Objects.equal(this.f21360b, c0302a.f21360b) && Objects.equal(this.f21362d, c0302a.f21362d) && Objects.equal(this.f21364f, c0302a.f21364f) && Objects.equal(this.f21366h, c0302a.f21366h);
        }

        public int hashCode() {
            return Objects.hashCode(Long.valueOf(this.f21359a), this.f21360b, Integer.valueOf(this.f21361c), this.f21362d, Long.valueOf(this.f21363e), this.f21364f, Integer.valueOf(this.f21365g), this.f21366h, Long.valueOf(this.f21367i), Long.valueOf(this.f21368j));
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f21369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray f21370b;

        public b(h hVar, SparseArray<C0302a> sparseArray) {
            this.f21369a = hVar;
            SparseArray sparseArray2 = new SparseArray(hVar.size());
            for (int i10 = 0; i10 < hVar.size(); i10++) {
                int i11 = hVar.get(i10);
                sparseArray2.append(i11, (C0302a) Assertions.checkNotNull(sparseArray.get(i11)));
            }
            this.f21370b = sparseArray2;
        }

        public boolean contains(int i10) {
            return this.f21369a.contains(i10);
        }

        public boolean containsAny(int... iArr) {
            return this.f21369a.containsAny(iArr);
        }

        public int get(int i10) {
            return this.f21369a.get(i10);
        }

        public C0302a getEventTime(int i10) {
            return (C0302a) Assertions.checkNotNull((C0302a) this.f21370b.get(i10));
        }

        public int size() {
            return this.f21369a.size();
        }
    }

    default void onAudioAttributesChanged(C0302a c0302a, AudioAttributes audioAttributes) {
    }

    default void onAudioCodecError(C0302a c0302a, Exception exc) {
    }

    @Deprecated
    default void onAudioDecoderInitialized(C0302a c0302a, String str, long j10) {
    }

    default void onAudioDecoderReleased(C0302a c0302a, String str) {
    }

    @Deprecated
    default void onAudioInputFormatChanged(C0302a c0302a, Format format) {
    }

    default void onAudioPositionAdvancing(C0302a c0302a, long j10) {
    }

    default void onAudioSessionIdChanged(C0302a c0302a, int i10) {
    }

    default void onAudioSinkError(C0302a c0302a, Exception exc) {
    }

    default void onAudioUnderrun(C0302a c0302a, int i10, long j10, long j11) {
    }

    default void onAvailableCommandsChanged(C0302a c0302a, a3.b bVar) {
    }

    default void onBandwidthEstimate(C0302a c0302a, int i10, long j10, long j11) {
    }

    @Deprecated
    default void onCues(C0302a c0302a, List<z2.b> list) {
    }

    @Deprecated
    default void onDecoderInitialized(C0302a c0302a, int i10, String str, long j10) {
    }

    @Deprecated
    default void onDecoderInputFormatChanged(C0302a c0302a, int i10, Format format) {
    }

    default void onDeviceInfoChanged(C0302a c0302a, m mVar) {
    }

    default void onDeviceVolumeChanged(C0302a c0302a, int i10, boolean z10) {
    }

    default void onDownstreamFormatChanged(C0302a c0302a, t tVar) {
    }

    default void onDrmKeysLoaded(C0302a c0302a) {
    }

    default void onDrmKeysRemoved(C0302a c0302a) {
    }

    default void onDrmKeysRestored(C0302a c0302a) {
    }

    @Deprecated
    default void onDrmSessionAcquired(C0302a c0302a) {
    }

    default void onDrmSessionManagerError(C0302a c0302a, Exception exc) {
    }

    default void onDrmSessionReleased(C0302a c0302a) {
    }

    default void onDroppedVideoFrames(C0302a c0302a, int i10, long j10) {
    }

    default void onEvents(a3 a3Var, b bVar) {
    }

    default void onIsLoadingChanged(C0302a c0302a, boolean z10) {
    }

    default void onIsPlayingChanged(C0302a c0302a, boolean z10) {
    }

    default void onLoadCanceled(C0302a c0302a, LoadEventInfo loadEventInfo, t tVar) {
    }

    default void onLoadCompleted(C0302a c0302a, LoadEventInfo loadEventInfo, t tVar) {
    }

    default void onLoadError(C0302a c0302a, LoadEventInfo loadEventInfo, t tVar, IOException iOException, boolean z10) {
    }

    default void onLoadStarted(C0302a c0302a, LoadEventInfo loadEventInfo, t tVar) {
    }

    @Deprecated
    default void onLoadingChanged(C0302a c0302a, boolean z10) {
    }

    default void onMaxSeekToPreviousPositionChanged(C0302a c0302a, long j10) {
    }

    default void onMediaItemTransition(C0302a c0302a, @Nullable MediaItem mediaItem, int i10) {
    }

    default void onMediaMetadataChanged(C0302a c0302a, n2 n2Var) {
    }

    default void onMetadata(C0302a c0302a, Metadata metadata) {
    }

    default void onPlayWhenReadyChanged(C0302a c0302a, boolean z10, int i10) {
    }

    default void onPlaybackParametersChanged(C0302a c0302a, z2 z2Var) {
    }

    default void onPlaybackStateChanged(C0302a c0302a, int i10) {
    }

    default void onPlaybackSuppressionReasonChanged(C0302a c0302a, int i10) {
    }

    default void onPlayerError(C0302a c0302a, PlaybackException playbackException) {
    }

    default void onPlayerErrorChanged(C0302a c0302a, @Nullable PlaybackException playbackException) {
    }

    default void onPlayerReleased(C0302a c0302a) {
    }

    @Deprecated
    default void onPlayerStateChanged(C0302a c0302a, boolean z10, int i10) {
    }

    default void onPlaylistMetadataChanged(C0302a c0302a, n2 n2Var) {
    }

    @Deprecated
    default void onPositionDiscontinuity(C0302a c0302a, int i10) {
    }

    default void onRenderedFirstFrame(C0302a c0302a, Object obj, long j10) {
    }

    default void onRepeatModeChanged(C0302a c0302a, int i10) {
    }

    default void onSeekBackIncrementChanged(C0302a c0302a, long j10) {
    }

    default void onSeekForwardIncrementChanged(C0302a c0302a, long j10) {
    }

    @Deprecated
    default void onSeekProcessed(C0302a c0302a) {
    }

    @Deprecated
    default void onSeekStarted(C0302a c0302a) {
    }

    default void onShuffleModeChanged(C0302a c0302a, boolean z10) {
    }

    default void onSkipSilenceEnabledChanged(C0302a c0302a, boolean z10) {
    }

    default void onSurfaceSizeChanged(C0302a c0302a, int i10, int i11) {
    }

    default void onTimelineChanged(C0302a c0302a, int i10) {
    }

    default void onTrackSelectionParametersChanged(C0302a c0302a, TrackSelectionParameters trackSelectionParameters) {
    }

    default void onTracksChanged(C0302a c0302a, x3 x3Var) {
    }

    default void onUpstreamDiscarded(C0302a c0302a, t tVar) {
    }

    default void onVideoCodecError(C0302a c0302a, Exception exc) {
    }

    @Deprecated
    default void onVideoDecoderInitialized(C0302a c0302a, String str, long j10) {
    }

    default void onVideoDecoderReleased(C0302a c0302a, String str) {
    }

    default void onVideoFrameProcessingOffset(C0302a c0302a, long j10, int i10) {
    }

    @Deprecated
    default void onVideoInputFormatChanged(C0302a c0302a, Format format) {
    }

    @Deprecated
    default void onVideoSizeChanged(C0302a c0302a, int i10, int i11, int i12, float f10) {
    }

    default void onVolumeChanged(C0302a c0302a, float f10) {
    }

    default void onAudioDecoderInitialized(C0302a c0302a, String str, long j10, long j11) {
    }

    default void onAudioInputFormatChanged(C0302a c0302a, Format format, @Nullable g gVar) {
    }

    default void onCues(C0302a c0302a, f fVar) {
    }

    default void onDrmSessionAcquired(C0302a c0302a, int i10) {
    }

    default void onPositionDiscontinuity(C0302a c0302a, a3.e eVar, a3.e eVar2, int i10) {
    }

    default void onVideoDecoderInitialized(C0302a c0302a, String str, long j10, long j11) {
    }

    default void onVideoInputFormatChanged(C0302a c0302a, Format format, @Nullable g gVar) {
    }

    default void onVideoSizeChanged(C0302a c0302a, r rVar) {
    }

    default void onAudioDisabled(C0302a c0302a, e eVar) {
    }

    default void onAudioEnabled(C0302a c0302a, e eVar) {
    }

    default void onVideoDisabled(C0302a c0302a, e eVar) {
    }

    default void onVideoEnabled(C0302a c0302a, e eVar) {
    }

    @Deprecated
    default void onDecoderDisabled(C0302a c0302a, int i10, e eVar) {
    }

    @Deprecated
    default void onDecoderEnabled(C0302a c0302a, int i10, e eVar) {
    }
}
