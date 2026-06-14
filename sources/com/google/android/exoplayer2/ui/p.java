package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a3;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.z0;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.ui.m0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.RepeatModeUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.x3;
import com.google.android.exoplayer2.z2;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class p extends FrameLayout {

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final float[] f24826y0;
    private final View A;
    private final View B;
    private final View C;
    private final TextView D;
    private final TextView E;
    private final m0 F;
    private final StringBuilder G;
    private final Formatter H;
    private final s3.b I;
    private final s3.d J;
    private final Runnable K;
    private final Drawable L;
    private final Drawable M;
    private final Drawable N;
    private final String O;
    private final String P;
    private final String Q;
    private final Drawable R;
    private final Drawable S;
    private final float T;
    private final float U;
    private final String V;
    private final String W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i0 f24827a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final Drawable f24828a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f24829b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final Drawable f24830b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f24831c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final String f24832c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final String f24833d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CopyOnWriteArrayList f24834e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final Drawable f24835e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RecyclerView f24836f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Drawable f24837f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h f24838g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final String f24839g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e f24840h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final String f24841h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final j f24842i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private a3 f24843i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f24844j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private d f24845j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final n0 f24846k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f24847k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow f24848l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f24849l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f24850m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f24851m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final View f24852n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f24853n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final View f24854o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f24855o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final View f24856p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f24857p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f24858q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f24859q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final View f24860r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f24861r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final TextView f24862s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private long[] f24863s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final TextView f24864t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean[] f24865t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ImageView f24866u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private long[] f24867u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ImageView f24868v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean[] f24869v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final View f24870w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private long f24871w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ImageView f24872x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f24873x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ImageView f24874y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ImageView f24875z;

    /* JADX INFO: Access modifiers changed from: private */
    final class b extends l {
        private b() {
            super();
        }

        private boolean d(TrackSelectionParameters trackSelectionParameters) {
            for (int i10 = 0; i10 < this.f24896i.size(); i10++) {
                if (trackSelectionParameters.f24313z.containsKey(((k) this.f24896i.get(i10)).f24893a.getMediaTrackGroup())) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolderAtZeroPosition$0(View view) {
            if (p.this.f24843i0 == null) {
                return;
            }
            ((a3) Util.castNonNull(p.this.f24843i0)).setTrackSelectionParameters(p.this.f24843i0.getTrackSelectionParameters().buildUpon().clearOverridesOfType(1).setTrackTypeDisabled(1, false).build());
            p.this.f24838g.setSubTextAtPosition(1, p.this.getResources().getString(R$string.f24592w));
            p.this.f24848l.dismiss();
        }

        @Override // com.google.android.exoplayer2.ui.p.l
        public void init(List<k> list) {
            this.f24896i = list;
            TrackSelectionParameters trackSelectionParameters = ((a3) Assertions.checkNotNull(p.this.f24843i0)).getTrackSelectionParameters();
            if (list.isEmpty()) {
                p.this.f24838g.setSubTextAtPosition(1, p.this.getResources().getString(R$string.f24593x));
                return;
            }
            if (!d(trackSelectionParameters)) {
                p.this.f24838g.setSubTextAtPosition(1, p.this.getResources().getString(R$string.f24592w));
                return;
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                k kVar = list.get(i10);
                if (kVar.isSelected()) {
                    p.this.f24838g.setSubTextAtPosition(1, kVar.f24895c);
                    return;
                }
            }
        }

        @Override // com.google.android.exoplayer2.ui.p.l
        public void onBindViewHolderAtZeroPosition(i iVar) {
            iVar.f24890g.setText(R$string.f24592w);
            iVar.f24891h.setVisibility(d(((a3) Assertions.checkNotNull(p.this.f24843i0)).getTrackSelectionParameters()) ? 4 : 0);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f24906a.lambda$onBindViewHolderAtZeroPosition$0(view);
                }
            });
        }

        @Override // com.google.android.exoplayer2.ui.p.l
        public void onTrackSelection(String str) {
            p.this.f24838g.setSubTextAtPosition(1, str);
        }
    }

    private final class c implements a3.d, m0.a, View.OnClickListener, PopupWindow.OnDismissListener {
        private c() {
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

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a3 a3Var = p.this.f24843i0;
            if (a3Var == null) {
                return;
            }
            p.this.f24827a.resetHideCallbacks();
            if (p.this.f24854o == view) {
                a3Var.seekToNext();
                return;
            }
            if (p.this.f24852n == view) {
                a3Var.seekToPrevious();
                return;
            }
            if (p.this.f24858q == view) {
                if (a3Var.getPlaybackState() != 4) {
                    a3Var.seekForward();
                    return;
                }
                return;
            }
            if (p.this.f24860r == view) {
                a3Var.seekBack();
                return;
            }
            if (p.this.f24856p == view) {
                p.this.V(a3Var);
                return;
            }
            if (p.this.f24866u == view) {
                a3Var.setRepeatMode(RepeatModeUtil.getNextRepeatMode(a3Var.getRepeatMode(), p.this.f24861r0));
                return;
            }
            if (p.this.f24868v == view) {
                a3Var.setShuffleModeEnabled(!a3Var.getShuffleModeEnabled());
                return;
            }
            if (p.this.A == view) {
                p.this.f24827a.removeHideCallbacks();
                p pVar = p.this;
                pVar.W(pVar.f24838g, p.this.A);
                return;
            }
            if (p.this.B == view) {
                p.this.f24827a.removeHideCallbacks();
                p pVar2 = p.this;
                pVar2.W(pVar2.f24840h, p.this.B);
            } else if (p.this.C == view) {
                p.this.f24827a.removeHideCallbacks();
                p pVar3 = p.this;
                pVar3.W(pVar3.f24844j, p.this.C);
            } else if (p.this.f24872x == view) {
                p.this.f24827a.removeHideCallbacks();
                p pVar4 = p.this;
                pVar4.W(pVar4.f24842i, p.this.f24872x);
            }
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

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (p.this.f24873x0) {
                p.this.f24827a.resetHideCallbacks();
            }
        }

        @Override // com.google.android.exoplayer2.a3.d
        public void onEvents(a3 a3Var, a3.c cVar) {
            if (cVar.containsAny(4, 5)) {
                p.this.q0();
            }
            if (cVar.containsAny(4, 5, 7)) {
                p.this.s0();
            }
            if (cVar.contains(8)) {
                p.this.t0();
            }
            if (cVar.contains(9)) {
                p.this.w0();
            }
            if (cVar.containsAny(8, 9, 11, 0, 16, 17, 13)) {
                p.this.p0();
            }
            if (cVar.containsAny(11, 0)) {
                p.this.x0();
            }
            if (cVar.contains(12)) {
                p.this.r0();
            }
            if (cVar.contains(2)) {
                p.this.y0();
            }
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
        public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i10) {
            super.onPlaybackStateChanged(i10);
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

        @Override // com.google.android.exoplayer2.ui.m0.a
        public void onScrubMove(m0 m0Var, long j10) {
            if (p.this.E != null) {
                p.this.E.setText(Util.getStringForTime(p.this.G, p.this.H, j10));
            }
        }

        @Override // com.google.android.exoplayer2.ui.m0.a
        public void onScrubStart(m0 m0Var, long j10) {
            p.this.f24855o0 = true;
            if (p.this.E != null) {
                p.this.E.setText(Util.getStringForTime(p.this.G, p.this.H, j10));
            }
            p.this.f24827a.removeHideCallbacks();
        }

        @Override // com.google.android.exoplayer2.ui.m0.a
        public void onScrubStop(m0 m0Var, long j10, boolean z10) {
            p.this.f24855o0 = false;
            if (!z10 && p.this.f24843i0 != null) {
                p pVar = p.this;
                pVar.i0(pVar.f24843i0, j10);
            }
            p.this.f24827a.resetHideCallbacks();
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
        public /* bridge */ /* synthetic */ void onVideoSizeChanged(com.google.android.exoplayer2.video.r rVar) {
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

    public interface d {
        void onFullScreenModeChanged(boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class e extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String[] f24878i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final float[] f24879j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f24880k;

        public e(String[] strArr, float[] fArr) {
            this.f24878i = strArr;
            this.f24879j = fArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolder$0(int i10, View view) {
            if (i10 != this.f24880k) {
                p.this.setPlaybackSpeed(this.f24879j[i10]);
            }
            p.this.f24848l.dismiss();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f24878i.length;
        }

        public String getSelectedText() {
            return this.f24878i[this.f24880k];
        }

        public void updateSelectedIndex(float f10) {
            int i10 = 0;
            float f11 = Float.MAX_VALUE;
            int i11 = 0;
            while (true) {
                float[] fArr = this.f24879j;
                if (i10 >= fArr.length) {
                    this.f24880k = i11;
                    return;
                }
                float fAbs = Math.abs(f10 - fArr[i10]);
                if (fAbs < f11) {
                    i11 = i10;
                    f11 = fAbs;
                }
                i10++;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(i iVar, final int i10) {
            String[] strArr = this.f24878i;
            if (i10 < strArr.length) {
                iVar.f24890g.setText(strArr[i10]);
            }
            if (i10 == this.f24880k) {
                iVar.itemView.setSelected(true);
                iVar.f24891h.setVisibility(0);
            } else {
                iVar.itemView.setSelected(false);
                iVar.f24891h.setVisibility(4);
            }
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f24907a.lambda$onBindViewHolder$0(i10, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public i onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new i(LayoutInflater.from(p.this.getContext()).inflate(R$layout.f24567h, viewGroup, false));
        }
    }

    public interface f {
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class g extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final TextView f24882g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final TextView f24883h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final ImageView f24884i;

        public g(View view) {
            super(view);
            if (Util.f25287a < 26) {
                view.setFocusable(true);
            }
            this.f24882g = (TextView) view.findViewById(R$id.f24552u);
            this.f24883h = (TextView) view.findViewById(R$id.P);
            this.f24884i = (ImageView) view.findViewById(R$id.f24551t);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f24909a.lambda$new$0(view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            p.this.f0(getAdapterPosition());
        }
    }

    private class h extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String[] f24886i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String[] f24887j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final Drawable[] f24888k;

        public h(String[] strArr, Drawable[] drawableArr) {
            this.f24886i = strArr;
            this.f24887j = new String[strArr.length];
            this.f24888k = drawableArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f24886i.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        public void setSubTextAtPosition(int i10, String str) {
            this.f24887j[i10] = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(g gVar, int i10) {
            gVar.f24882g.setText(this.f24886i[i10]);
            if (this.f24887j[i10] == null) {
                gVar.f24883h.setVisibility(8);
            } else {
                gVar.f24883h.setText(this.f24887j[i10]);
            }
            if (this.f24888k[i10] == null) {
                gVar.f24884i.setVisibility(8);
            } else {
                gVar.f24884i.setImageDrawable(this.f24888k[i10]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public g onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return p.this.new g(LayoutInflater.from(p.this.getContext()).inflate(R$layout.f24566g, viewGroup, false));
        }
    }

    private static class i extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final TextView f24890g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final View f24891h;

        public i(View view) {
            super(view);
            if (Util.f25287a < 26) {
                view.setFocusable(true);
            }
            this.f24890g = (TextView) view.findViewById(R$id.S);
            this.f24891h = view.findViewById(R$id.f24539h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class j extends l {
        private j() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolderAtZeroPosition$0(View view) {
            if (p.this.f24843i0 != null) {
                p.this.f24843i0.setTrackSelectionParameters(p.this.f24843i0.getTrackSelectionParameters().buildUpon().clearOverridesOfType(3).setIgnoredTextSelectionFlags(-3).build());
                p.this.f24848l.dismiss();
            }
        }

        @Override // com.google.android.exoplayer2.ui.p.l
        public void init(List<k> list) {
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 >= list.size()) {
                    break;
                }
                if (list.get(i10).isSelected()) {
                    z10 = true;
                    break;
                }
                i10++;
            }
            if (p.this.f24872x != null) {
                ImageView imageView = p.this.f24872x;
                p pVar = p.this;
                imageView.setImageDrawable(z10 ? pVar.f24828a0 : pVar.f24830b0);
                p.this.f24872x.setContentDescription(z10 ? p.this.f24832c0 : p.this.f24833d0);
            }
            this.f24896i = list;
        }

        @Override // com.google.android.exoplayer2.ui.p.l
        public void onBindViewHolderAtZeroPosition(i iVar) {
            boolean z10;
            iVar.f24890g.setText(R$string.f24593x);
            int i10 = 0;
            while (true) {
                if (i10 >= this.f24896i.size()) {
                    z10 = true;
                    break;
                } else {
                    if (((k) this.f24896i.get(i10)).isSelected()) {
                        z10 = false;
                        break;
                    }
                    i10++;
                }
            }
            iVar.f24891h.setVisibility(z10 ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f24910a.lambda$onBindViewHolderAtZeroPosition$0(view);
                }
            });
        }

        @Override // com.google.android.exoplayer2.ui.p.l
        public void onTrackSelection(String str) {
        }

        @Override // com.google.android.exoplayer2.ui.p.l, androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(i iVar, int i10) {
            super.onBindViewHolder(iVar, i10);
            if (i10 > 0) {
                iVar.f24891h.setVisibility(((k) this.f24896i.get(i10 + (-1))).isSelected() ? 0 : 4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x3.a f24893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24894b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f24895c;

        public k(x3 x3Var, int i10, int i11, String str) {
            this.f24893a = x3Var.getGroups().get(i10);
            this.f24894b = i11;
            this.f24895c = str;
        }

        public boolean isSelected() {
            return this.f24893a.isTrackSelected(this.f24894b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    abstract class l extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected List f24896i = new ArrayList();

        protected l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(a3 a3Var, z0 z0Var, k kVar, View view) {
            a3Var.setTrackSelectionParameters(a3Var.getTrackSelectionParameters().buildUpon().setOverrideForType(new com.google.android.exoplayer2.trackselection.w(z0Var, ImmutableList.of(Integer.valueOf(kVar.f24894b)))).setTrackTypeDisabled(kVar.f24893a.getType(), false).build());
            onTrackSelection(kVar.f24895c);
            p.this.f24848l.dismiss();
        }

        protected void clear() {
            this.f24896i = Collections.emptyList();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (this.f24896i.isEmpty()) {
                return 0;
            }
            return this.f24896i.size() + 1;
        }

        public abstract void init(List<k> list);

        protected abstract void onBindViewHolderAtZeroPosition(i iVar);

        protected abstract void onTrackSelection(String str);

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(i iVar, int i10) {
            final a3 a3Var = p.this.f24843i0;
            if (a3Var == null) {
                return;
            }
            if (i10 == 0) {
                onBindViewHolderAtZeroPosition(iVar);
                return;
            }
            final k kVar = (k) this.f24896i.get(i10 - 1);
            final z0 mediaTrackGroup = kVar.f24893a.getMediaTrackGroup();
            boolean z10 = a3Var.getTrackSelectionParameters().f24313z.get(mediaTrackGroup) != null && kVar.isSelected();
            iVar.f24890g.setText(kVar.f24895c);
            iVar.f24891h.setVisibility(z10 ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f24911a.b(a3Var, mediaTrackGroup, kVar, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public i onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new i(LayoutInflater.from(p.this.getContext()).inflate(R$layout.f24567h, viewGroup, false));
        }
    }

    public interface m {
        void onVisibilityChange(int i10);
    }

    static {
        ExoPlayerLibraryInfo.registerModule("goog.exo.ui");
        f24826y0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public p(Context context) {
        this(context, null);
    }

    private static boolean S(s3 s3Var, s3.d dVar) {
        if (s3Var.getWindowCount() > 100) {
            return false;
        }
        int windowCount = s3Var.getWindowCount();
        for (int i10 = 0; i10 < windowCount; i10++) {
            if (s3Var.getWindow(i10, dVar).f23575o == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    private void T(a3 a3Var) {
        a3Var.pause();
    }

    private void U(a3 a3Var) {
        int playbackState = a3Var.getPlaybackState();
        if (playbackState == 1) {
            a3Var.prepare();
        } else if (playbackState == 4) {
            h0(a3Var, a3Var.getCurrentMediaItemIndex(), -9223372036854775807L);
        }
        a3Var.play();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(a3 a3Var) {
        int playbackState = a3Var.getPlaybackState();
        if (playbackState == 1 || playbackState == 4 || !a3Var.getPlayWhenReady()) {
            U(a3Var);
        } else {
            T(a3Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(RecyclerView.Adapter adapter, View view) {
        this.f24836f.setAdapter(adapter);
        v0();
        this.f24873x0 = false;
        this.f24848l.dismiss();
        this.f24873x0 = true;
        this.f24848l.showAsDropDown(view, (getWidth() - this.f24848l.getWidth()) - this.f24850m, (-this.f24848l.getHeight()) - this.f24850m);
    }

    private ImmutableList X(x3 x3Var, int i10) {
        ImmutableList.a aVar = new ImmutableList.a();
        ImmutableList<x3.a> groups = x3Var.getGroups();
        for (int i11 = 0; i11 < groups.size(); i11++) {
            x3.a aVar2 = groups.get(i11);
            if (aVar2.getType() == i10) {
                for (int i12 = 0; i12 < aVar2.f25639a; i12++) {
                    if (aVar2.isTrackSupported(i12)) {
                        Format trackFormat = aVar2.getTrackFormat(i12);
                        if ((trackFormat.f21090e & 2) == 0) {
                            aVar.add((Object) new k(x3Var, i11, i12, this.f24846k.getTrackName(trackFormat)));
                        }
                    }
                }
            }
        }
        return aVar.build();
    }

    private static int Y(TypedArray typedArray, int i10) {
        return typedArray.getInt(R$styleable.Z, i10);
    }

    private void Z() {
        this.f24842i.clear();
        this.f24844j.clear();
        a3 a3Var = this.f24843i0;
        if (a3Var != null && a3Var.isCommandAvailable(30) && this.f24843i0.isCommandAvailable(29)) {
            x3 currentTracks = this.f24843i0.getCurrentTracks();
            this.f24844j.init(X(currentTracks, 1));
            if (this.f24827a.getShowButton(this.f24872x)) {
                this.f24842i.init(X(currentTracks, 3));
            } else {
                this.f24842i.init(ImmutableList.of());
            }
        }
    }

    private static void a0(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    private static boolean b0(int i10) {
        return i10 == 90 || i10 == 89 || i10 == 85 || i10 == 79 || i10 == 126 || i10 == 127 || i10 == 87 || i10 == 88;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(View view) {
        if (this.f24845j0 == null) {
            return;
        }
        boolean z10 = !this.f24847k0;
        this.f24847k0 = z10;
        n0(this.f24874y, z10);
        n0(this.f24875z, this.f24847k0);
        d dVar = this.f24845j0;
        if (dVar != null) {
            dVar.onFullScreenModeChanged(this.f24847k0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = i13 - i11;
        int i19 = i17 - i15;
        if (!(i12 - i10 == i16 - i14 && i18 == i19) && this.f24848l.isShowing()) {
            v0();
            this.f24848l.update(view, (getWidth() - this.f24848l.getWidth()) - this.f24850m, (-this.f24848l.getHeight()) - this.f24850m, -1, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(int i10) {
        if (i10 == 0) {
            W(this.f24840h, (View) Assertions.checkNotNull(this.A));
        } else if (i10 == 1) {
            W(this.f24844j, (View) Assertions.checkNotNull(this.A));
        } else {
            this.f24848l.dismiss();
        }
    }

    private void h0(a3 a3Var, int i10, long j10) {
        a3Var.seekTo(i10, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(a3 a3Var, long j10) {
        int currentMediaItemIndex;
        s3 currentTimeline = a3Var.getCurrentTimeline();
        if (this.f24853n0 && !currentTimeline.isEmpty()) {
            int windowCount = currentTimeline.getWindowCount();
            currentMediaItemIndex = 0;
            while (true) {
                long durationMs = currentTimeline.getWindow(currentMediaItemIndex, this.J).getDurationMs();
                if (j10 < durationMs) {
                    break;
                }
                if (currentMediaItemIndex == windowCount - 1) {
                    j10 = durationMs;
                    break;
                } else {
                    j10 -= durationMs;
                    currentMediaItemIndex++;
                }
            }
        } else {
            currentMediaItemIndex = a3Var.getCurrentMediaItemIndex();
        }
        h0(a3Var, currentMediaItemIndex, j10);
        s0();
    }

    private boolean j0() {
        a3 a3Var = this.f24843i0;
        return (a3Var == null || a3Var.getPlaybackState() == 4 || this.f24843i0.getPlaybackState() == 1 || !this.f24843i0.getPlayWhenReady()) ? false : true;
    }

    private void l0(boolean z10, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z10);
        view.setAlpha(z10 ? this.T : this.U);
    }

    private void m0() {
        a3 a3Var = this.f24843i0;
        int seekForwardIncrement = (int) ((a3Var != null ? a3Var.getSeekForwardIncrement() : 15000L) / 1000);
        TextView textView = this.f24862s;
        if (textView != null) {
            textView.setText(String.valueOf(seekForwardIncrement));
        }
        View view = this.f24858q;
        if (view != null) {
            view.setContentDescription(this.f24829b.getQuantityString(R$plurals.f24568a, seekForwardIncrement, Integer.valueOf(seekForwardIncrement)));
        }
    }

    private void n0(ImageView imageView, boolean z10) {
        if (imageView == null) {
            return;
        }
        if (z10) {
            imageView.setImageDrawable(this.f24835e0);
            imageView.setContentDescription(this.f24839g0);
        } else {
            imageView.setImageDrawable(this.f24837f0);
            imageView.setContentDescription(this.f24841h0);
        }
    }

    private static void o0(View view, boolean z10) {
        if (view == null) {
            return;
        }
        if (z10) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0() {
        boolean zIsCommandAvailable;
        boolean zIsCommandAvailable2;
        boolean zIsCommandAvailable3;
        boolean zIsCommandAvailable4;
        boolean zIsCommandAvailable5;
        if (isVisible() && this.f24849l0) {
            a3 a3Var = this.f24843i0;
            if (a3Var != null) {
                zIsCommandAvailable = a3Var.isCommandAvailable(5);
                zIsCommandAvailable3 = a3Var.isCommandAvailable(7);
                zIsCommandAvailable4 = a3Var.isCommandAvailable(11);
                zIsCommandAvailable5 = a3Var.isCommandAvailable(12);
                zIsCommandAvailable2 = a3Var.isCommandAvailable(9);
            } else {
                zIsCommandAvailable = false;
                zIsCommandAvailable2 = false;
                zIsCommandAvailable3 = false;
                zIsCommandAvailable4 = false;
                zIsCommandAvailable5 = false;
            }
            if (zIsCommandAvailable4) {
                u0();
            }
            if (zIsCommandAvailable5) {
                m0();
            }
            l0(zIsCommandAvailable3, this.f24852n);
            l0(zIsCommandAvailable4, this.f24860r);
            l0(zIsCommandAvailable5, this.f24858q);
            l0(zIsCommandAvailable2, this.f24854o);
            m0 m0Var = this.F;
            if (m0Var != null) {
                m0Var.setEnabled(zIsCommandAvailable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0() {
        if (isVisible() && this.f24849l0 && this.f24856p != null) {
            if (j0()) {
                ((ImageView) this.f24856p).setImageDrawable(this.f24829b.getDrawable(R$drawable.f24521j));
                this.f24856p.setContentDescription(this.f24829b.getString(R$string.f24575f));
            } else {
                ((ImageView) this.f24856p).setImageDrawable(this.f24829b.getDrawable(R$drawable.f24522k));
                this.f24856p.setContentDescription(this.f24829b.getString(R$string.f24576g));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0() {
        a3 a3Var = this.f24843i0;
        if (a3Var == null) {
            return;
        }
        this.f24840h.updateSelectedIndex(a3Var.getPlaybackParameters().f25656a);
        this.f24838g.setSubTextAtPosition(0, this.f24840h.getSelectedText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0() {
        long contentPosition;
        long contentBufferedPosition;
        if (isVisible() && this.f24849l0) {
            a3 a3Var = this.f24843i0;
            if (a3Var != null) {
                contentPosition = this.f24871w0 + a3Var.getContentPosition();
                contentBufferedPosition = this.f24871w0 + a3Var.getContentBufferedPosition();
            } else {
                contentPosition = 0;
                contentBufferedPosition = 0;
            }
            TextView textView = this.E;
            if (textView != null && !this.f24855o0) {
                textView.setText(Util.getStringForTime(this.G, this.H, contentPosition));
            }
            m0 m0Var = this.F;
            if (m0Var != null) {
                m0Var.setPosition(contentPosition);
                this.F.setBufferedPosition(contentBufferedPosition);
            }
            removeCallbacks(this.K);
            int playbackState = a3Var == null ? 1 : a3Var.getPlaybackState();
            if (a3Var == null || !a3Var.isPlaying()) {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(this.K, 1000L);
                return;
            }
            m0 m0Var2 = this.F;
            long jMin = Math.min(m0Var2 != null ? m0Var2.getPreferredUpdateDelay() : 1000L, 1000 - (contentPosition % 1000));
            float f10 = a3Var.getPlaybackParameters().f25656a;
            postDelayed(this.K, Util.constrainValue(f10 > 0.0f ? (long) (jMin / f10) : 1000L, this.f24859q0, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f10) {
        a3 a3Var = this.f24843i0;
        if (a3Var == null) {
            return;
        }
        a3Var.setPlaybackParameters(a3Var.getPlaybackParameters().withSpeed(f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0() {
        ImageView imageView;
        if (isVisible() && this.f24849l0 && (imageView = this.f24866u) != null) {
            if (this.f24861r0 == 0) {
                l0(false, imageView);
                return;
            }
            a3 a3Var = this.f24843i0;
            if (a3Var == null) {
                l0(false, imageView);
                this.f24866u.setImageDrawable(this.L);
                this.f24866u.setContentDescription(this.O);
                return;
            }
            l0(true, imageView);
            int repeatMode = a3Var.getRepeatMode();
            if (repeatMode == 0) {
                this.f24866u.setImageDrawable(this.L);
                this.f24866u.setContentDescription(this.O);
            } else if (repeatMode == 1) {
                this.f24866u.setImageDrawable(this.M);
                this.f24866u.setContentDescription(this.P);
            } else {
                if (repeatMode != 2) {
                    return;
                }
                this.f24866u.setImageDrawable(this.N);
                this.f24866u.setContentDescription(this.Q);
            }
        }
    }

    private void u0() {
        a3 a3Var = this.f24843i0;
        int seekBackIncrement = (int) ((a3Var != null ? a3Var.getSeekBackIncrement() : 5000L) / 1000);
        TextView textView = this.f24864t;
        if (textView != null) {
            textView.setText(String.valueOf(seekBackIncrement));
        }
        View view = this.f24860r;
        if (view != null) {
            view.setContentDescription(this.f24829b.getQuantityString(R$plurals.f24569b, seekBackIncrement, Integer.valueOf(seekBackIncrement)));
        }
    }

    private void v0() {
        this.f24836f.measure(0, 0);
        this.f24848l.setWidth(Math.min(this.f24836f.getMeasuredWidth(), getWidth() - (this.f24850m * 2)));
        this.f24848l.setHeight(Math.min(getHeight() - (this.f24850m * 2), this.f24836f.getMeasuredHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0() {
        ImageView imageView;
        if (isVisible() && this.f24849l0 && (imageView = this.f24868v) != null) {
            a3 a3Var = this.f24843i0;
            if (!this.f24827a.getShowButton(imageView)) {
                l0(false, this.f24868v);
                return;
            }
            if (a3Var == null) {
                l0(false, this.f24868v);
                this.f24868v.setImageDrawable(this.S);
                this.f24868v.setContentDescription(this.W);
            } else {
                l0(true, this.f24868v);
                this.f24868v.setImageDrawable(a3Var.getShuffleModeEnabled() ? this.R : this.S);
                this.f24868v.setContentDescription(a3Var.getShuffleModeEnabled() ? this.V : this.W);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void x0() {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.p.x0():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0() {
        Z();
        l0(this.f24842i.getItemCount() > 0, this.f24872x);
    }

    @Deprecated
    public void addVisibilityListener(m mVar) {
        Assertions.checkNotNull(mVar);
        this.f24834e.add(mVar);
    }

    void c0() {
        Iterator it = this.f24834e.iterator();
        while (it.hasNext()) {
            ((m) it.next()).onVisibilityChange(getVisibility());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return dispatchMediaKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public boolean dispatchMediaKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        a3 a3Var = this.f24843i0;
        if (a3Var == null || !b0(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (a3Var.getPlaybackState() == 4) {
                return true;
            }
            a3Var.seekForward();
            return true;
        }
        if (keyCode == 89) {
            a3Var.seekBack();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            V(a3Var);
            return true;
        }
        if (keyCode == 87) {
            a3Var.seekToNext();
            return true;
        }
        if (keyCode == 88) {
            a3Var.seekToPrevious();
            return true;
        }
        if (keyCode == 126) {
            U(a3Var);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        T(a3Var);
        return true;
    }

    void g0() {
        View view = this.f24856p;
        if (view != null) {
            view.requestFocus();
        }
    }

    @Nullable
    public a3 getPlayer() {
        return this.f24843i0;
    }

    public int getRepeatToggleModes() {
        return this.f24861r0;
    }

    public boolean getShowShuffleButton() {
        return this.f24827a.getShowButton(this.f24868v);
    }

    public boolean getShowSubtitleButton() {
        return this.f24827a.getShowButton(this.f24872x);
    }

    public int getShowTimeoutMs() {
        return this.f24857p0;
    }

    public boolean getShowVrButton() {
        return this.f24827a.getShowButton(this.f24870w);
    }

    public void hide() {
        this.f24827a.hide();
    }

    public void hideImmediately() {
        this.f24827a.hideImmediately();
    }

    public boolean isAnimationEnabled() {
        return this.f24827a.isAnimationEnabled();
    }

    public boolean isFullyVisible() {
        return this.f24827a.isFullyVisible();
    }

    public boolean isVisible() {
        return getVisibility() == 0;
    }

    void k0() {
        q0();
        p0();
        t0();
        w0();
        y0();
        r0();
        x0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f24827a.onAttachedToWindow();
        this.f24849l0 = true;
        if (isFullyVisible()) {
            this.f24827a.resetHideCallbacks();
        }
        k0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f24827a.onDetachedFromWindow();
        this.f24849l0 = false;
        removeCallbacks(this.K);
        this.f24827a.removeHideCallbacks();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f24827a.onLayout(z10, i10, i11, i12, i13);
    }

    @Deprecated
    public void removeVisibilityListener(m mVar) {
        this.f24834e.remove(mVar);
    }

    public void setAnimationEnabled(boolean z10) {
        this.f24827a.setAnimationEnabled(z10);
    }

    public void setExtraAdGroupMarkers(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        if (jArr == null) {
            this.f24867u0 = new long[0];
            this.f24869v0 = new boolean[0];
        } else {
            boolean[] zArr2 = (boolean[]) Assertions.checkNotNull(zArr);
            Assertions.checkArgument(jArr.length == zArr2.length);
            this.f24867u0 = jArr;
            this.f24869v0 = zArr2;
        }
        x0();
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(@Nullable d dVar) {
        this.f24845j0 = dVar;
        o0(this.f24874y, dVar != null);
        o0(this.f24875z, dVar != null);
    }

    public void setPlayer(@Nullable a3 a3Var) {
        Assertions.checkState(Looper.myLooper() == Looper.getMainLooper());
        Assertions.checkArgument(a3Var == null || a3Var.getApplicationLooper() == Looper.getMainLooper());
        a3 a3Var2 = this.f24843i0;
        if (a3Var2 == a3Var) {
            return;
        }
        if (a3Var2 != null) {
            a3Var2.removeListener(this.f24831c);
        }
        this.f24843i0 = a3Var;
        if (a3Var != null) {
            a3Var.addListener(this.f24831c);
        }
        k0();
    }

    public void setProgressUpdateListener(@Nullable f fVar) {
    }

    public void setRepeatToggleModes(int i10) {
        this.f24861r0 = i10;
        a3 a3Var = this.f24843i0;
        if (a3Var != null) {
            int repeatMode = a3Var.getRepeatMode();
            if (i10 == 0 && repeatMode != 0) {
                this.f24843i0.setRepeatMode(0);
            } else if (i10 == 1 && repeatMode == 2) {
                this.f24843i0.setRepeatMode(1);
            } else if (i10 == 2 && repeatMode == 1) {
                this.f24843i0.setRepeatMode(2);
            }
        }
        this.f24827a.setShowButton(this.f24866u, i10 != 0);
        t0();
    }

    public void setShowFastForwardButton(boolean z10) {
        this.f24827a.setShowButton(this.f24858q, z10);
        p0();
    }

    public void setShowMultiWindowTimeBar(boolean z10) {
        this.f24851m0 = z10;
        x0();
    }

    public void setShowNextButton(boolean z10) {
        this.f24827a.setShowButton(this.f24854o, z10);
        p0();
    }

    public void setShowPreviousButton(boolean z10) {
        this.f24827a.setShowButton(this.f24852n, z10);
        p0();
    }

    public void setShowRewindButton(boolean z10) {
        this.f24827a.setShowButton(this.f24860r, z10);
        p0();
    }

    public void setShowShuffleButton(boolean z10) {
        this.f24827a.setShowButton(this.f24868v, z10);
        w0();
    }

    public void setShowSubtitleButton(boolean z10) {
        this.f24827a.setShowButton(this.f24872x, z10);
    }

    public void setShowTimeoutMs(int i10) {
        this.f24857p0 = i10;
        if (isFullyVisible()) {
            this.f24827a.resetHideCallbacks();
        }
    }

    public void setShowVrButton(boolean z10) {
        this.f24827a.setShowButton(this.f24870w, z10);
    }

    public void setTimeBarMinUpdateInterval(int i10) {
        this.f24859q0 = Util.constrainValue(i10, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        View view = this.f24870w;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            l0(onClickListener != null, this.f24870w);
        }
    }

    public void show() {
        this.f24827a.show();
    }

    public p(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public p(Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, attributeSet);
    }

    public p(Context context, @Nullable AttributeSet attributeSet, int i10, @Nullable AttributeSet attributeSet2) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        ImageView imageView;
        c cVar;
        boolean z18;
        boolean z19;
        TextView textView;
        boolean z20;
        super(context, attributeSet, i10);
        int resourceId = R$layout.f24563d;
        this.f24857p0 = 5000;
        this.f24861r0 = 0;
        this.f24859q0 = 200;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R$styleable.W, i10, 0);
            try {
                resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.Y, resourceId);
                this.f24857p0 = typedArrayObtainStyledAttributes.getInt(R$styleable.f24610g0, this.f24857p0);
                this.f24861r0 = Y(typedArrayObtainStyledAttributes, this.f24861r0);
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f24604d0, true);
                boolean z22 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f24598a0, true);
                boolean z23 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f24602c0, true);
                boolean z24 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f24600b0, true);
                boolean z25 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f24606e0, false);
                boolean z26 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f24608f0, false);
                boolean z27 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f24612h0, false);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(R$styleable.f24614i0, this.f24859q0));
                boolean z28 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.X, true);
                typedArrayObtainStyledAttributes.recycle();
                z11 = z25;
                z12 = z26;
                z14 = z21;
                z15 = z22;
                z16 = z23;
                z13 = z28;
                z17 = z24;
                z10 = z27;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = true;
            z14 = true;
            z15 = true;
            z16 = true;
            z17 = true;
        }
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        c cVar2 = new c();
        this.f24831c = cVar2;
        this.f24834e = new CopyOnWriteArrayList();
        this.I = new s3.b();
        this.J = new s3.d();
        StringBuilder sb2 = new StringBuilder();
        this.G = sb2;
        this.H = new Formatter(sb2, Locale.getDefault());
        this.f24863s0 = new long[0];
        this.f24865t0 = new boolean[0];
        this.f24867u0 = new long[0];
        this.f24869v0 = new boolean[0];
        this.K = new Runnable() { // from class: com.google.android.exoplayer2.ui.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f24822a.s0();
            }
        };
        this.D = (TextView) findViewById(R$id.f24544m);
        this.E = (TextView) findViewById(R$id.F);
        ImageView imageView2 = (ImageView) findViewById(R$id.Q);
        this.f24872x = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(cVar2);
        }
        ImageView imageView3 = (ImageView) findViewById(R$id.f24550s);
        this.f24874y = imageView3;
        a0(imageView3, new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f24823a.d0(view);
            }
        });
        ImageView imageView4 = (ImageView) findViewById(R$id.f24554w);
        this.f24875z = imageView4;
        a0(imageView4, new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f24823a.d0(view);
            }
        });
        View viewFindViewById = findViewById(R$id.M);
        this.A = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(cVar2);
        }
        View viewFindViewById2 = findViewById(R$id.E);
        this.B = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(cVar2);
        }
        View viewFindViewById3 = findViewById(R$id.f24534c);
        this.C = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(cVar2);
        }
        m0 m0Var = (m0) findViewById(R$id.H);
        View viewFindViewById4 = findViewById(R$id.I);
        if (m0Var != null) {
            this.F = m0Var;
            imageView = imageView2;
            cVar = cVar2;
            z18 = z13;
            z19 = z10;
            textView = null;
        } else if (viewFindViewById4 != null) {
            imageView = imageView2;
            textView = null;
            cVar = cVar2;
            z18 = z13;
            z19 = z10;
            com.google.android.exoplayer2.ui.g gVar = new com.google.android.exoplayer2.ui.g(context, null, 0, attributeSet2, R$style.f24596a);
            gVar.setId(R$id.H);
            gVar.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
            viewGroup.removeView(viewFindViewById4);
            viewGroup.addView(gVar, iIndexOfChild);
            this.F = gVar;
        } else {
            imageView = imageView2;
            cVar = cVar2;
            z18 = z13;
            z19 = z10;
            textView = null;
            this.F = null;
        }
        m0 m0Var2 = this.F;
        if (m0Var2 != null) {
            m0Var2.addListener(cVar);
        }
        View viewFindViewById5 = findViewById(R$id.D);
        this.f24856p = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(cVar);
        }
        View viewFindViewById6 = findViewById(R$id.G);
        this.f24852n = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(cVar);
        }
        View viewFindViewById7 = findViewById(R$id.f24555x);
        this.f24854o = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(cVar);
        }
        Typeface font = ResourcesCompat.getFont(context, R$font.f24531a);
        View viewFindViewById8 = findViewById(R$id.K);
        TextView textView2 = viewFindViewById8 == null ? (TextView) findViewById(R$id.L) : textView;
        this.f24864t = textView2;
        if (textView2 != null) {
            textView2.setTypeface(font);
        }
        viewFindViewById8 = viewFindViewById8 == null ? textView2 : viewFindViewById8;
        this.f24860r = viewFindViewById8;
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(cVar);
        }
        View viewFindViewById9 = findViewById(R$id.f24548q);
        TextView textView3 = viewFindViewById9 == null ? (TextView) findViewById(R$id.f24549r) : null;
        this.f24862s = textView3;
        if (textView3 != null) {
            textView3.setTypeface(font);
        }
        viewFindViewById9 = viewFindViewById9 == null ? textView3 : viewFindViewById9;
        this.f24858q = viewFindViewById9;
        if (viewFindViewById9 != null) {
            viewFindViewById9.setOnClickListener(cVar);
        }
        ImageView imageView5 = (ImageView) findViewById(R$id.J);
        this.f24866u = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(cVar);
        }
        ImageView imageView6 = (ImageView) findViewById(R$id.N);
        this.f24868v = imageView6;
        if (imageView6 != null) {
            imageView6.setOnClickListener(cVar);
        }
        Resources resources = context.getResources();
        this.f24829b = resources;
        this.T = resources.getInteger(R$integer.f24559b) / 100.0f;
        this.U = resources.getInteger(R$integer.f24558a) / 100.0f;
        View viewFindViewById10 = findViewById(R$id.U);
        this.f24870w = viewFindViewById10;
        boolean z29 = z19;
        if (viewFindViewById10 != null) {
            l0(false, viewFindViewById10);
        }
        i0 i0Var = new i0(this);
        this.f24827a = i0Var;
        i0Var.setAnimationEnabled(z18);
        boolean z30 = z12;
        h hVar = new h(new String[]{resources.getString(R$string.f24577h), resources.getString(R$string.f24594y)}, new Drawable[]{resources.getDrawable(R$drawable.f24528q), resources.getDrawable(R$drawable.f24518g)});
        this.f24838g = hVar;
        this.f24850m = resources.getDimensionPixelSize(R$dimen.f24508a);
        boolean z31 = z11;
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(R$layout.f24565f, (ViewGroup) null);
        this.f24836f = recyclerView;
        recyclerView.setAdapter(hVar);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
        this.f24848l = popupWindow;
        if (Util.f25287a < 23) {
            z20 = false;
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            z20 = false;
        }
        popupWindow.setOnDismissListener(cVar);
        this.f24873x0 = true;
        this.f24846k = new com.google.android.exoplayer2.ui.h(getResources());
        this.f24828a0 = resources.getDrawable(R$drawable.f24530s);
        this.f24830b0 = resources.getDrawable(R$drawable.f24529r);
        this.f24832c0 = resources.getString(R$string.f24571b);
        this.f24833d0 = resources.getString(R$string.f24570a);
        this.f24842i = new j();
        this.f24844j = new b();
        this.f24840h = new e(resources.getStringArray(R$array.f24506a), f24826y0);
        this.f24835e0 = resources.getDrawable(R$drawable.f24520i);
        this.f24837f0 = resources.getDrawable(R$drawable.f24519h);
        this.L = resources.getDrawable(R$drawable.f24524m);
        this.M = resources.getDrawable(R$drawable.f24525n);
        this.N = resources.getDrawable(R$drawable.f24523l);
        this.R = resources.getDrawable(R$drawable.f24527p);
        this.S = resources.getDrawable(R$drawable.f24526o);
        this.f24839g0 = resources.getString(R$string.f24573d);
        this.f24841h0 = resources.getString(R$string.f24572c);
        this.O = resources.getString(R$string.f24579j);
        this.P = resources.getString(R$string.f24580k);
        this.Q = resources.getString(R$string.f24578i);
        this.V = resources.getString(R$string.f24583n);
        this.W = resources.getString(R$string.f24582m);
        i0Var.setShowButton((ViewGroup) findViewById(R$id.f24536e), true);
        i0Var.setShowButton(viewFindViewById9, z15);
        i0Var.setShowButton(viewFindViewById8, z14);
        i0Var.setShowButton(viewFindViewById6, z16);
        i0Var.setShowButton(viewFindViewById7, z17);
        i0Var.setShowButton(imageView6, z31);
        i0Var.setShowButton(imageView, z30);
        i0Var.setShowButton(viewFindViewById10, z29);
        i0Var.setShowButton(imageView5, this.f24861r0 != 0 ? true : z20);
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.google.android.exoplayer2.ui.o
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                this.f24824a.e0(view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        });
    }
}
