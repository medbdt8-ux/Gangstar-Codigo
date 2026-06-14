package io.odeeo.internal.e;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import io.odeeo.internal.c0.n;
import io.odeeo.internal.c0.q;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.d.a0;
import io.odeeo.internal.d.i0;
import io.odeeo.internal.d.k0;
import io.odeeo.internal.d.l0;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.d.z;
import io.odeeo.internal.d.z0;
import io.odeeo.internal.f.d;
import io.odeeo.internal.g.e;
import io.odeeo.internal.g.i;
import io.odeeo.internal.p0.h;
import io.odeeo.internal.s0.l;
import io.odeeo.internal.t0.m;
import io.odeeo.internal.v0.p;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public interface b {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f71573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final y0 f71574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f71575c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final t.a f71576d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f71577e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final y0 f71578f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f71579g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public final t.a f71580h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f71581i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f71582j;

        public a(long j10, y0 y0Var, int i10, @Nullable t.a aVar, long j11, y0 y0Var2, int i11, @Nullable t.a aVar2, long j12, long j13) {
            this.f71573a = j10;
            this.f71574b = y0Var;
            this.f71575c = i10;
            this.f71576d = aVar;
            this.f71577e = j11;
            this.f71578f = y0Var2;
            this.f71579g = i11;
            this.f71580h = aVar2;
            this.f71581i = j12;
            this.f71582j = j13;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f71573a == aVar.f71573a && this.f71575c == aVar.f71575c && this.f71577e == aVar.f71577e && this.f71579g == aVar.f71579g && this.f71581i == aVar.f71581i && this.f71582j == aVar.f71582j && p.equal(this.f71574b, aVar.f71574b) && p.equal(this.f71576d, aVar.f71576d) && p.equal(this.f71578f, aVar.f71578f) && p.equal(this.f71580h, aVar.f71580h);
        }

        public int hashCode() {
            return p.hashCode(Long.valueOf(this.f71573a), this.f71574b, Integer.valueOf(this.f71575c), this.f71576d, Long.valueOf(this.f71577e), this.f71578f, Integer.valueOf(this.f71579g), this.f71580h, Long.valueOf(this.f71581i), Long.valueOf(this.f71582j));
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.e.b$b, reason: collision with other inner class name */
    public static final class C0954b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l f71583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseArray<a> f71584b;

        public C0954b(l lVar, SparseArray<a> sparseArray) {
            this.f71583a = lVar;
            SparseArray<a> sparseArray2 = new SparseArray<>(lVar.size());
            for (int i10 = 0; i10 < lVar.size(); i10++) {
                int i11 = lVar.get(i10);
                sparseArray2.append(i11, (a) io.odeeo.internal.s0.a.checkNotNull(sparseArray.get(i11)));
            }
            this.f71584b = sparseArray2;
        }

        public boolean contains(int i10) {
            return this.f71583a.contains(i10);
        }

        public boolean containsAny(int... iArr) {
            return this.f71583a.containsAny(iArr);
        }

        public int get(int i10) {
            return this.f71583a.get(i10);
        }

        public a getEventTime(int i10) {
            return (a) io.odeeo.internal.s0.a.checkNotNull(this.f71584b.get(i10));
        }

        public int size() {
            return this.f71583a.size();
        }
    }

    default void onAudioAttributesChanged(a aVar, d dVar) {
    }

    default void onAudioCodecError(a aVar, Exception exc) {
    }

    @Deprecated
    default void onAudioDecoderInitialized(a aVar, String str, long j10) {
    }

    default void onAudioDecoderReleased(a aVar, String str) {
    }

    default void onAudioDisabled(a aVar, e eVar) {
    }

    default void onAudioEnabled(a aVar, e eVar) {
    }

    @Deprecated
    default void onAudioInputFormatChanged(a aVar, io.odeeo.internal.d.t tVar) {
    }

    default void onAudioPositionAdvancing(a aVar, long j10) {
    }

    default void onAudioSessionIdChanged(a aVar, int i10) {
    }

    default void onAudioSinkError(a aVar, Exception exc) {
    }

    default void onAudioUnderrun(a aVar, int i10, long j10, long j11) {
    }

    default void onAvailableCommandsChanged(a aVar, l0.b bVar) {
    }

    default void onBandwidthEstimate(a aVar, int i10, long j10, long j11) {
    }

    @Deprecated
    default void onDecoderDisabled(a aVar, int i10, e eVar) {
    }

    @Deprecated
    default void onDecoderEnabled(a aVar, int i10, e eVar) {
    }

    @Deprecated
    default void onDecoderInitialized(a aVar, int i10, String str, long j10) {
    }

    @Deprecated
    default void onDecoderInputFormatChanged(a aVar, int i10, io.odeeo.internal.d.t tVar) {
    }

    default void onDownstreamFormatChanged(a aVar, q qVar) {
    }

    default void onDrmKeysLoaded(a aVar) {
    }

    default void onDrmKeysRemoved(a aVar) {
    }

    default void onDrmKeysRestored(a aVar) {
    }

    @Deprecated
    default void onDrmSessionAcquired(a aVar) {
    }

    default void onDrmSessionManagerError(a aVar, Exception exc) {
    }

    default void onDrmSessionReleased(a aVar) {
    }

    default void onDroppedVideoFrames(a aVar, int i10, long j10) {
    }

    default void onEvents(l0 l0Var, C0954b c0954b) {
    }

    default void onIsLoadingChanged(a aVar, boolean z10) {
    }

    default void onIsPlayingChanged(a aVar, boolean z10) {
    }

    default void onLoadCanceled(a aVar, n nVar, q qVar) {
    }

    default void onLoadCompleted(a aVar, n nVar, q qVar) {
    }

    default void onLoadError(a aVar, n nVar, q qVar, IOException iOException, boolean z10) {
    }

    default void onLoadStarted(a aVar, n nVar, q qVar) {
    }

    @Deprecated
    default void onLoadingChanged(a aVar, boolean z10) {
    }

    default void onMaxSeekToPreviousPositionChanged(a aVar, long j10) {
    }

    default void onMediaItemTransition(a aVar, @Nullable z zVar, int i10) {
    }

    default void onMediaMetadataChanged(a aVar, a0 a0Var) {
    }

    default void onMetadata(a aVar, io.odeeo.internal.u.a aVar2) {
    }

    default void onPlayWhenReadyChanged(a aVar, boolean z10, int i10) {
    }

    default void onPlaybackParametersChanged(a aVar, k0 k0Var) {
    }

    default void onPlaybackStateChanged(a aVar, int i10) {
    }

    default void onPlaybackSuppressionReasonChanged(a aVar, int i10) {
    }

    default void onPlayerError(a aVar, i0 i0Var) {
    }

    default void onPlayerReleased(a aVar) {
    }

    @Deprecated
    default void onPlayerStateChanged(a aVar, boolean z10, int i10) {
    }

    default void onPlaylistMetadataChanged(a aVar, a0 a0Var) {
    }

    @Deprecated
    default void onPositionDiscontinuity(a aVar, int i10) {
    }

    default void onRenderedFirstFrame(a aVar, Object obj, long j10) {
    }

    default void onRepeatModeChanged(a aVar, int i10) {
    }

    default void onSeekBackIncrementChanged(a aVar, long j10) {
    }

    default void onSeekForwardIncrementChanged(a aVar, long j10) {
    }

    @Deprecated
    default void onSeekProcessed(a aVar) {
    }

    @Deprecated
    default void onSeekStarted(a aVar) {
    }

    default void onShuffleModeChanged(a aVar, boolean z10) {
    }

    default void onSkipSilenceEnabledChanged(a aVar, boolean z10) {
    }

    default void onSurfaceSizeChanged(a aVar, int i10, int i11) {
    }

    default void onTimelineChanged(a aVar, int i10) {
    }

    @Deprecated
    default void onTracksChanged(a aVar, io.odeeo.internal.c0.l0 l0Var, h hVar) {
    }

    default void onTracksInfoChanged(a aVar, z0 z0Var) {
    }

    default void onUpstreamDiscarded(a aVar, q qVar) {
    }

    default void onVideoCodecError(a aVar, Exception exc) {
    }

    @Deprecated
    default void onVideoDecoderInitialized(a aVar, String str, long j10) {
    }

    default void onVideoDecoderReleased(a aVar, String str) {
    }

    default void onVideoDisabled(a aVar, e eVar) {
    }

    default void onVideoEnabled(a aVar, e eVar) {
    }

    default void onVideoFrameProcessingOffset(a aVar, long j10, int i10) {
    }

    @Deprecated
    default void onVideoInputFormatChanged(a aVar, io.odeeo.internal.d.t tVar) {
    }

    @Deprecated
    default void onVideoSizeChanged(a aVar, int i10, int i11, int i12, float f10) {
    }

    default void onVolumeChanged(a aVar, float f10) {
    }

    default void onAudioDecoderInitialized(a aVar, String str, long j10, long j11) {
    }

    default void onAudioInputFormatChanged(a aVar, io.odeeo.internal.d.t tVar, @Nullable i iVar) {
    }

    default void onDrmSessionAcquired(a aVar, int i10) {
    }

    default void onPositionDiscontinuity(a aVar, l0.f fVar, l0.f fVar2, int i10) {
    }

    default void onVideoDecoderInitialized(a aVar, String str, long j10, long j11) {
    }

    default void onVideoInputFormatChanged(a aVar, io.odeeo.internal.d.t tVar, @Nullable i iVar) {
    }

    default void onVideoSizeChanged(a aVar, m mVar) {
    }
}
