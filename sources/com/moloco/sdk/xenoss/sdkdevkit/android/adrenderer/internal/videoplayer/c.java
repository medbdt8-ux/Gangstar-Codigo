package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import android.content.Context;
import android.os.Looper;
import android.view.InflateException;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Lifecycle;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a3;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.o;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.video.r;
import com.google.android.exoplayer2.x3;
import com.google.android.exoplayer2.z2;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.m;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.s;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@MainThread
public final class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f52495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f52496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f52497c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f52499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f52500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u f52501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f52502i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u f52503j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final m f52504k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u f52505l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final StyledPlayerView f52506m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f52507n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f52508o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Looper f52509p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public o f52510q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.b f52511r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f52512s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d f52513t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.d f52514u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f52515v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Job f52516w;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.SimplifiedExoPlayer$1", f = "SimplifiedExoPlayer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f52518b;

        public a(jc.c<? super a> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.a aVar, jc.c<? super kotlin.m> cVar) {
            return ((a) create(aVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            a aVar = c.this.new a(cVar);
            aVar.f52518b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f52517a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.a) this.f52518b).e()) {
                c.this.H();
            } else {
                Job job = c.this.f52516w;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
            }
            return kotlin.m.f77947a;
        }
    }

    public static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ o f52520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C0725c f52521b;

        public b(o oVar, C0725c c0725c) {
            this.f52520a = oVar;
            this.f52521b = c0725c;
        }

        public final void a(Throwable th) {
            this.f52520a.removeListener(this.f52521b);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return kotlin.m.f77947a;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.c$c, reason: collision with other inner class name */
    public static final class C0725c implements a3.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f52522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ o f52523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CancellableContinuation f52524c;

        public C0725c(int i10, o oVar, CancellableContinuation cancellableContinuation) {
            this.f52522a = i10;
            this.f52523b = oVar;
            this.f52524c = cancellableContinuation;
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            super.onAudioAttributesChanged(audioAttributes);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i10) {
            super.onAudioSessionIdChanged(i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(a3.b bVar) {
            super.onAvailableCommandsChanged(bVar);
        }

        @Override // com.google.android.exoplayer2.a3.d
        @Deprecated
        public /* bridge */ /* synthetic */ void onCues(List list) {
            super.onCues((List<z2.b>) list);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onDeviceInfoChanged(com.google.android.exoplayer2.m mVar) {
            super.onDeviceInfoChanged(mVar);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
            super.onDeviceVolumeChanged(i10, z10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onEvents(a3 a3Var, a3.c cVar) {
            super.onEvents(a3Var, cVar);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z10) {
            super.onIsLoadingChanged(z10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z10) {
            super.onIsPlayingChanged(z10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        @Deprecated
        public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z10) {
            super.onLoadingChanged(z10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
            super.onMaxSeekToPreviousPositionChanged(j10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onMediaItemTransition(@Nullable MediaItem mediaItem, int i10) {
            super.onMediaItemTransition(mediaItem, i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onMediaMetadataChanged(n2 n2Var) {
            super.onMediaMetadataChanged(n2Var);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onMetadata(Metadata metadata) {
            super.onMetadata(metadata);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z10, int i10) {
            super.onPlayWhenReadyChanged(z10, i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(z2 z2Var) {
            super.onPlaybackParametersChanged(z2Var);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public void onPlaybackStateChanged(int i10) {
            if (i10 == this.f52522a) {
                this.f52523b.removeListener(this);
                CancellableContinuation cancellableContinuation = this.f52524c;
                Result.a aVar = Result.f77513a;
                cancellableContinuation.resumeWith(Result.m8231constructorimpl(kotlin.m.f77947a));
            }
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
            super.onPlaybackSuppressionReasonChanged(i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onPlayerError(PlaybackException playbackException) {
            super.onPlayerError(playbackException);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onPlayerErrorChanged(@Nullable PlaybackException playbackException) {
            super.onPlayerErrorChanged(playbackException);
        }

        @Override // com.google.android.exoplayer2.a3.d
        @Deprecated
        public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z10, int i10) {
            super.onPlayerStateChanged(z10, i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(n2 n2Var) {
            super.onPlaylistMetadataChanged(n2Var);
        }

        @Override // com.google.android.exoplayer2.a3.d
        @Deprecated
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i10) {
            super.onPositionDiscontinuity(i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
            super.onRenderedFirstFrame();
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i10) {
            super.onRepeatModeChanged(i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j10) {
            super.onSeekBackIncrementChanged(j10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
            super.onSeekForwardIncrementChanged(j10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        @Deprecated
        public /* bridge */ /* synthetic */ void onSeekProcessed() {
            super.onSeekProcessed();
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z10) {
            super.onShuffleModeEnabledChanged(z10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
            super.onSkipSilenceEnabledChanged(z10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i10, int i11) {
            super.onSurfaceSizeChanged(i10, i11);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onTimelineChanged(s3 s3Var, int i10) {
            super.onTimelineChanged(s3Var, i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            super.onTrackSelectionParametersChanged(trackSelectionParameters);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onTracksChanged(x3 x3Var) {
            super.onTracksChanged(x3Var);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onVideoSizeChanged(r rVar) {
            super.onVideoSizeChanged(rVar);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onVolumeChanged(float f10) {
            super.onVolumeChanged(f10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onCues(z2.f fVar) {
            super.onCues(fVar);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(a3.e eVar, a3.e eVar2, int i10) {
            super.onPositionDiscontinuity(eVar, eVar2, i10);
        }
    }

    public static final class d implements a3.d {
        public d() {
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            super.onAudioAttributesChanged(audioAttributes);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i10) {
            super.onAudioSessionIdChanged(i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(a3.b bVar) {
            super.onAvailableCommandsChanged(bVar);
        }

        @Override // com.google.android.exoplayer2.a3.d
        @Deprecated
        public /* bridge */ /* synthetic */ void onCues(List list) {
            super.onCues((List<z2.b>) list);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onDeviceInfoChanged(com.google.android.exoplayer2.m mVar) {
            super.onDeviceInfoChanged(mVar);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
            super.onDeviceVolumeChanged(i10, z10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onEvents(a3 a3Var, a3.c cVar) {
            super.onEvents(a3Var, cVar);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z10) {
            super.onIsLoadingChanged(z10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public void onIsPlayingChanged(boolean z10) {
            super.onIsPlayingChanged(z10);
            o oVarL = c.this.l();
            long duration = oVarL != null ? oVarL.getDuration() : 0L;
            o oVarL2 = c.this.l();
            c.this.f52502i.setValue(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.a(z10, true, duration - (oVarL2 != null ? oVarL2.getCurrentPosition() : 0L) > 0));
        }

        @Override // com.google.android.exoplayer2.a3.d
        @Deprecated
        public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z10) {
            super.onLoadingChanged(z10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
            super.onMaxSeekToPreviousPositionChanged(j10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onMediaItemTransition(@Nullable MediaItem mediaItem, int i10) {
            super.onMediaItemTransition(mediaItem, i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onMediaMetadataChanged(n2 n2Var) {
            super.onMediaMetadataChanged(n2Var);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onMetadata(Metadata metadata) {
            super.onMetadata(metadata);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z10, int i10) {
            super.onPlayWhenReadyChanged(z10, i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(z2 z2Var) {
            super.onPlaybackParametersChanged(z2Var);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public void onPlaybackStateChanged(int i10) {
            super.onPlaybackStateChanged(i10);
            if (i10 == 4) {
                c cVar = c.this;
                o oVarL = c.this.l();
                cVar.b(new i.a(oVarL != null ? oVarL.getDuration() : 1L));
                c.this.A();
            }
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
            super.onPlaybackSuppressionReasonChanged(i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public void onPlayerError(PlaybackException error) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.b bVar;
            Intrinsics.checkNotNullParameter(error, "error");
            super.onPlayerError(error);
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.error$default(molocoLogger, c.this.f52498e, "Exoplayer error (streaming enabled = " + c.this.f52496b + ')', error, false, 8, null);
            if (c.this.f52496b && (bVar = c.this.f52511r) != null && bVar.a()) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i iVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i) c.this.f52500g.getValue();
                if ((iVar instanceof i.a) || (iVar instanceof i.c)) {
                    MolocoLogger.info$default(molocoLogger, c.this.f52498e, "Ignoring exoplayer streaming error as the user has viewed some of the ad already", null, false, 12, null);
                    return;
                } else {
                    if (!(iVar instanceof i.d) && !Intrinsics.areEqual(iVar, i.b.f52342a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    MolocoLogger.info$default(molocoLogger, c.this.f52498e, "Exoplayer streaming failed before any playback started, so report that as error", null, false, 12, null);
                }
            }
            c.this.f52504k.setValue(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l.f50045a);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onPlayerErrorChanged(@Nullable PlaybackException playbackException) {
            super.onPlayerErrorChanged(playbackException);
        }

        @Override // com.google.android.exoplayer2.a3.d
        @Deprecated
        public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z10, int i10) {
            super.onPlayerStateChanged(z10, i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(n2 n2Var) {
            super.onPlaylistMetadataChanged(n2Var);
        }

        @Override // com.google.android.exoplayer2.a3.d
        @Deprecated
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i10) {
            super.onPositionDiscontinuity(i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
            super.onRenderedFirstFrame();
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i10) {
            super.onRepeatModeChanged(i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j10) {
            super.onSeekBackIncrementChanged(j10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
            super.onSeekForwardIncrementChanged(j10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        @Deprecated
        public /* bridge */ /* synthetic */ void onSeekProcessed() {
            super.onSeekProcessed();
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z10) {
            super.onShuffleModeEnabledChanged(z10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
            super.onSkipSilenceEnabledChanged(z10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i10, int i11) {
            super.onSurfaceSizeChanged(i10, i11);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onTimelineChanged(s3 s3Var, int i10) {
            super.onTimelineChanged(s3Var, i10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            super.onTrackSelectionParametersChanged(trackSelectionParameters);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onTracksChanged(x3 x3Var) {
            super.onTracksChanged(x3Var);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onVideoSizeChanged(r rVar) {
            super.onVideoSizeChanged(rVar);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onVolumeChanged(float f10) {
            super.onVolumeChanged(f10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onCues(z2.f fVar) {
            super.onCues(fVar);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(a3.e eVar, a3.e eVar2, int i10) {
            super.onPositionDiscontinuity(eVar, eVar2, i10);
        }
    }

    public /* synthetic */ class e extends FunctionReferenceImpl implements oc.a {
        public e(Object obj) {
            super(0, obj, c.class, "initOrResumeExoPlayer", "initOrResumeExoPlayer()V", 0);
        }

        public final void a() {
            ((c) this.receiver).z();
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    public /* synthetic */ class f extends FunctionReferenceImpl implements oc.a {
        public f(Object obj) {
            super(0, obj, c.class, "disposeExoPlayer", "disposeExoPlayer()V", 0);
        }

        public final void a() {
            ((c) this.receiver).k();
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.SimplifiedExoPlayer$startPlaybackProgressJob$1", f = "SimplifiedExoPlayer.kt", i = {}, l = {328}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52526a;

        public g(jc.c<? super g> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((g) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return c.this.new g(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f52526a;
            if (i10 != 0 && i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            do {
                o oVarL = c.this.l();
                if (oVarL != null) {
                    c.this.b(new i.c(oVarL.getCurrentPosition(), oVarL.getDuration()));
                }
                this.f52526a = 1;
            } while (DelayKt.delay(500L, this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    public c(@NotNull Context context, boolean z10, @NotNull t mediaCacheRepository, @NotNull Lifecycle lifecycle) {
        StyledPlayerView styledPlayerView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mediaCacheRepository, "mediaCacheRepository");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.f52495a = context;
        this.f52496b = z10;
        this.f52497c = mediaCacheRepository;
        this.f52498e = "SimplifiedExoPlayer";
        this.f52499f = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(i.b.f52342a);
        this.f52500g = mVarMutableStateFlow;
        this.f52501h = mVarMutableStateFlow;
        m mVarMutableStateFlow2 = StateFlowKt.MutableStateFlow(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.a(false, false, false, 6, null));
        this.f52502i = mVarMutableStateFlow2;
        this.f52503j = mVarMutableStateFlow2;
        m mVarMutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this.f52504k = mVarMutableStateFlow3;
        this.f52505l = mVarMutableStateFlow3;
        try {
            styledPlayerView = new StyledPlayerView(context);
            styledPlayerView.setUseController(false);
        } catch (InflateException e10) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f52498e, "ExoPlayerView could not be instantiated.", e10, false, 8, null);
            this.f52504k.setValue(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l.f50046b);
            styledPlayerView = null;
        }
        this.f52506m = styledPlayerView;
        this.f52509p = Looper.getMainLooper();
        FlowKt.launchIn(FlowKt.onEach(isPlaying(), new a(null)), this.f52499f);
        this.f52513t = new d();
        this.f52514u = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.d(lifecycle, new e(this), new f(this));
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void n() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void x() {
    }

    public static /* synthetic */ void y() {
    }

    public final void A() {
        this.f52512s = false;
        this.f52515v = 0L;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    public boolean C() {
        return this.f52508o;
    }

    public final void H() {
        Job job = this.f52516w;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f52516w = BuildersKt__Builders_commonKt.launch$default(this.f52499f, null, null, new g(null), 3, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.f52499f, null, 1, null);
        this.f52514u.destroy();
        k();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    @NotNull
    public u isPlaying() {
        return this.f52503j;
    }

    @MainThread
    @org.jetbrains.annotations.Nullable
    public final o l() {
        return this.f52510q;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    @org.jetbrains.annotations.Nullable
    public String m() {
        return this.f52507n;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    @NotNull
    public u o() {
        return this.f52501h;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    @MainThread
    @org.jetbrains.annotations.Nullable
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public StyledPlayerView M() {
        return this.f52506m;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    public void pause() {
        this.f52512s = false;
        o oVar = this.f52510q;
        if (oVar != null) {
            oVar.pause();
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    public void play() {
        this.f52512s = true;
        o oVar = this.f52510q;
        if (oVar != null) {
            oVar.play();
        }
    }

    public final boolean s() {
        return this.f52512s;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    public void seekTo(long j10) {
        this.f52515v = j10;
        o oVar = this.f52510q;
        if (oVar != null) {
            oVar.seekTo(j10);
        }
    }

    public final void z() {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, this.f52498e, "Init exo player", null, false, 12, null);
        StyledPlayerView styledPlayerViewM = M();
        if (styledPlayerViewM == null) {
            return;
        }
        if (this.f52510q == null) {
            o oVarBuild = new o.c(this.f52495a).setLooper(this.f52509p).setPauseAtEndOfMediaItems(true).build();
            Intrinsics.checkNotNullExpressionValue(oVarBuild, "build(...)");
            styledPlayerViewM.setPlayer(oVarBuild);
            this.f52510q = oVarBuild;
            oVarBuild.setPlayWhenReady(false);
            oVarBuild.addListener(this.f52513t);
            b(oVarBuild);
            if (Intrinsics.areEqual(o().getValue(), i.b.f52342a)) {
                b(new i.d(oVarBuild.getDuration()));
            }
        }
        styledPlayerViewM.onResume();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    public void b(boolean z10) {
        this.f52508o = z10;
        o oVar = this.f52510q;
        if (oVar != null) {
            a(oVar, z10);
        }
    }

    public final void c(o oVar) {
        this.f52515v = oVar.getCurrentPosition();
    }

    public final void d(@org.jetbrains.annotations.Nullable o oVar) {
        this.f52510q = oVar;
    }

    public final void e(boolean z10) {
        this.f52512s = z10;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    @NotNull
    public u f() {
        return this.f52505l;
    }

    public final void k() {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, this.f52498e, "Disposing exo player", null, false, 12, null);
        StyledPlayerView styledPlayerViewM = M();
        if (styledPlayerViewM != null) {
            styledPlayerViewM.onPause();
            styledPlayerViewM.setPlayer(null);
        }
        o oVar = this.f52510q;
        long duration = oVar != null ? oVar.getDuration() : 0L;
        o oVar2 = this.f52510q;
        boolean z10 = duration - (oVar2 != null ? oVar2.getCurrentPosition() : 0L) > 0;
        o oVar3 = this.f52510q;
        if (oVar3 != null) {
            c(oVar3);
            oVar3.removeListener(this.f52513t);
            oVar3.release();
        }
        this.f52510q = null;
        this.f52502i.setValue(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.a(false, false, z10));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    public void a(@org.jetbrains.annotations.Nullable String str) {
        this.f52507n = str;
        o oVar = this.f52510q;
        if (oVar != null) {
            a(oVar, str);
        }
        A();
    }

    public final void b(o oVar) {
        a(oVar, C());
        a(oVar, m());
        oVar.seekTo(this.f52515v);
        if (this.f52512s) {
            oVar.play();
        } else {
            oVar.pause();
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i
    @org.jetbrains.annotations.Nullable
    public Object a(@NotNull jc.c<? super kotlin.m> cVar) {
        Object objA;
        o oVar = this.f52510q;
        return (oVar == null || (objA = a(oVar, 3, cVar)) != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) ? kotlin.m.f77947a : objA;
    }

    public final void b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i iVar) {
        this.f52500g.setValue(iVar);
    }

    public final boolean a(o oVar) {
        return oVar.getVolume() == 0.0f;
    }

    public final void a(o oVar, boolean z10) {
        oVar.setVolume(z10 ? 0.0f : 1.0f);
    }

    public final void a(o oVar, final String str) {
        if (str == null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, this.f52498e, "URI Source is empty", null, false, 12, null);
            return;
        }
        try {
            if (this.f52496b) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, this.f52498e, "Streaming is enabled", null, false, 12, null);
                com.google.android.exoplayer2.source.o oVar2 = new com.google.android.exoplayer2.source.o(new c.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.e
                    @Override // com.google.android.exoplayer2.upstream.c.a
                    public final com.google.android.exoplayer2.upstream.c createDataSource() {
                        return c.a(str, this);
                    }
                });
                MediaItem mediaItemFromUri = MediaItem.fromUri(str);
                Intrinsics.checkNotNullExpressionValue(mediaItemFromUri, "fromUri(...)");
                oVar.setMediaSource(oVar2.createMediaSource(mediaItemFromUri));
            } else {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, this.f52498e, "Streaming is disabled", null, false, 12, null);
                oVar.setMediaItem(MediaItem.fromUri(str));
            }
            oVar.prepare();
        } catch (Exception e10) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f52498e, "ExoPlayer setMediaItem exception", e10, false, 8, null);
            this.f52504k.setValue(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l.f50047c);
        }
    }

    public static final com.google.android.exoplayer2.upstream.c a(String str, c cVar) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.b bVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.b(str, cVar.f52497c);
        cVar.f52511r = bVar;
        return bVar;
    }

    public final Object a(o oVar, int i10, jc.c<? super kotlin.m> cVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
        cancellableContinuationImpl.initCancellability();
        C0725c c0725c = new C0725c(i10, oVar, cancellableContinuationImpl);
        oVar.addListener(c0725c);
        cancellableContinuationImpl.invokeOnCancellation(new b(oVar, c0725c));
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? result : kotlin.m.f77947a;
    }
}
