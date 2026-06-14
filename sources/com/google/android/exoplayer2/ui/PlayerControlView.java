package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a3;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.ui.m0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.RepeatModeUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.x3;
import com.google.android.exoplayer2.z2;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class PlayerControlView extends FrameLayout {
    private final String A;
    private final Drawable B;
    private final Drawable C;
    private final float D;
    private final float E;
    private final String F;
    private final String G;
    private a3 H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private int M;
    private int N;
    private int O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private long U;
    private long[] V;
    private boolean[] W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f24447a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private long[] f24448a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f24449b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean[] f24450b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f24451c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private long f24452c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private long f24453d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final View f24454e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private long f24455e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View f24456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final View f24457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final View f24458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View f24459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ImageView f24460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ImageView f24461k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final View f24462l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final TextView f24463m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final TextView f24464n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final m0 f24465o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final StringBuilder f24466p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Formatter f24467q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final s3.b f24468r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final s3.d f24469s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Runnable f24470t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Runnable f24471u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Drawable f24472v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Drawable f24473w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Drawable f24474x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final String f24475y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final String f24476z;

    @RequiresApi(21)
    private static final class Api21 {
        @DoNotInline
        public static boolean isAccessibilityFocused(View view) {
            return view.isAccessibilityFocused();
        }
    }

    private final class b implements a3.d, m0.a, View.OnClickListener {
        private b() {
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
            a3 a3Var = PlayerControlView.this.H;
            if (a3Var == null) {
                return;
            }
            if (PlayerControlView.this.f24454e == view) {
                a3Var.seekToNext();
                return;
            }
            if (PlayerControlView.this.f24451c == view) {
                a3Var.seekToPrevious();
                return;
            }
            if (PlayerControlView.this.f24458h == view) {
                if (a3Var.getPlaybackState() != 4) {
                    a3Var.seekForward();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.f24459i == view) {
                a3Var.seekBack();
                return;
            }
            if (PlayerControlView.this.f24456f == view) {
                PlayerControlView.this.A(a3Var);
                return;
            }
            if (PlayerControlView.this.f24457g == view) {
                PlayerControlView.this.z(a3Var);
            } else if (PlayerControlView.this.f24460j == view) {
                a3Var.setRepeatMode(RepeatModeUtil.getNextRepeatMode(a3Var.getRepeatMode(), PlayerControlView.this.O));
            } else if (PlayerControlView.this.f24461k == view) {
                a3Var.setShuffleModeEnabled(!a3Var.getShuffleModeEnabled());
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

        @Override // com.google.android.exoplayer2.a3.d
        public void onEvents(a3 a3Var, a3.c cVar) {
            if (cVar.containsAny(4, 5)) {
                PlayerControlView.this.N();
            }
            if (cVar.containsAny(4, 5, 7)) {
                PlayerControlView.this.O();
            }
            if (cVar.contains(8)) {
                PlayerControlView.this.P();
            }
            if (cVar.contains(9)) {
                PlayerControlView.this.Q();
            }
            if (cVar.containsAny(8, 9, 11, 0, 13)) {
                PlayerControlView.this.M();
            }
            if (cVar.containsAny(11, 0)) {
                PlayerControlView.this.R();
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
            if (PlayerControlView.this.f24464n != null) {
                PlayerControlView.this.f24464n.setText(Util.getStringForTime(PlayerControlView.this.f24466p, PlayerControlView.this.f24467q, j10));
            }
        }

        @Override // com.google.android.exoplayer2.ui.m0.a
        public void onScrubStart(m0 m0Var, long j10) {
            PlayerControlView.this.L = true;
            if (PlayerControlView.this.f24464n != null) {
                PlayerControlView.this.f24464n.setText(Util.getStringForTime(PlayerControlView.this.f24466p, PlayerControlView.this.f24467q, j10));
            }
        }

        @Override // com.google.android.exoplayer2.ui.m0.a
        public void onScrubStop(m0 m0Var, long j10, boolean z10) {
            PlayerControlView.this.L = false;
            if (z10 || PlayerControlView.this.H == null) {
                return;
            }
            PlayerControlView playerControlView = PlayerControlView.this;
            playerControlView.I(playerControlView.H, j10);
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

    public interface c {
    }

    public interface d {
        void onVisibilityChange(int i10);
    }

    static {
        ExoPlayerLibraryInfo.registerModule("goog.exo.ui");
    }

    public PlayerControlView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(a3 a3Var) {
        int playbackState = a3Var.getPlaybackState();
        if (playbackState == 1) {
            a3Var.prepare();
        } else if (playbackState == 4) {
            H(a3Var, a3Var.getCurrentMediaItemIndex(), -9223372036854775807L);
        }
        a3Var.play();
    }

    private void B(a3 a3Var) {
        int playbackState = a3Var.getPlaybackState();
        if (playbackState == 1 || playbackState == 4 || !a3Var.getPlayWhenReady()) {
            A(a3Var);
        } else {
            z(a3Var);
        }
    }

    private static int C(TypedArray typedArray, int i10) {
        return typedArray.getInt(R$styleable.f24645z, i10);
    }

    private void D() {
        removeCallbacks(this.f24471u);
        if (this.M <= 0) {
            this.U = -9223372036854775807L;
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i10 = this.M;
        this.U = jUptimeMillis + ((long) i10);
        if (this.I) {
            postDelayed(this.f24471u, i10);
        }
    }

    private static boolean E(int i10) {
        return i10 == 90 || i10 == 89 || i10 == 85 || i10 == 79 || i10 == 126 || i10 == 127 || i10 == 87 || i10 == 88;
    }

    private void F() {
        View view;
        View view2;
        boolean zJ = J();
        if (!zJ && (view2 = this.f24456f) != null) {
            view2.sendAccessibilityEvent(8);
        } else {
            if (!zJ || (view = this.f24457g) == null) {
                return;
            }
            view.sendAccessibilityEvent(8);
        }
    }

    private void G() {
        View view;
        View view2;
        boolean zJ = J();
        if (!zJ && (view2 = this.f24456f) != null) {
            view2.requestFocus();
        } else {
            if (!zJ || (view = this.f24457g) == null) {
                return;
            }
            view.requestFocus();
        }
    }

    private void H(a3 a3Var, int i10, long j10) {
        a3Var.seekTo(i10, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(a3 a3Var, long j10) {
        int currentMediaItemIndex;
        s3 currentTimeline = a3Var.getCurrentTimeline();
        if (this.K && !currentTimeline.isEmpty()) {
            int windowCount = currentTimeline.getWindowCount();
            currentMediaItemIndex = 0;
            while (true) {
                long durationMs = currentTimeline.getWindow(currentMediaItemIndex, this.f24469s).getDurationMs();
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
        H(a3Var, currentMediaItemIndex, j10);
        O();
    }

    private boolean J() {
        a3 a3Var = this.H;
        return (a3Var == null || a3Var.getPlaybackState() == 4 || this.H.getPlaybackState() == 1 || !this.H.getPlayWhenReady()) ? false : true;
    }

    private void K() {
        N();
        M();
        P();
        Q();
        R();
    }

    private void L(boolean z10, boolean z11, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z11);
        view.setAlpha(z11 ? this.D : this.E);
        view.setVisibility(z10 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        boolean zIsCommandAvailable;
        boolean zIsCommandAvailable2;
        boolean zIsCommandAvailable3;
        boolean zIsCommandAvailable4;
        boolean zIsCommandAvailable5;
        if (isVisible() && this.I) {
            a3 a3Var = this.H;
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
            L(this.R, zIsCommandAvailable3, this.f24451c);
            L(this.P, zIsCommandAvailable4, this.f24459i);
            L(this.Q, zIsCommandAvailable5, this.f24458h);
            L(this.S, zIsCommandAvailable2, this.f24454e);
            m0 m0Var = this.f24465o;
            if (m0Var != null) {
                m0Var.setEnabled(zIsCommandAvailable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        boolean z10;
        boolean z11;
        if (isVisible() && this.I) {
            boolean zJ = J();
            View view = this.f24456f;
            boolean z12 = true;
            if (view != null) {
                z10 = zJ && view.isFocused();
                z11 = Util.f25287a < 21 ? z10 : zJ && Api21.isAccessibilityFocused(this.f24456f);
                this.f24456f.setVisibility(zJ ? 8 : 0);
            } else {
                z10 = false;
                z11 = false;
            }
            View view2 = this.f24457g;
            if (view2 != null) {
                z10 |= !zJ && view2.isFocused();
                if (Util.f25287a < 21) {
                    z12 = z10;
                } else if (zJ || !Api21.isAccessibilityFocused(this.f24457g)) {
                    z12 = false;
                }
                z11 |= z12;
                this.f24457g.setVisibility(zJ ? 0 : 8);
            }
            if (z10) {
                G();
            }
            if (z11) {
                F();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        long contentPosition;
        long contentBufferedPosition;
        if (isVisible() && this.I) {
            a3 a3Var = this.H;
            if (a3Var != null) {
                contentPosition = this.f24452c0 + a3Var.getContentPosition();
                contentBufferedPosition = this.f24452c0 + a3Var.getContentBufferedPosition();
            } else {
                contentPosition = 0;
                contentBufferedPosition = 0;
            }
            boolean z10 = contentPosition != this.f24453d0;
            this.f24453d0 = contentPosition;
            this.f24455e0 = contentBufferedPosition;
            TextView textView = this.f24464n;
            if (textView != null && !this.L && z10) {
                textView.setText(Util.getStringForTime(this.f24466p, this.f24467q, contentPosition));
            }
            m0 m0Var = this.f24465o;
            if (m0Var != null) {
                m0Var.setPosition(contentPosition);
                this.f24465o.setBufferedPosition(contentBufferedPosition);
            }
            removeCallbacks(this.f24470t);
            int playbackState = a3Var == null ? 1 : a3Var.getPlaybackState();
            if (a3Var == null || !a3Var.isPlaying()) {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(this.f24470t, 1000L);
                return;
            }
            m0 m0Var2 = this.f24465o;
            long jMin = Math.min(m0Var2 != null ? m0Var2.getPreferredUpdateDelay() : 1000L, 1000 - (contentPosition % 1000));
            float f10 = a3Var.getPlaybackParameters().f25656a;
            postDelayed(this.f24470t, Util.constrainValue(f10 > 0.0f ? (long) (jMin / f10) : 1000L, this.N, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        ImageView imageView;
        if (isVisible() && this.I && (imageView = this.f24460j) != null) {
            if (this.O == 0) {
                L(false, false, imageView);
                return;
            }
            a3 a3Var = this.H;
            if (a3Var == null) {
                L(true, false, imageView);
                this.f24460j.setImageDrawable(this.f24472v);
                this.f24460j.setContentDescription(this.f24475y);
                return;
            }
            L(true, true, imageView);
            int repeatMode = a3Var.getRepeatMode();
            if (repeatMode == 0) {
                this.f24460j.setImageDrawable(this.f24472v);
                this.f24460j.setContentDescription(this.f24475y);
            } else if (repeatMode == 1) {
                this.f24460j.setImageDrawable(this.f24473w);
                this.f24460j.setContentDescription(this.f24476z);
            } else if (repeatMode == 2) {
                this.f24460j.setImageDrawable(this.f24474x);
                this.f24460j.setContentDescription(this.A);
            }
            this.f24460j.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        ImageView imageView;
        if (isVisible() && this.I && (imageView = this.f24461k) != null) {
            a3 a3Var = this.H;
            if (!this.T) {
                L(false, false, imageView);
                return;
            }
            if (a3Var == null) {
                L(true, false, imageView);
                this.f24461k.setImageDrawable(this.C);
                this.f24461k.setContentDescription(this.G);
            } else {
                L(true, true, imageView);
                this.f24461k.setImageDrawable(a3Var.getShuffleModeEnabled() ? this.B : this.C);
                this.f24461k.setContentDescription(a3Var.getShuffleModeEnabled() ? this.F : this.G);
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
    public void R() {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.PlayerControlView.R():void");
    }

    private static boolean y(s3 s3Var, s3.d dVar) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void z(a3 a3Var) {
        a3Var.pause();
    }

    public void addVisibilityListener(d dVar) {
        Assertions.checkNotNull(dVar);
        this.f24449b.add(dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return dispatchMediaKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public boolean dispatchMediaKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        a3 a3Var = this.H;
        if (a3Var == null || !E(keyCode)) {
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
            B(a3Var);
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
            A(a3Var);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        z(a3Var);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.f24471u);
        } else if (motionEvent.getAction() == 1) {
            D();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Nullable
    public a3 getPlayer() {
        return this.H;
    }

    public int getRepeatToggleModes() {
        return this.O;
    }

    public boolean getShowShuffleButton() {
        return this.T;
    }

    public int getShowTimeoutMs() {
        return this.M;
    }

    public boolean getShowVrButton() {
        View view = this.f24462l;
        return view != null && view.getVisibility() == 0;
    }

    public void hide() {
        if (isVisible()) {
            setVisibility(8);
            Iterator it = this.f24449b.iterator();
            while (it.hasNext()) {
                ((d) it.next()).onVisibilityChange(getVisibility());
            }
            removeCallbacks(this.f24470t);
            removeCallbacks(this.f24471u);
            this.U = -9223372036854775807L;
        }
    }

    public boolean isVisible() {
        return getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.I = true;
        long j10 = this.U;
        if (j10 != -9223372036854775807L) {
            long jUptimeMillis = j10 - SystemClock.uptimeMillis();
            if (jUptimeMillis <= 0) {
                hide();
            } else {
                postDelayed(this.f24471u, jUptimeMillis);
            }
        } else if (isVisible()) {
            D();
        }
        K();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I = false;
        removeCallbacks(this.f24470t);
        removeCallbacks(this.f24471u);
    }

    public void removeVisibilityListener(d dVar) {
        this.f24449b.remove(dVar);
    }

    public void setExtraAdGroupMarkers(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        if (jArr == null) {
            this.f24448a0 = new long[0];
            this.f24450b0 = new boolean[0];
        } else {
            boolean[] zArr2 = (boolean[]) Assertions.checkNotNull(zArr);
            Assertions.checkArgument(jArr.length == zArr2.length);
            this.f24448a0 = jArr;
            this.f24450b0 = zArr2;
        }
        R();
    }

    public void setPlayer(@Nullable a3 a3Var) {
        Assertions.checkState(Looper.myLooper() == Looper.getMainLooper());
        Assertions.checkArgument(a3Var == null || a3Var.getApplicationLooper() == Looper.getMainLooper());
        a3 a3Var2 = this.H;
        if (a3Var2 == a3Var) {
            return;
        }
        if (a3Var2 != null) {
            a3Var2.removeListener(this.f24447a);
        }
        this.H = a3Var;
        if (a3Var != null) {
            a3Var.addListener(this.f24447a);
        }
        K();
    }

    public void setProgressUpdateListener(@Nullable c cVar) {
    }

    public void setRepeatToggleModes(int i10) {
        this.O = i10;
        a3 a3Var = this.H;
        if (a3Var != null) {
            int repeatMode = a3Var.getRepeatMode();
            if (i10 == 0 && repeatMode != 0) {
                this.H.setRepeatMode(0);
            } else if (i10 == 1 && repeatMode == 2) {
                this.H.setRepeatMode(1);
            } else if (i10 == 2 && repeatMode == 1) {
                this.H.setRepeatMode(2);
            }
        }
        P();
    }

    public void setShowFastForwardButton(boolean z10) {
        this.Q = z10;
        M();
    }

    public void setShowMultiWindowTimeBar(boolean z10) {
        this.J = z10;
        R();
    }

    public void setShowNextButton(boolean z10) {
        this.S = z10;
        M();
    }

    public void setShowPreviousButton(boolean z10) {
        this.R = z10;
        M();
    }

    public void setShowRewindButton(boolean z10) {
        this.P = z10;
        M();
    }

    public void setShowShuffleButton(boolean z10) {
        this.T = z10;
        Q();
    }

    public void setShowTimeoutMs(int i10) {
        this.M = i10;
        if (isVisible()) {
            D();
        }
    }

    public void setShowVrButton(boolean z10) {
        View view = this.f24462l;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i10) {
        this.N = Util.constrainValue(i10, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        View view = this.f24462l;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            L(getShowVrButton(), onClickListener != null, this.f24462l);
        }
    }

    public void show() {
        if (!isVisible()) {
            setVisibility(0);
            Iterator it = this.f24449b.iterator();
            while (it.hasNext()) {
                ((d) it.next()).onVisibilityChange(getVisibility());
            }
            K();
            G();
            F();
        }
        D();
    }

    public PlayerControlView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayerControlView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, attributeSet);
    }

    public PlayerControlView(Context context, @Nullable AttributeSet attributeSet, int i10, @Nullable AttributeSet attributeSet2) {
        super(context, attributeSet, i10);
        int resourceId = R$layout.f24561b;
        this.M = 5000;
        this.O = 0;
        this.N = 200;
        this.U = -9223372036854775807L;
        this.P = true;
        this.Q = true;
        this.R = true;
        this.S = true;
        this.T = false;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R$styleable.f24643x, i10, 0);
            try {
                this.M = typedArrayObtainStyledAttributes.getInt(R$styleable.F, this.M);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.f24644y, resourceId);
                this.O = C(typedArrayObtainStyledAttributes, this.O);
                this.P = typedArrayObtainStyledAttributes.getBoolean(R$styleable.D, this.P);
                this.Q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.A, this.Q);
                this.R = typedArrayObtainStyledAttributes.getBoolean(R$styleable.C, this.R);
                this.S = typedArrayObtainStyledAttributes.getBoolean(R$styleable.B, this.S);
                this.T = typedArrayObtainStyledAttributes.getBoolean(R$styleable.E, this.T);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(R$styleable.G, this.N));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.f24449b = new CopyOnWriteArrayList();
        this.f24468r = new s3.b();
        this.f24469s = new s3.d();
        StringBuilder sb2 = new StringBuilder();
        this.f24466p = sb2;
        this.f24467q = new Formatter(sb2, Locale.getDefault());
        this.V = new long[0];
        this.W = new boolean[0];
        this.f24448a0 = new long[0];
        this.f24450b0 = new boolean[0];
        b bVar = new b();
        this.f24447a = bVar;
        this.f24470t = new Runnable() { // from class: com.google.android.exoplayer2.ui.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f24756a.O();
            }
        };
        this.f24471u = new Runnable() { // from class: com.google.android.exoplayer2.ui.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f24795a.hide();
            }
        };
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        m0 m0Var = (m0) findViewById(R$id.H);
        View viewFindViewById = findViewById(R$id.I);
        if (m0Var != null) {
            this.f24465o = m0Var;
        } else if (viewFindViewById != null) {
            g gVar = new g(context, null, 0, attributeSet2);
            gVar.setId(R$id.H);
            gVar.setLayoutParams(viewFindViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
            viewGroup.removeView(viewFindViewById);
            viewGroup.addView(gVar, iIndexOfChild);
            this.f24465o = gVar;
        } else {
            this.f24465o = null;
        }
        this.f24463m = (TextView) findViewById(R$id.f24544m);
        this.f24464n = (TextView) findViewById(R$id.F);
        m0 m0Var2 = this.f24465o;
        if (m0Var2 != null) {
            m0Var2.addListener(bVar);
        }
        View viewFindViewById2 = findViewById(R$id.C);
        this.f24456f = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(bVar);
        }
        View viewFindViewById3 = findViewById(R$id.B);
        this.f24457g = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(bVar);
        }
        View viewFindViewById4 = findViewById(R$id.G);
        this.f24451c = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(bVar);
        }
        View viewFindViewById5 = findViewById(R$id.f24555x);
        this.f24454e = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(bVar);
        }
        View viewFindViewById6 = findViewById(R$id.K);
        this.f24459i = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(bVar);
        }
        View viewFindViewById7 = findViewById(R$id.f24548q);
        this.f24458h = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(bVar);
        }
        ImageView imageView = (ImageView) findViewById(R$id.J);
        this.f24460j = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(bVar);
        }
        ImageView imageView2 = (ImageView) findViewById(R$id.N);
        this.f24461k = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(bVar);
        }
        View viewFindViewById8 = findViewById(R$id.U);
        this.f24462l = viewFindViewById8;
        setShowVrButton(false);
        L(false, false, viewFindViewById8);
        Resources resources = context.getResources();
        this.D = resources.getInteger(R$integer.f24559b) / 100.0f;
        this.E = resources.getInteger(R$integer.f24558a) / 100.0f;
        this.f24472v = resources.getDrawable(R$drawable.f24513b);
        this.f24473w = resources.getDrawable(R$drawable.f24514c);
        this.f24474x = resources.getDrawable(R$drawable.f24512a);
        this.B = resources.getDrawable(R$drawable.f24516e);
        this.C = resources.getDrawable(R$drawable.f24515d);
        this.f24475y = resources.getString(R$string.f24579j);
        this.f24476z = resources.getString(R$string.f24580k);
        this.A = resources.getString(R$string.f24578i);
        this.F = resources.getString(R$string.f24583n);
        this.G = resources.getString(R$string.f24582m);
        this.f24453d0 = -9223372036854775807L;
        this.f24455e0 = -9223372036854775807L;
    }
}
