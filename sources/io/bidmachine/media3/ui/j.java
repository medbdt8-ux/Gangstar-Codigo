package io.bidmachine.media3.ui;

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
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.DeviceInfo;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.MediaLibraryInfo;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.PlaybackException;
import io.bidmachine.media3.common.PlaybackParameters;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.TrackSelectionOverride;
import io.bidmachine.media3.common.TrackSelectionParameters;
import io.bidmachine.media3.common.Tracks;
import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.RepeatModeUtil;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.ui.u0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public class j extends FrameLayout {
    private static final float[] B0;
    private final View A;
    private boolean A0;
    private final View B;
    private final View C;
    private final TextView D;
    private final TextView E;
    private final u0 F;
    private final StringBuilder G;
    private final Formatter H;
    private final Timeline.Period I;
    private final Timeline.Window J;
    private final Runnable K;
    private final Drawable L;
    private final Drawable M;
    private final Drawable N;
    private final Drawable O;
    private final Drawable P;
    private final String Q;
    private final String R;
    private final String S;
    private final Drawable T;
    private final Drawable U;
    private final float V;
    private final float W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c0 f63216a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final String f63217a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f63218b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final String f63219b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f63220c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final Drawable f63221c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final Drawable f63222d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CopyOnWriteArrayList f63223e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final String f63224e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RecyclerView f63225f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final String f63226f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h f63227g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Drawable f63228g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e f63229h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final Drawable f63230h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C0861j f63231i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final String f63232i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f63233j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final String f63234j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final v0 f63235k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private Player f63236k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow f63237l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private d f63238l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f63239m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f63240m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ImageView f63241n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f63242n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ImageView f63243o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f63244o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ImageView f63245p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f63246p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f63247q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f63248q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final View f63249r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f63250r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final TextView f63251s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f63252s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final TextView f63253t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f63254t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ImageView f63255u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f63256u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ImageView f63257v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private long[] f63258v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ImageView f63259w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private boolean[] f63260w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ImageView f63261x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private long[] f63262x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ImageView f63263y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private boolean[] f63264y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ImageView f63265z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private long f63266z0;

    /* JADX INFO: Access modifiers changed from: private */
    final class b extends l {
        private b() {
            super();
        }

        private boolean d(TrackSelectionParameters trackSelectionParameters) {
            for (int i10 = 0; i10 < this.f63287i.size(); i10++) {
                if (trackSelectionParameters.D.containsKey(((k) this.f63287i.get(i10)).f63284a.getMediaTrackGroup())) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolderAtZeroPosition$0(View view) {
            if (j.this.f63236k0 == null || !j.this.f63236k0.isCommandAvailable(29)) {
                return;
            }
            ((Player) Util.castNonNull(j.this.f63236k0)).setTrackSelectionParameters(j.this.f63236k0.getTrackSelectionParameters().buildUpon().clearOverridesOfType(1).setTrackTypeDisabled(1, false).build());
            j.this.f63227g.setSubTextAtPosition(1, j.this.getResources().getString(R$string.f63049w));
            j.this.f63237l.dismiss();
        }

        @Override // io.bidmachine.media3.ui.j.l
        public void init(List<k> list) {
            this.f63287i = list;
            TrackSelectionParameters trackSelectionParameters = ((Player) Assertions.checkNotNull(j.this.f63236k0)).getTrackSelectionParameters();
            if (list.isEmpty()) {
                j.this.f63227g.setSubTextAtPosition(1, j.this.getResources().getString(R$string.f63050x));
                return;
            }
            if (!d(trackSelectionParameters)) {
                j.this.f63227g.setSubTextAtPosition(1, j.this.getResources().getString(R$string.f63049w));
                return;
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                k kVar = list.get(i10);
                if (kVar.isSelected()) {
                    j.this.f63227g.setSubTextAtPosition(1, kVar.f63286c);
                    return;
                }
            }
        }

        @Override // io.bidmachine.media3.ui.j.l
        public void onBindViewHolderAtZeroPosition(i iVar) {
            iVar.f63281g.setText(R$string.f63049w);
            iVar.f63282h.setVisibility(d(((Player) Assertions.checkNotNull(j.this.f63236k0)).getTrackSelectionParameters()) ? 4 : 0);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: io.bidmachine.media3.ui.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f63289a.lambda$onBindViewHolderAtZeroPosition$0(view);
                }
            });
        }

        @Override // io.bidmachine.media3.ui.j.l
        public void onTrackSelection(String str) {
            j.this.f63227g.setSubTextAtPosition(1, str);
        }
    }

    private final class c implements Player.c, u0.a, View.OnClickListener, PopupWindow.OnDismissListener {
        private c() {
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

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Player player = j.this.f63236k0;
            if (player == null) {
                return;
            }
            j.this.f63216a.resetHideCallbacks();
            if (j.this.f63243o == view) {
                if (player.isCommandAvailable(9)) {
                    player.seekToNext();
                    return;
                }
                return;
            }
            if (j.this.f63241n == view) {
                if (player.isCommandAvailable(7)) {
                    player.seekToPrevious();
                    return;
                }
                return;
            }
            if (j.this.f63247q == view) {
                if (player.getPlaybackState() == 4 || !player.isCommandAvailable(12)) {
                    return;
                }
                player.seekForward();
                return;
            }
            if (j.this.f63249r == view) {
                if (player.isCommandAvailable(11)) {
                    player.seekBack();
                    return;
                }
                return;
            }
            if (j.this.f63245p == view) {
                Util.handlePlayPauseButtonAction(player, j.this.f63246p0);
                return;
            }
            if (j.this.f63255u == view) {
                if (player.isCommandAvailable(15)) {
                    player.setRepeatMode(RepeatModeUtil.getNextRepeatMode(player.getRepeatMode(), j.this.f63256u0));
                    return;
                }
                return;
            }
            if (j.this.f63257v == view) {
                if (player.isCommandAvailable(14)) {
                    player.setShuffleModeEnabled(!player.getShuffleModeEnabled());
                    return;
                }
                return;
            }
            if (j.this.A == view) {
                j.this.f63216a.removeHideCallbacks();
                j jVar = j.this;
                jVar.T(jVar.f63227g, j.this.A);
                return;
            }
            if (j.this.B == view) {
                j.this.f63216a.removeHideCallbacks();
                j jVar2 = j.this;
                jVar2.T(jVar2.f63229h, j.this.B);
            } else if (j.this.C == view) {
                j.this.f63216a.removeHideCallbacks();
                j jVar3 = j.this;
                jVar3.T(jVar3.f63233j, j.this.C);
            } else if (j.this.f63261x == view) {
                j.this.f63216a.removeHideCallbacks();
                j jVar4 = j.this;
                jVar4.T(jVar4.f63231i, j.this.f63261x);
            }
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

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (j.this.A0) {
                j.this.f63216a.resetHideCallbacks();
            }
        }

        @Override // io.bidmachine.media3.common.Player.c
        public void onEvents(Player player, Player.b bVar) {
            if (bVar.containsAny(4, 5, 13)) {
                j.this.l0();
            }
            if (bVar.containsAny(4, 5, 7, 13)) {
                j.this.n0();
            }
            if (bVar.containsAny(8, 13)) {
                j.this.o0();
            }
            if (bVar.containsAny(9, 13)) {
                j.this.s0();
            }
            if (bVar.containsAny(8, 9, 11, 0, 16, 17, 13)) {
                j.this.k0();
            }
            if (bVar.containsAny(11, 0, 13)) {
                j.this.t0();
            }
            if (bVar.containsAny(12, 13)) {
                j.this.m0();
            }
            if (bVar.containsAny(2, 13)) {
                j.this.u0();
            }
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z10) {
            super.onIsLoadingChanged(z10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z10) {
            super.onIsPlayingChanged(z10);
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
        public /* bridge */ /* synthetic */ void onMetadata(io.bidmachine.media3.common.r rVar) {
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
        public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i10) {
            super.onPlaybackStateChanged(i10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
            super.onPlaybackSuppressionReasonChanged(i10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onPlayerError(PlaybackException playbackException) {
            super.onPlayerError(playbackException);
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

        @Override // io.bidmachine.media3.ui.u0.a
        public void onScrubMove(u0 u0Var, long j10) {
            if (j.this.E != null) {
                j.this.E.setText(Util.getStringForTime(j.this.G, j.this.H, j10));
            }
        }

        @Override // io.bidmachine.media3.ui.u0.a
        public void onScrubStart(u0 u0Var, long j10) {
            j.this.f63250r0 = true;
            if (j.this.E != null) {
                j.this.E.setText(Util.getStringForTime(j.this.G, j.this.H, j10));
            }
            j.this.f63216a.removeHideCallbacks();
        }

        @Override // io.bidmachine.media3.ui.u0.a
        public void onScrubStop(u0 u0Var, long j10, boolean z10) {
            j.this.f63250r0 = false;
            if (!z10 && j.this.f63236k0 != null) {
                j jVar = j.this;
                jVar.e0(jVar.f63236k0, j10);
            }
            j.this.f63216a.resetHideCallbacks();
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
        public /* bridge */ /* synthetic */ void onVolumeChanged(float f10) {
            super.onVolumeChanged(f10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onCues(List list) {
            super.onCues((List<Cue>) list);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i10) {
            super.onPositionDiscontinuity(positionInfo, positionInfo2, i10);
        }
    }

    public interface d {
        void onFullScreenModeChanged(boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class e extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String[] f63269i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final float[] f63270j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f63271k;

        public e(String[] strArr, float[] fArr) {
            this.f63269i = strArr;
            this.f63270j = fArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolder$0(int i10, View view) {
            if (i10 != this.f63271k) {
                j.this.setPlaybackSpeed(this.f63270j[i10]);
            }
            j.this.f63237l.dismiss();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f63269i.length;
        }

        public String getSelectedText() {
            return this.f63269i[this.f63271k];
        }

        public void updateSelectedIndex(float f10) {
            int i10 = 0;
            float f11 = Float.MAX_VALUE;
            int i11 = 0;
            while (true) {
                float[] fArr = this.f63270j;
                if (i10 >= fArr.length) {
                    this.f63271k = i11;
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
            String[] strArr = this.f63269i;
            if (i10 < strArr.length) {
                iVar.f63281g.setText(strArr[i10]);
            }
            if (i10 == this.f63271k) {
                iVar.itemView.setSelected(true);
                iVar.f63282h.setVisibility(0);
            } else {
                iVar.itemView.setSelected(false);
                iVar.f63282h.setVisibility(4);
            }
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: io.bidmachine.media3.ui.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f63290a.lambda$onBindViewHolder$0(i10, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public i onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new i(LayoutInflater.from(j.this.getContext()).inflate(R$layout.f63024f, viewGroup, false));
        }
    }

    public interface f {
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class g extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final TextView f63273g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final TextView f63274h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final ImageView f63275i;

        public g(View view) {
            super(view);
            if (Util.f58026a < 26) {
                view.setFocusable(true);
            }
            this.f63273g = (TextView) view.findViewById(R$id.f63012v);
            this.f63274h = (TextView) view.findViewById(R$id.O);
            this.f63275i = (ImageView) view.findViewById(R$id.f63010t);
            view.setOnClickListener(new View.OnClickListener() { // from class: io.bidmachine.media3.ui.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f63292a.lambda$new$0(view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            j.this.c0(getBindingAdapterPosition());
        }
    }

    private class h extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String[] f63277i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String[] f63278j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final Drawable[] f63279k;

        public h(String[] strArr, Drawable[] drawableArr) {
            this.f63277i = strArr;
            this.f63278j = new String[strArr.length];
            this.f63279k = drawableArr;
        }

        private boolean shouldShowSetting(int i10) {
            if (j.this.f63236k0 == null) {
                return false;
            }
            if (i10 == 0) {
                return j.this.f63236k0.isCommandAvailable(13);
            }
            if (i10 != 1) {
                return true;
            }
            return j.this.f63236k0.isCommandAvailable(30) && j.this.f63236k0.isCommandAvailable(29);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f63277i.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        public boolean hasSettingsToShow() {
            return shouldShowSetting(1) || shouldShowSetting(0);
        }

        public void setSubTextAtPosition(int i10, String str) {
            this.f63278j[i10] = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(g gVar, int i10) {
            if (shouldShowSetting(i10)) {
                gVar.itemView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            } else {
                gVar.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0));
            }
            gVar.f63273g.setText(this.f63277i[i10]);
            if (this.f63278j[i10] == null) {
                gVar.f63274h.setVisibility(8);
            } else {
                gVar.f63274h.setText(this.f63278j[i10]);
            }
            if (this.f63279k[i10] == null) {
                gVar.f63275i.setVisibility(8);
            } else {
                gVar.f63275i.setImageDrawable(this.f63279k[i10]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public g onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return j.this.new g(LayoutInflater.from(j.this.getContext()).inflate(R$layout.f63023e, viewGroup, false));
        }
    }

    private static class i extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final TextView f63281g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final View f63282h;

        public i(View view) {
            super(view);
            if (Util.f58026a < 26) {
                view.setFocusable(true);
            }
            this.f63281g = (TextView) view.findViewById(R$id.R);
            this.f63282h = view.findViewById(R$id.f62998h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: io.bidmachine.media3.ui.j$j, reason: collision with other inner class name */
    final class C0861j extends l {
        private C0861j() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBindViewHolderAtZeroPosition$0(View view) {
            if (j.this.f63236k0 == null || !j.this.f63236k0.isCommandAvailable(29)) {
                return;
            }
            j.this.f63236k0.setTrackSelectionParameters(j.this.f63236k0.getTrackSelectionParameters().buildUpon().clearOverridesOfType(3).setIgnoredTextSelectionFlags(-3).setPreferredTextLanguage(null).setPreferredTextRoleFlags(0).build());
            j.this.f63237l.dismiss();
        }

        @Override // io.bidmachine.media3.ui.j.l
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
            if (j.this.f63261x != null) {
                ImageView imageView = j.this.f63261x;
                j jVar = j.this;
                imageView.setImageDrawable(z10 ? jVar.f63221c0 : jVar.f63222d0);
                j.this.f63261x.setContentDescription(z10 ? j.this.f63224e0 : j.this.f63226f0);
            }
            this.f63287i = list;
        }

        @Override // io.bidmachine.media3.ui.j.l
        public void onBindViewHolderAtZeroPosition(i iVar) {
            boolean z10;
            iVar.f63281g.setText(R$string.f63050x);
            int i10 = 0;
            while (true) {
                if (i10 >= this.f63287i.size()) {
                    z10 = true;
                    break;
                } else {
                    if (((k) this.f63287i.get(i10)).isSelected()) {
                        z10 = false;
                        break;
                    }
                    i10++;
                }
            }
            iVar.f63282h.setVisibility(z10 ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: io.bidmachine.media3.ui.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f63293a.lambda$onBindViewHolderAtZeroPosition$0(view);
                }
            });
        }

        @Override // io.bidmachine.media3.ui.j.l
        public void onTrackSelection(String str) {
        }

        @Override // io.bidmachine.media3.ui.j.l, androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(i iVar, int i10) {
            super.onBindViewHolder(iVar, i10);
            if (i10 > 0) {
                iVar.f63282h.setVisibility(((k) this.f63287i.get(i10 + (-1))).isSelected() ? 0 : 4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Tracks.Group f63284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f63285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f63286c;

        public k(Tracks tracks, int i10, int i11, String str) {
            this.f63284a = tracks.getGroups().get(i10);
            this.f63285b = i11;
            this.f63286c = str;
        }

        public boolean isSelected() {
            return this.f63284a.isTrackSelected(this.f63285b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    abstract class l extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected List f63287i = new ArrayList();

        protected l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(Player player, TrackGroup trackGroup, k kVar, View view) {
            if (player.isCommandAvailable(29)) {
                player.setTrackSelectionParameters(player.getTrackSelectionParameters().buildUpon().setOverrideForType(new TrackSelectionOverride(trackGroup, ImmutableList.of(Integer.valueOf(kVar.f63285b)))).setTrackTypeDisabled(kVar.f63284a.getType(), false).build());
                onTrackSelection(kVar.f63286c);
                j.this.f63237l.dismiss();
            }
        }

        protected void clear() {
            this.f63287i = Collections.emptyList();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (this.f63287i.isEmpty()) {
                return 0;
            }
            return this.f63287i.size() + 1;
        }

        public abstract void init(List<k> list);

        protected abstract void onBindViewHolderAtZeroPosition(i iVar);

        protected abstract void onTrackSelection(String str);

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(i iVar, int i10) {
            final Player player = j.this.f63236k0;
            if (player == null) {
                return;
            }
            if (i10 == 0) {
                onBindViewHolderAtZeroPosition(iVar);
                return;
            }
            final k kVar = (k) this.f63287i.get(i10 - 1);
            final TrackGroup mediaTrackGroup = kVar.f63284a.getMediaTrackGroup();
            boolean z10 = player.getTrackSelectionParameters().D.get(mediaTrackGroup) != null && kVar.isSelected();
            iVar.f63281g.setText(kVar.f63286c);
            iVar.f63282h.setVisibility(z10 ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: io.bidmachine.media3.ui.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f63297a.b(player, mediaTrackGroup, kVar, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public i onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new i(LayoutInflater.from(j.this.getContext()).inflate(R$layout.f63024f, viewGroup, false));
        }
    }

    public interface m {
        void onVisibilityChange(int i10);
    }

    static {
        MediaLibraryInfo.registerModule("media3.ui");
        B0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public j(Context context) {
        this(context, null);
    }

    private static boolean S(Player player, Timeline.Window window) {
        Timeline currentTimeline;
        int windowCount;
        if (!player.isCommandAvailable(17) || (windowCount = (currentTimeline = player.getCurrentTimeline()).getWindowCount()) <= 1 || windowCount > 100) {
            return false;
        }
        for (int i10 = 0; i10 < windowCount; i10++) {
            if (currentTimeline.getWindow(i10, window).f57677m == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(RecyclerView.Adapter adapter, View view) {
        this.f63225f.setAdapter(adapter);
        r0();
        this.A0 = false;
        this.f63237l.dismiss();
        this.A0 = true;
        this.f63237l.showAsDropDown(view, (getWidth() - this.f63237l.getWidth()) - this.f63239m, (-this.f63237l.getHeight()) - this.f63239m);
    }

    private ImmutableList U(Tracks tracks, int i10) {
        ImmutableList.a aVar = new ImmutableList.a();
        ImmutableList<Tracks.Group> groups = tracks.getGroups();
        for (int i11 = 0; i11 < groups.size(); i11++) {
            Tracks.Group group = groups.get(i11);
            if (group.getType() == i10) {
                for (int i12 = 0; i12 < group.f57780a; i12++) {
                    if (group.isTrackSupported(i12)) {
                        Format trackFormat = group.getTrackFormat(i12);
                        if ((trackFormat.f57299e & 2) == 0) {
                            aVar.add((Object) new k(tracks, i11, i12, this.f63235k.getTrackName(trackFormat)));
                        }
                    }
                }
            }
        }
        return aVar.build();
    }

    private static int V(TypedArray typedArray, int i10) {
        return typedArray.getInt(R$styleable.L, i10);
    }

    private void W() {
        this.f63231i.clear();
        this.f63233j.clear();
        Player player = this.f63236k0;
        if (player != null && player.isCommandAvailable(30) && this.f63236k0.isCommandAvailable(29)) {
            Tracks currentTracks = this.f63236k0.getCurrentTracks();
            this.f63233j.init(U(currentTracks, 1));
            if (this.f63216a.getShowButton(this.f63261x)) {
                this.f63231i.init(U(currentTracks, 3));
            } else {
                this.f63231i.init(ImmutableList.of());
            }
        }
    }

    private static void X(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    private static boolean Y(int i10) {
        return i10 == 90 || i10 == 89 || i10 == 85 || i10 == 79 || i10 == 126 || i10 == 127 || i10 == 87 || i10 == 88;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(View view) {
        updateIsFullscreen(!this.f63240m0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = i13 - i11;
        int i19 = i17 - i15;
        if (!(i12 - i10 == i16 - i14 && i18 == i19) && this.f63237l.isShowing()) {
            r0();
            this.f63237l.update(view, (getWidth() - this.f63237l.getWidth()) - this.f63239m, (-this.f63237l.getHeight()) - this.f63239m, -1, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(int i10) {
        if (i10 == 0) {
            T(this.f63229h, (View) Assertions.checkNotNull(this.A));
        } else if (i10 == 1) {
            T(this.f63233j, (View) Assertions.checkNotNull(this.A));
        } else {
            this.f63237l.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(Player player, long j10) {
        if (this.f63248q0) {
            if (player.isCommandAvailable(17) && player.isCommandAvailable(10)) {
                Timeline currentTimeline = player.getCurrentTimeline();
                int windowCount = currentTimeline.getWindowCount();
                int i10 = 0;
                while (true) {
                    long durationMs = currentTimeline.getWindow(i10, this.J).getDurationMs();
                    if (j10 < durationMs) {
                        break;
                    }
                    if (i10 == windowCount - 1) {
                        j10 = durationMs;
                        break;
                    } else {
                        j10 -= durationMs;
                        i10++;
                    }
                }
                player.seekTo(i10, j10);
            }
        } else if (player.isCommandAvailable(5)) {
            player.seekTo(j10);
        }
        n0();
    }

    private void g0(boolean z10, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z10);
        view.setAlpha(z10 ? this.V : this.W);
    }

    private void h0() {
        Player player = this.f63236k0;
        int seekForwardIncrement = (int) ((player != null ? player.getSeekForwardIncrement() : 15000L) / 1000);
        TextView textView = this.f63251s;
        if (textView != null) {
            textView.setText(String.valueOf(seekForwardIncrement));
        }
        View view = this.f63247q;
        if (view != null) {
            view.setContentDescription(this.f63218b.getQuantityString(R$plurals.f63025a, seekForwardIncrement, Integer.valueOf(seekForwardIncrement)));
        }
    }

    private void i0(ImageView imageView, boolean z10) {
        if (imageView == null) {
            return;
        }
        if (z10) {
            imageView.setImageDrawable(this.f63228g0);
            imageView.setContentDescription(this.f63232i0);
        } else {
            imageView.setImageDrawable(this.f63230h0);
            imageView.setContentDescription(this.f63234j0);
        }
    }

    private static void j0(View view, boolean z10) {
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
    public void k0() {
        boolean zIsCommandAvailable;
        boolean zIsCommandAvailable2;
        boolean zIsCommandAvailable3;
        boolean zIsCommandAvailable4;
        boolean zIsCommandAvailable5;
        if (isVisible() && this.f63242n0) {
            Player player = this.f63236k0;
            if (player != null) {
                zIsCommandAvailable = (this.f63244o0 && S(player, this.J)) ? player.isCommandAvailable(10) : player.isCommandAvailable(5);
                zIsCommandAvailable3 = player.isCommandAvailable(7);
                zIsCommandAvailable4 = player.isCommandAvailable(11);
                zIsCommandAvailable5 = player.isCommandAvailable(12);
                zIsCommandAvailable2 = player.isCommandAvailable(9);
            } else {
                zIsCommandAvailable = false;
                zIsCommandAvailable2 = false;
                zIsCommandAvailable3 = false;
                zIsCommandAvailable4 = false;
                zIsCommandAvailable5 = false;
            }
            if (zIsCommandAvailable4) {
                p0();
            }
            if (zIsCommandAvailable5) {
                h0();
            }
            g0(zIsCommandAvailable3, this.f63241n);
            g0(zIsCommandAvailable4, this.f63249r);
            g0(zIsCommandAvailable5, this.f63247q);
            g0(zIsCommandAvailable2, this.f63243o);
            u0 u0Var = this.F;
            if (u0Var != null) {
                u0Var.setEnabled(zIsCommandAvailable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0() {
        if (isVisible() && this.f63242n0 && this.f63245p != null) {
            boolean zShouldShowPlayButton = Util.shouldShowPlayButton(this.f63236k0, this.f63246p0);
            Drawable drawable = zShouldShowPlayButton ? this.L : this.M;
            int i10 = zShouldShowPlayButton ? R$string.f63033g : R$string.f63032f;
            this.f63245p.setImageDrawable(drawable);
            this.f63245p.setContentDescription(this.f63218b.getString(i10));
            g0(Util.shouldEnablePlayPauseButton(this.f63236k0), this.f63245p);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0() {
        Player player = this.f63236k0;
        if (player == null) {
            return;
        }
        this.f63229h.updateSelectedIndex(player.getPlaybackParameters().f57594a);
        this.f63227g.setSubTextAtPosition(0, this.f63229h.getSelectedText());
        q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0() {
        long contentPosition;
        long contentBufferedPosition;
        if (isVisible() && this.f63242n0) {
            Player player = this.f63236k0;
            if (player == null || !player.isCommandAvailable(16)) {
                contentPosition = 0;
                contentBufferedPosition = 0;
            } else {
                contentPosition = this.f63266z0 + player.getContentPosition();
                contentBufferedPosition = this.f63266z0 + player.getContentBufferedPosition();
            }
            TextView textView = this.E;
            if (textView != null && !this.f63250r0) {
                textView.setText(Util.getStringForTime(this.G, this.H, contentPosition));
            }
            u0 u0Var = this.F;
            if (u0Var != null) {
                u0Var.setPosition(contentPosition);
                this.F.setBufferedPosition(contentBufferedPosition);
            }
            removeCallbacks(this.K);
            int playbackState = player == null ? 1 : player.getPlaybackState();
            if (player == null || !player.isPlaying()) {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(this.K, 1000L);
                return;
            }
            u0 u0Var2 = this.F;
            long jMin = Math.min(u0Var2 != null ? u0Var2.getPreferredUpdateDelay() : 1000L, 1000 - (contentPosition % 1000));
            float f10 = player.getPlaybackParameters().f57594a;
            postDelayed(this.K, Util.constrainValue(f10 > 0.0f ? (long) (jMin / f10) : 1000L, this.f63254t0, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0() {
        ImageView imageView;
        if (isVisible() && this.f63242n0 && (imageView = this.f63255u) != null) {
            if (this.f63256u0 == 0) {
                g0(false, imageView);
                return;
            }
            Player player = this.f63236k0;
            if (player == null || !player.isCommandAvailable(15)) {
                g0(false, this.f63255u);
                this.f63255u.setImageDrawable(this.N);
                this.f63255u.setContentDescription(this.Q);
                return;
            }
            g0(true, this.f63255u);
            int repeatMode = player.getRepeatMode();
            if (repeatMode == 0) {
                this.f63255u.setImageDrawable(this.N);
                this.f63255u.setContentDescription(this.Q);
            } else if (repeatMode == 1) {
                this.f63255u.setImageDrawable(this.O);
                this.f63255u.setContentDescription(this.R);
            } else {
                if (repeatMode != 2) {
                    return;
                }
                this.f63255u.setImageDrawable(this.P);
                this.f63255u.setContentDescription(this.S);
            }
        }
    }

    private void p0() {
        Player player = this.f63236k0;
        int seekBackIncrement = (int) ((player != null ? player.getSeekBackIncrement() : 5000L) / 1000);
        TextView textView = this.f63253t;
        if (textView != null) {
            textView.setText(String.valueOf(seekBackIncrement));
        }
        View view = this.f63249r;
        if (view != null) {
            view.setContentDescription(this.f63218b.getQuantityString(R$plurals.f63026b, seekBackIncrement, Integer.valueOf(seekBackIncrement)));
        }
    }

    private void q0() {
        g0(this.f63227g.hasSettingsToShow(), this.A);
    }

    private void r0() {
        this.f63225f.measure(0, 0);
        this.f63237l.setWidth(Math.min(this.f63225f.getMeasuredWidth(), getWidth() - (this.f63239m * 2)));
        this.f63237l.setHeight(Math.min(getHeight() - (this.f63239m * 2), this.f63225f.getMeasuredHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0() {
        ImageView imageView;
        if (isVisible() && this.f63242n0 && (imageView = this.f63257v) != null) {
            Player player = this.f63236k0;
            if (!this.f63216a.getShowButton(imageView)) {
                g0(false, this.f63257v);
                return;
            }
            if (player == null || !player.isCommandAvailable(14)) {
                g0(false, this.f63257v);
                this.f63257v.setImageDrawable(this.U);
                this.f63257v.setContentDescription(this.f63219b0);
            } else {
                g0(true, this.f63257v);
                this.f63257v.setImageDrawable(player.getShuffleModeEnabled() ? this.T : this.U);
                this.f63257v.setContentDescription(player.getShuffleModeEnabled() ? this.f63217a0 : this.f63219b0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f10) {
        Player player = this.f63236k0;
        if (player == null || !player.isCommandAvailable(13)) {
            return;
        }
        Player player2 = this.f63236k0;
        player2.setPlaybackParameters(player2.getPlaybackParameters().withSpeed(f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void t0() {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.ui.j.t0():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0() {
        W();
        g0(this.f63231i.getItemCount() > 0, this.f63261x);
        q0();
    }

    void Z() {
        Iterator it = this.f63223e.iterator();
        while (it.hasNext()) {
            ((m) it.next()).onVisibilityChange(getVisibility());
        }
    }

    @Deprecated
    public void addVisibilityListener(m mVar) {
        Assertions.checkNotNull(mVar);
        this.f63223e.add(mVar);
    }

    void d0() {
        ImageView imageView = this.f63245p;
        if (imageView != null) {
            imageView.requestFocus();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return dispatchMediaKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public boolean dispatchMediaKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        Player player = this.f63236k0;
        if (player == null || !Y(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (player.getPlaybackState() == 4 || !player.isCommandAvailable(12)) {
                return true;
            }
            player.seekForward();
            return true;
        }
        if (keyCode == 89 && player.isCommandAvailable(11)) {
            player.seekBack();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            Util.handlePlayPauseButtonAction(player, this.f63246p0);
            return true;
        }
        if (keyCode == 87) {
            if (!player.isCommandAvailable(9)) {
                return true;
            }
            player.seekToNext();
            return true;
        }
        if (keyCode == 88) {
            if (!player.isCommandAvailable(7)) {
                return true;
            }
            player.seekToPrevious();
            return true;
        }
        if (keyCode == 126) {
            Util.handlePlayButtonAction(player);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        Util.handlePauseButtonAction(player);
        return true;
    }

    void f0() {
        l0();
        k0();
        o0();
        s0();
        u0();
        m0();
        t0();
    }

    @Nullable
    public Player getPlayer() {
        return this.f63236k0;
    }

    public int getRepeatToggleModes() {
        return this.f63256u0;
    }

    public boolean getShowShuffleButton() {
        return this.f63216a.getShowButton(this.f63257v);
    }

    public boolean getShowSubtitleButton() {
        return this.f63216a.getShowButton(this.f63261x);
    }

    public int getShowTimeoutMs() {
        return this.f63252s0;
    }

    public boolean getShowVrButton() {
        return this.f63216a.getShowButton(this.f63259w);
    }

    public void hide() {
        this.f63216a.hide();
    }

    public void hideImmediately() {
        this.f63216a.hideImmediately();
    }

    public boolean isAnimationEnabled() {
        return this.f63216a.isAnimationEnabled();
    }

    public boolean isFullyVisible() {
        return this.f63216a.isFullyVisible();
    }

    public boolean isVisible() {
        return getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f63216a.onAttachedToWindow();
        this.f63242n0 = true;
        if (isFullyVisible()) {
            this.f63216a.resetHideCallbacks();
        }
        f0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f63216a.onDetachedFromWindow();
        this.f63242n0 = false;
        removeCallbacks(this.K);
        this.f63216a.removeHideCallbacks();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f63216a.onLayout(z10, i10, i11, i12, i13);
    }

    @Deprecated
    public void removeVisibilityListener(m mVar) {
        this.f63223e.remove(mVar);
    }

    public void setAnimationEnabled(boolean z10) {
        this.f63216a.setAnimationEnabled(z10);
    }

    public void setExtraAdGroupMarkers(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        if (jArr == null) {
            this.f63262x0 = new long[0];
            this.f63264y0 = new boolean[0];
        } else {
            boolean[] zArr2 = (boolean[]) Assertions.checkNotNull(zArr);
            Assertions.checkArgument(jArr.length == zArr2.length);
            this.f63262x0 = jArr;
            this.f63264y0 = zArr2;
        }
        t0();
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(@Nullable d dVar) {
        this.f63238l0 = dVar;
        j0(this.f63263y, dVar != null);
        j0(this.f63265z, dVar != null);
    }

    public void setPlayer(@Nullable Player player) {
        Assertions.checkState(Looper.myLooper() == Looper.getMainLooper());
        Assertions.checkArgument(player == null || player.getApplicationLooper() == Looper.getMainLooper());
        Player player2 = this.f63236k0;
        if (player2 == player) {
            return;
        }
        if (player2 != null) {
            player2.removeListener(this.f63220c);
        }
        this.f63236k0 = player;
        if (player != null) {
            player.addListener(this.f63220c);
        }
        f0();
    }

    public void setProgressUpdateListener(@Nullable f fVar) {
    }

    public void setRepeatToggleModes(int i10) {
        this.f63256u0 = i10;
        Player player = this.f63236k0;
        if (player != null && player.isCommandAvailable(15)) {
            int repeatMode = this.f63236k0.getRepeatMode();
            if (i10 == 0 && repeatMode != 0) {
                this.f63236k0.setRepeatMode(0);
            } else if (i10 == 1 && repeatMode == 2) {
                this.f63236k0.setRepeatMode(1);
            } else if (i10 == 2 && repeatMode == 1) {
                this.f63236k0.setRepeatMode(2);
            }
        }
        this.f63216a.setShowButton(this.f63255u, i10 != 0);
        o0();
    }

    public void setShowFastForwardButton(boolean z10) {
        this.f63216a.setShowButton(this.f63247q, z10);
        k0();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z10) {
        this.f63244o0 = z10;
        t0();
    }

    public void setShowNextButton(boolean z10) {
        this.f63216a.setShowButton(this.f63243o, z10);
        k0();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z10) {
        this.f63246p0 = z10;
        l0();
    }

    public void setShowPreviousButton(boolean z10) {
        this.f63216a.setShowButton(this.f63241n, z10);
        k0();
    }

    public void setShowRewindButton(boolean z10) {
        this.f63216a.setShowButton(this.f63249r, z10);
        k0();
    }

    public void setShowShuffleButton(boolean z10) {
        this.f63216a.setShowButton(this.f63257v, z10);
        s0();
    }

    public void setShowSubtitleButton(boolean z10) {
        this.f63216a.setShowButton(this.f63261x, z10);
    }

    public void setShowTimeoutMs(int i10) {
        this.f63252s0 = i10;
        if (isFullyVisible()) {
            this.f63216a.resetHideCallbacks();
        }
    }

    public void setShowVrButton(boolean z10) {
        this.f63216a.setShowButton(this.f63259w, z10);
    }

    public void setTimeBarMinUpdateInterval(int i10) {
        this.f63254t0 = Util.constrainValue(i10, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        ImageView imageView = this.f63259w;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            g0(onClickListener != null, this.f63259w);
        }
    }

    public void show() {
        this.f63216a.show();
    }

    public void updateIsFullscreen(boolean z10) {
        if (this.f63240m0 == z10) {
            return;
        }
        this.f63240m0 = z10;
        i0(this.f63263y, z10);
        i0(this.f63265z, z10);
        d dVar = this.f63238l0;
        if (dVar != null) {
            dVar.onFullScreenModeChanged(z10);
        }
    }

    public j(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public j(Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, attributeSet);
    }

    public j(Context context, @Nullable AttributeSet attributeSet, int i10, @Nullable AttributeSet attributeSet2) throws Throwable {
        int i11;
        final j jVar;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        c cVar;
        final j jVar2;
        ImageView imageView;
        boolean z18;
        int i29;
        boolean z19;
        int i30;
        boolean z20;
        boolean z21;
        super(context, attributeSet, i10);
        int i31 = R$layout.f63020b;
        int i32 = R$drawable.f62977g;
        int i33 = R$drawable.f62976f;
        int i34 = R$drawable.f62975e;
        int i35 = R$drawable.f62984n;
        int i36 = R$drawable.f62978h;
        int i37 = R$drawable.f62985o;
        int i38 = R$drawable.f62974d;
        int i39 = R$drawable.f62973c;
        int i40 = R$drawable.f62980j;
        int i41 = R$drawable.f62981k;
        int i42 = R$drawable.f62979i;
        int i43 = R$drawable.f62983m;
        int i44 = R$drawable.f62982l;
        int i45 = R$drawable.f62988r;
        int i46 = R$drawable.f62987q;
        int i47 = R$drawable.f62989s;
        this.f63246p0 = true;
        this.f63252s0 = 5000;
        this.f63256u0 = 0;
        this.f63254t0 = 200;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R$styleable.f63096y, i10, 0);
            try {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.A, i31);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.G, i32);
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.F, i33);
                int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.E, i34);
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.B, i35);
                int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.H, i36);
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.M, i37);
                int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.D, i38);
                int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.C, i39);
                int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.J, i40);
                int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.K, i41);
                int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.I, i42);
                int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.W, i43);
                int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.V, i44);
                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.Y, i45);
                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.X, i46);
                int resourceId17 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.f63055a0, i47);
                jVar = this;
                try {
                    jVar.f63252s0 = typedArrayObtainStyledAttributes.getInt(R$styleable.T, jVar.f63252s0);
                    jVar.f63256u0 = V(typedArrayObtainStyledAttributes, jVar.f63256u0);
                    boolean z22 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Q, true);
                    boolean z23 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.N, true);
                    boolean z24 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.P, true);
                    boolean z25 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.O, true);
                    boolean z26 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.R, false);
                    boolean z27 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.S, false);
                    boolean z28 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.U, false);
                    jVar.setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(R$styleable.Z, jVar.f63254t0));
                    boolean z29 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f63097z, true);
                    typedArrayObtainStyledAttributes.recycle();
                    i27 = resourceId14;
                    i26 = resourceId;
                    z17 = z29;
                    i12 = resourceId6;
                    i13 = resourceId7;
                    i14 = resourceId8;
                    i15 = resourceId9;
                    i16 = resourceId10;
                    i17 = resourceId11;
                    i18 = resourceId12;
                    i19 = resourceId13;
                    i20 = resourceId15;
                    i21 = resourceId16;
                    i11 = resourceId17;
                    z10 = z22;
                    z11 = z23;
                    z12 = z24;
                    z13 = z25;
                    z14 = z26;
                    z15 = z27;
                    z16 = z28;
                    i22 = resourceId2;
                    i23 = resourceId3;
                    i24 = resourceId5;
                    i25 = resourceId4;
                } catch (Throwable th) {
                    th = th;
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            i11 = i47;
            jVar = this;
            i12 = i36;
            i13 = i37;
            i14 = i38;
            i15 = i39;
            i16 = i40;
            i17 = i41;
            i18 = i42;
            i19 = i43;
            i20 = i45;
            i21 = i46;
            z10 = true;
            z11 = true;
            z12 = true;
            z13 = true;
            z14 = false;
            z15 = false;
            z16 = false;
            z17 = true;
            i22 = i32;
            i23 = i33;
            i24 = i35;
            i25 = i34;
            i26 = i31;
            i27 = i44;
        }
        LayoutInflater.from(context).inflate(i26, jVar);
        jVar.setDescendantFocusability(262144);
        c cVar2 = new c();
        jVar.f63220c = cVar2;
        jVar.f63223e = new CopyOnWriteArrayList();
        jVar.I = new Timeline.Period();
        jVar.J = new Timeline.Window();
        StringBuilder sb2 = new StringBuilder();
        jVar.G = sb2;
        int i48 = i24;
        jVar.H = new Formatter(sb2, Locale.getDefault());
        jVar.f63258v0 = new long[0];
        jVar.f63260w0 = new boolean[0];
        jVar.f63262x0 = new long[0];
        jVar.f63264y0 = new boolean[0];
        jVar.K = new Runnable() { // from class: io.bidmachine.media3.ui.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f63212a.n0();
            }
        };
        jVar.D = (TextView) jVar.findViewById(R$id.f63003m);
        jVar.E = (TextView) jVar.findViewById(R$id.E);
        ImageView imageView2 = (ImageView) jVar.findViewById(R$id.P);
        jVar.f63261x = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(cVar2);
        }
        ImageView imageView3 = (ImageView) jVar.findViewById(R$id.f63009s);
        jVar.f63263y = imageView3;
        X(imageView3, new View.OnClickListener() { // from class: io.bidmachine.media3.ui.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f63214a.a0(view);
            }
        });
        ImageView imageView4 = (ImageView) jVar.findViewById(R$id.f63014x);
        jVar.f63265z = imageView4;
        X(imageView4, new View.OnClickListener() { // from class: io.bidmachine.media3.ui.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f63214a.a0(view);
            }
        });
        View viewFindViewById = jVar.findViewById(R$id.L);
        jVar.A = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(cVar2);
        }
        View viewFindViewById2 = jVar.findViewById(R$id.D);
        jVar.B = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(cVar2);
        }
        View viewFindViewById3 = jVar.findViewById(R$id.f62993c);
        jVar.C = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(cVar2);
        }
        u0 u0Var = (u0) jVar.findViewById(R$id.G);
        View viewFindViewById4 = jVar.findViewById(R$id.H);
        if (u0Var != null) {
            jVar.F = u0Var;
            i28 = i12;
            cVar = cVar2;
            jVar2 = jVar;
            imageView = imageView2;
            z18 = z13;
            i29 = i48;
            z19 = z12;
            i30 = i25;
        } else if (viewFindViewById4 != null) {
            i28 = i12;
            cVar = cVar2;
            z18 = z13;
            i29 = i48;
            imageView = imageView2;
            z19 = z12;
            i30 = i25;
            io.bidmachine.media3.ui.e eVar = new io.bidmachine.media3.ui.e(context, null, 0, attributeSet2, R$style.f63053a);
            eVar.setId(R$id.G);
            eVar.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
            viewGroup.removeView(viewFindViewById4);
            viewGroup.addView(eVar, iIndexOfChild);
            jVar2 = this;
            jVar2.F = eVar;
        } else {
            i28 = i12;
            cVar = cVar2;
            jVar2 = jVar;
            imageView = imageView2;
            z18 = z13;
            i29 = i48;
            z19 = z12;
            i30 = i25;
            jVar2.F = null;
        }
        u0 u0Var2 = jVar2.F;
        c cVar3 = cVar;
        if (u0Var2 != null) {
            u0Var2.addListener(cVar3);
        }
        Resources resources = context.getResources();
        jVar2.f63218b = resources;
        ImageView imageView5 = (ImageView) jVar2.findViewById(R$id.C);
        jVar2.f63245p = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(cVar3);
        }
        ImageView imageView6 = (ImageView) jVar2.findViewById(R$id.F);
        jVar2.f63241n = imageView6;
        if (imageView6 != null) {
            imageView6.setImageDrawable(Util.getDrawable(context, resources, i28));
            imageView6.setOnClickListener(cVar3);
        }
        ImageView imageView7 = (ImageView) jVar2.findViewById(R$id.f63015y);
        jVar2.f63243o = imageView7;
        if (imageView7 != null) {
            imageView7.setImageDrawable(Util.getDrawable(context, resources, i30));
            imageView7.setOnClickListener(cVar3);
        }
        Typeface font = ResourcesCompat.getFont(context, R$font.f62990a);
        ImageView imageView8 = (ImageView) jVar2.findViewById(R$id.J);
        TextView textView = (TextView) jVar2.findViewById(R$id.K);
        if (imageView8 != null) {
            z20 = z10;
            imageView8.setImageDrawable(Util.getDrawable(context, resources, i13));
            jVar2.f63249r = imageView8;
            jVar2.f63253t = null;
        } else {
            z20 = z10;
            if (textView != null) {
                textView.setTypeface(font);
                jVar2.f63253t = textView;
                jVar2.f63249r = textView;
            } else {
                jVar2.f63253t = null;
                jVar2.f63249r = null;
            }
        }
        View view = jVar2.f63249r;
        if (view != null) {
            view.setOnClickListener(cVar3);
        }
        ImageView imageView9 = (ImageView) jVar2.findViewById(R$id.f63007q);
        TextView textView2 = (TextView) jVar2.findViewById(R$id.f63008r);
        if (imageView9 != null) {
            imageView9.setImageDrawable(Util.getDrawable(context, resources, i29));
            jVar2.f63247q = imageView9;
            jVar2.f63251s = null;
        } else if (textView2 != null) {
            textView2.setTypeface(font);
            jVar2.f63251s = textView2;
            jVar2.f63247q = textView2;
        } else {
            jVar2.f63251s = null;
            jVar2.f63247q = null;
        }
        View view2 = jVar2.f63247q;
        if (view2 != null) {
            view2.setOnClickListener(cVar3);
        }
        ImageView imageView10 = (ImageView) jVar2.findViewById(R$id.I);
        jVar2.f63255u = imageView10;
        if (imageView10 != null) {
            imageView10.setOnClickListener(cVar3);
        }
        ImageView imageView11 = (ImageView) jVar2.findViewById(R$id.M);
        jVar2.f63257v = imageView11;
        if (imageView11 != null) {
            imageView11.setOnClickListener(cVar3);
        }
        jVar2.V = resources.getInteger(R$integer.f63018b) / 100.0f;
        jVar2.W = resources.getInteger(R$integer.f63017a) / 100.0f;
        ImageView imageView12 = (ImageView) jVar2.findViewById(R$id.T);
        jVar2.f63259w = imageView12;
        if (imageView12 != null) {
            imageView12.setImageDrawable(Util.getDrawable(context, resources, i11));
            jVar2.g0(false, imageView12);
        }
        c0 c0Var = new c0(jVar2);
        jVar2.f63216a = c0Var;
        c0Var.setAnimationEnabled(z17);
        h hVar = jVar2.new h(new String[]{resources.getString(R$string.f63034h), resources.getString(R$string.f63051y)}, new Drawable[]{Util.getDrawable(context, resources, R$drawable.f62986p), Util.getDrawable(context, resources, R$drawable.f62972b)});
        jVar2.f63227g = hVar;
        jVar2.f63239m = resources.getDimensionPixelSize(R$dimen.f62967a);
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(R$layout.f63022d, (ViewGroup) null);
        jVar2.f63225f = recyclerView;
        recyclerView.setAdapter(hVar);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
        jVar2.f63237l = popupWindow;
        if (Util.f58026a < 23) {
            z21 = false;
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            z21 = false;
        }
        popupWindow.setOnDismissListener(cVar3);
        jVar2.A0 = true;
        jVar2.f63235k = new io.bidmachine.media3.ui.f(getResources());
        jVar2.f63221c0 = Util.getDrawable(context, resources, i20);
        jVar2.f63222d0 = Util.getDrawable(context, resources, i21);
        jVar2.f63224e0 = resources.getString(R$string.f63028b);
        jVar2.f63226f0 = resources.getString(R$string.f63027a);
        jVar2.f63231i = new C0861j();
        jVar2.f63233j = new b();
        jVar2.f63229h = jVar2.new e(resources.getStringArray(R$array.f62965a), B0);
        jVar2.L = Util.getDrawable(context, resources, i22);
        jVar2.M = Util.getDrawable(context, resources, i23);
        jVar2.f63228g0 = Util.getDrawable(context, resources, i14);
        jVar2.f63230h0 = Util.getDrawable(context, resources, i15);
        jVar2.N = Util.getDrawable(context, resources, i16);
        jVar2.O = Util.getDrawable(context, resources, i17);
        jVar2.P = Util.getDrawable(context, resources, i18);
        jVar2.T = Util.getDrawable(context, resources, i19);
        jVar2.U = Util.getDrawable(context, resources, i27);
        jVar2.f63232i0 = resources.getString(R$string.f63030d);
        jVar2.f63234j0 = resources.getString(R$string.f63029c);
        jVar2.Q = resources.getString(R$string.f63036j);
        jVar2.R = resources.getString(R$string.f63037k);
        jVar2.S = resources.getString(R$string.f63035i);
        jVar2.f63217a0 = resources.getString(R$string.f63040n);
        jVar2.f63219b0 = resources.getString(R$string.f63039m);
        c0Var.setShowButton((ViewGroup) jVar2.findViewById(R$id.f62995e), true);
        c0Var.setShowButton(jVar2.f63247q, z11);
        c0Var.setShowButton(jVar2.f63249r, z20);
        c0Var.setShowButton(imageView6, z19);
        c0Var.setShowButton(imageView7, z18);
        c0Var.setShowButton(imageView11, z14);
        c0Var.setShowButton(imageView, z15);
        c0Var.setShowButton(imageView12, z16);
        c0Var.setShowButton(imageView10, jVar2.f63256u0 != 0 ? true : z21);
        jVar2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: io.bidmachine.media3.ui.i
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i49, int i50, int i51, int i52, int i53, int i54, int i55, int i56) {
                this.f63215a.b0(view3, i49, i50, i51, i52, i53, i54, i55, i56);
            }
        });
    }
}
