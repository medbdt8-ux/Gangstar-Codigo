package com.google.android.exoplayer2.ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.opengl.GLSurfaceView;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a3;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.ui.p;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.android.exoplayer2.x3;
import com.google.android.exoplayer2.z2;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class StyledPlayerView extends FrameLayout implements com.google.android.exoplayer2.ui.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f24657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AspectRatioFrameLayout f24658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f24659c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final View f24660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f24661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ImageView f24662g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final SubtitleView f24663h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View f24664i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final TextView f24665j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p f24666k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final FrameLayout f24667l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final FrameLayout f24668m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a3 f24669n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f24670o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private p.m f24671p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f24672q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f24673r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f24674s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f24675t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private CharSequence f24676u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f24677v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f24678w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f24679x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f24680y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f24681z;

    private final class a implements a3.d, View.OnLayoutChangeListener, View.OnClickListener, p.m, p.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s3.b f24682a = new s3.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f24683b;

        public a() {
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
            StyledPlayerView.this.E();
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

        @Override // com.google.android.exoplayer2.ui.p.d
        public void onFullScreenModeChanged(boolean z10) {
            StyledPlayerView.h(StyledPlayerView.this);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z10) {
            super.onIsLoadingChanged(z10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z10) {
            super.onIsPlayingChanged(z10);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            StyledPlayerView.q((TextureView) view, StyledPlayerView.this.f24681z);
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
        public void onPlayWhenReadyChanged(boolean z10, int i10) {
            StyledPlayerView.this.G();
            StyledPlayerView.this.I();
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(z2 z2Var) {
            super.onPlaybackParametersChanged(z2Var);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public void onPlaybackStateChanged(int i10) {
            StyledPlayerView.this.G();
            StyledPlayerView.this.J();
            StyledPlayerView.this.I();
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
        public void onRenderedFirstFrame() {
            if (StyledPlayerView.this.f24659c != null) {
                StyledPlayerView.this.f24659c.setVisibility(4);
            }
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
        public void onTracksChanged(x3 x3Var) {
            a3 a3Var = (a3) Assertions.checkNotNull(StyledPlayerView.this.f24669n);
            s3 currentTimeline = a3Var.getCurrentTimeline();
            if (currentTimeline.isEmpty()) {
                this.f24683b = null;
            } else if (a3Var.getCurrentTracks().isEmpty()) {
                Object obj = this.f24683b;
                if (obj != null) {
                    int indexOfPeriod = currentTimeline.getIndexOfPeriod(obj);
                    if (indexOfPeriod != -1) {
                        if (a3Var.getCurrentMediaItemIndex() == currentTimeline.getPeriod(indexOfPeriod, this.f24682a).f23549c) {
                            return;
                        }
                    }
                    this.f24683b = null;
                }
            } else {
                this.f24683b = currentTimeline.getPeriod(a3Var.getCurrentPeriodIndex(), this.f24682a, true).f23548b;
            }
            StyledPlayerView.this.K(false);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public void onVideoSizeChanged(com.google.android.exoplayer2.video.r rVar) {
            StyledPlayerView.this.F();
        }

        @Override // com.google.android.exoplayer2.ui.p.m
        public void onVisibilityChange(int i10) {
            StyledPlayerView.this.H();
            StyledPlayerView.g(StyledPlayerView.this);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onVolumeChanged(float f10) {
            super.onVolumeChanged(f10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public void onCues(z2.f fVar) {
            if (StyledPlayerView.this.f24663h != null) {
                StyledPlayerView.this.f24663h.setCues(fVar.f83498a);
            }
        }

        @Override // com.google.android.exoplayer2.a3.d
        public void onPositionDiscontinuity(a3.e eVar, a3.e eVar2, int i10) {
            if (StyledPlayerView.this.w() && StyledPlayerView.this.f24679x) {
                StyledPlayerView.this.hideController();
            }
        }
    }

    public interface b {
    }

    public interface c {
    }

    public StyledPlayerView(Context context) {
        this(context, null);
    }

    private boolean A(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                y(this.f24658b, intrinsicWidth / intrinsicHeight);
                this.f24662g.setImageDrawable(drawable);
                this.f24662g.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private static void B(AspectRatioFrameLayout aspectRatioFrameLayout, int i10) {
        aspectRatioFrameLayout.setResizeMode(i10);
    }

    private boolean C() {
        a3 a3Var = this.f24669n;
        if (a3Var == null) {
            return true;
        }
        int playbackState = a3Var.getPlaybackState();
        return this.f24678w && !this.f24669n.getCurrentTimeline().isEmpty() && (playbackState == 1 || playbackState == 4 || !((a3) Assertions.checkNotNull(this.f24669n)).getPlayWhenReady());
    }

    private void D(boolean z10) {
        if (M()) {
            this.f24666k.setShowTimeoutMs(z10 ? 0 : this.f24677v);
            this.f24666k.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        if (!M() || this.f24669n == null) {
            return;
        }
        if (!this.f24666k.isFullyVisible()) {
            x(true);
        } else if (this.f24680y) {
            this.f24666k.hide();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        a3 a3Var = this.f24669n;
        com.google.android.exoplayer2.video.r videoSize = a3Var != null ? a3Var.getVideoSize() : com.google.android.exoplayer2.video.r.f25531f;
        int i10 = videoSize.f25533a;
        int i11 = videoSize.f25534b;
        int i12 = videoSize.f25535c;
        float f10 = (i11 == 0 || i10 == 0) ? 0.0f : (i10 * videoSize.f25536e) / i11;
        View view = this.f24660e;
        if (view instanceof TextureView) {
            if (f10 > 0.0f && (i12 == 90 || i12 == 270)) {
                f10 = 1.0f / f10;
            }
            if (this.f24681z != 0) {
                view.removeOnLayoutChangeListener(this.f24657a);
            }
            this.f24681z = i12;
            if (i12 != 0) {
                this.f24660e.addOnLayoutChangeListener(this.f24657a);
            }
            q((TextureView) this.f24660e, this.f24681z);
        }
        y(this.f24658b, this.f24661f ? 0.0f : f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void G() {
        /*
            r4 = this;
            android.view.View r0 = r4.f24664i
            if (r0 == 0) goto L2b
            com.google.android.exoplayer2.a3 r0 = r4.f24669n
            r1 = 0
            if (r0 == 0) goto L20
            int r0 = r0.getPlaybackState()
            r2 = 2
            if (r0 != r2) goto L20
            int r0 = r4.f24674s
            r3 = 1
            if (r0 == r2) goto L21
            if (r0 != r3) goto L20
            com.google.android.exoplayer2.a3 r0 = r4.f24669n
            boolean r0 = r0.getPlayWhenReady()
            if (r0 == 0) goto L20
            goto L21
        L20:
            r3 = r1
        L21:
            android.view.View r0 = r4.f24664i
            if (r3 == 0) goto L26
            goto L28
        L26:
            r1 = 8
        L28:
            r0.setVisibility(r1)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.StyledPlayerView.G():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        p pVar = this.f24666k;
        if (pVar == null || !this.f24670o) {
            setContentDescription(null);
        } else if (pVar.isFullyVisible()) {
            setContentDescription(this.f24680y ? getResources().getString(R$string.f24574e) : null);
        } else {
            setContentDescription(getResources().getString(R$string.f24581l));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        if (w() && this.f24679x) {
            hideController();
        } else {
            x(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        TextView textView = this.f24665j;
        if (textView != null) {
            CharSequence charSequence = this.f24676u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f24665j.setVisibility(0);
            } else {
                a3 a3Var = this.f24669n;
                if (a3Var != null) {
                    a3Var.getPlayerError();
                }
                this.f24665j.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(boolean z10) {
        a3 a3Var = this.f24669n;
        if (a3Var == null || a3Var.getCurrentTracks().isEmpty()) {
            if (this.f24675t) {
                return;
            }
            u();
            r();
            return;
        }
        if (z10 && !this.f24675t) {
            r();
        }
        if (a3Var.getCurrentTracks().isTypeSelected(2)) {
            u();
            return;
        }
        r();
        if (L() && (z(a3Var.getMediaMetadata()) || A(this.f24673r))) {
            return;
        }
        u();
    }

    private boolean L() {
        if (!this.f24672q) {
            return false;
        }
        Assertions.checkStateNotNull(this.f24662g);
        return true;
    }

    private boolean M() {
        if (!this.f24670o) {
            return false;
        }
        Assertions.checkStateNotNull(this.f24666k);
        return true;
    }

    static /* synthetic */ b g(StyledPlayerView styledPlayerView) {
        styledPlayerView.getClass();
        return null;
    }

    static /* synthetic */ c h(StyledPlayerView styledPlayerView) {
        styledPlayerView.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q(TextureView textureView, int i10) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != 0.0f && height != 0.0f && i10 != 0) {
            float f10 = width / 2.0f;
            float f11 = height / 2.0f;
            matrix.postRotate(i10, f10, f11);
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f10, f11);
        }
        textureView.setTransform(matrix);
    }

    private void r() {
        View view = this.f24659c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private static void s(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R$drawable.f24517f));
        imageView.setBackgroundColor(resources.getColor(R$color.f24507a));
    }

    public static void switchTargetView(a3 a3Var, @Nullable StyledPlayerView styledPlayerView, @Nullable StyledPlayerView styledPlayerView2) {
        if (styledPlayerView == styledPlayerView2) {
            return;
        }
        if (styledPlayerView2 != null) {
            styledPlayerView2.setPlayer(a3Var);
        }
        if (styledPlayerView != null) {
            styledPlayerView.setPlayer(null);
        }
    }

    private static void t(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R$drawable.f24517f, null));
        imageView.setBackgroundColor(resources.getColor(R$color.f24507a, null));
    }

    private void u() {
        ImageView imageView = this.f24662g;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f24662g.setVisibility(4);
        }
    }

    private boolean v(int i10) {
        return i10 == 19 || i10 == 270 || i10 == 22 || i10 == 271 || i10 == 20 || i10 == 269 || i10 == 21 || i10 == 268 || i10 == 23;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean w() {
        a3 a3Var = this.f24669n;
        return a3Var != null && a3Var.isPlayingAd() && this.f24669n.getPlayWhenReady();
    }

    private void x(boolean z10) {
        if (!(w() && this.f24679x) && M()) {
            boolean z11 = this.f24666k.isFullyVisible() && this.f24666k.getShowTimeoutMs() <= 0;
            boolean zC = C();
            if (z10 || z11 || zC) {
                D(zC);
            }
        }
    }

    private boolean z(n2 n2Var) {
        byte[] bArr = n2Var.f23272k;
        if (bArr == null) {
            return false;
        }
        return A(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        a3 a3Var = this.f24669n;
        if (a3Var != null && a3Var.isPlayingAd()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zV = v(keyEvent.getKeyCode());
        if (zV && M() && !this.f24666k.isFullyVisible()) {
            x(true);
            return true;
        }
        if (dispatchMediaKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            x(true);
            return true;
        }
        if (zV && M()) {
            x(true);
        }
        return false;
    }

    public boolean dispatchMediaKeyEvent(KeyEvent keyEvent) {
        return M() && this.f24666k.dispatchMediaKeyEvent(keyEvent);
    }

    @Override // com.google.android.exoplayer2.ui.b
    public List<com.google.android.exoplayer2.ui.a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f24668m;
        if (frameLayout != null) {
            arrayList.add(new com.google.android.exoplayer2.ui.a(frameLayout, 4, "Transparent overlay does not impact viewability"));
        }
        p pVar = this.f24666k;
        if (pVar != null) {
            arrayList.add(new com.google.android.exoplayer2.ui.a(pVar, 1));
        }
        return ImmutableList.copyOf((Collection) arrayList);
    }

    @Override // com.google.android.exoplayer2.ui.b
    public ViewGroup getAdViewGroup() {
        return (ViewGroup) Assertions.checkStateNotNull(this.f24667l, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.f24678w;
    }

    public boolean getControllerHideOnTouch() {
        return this.f24680y;
    }

    public int getControllerShowTimeoutMs() {
        return this.f24677v;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.f24673r;
    }

    @Nullable
    public FrameLayout getOverlayFrameLayout() {
        return this.f24668m;
    }

    @Nullable
    public a3 getPlayer() {
        return this.f24669n;
    }

    public int getResizeMode() {
        Assertions.checkStateNotNull(this.f24658b);
        return this.f24658b.getResizeMode();
    }

    @Nullable
    public SubtitleView getSubtitleView() {
        return this.f24663h;
    }

    public boolean getUseArtwork() {
        return this.f24672q;
    }

    public boolean getUseController() {
        return this.f24670o;
    }

    @Nullable
    public View getVideoSurfaceView() {
        return this.f24660e;
    }

    public void hideController() {
        p pVar = this.f24666k;
        if (pVar != null) {
            pVar.hide();
        }
    }

    public boolean isControllerFullyVisible() {
        p pVar = this.f24666k;
        return pVar != null && pVar.isFullyVisible();
    }

    public void onPause() {
        View view = this.f24660e;
        if (view instanceof GLSurfaceView) {
            ((GLSurfaceView) view).onPause();
        }
    }

    public void onResume() {
        View view = this.f24660e;
        if (view instanceof GLSurfaceView) {
            ((GLSurfaceView) view).onResume();
        }
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!M() || this.f24669n == null) {
            return false;
        }
        x(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        E();
        return super.performClick();
    }

    public void setAspectRatioListener(@Nullable AspectRatioFrameLayout.b bVar) {
        Assertions.checkStateNotNull(this.f24658b);
        this.f24658b.setAspectRatioListener(bVar);
    }

    public void setControllerAutoShow(boolean z10) {
        this.f24678w = z10;
    }

    public void setControllerHideDuringAds(boolean z10) {
        this.f24679x = z10;
    }

    public void setControllerHideOnTouch(boolean z10) {
        Assertions.checkStateNotNull(this.f24666k);
        this.f24680y = z10;
        H();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(@Nullable p.d dVar) {
        Assertions.checkStateNotNull(this.f24666k);
        this.f24666k.setOnFullScreenModeChangedListener(dVar);
    }

    public void setControllerShowTimeoutMs(int i10) {
        Assertions.checkStateNotNull(this.f24666k);
        this.f24677v = i10;
        if (this.f24666k.isFullyVisible()) {
            showController();
        }
    }

    public void setControllerVisibilityListener(@Nullable b bVar) {
        setControllerVisibilityListener((p.m) null);
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        Assertions.checkState(this.f24665j != null);
        this.f24676u = charSequence;
        J();
    }

    public void setDefaultArtwork(@Nullable Drawable drawable) {
        if (this.f24673r != drawable) {
            this.f24673r = drawable;
            K(false);
        }
    }

    public void setErrorMessageProvider(@Nullable com.google.android.exoplayer2.util.g gVar) {
        if (gVar != null) {
            J();
        }
    }

    public void setExtraAdGroupMarkers(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        Assertions.checkStateNotNull(this.f24666k);
        this.f24666k.setExtraAdGroupMarkers(jArr, zArr);
    }

    public void setFullscreenButtonClickListener(@Nullable c cVar) {
        Assertions.checkStateNotNull(this.f24666k);
        this.f24666k.setOnFullScreenModeChangedListener(this.f24657a);
    }

    public void setKeepContentOnPlayerReset(boolean z10) {
        if (this.f24675t != z10) {
            this.f24675t = z10;
            K(false);
        }
    }

    public void setPlayer(@Nullable a3 a3Var) {
        Assertions.checkState(Looper.myLooper() == Looper.getMainLooper());
        Assertions.checkArgument(a3Var == null || a3Var.getApplicationLooper() == Looper.getMainLooper());
        a3 a3Var2 = this.f24669n;
        if (a3Var2 == a3Var) {
            return;
        }
        if (a3Var2 != null) {
            a3Var2.removeListener(this.f24657a);
            View view = this.f24660e;
            if (view instanceof TextureView) {
                a3Var2.clearVideoTextureView((TextureView) view);
            } else if (view instanceof SurfaceView) {
                a3Var2.clearVideoSurfaceView((SurfaceView) view);
            }
        }
        SubtitleView subtitleView = this.f24663h;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f24669n = a3Var;
        if (M()) {
            this.f24666k.setPlayer(a3Var);
        }
        G();
        J();
        K(true);
        if (a3Var == null) {
            hideController();
            return;
        }
        if (a3Var.isCommandAvailable(27)) {
            View view2 = this.f24660e;
            if (view2 instanceof TextureView) {
                a3Var.setVideoTextureView((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                a3Var.setVideoSurfaceView((SurfaceView) view2);
            }
            F();
        }
        if (this.f24663h != null && a3Var.isCommandAvailable(28)) {
            this.f24663h.setCues(a3Var.getCurrentCues().f83498a);
        }
        a3Var.addListener(this.f24657a);
        x(false);
    }

    public void setRepeatToggleModes(int i10) {
        Assertions.checkStateNotNull(this.f24666k);
        this.f24666k.setRepeatToggleModes(i10);
    }

    public void setResizeMode(int i10) {
        Assertions.checkStateNotNull(this.f24658b);
        this.f24658b.setResizeMode(i10);
    }

    public void setShowBuffering(int i10) {
        if (this.f24674s != i10) {
            this.f24674s = i10;
            G();
        }
    }

    public void setShowFastForwardButton(boolean z10) {
        Assertions.checkStateNotNull(this.f24666k);
        this.f24666k.setShowFastForwardButton(z10);
    }

    public void setShowMultiWindowTimeBar(boolean z10) {
        Assertions.checkStateNotNull(this.f24666k);
        this.f24666k.setShowMultiWindowTimeBar(z10);
    }

    public void setShowNextButton(boolean z10) {
        Assertions.checkStateNotNull(this.f24666k);
        this.f24666k.setShowNextButton(z10);
    }

    public void setShowPreviousButton(boolean z10) {
        Assertions.checkStateNotNull(this.f24666k);
        this.f24666k.setShowPreviousButton(z10);
    }

    public void setShowRewindButton(boolean z10) {
        Assertions.checkStateNotNull(this.f24666k);
        this.f24666k.setShowRewindButton(z10);
    }

    public void setShowShuffleButton(boolean z10) {
        Assertions.checkStateNotNull(this.f24666k);
        this.f24666k.setShowShuffleButton(z10);
    }

    public void setShowSubtitleButton(boolean z10) {
        Assertions.checkStateNotNull(this.f24666k);
        this.f24666k.setShowSubtitleButton(z10);
    }

    public void setShowVrButton(boolean z10) {
        Assertions.checkStateNotNull(this.f24666k);
        this.f24666k.setShowVrButton(z10);
    }

    public void setShutterBackgroundColor(@ColorInt int i10) {
        View view = this.f24659c;
        if (view != null) {
            view.setBackgroundColor(i10);
        }
    }

    public void setUseArtwork(boolean z10) {
        Assertions.checkState((z10 && this.f24662g == null) ? false : true);
        if (this.f24672q != z10) {
            this.f24672q = z10;
            K(false);
        }
    }

    public void setUseController(boolean z10) {
        boolean z11 = true;
        Assertions.checkState((z10 && this.f24666k == null) ? false : true);
        if (!z10 && !hasOnClickListeners()) {
            z11 = false;
        }
        setClickable(z11);
        if (this.f24670o == z10) {
            return;
        }
        this.f24670o = z10;
        if (M()) {
            this.f24666k.setPlayer(this.f24669n);
        } else {
            p pVar = this.f24666k;
            if (pVar != null) {
                pVar.hide();
                this.f24666k.setPlayer(null);
            }
        }
        H();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        View view = this.f24660e;
        if (view instanceof SurfaceView) {
            view.setVisibility(i10);
        }
    }

    public void showController() {
        D(C());
    }

    protected void y(AspectRatioFrameLayout aspectRatioFrameLayout, float f10) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f10);
        }
    }

    public StyledPlayerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Deprecated
    public void setControllerVisibilityListener(@Nullable p.m mVar) {
        Assertions.checkStateNotNull(this.f24666k);
        p.m mVar2 = this.f24671p;
        if (mVar2 == mVar) {
            return;
        }
        if (mVar2 != null) {
            this.f24666k.removeVisibilityListener(mVar2);
        }
        this.f24671p = mVar;
        if (mVar != null) {
            this.f24666k.addVisibilityListener(mVar);
        }
        setControllerVisibilityListener((b) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StyledPlayerView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        int i11;
        boolean z10;
        int i12;
        int integer;
        boolean z11;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        boolean z14;
        int i15;
        boolean z15;
        boolean z16;
        int i16;
        boolean z17;
        super(context, attributeSet, i10);
        a aVar = new a();
        this.f24657a = aVar;
        if (isInEditMode()) {
            this.f24658b = null;
            this.f24659c = null;
            this.f24660e = null;
            this.f24661f = false;
            this.f24662g = null;
            this.f24663h = null;
            this.f24664i = null;
            this.f24665j = null;
            this.f24666k = null;
            this.f24667l = null;
            this.f24668m = null;
            ImageView imageView = new ImageView(context);
            if (Util.f25287a >= 23) {
                t(getResources(), imageView);
            } else {
                s(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i17 = R$layout.f24564e;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.f24616j0, i10, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.f24636t0);
                int color = typedArrayObtainStyledAttributes.getColor(R$styleable.f24636t0, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.f24628p0, i17);
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f24640v0, true);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.f24620l0, 0);
                boolean z19 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f24642w0, true);
                int i18 = typedArrayObtainStyledAttributes.getInt(R$styleable.f24638u0, 1);
                int i19 = typedArrayObtainStyledAttributes.getInt(R$styleable.f24630q0, 0);
                int i20 = typedArrayObtainStyledAttributes.getInt(R$styleable.f24634s0, 5000);
                boolean z20 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f24624n0, true);
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f24618k0, true);
                integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.f24632r0, 0);
                this.f24675t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f24626o0, this.f24675t);
                boolean z22 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f24622m0, true);
                typedArrayObtainStyledAttributes.recycle();
                z12 = z20;
                z10 = z21;
                i12 = i19;
                z15 = z19;
                i15 = resourceId2;
                z14 = z18;
                i14 = color;
                z13 = zHasValue;
                i13 = i18;
                i17 = resourceId;
                i11 = i20;
                z11 = z22;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i11 = 5000;
            z10 = true;
            i12 = 0;
            integer = 0;
            z11 = true;
            z12 = true;
            i13 = 1;
            z13 = false;
            i14 = 0;
            z14 = true;
            i15 = 0;
            z15 = true;
        }
        LayoutInflater.from(context).inflate(i17, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R$id.f24540i);
        this.f24658b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            B(aspectRatioFrameLayout, i12);
        }
        View viewFindViewById = findViewById(R$id.O);
        this.f24659c = viewFindViewById;
        if (viewFindViewById != null && z13) {
            viewFindViewById.setBackgroundColor(i14);
        }
        if (aspectRatioFrameLayout != null && i13 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i13 == 2) {
                this.f24660e = new TextureView(context);
            } else if (i13 == 3) {
                try {
                    int i21 = SphericalGLSurfaceView.f25568n;
                    this.f24660e = (View) SphericalGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                    z17 = true;
                    this.f24660e.setLayoutParams(layoutParams);
                    this.f24660e.setOnClickListener(aVar);
                    this.f24660e.setClickable(false);
                    aspectRatioFrameLayout.addView(this.f24660e, 0);
                    z16 = z17;
                } catch (Exception e10) {
                    throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e10);
                }
            } else if (i13 != 4) {
                this.f24660e = new SurfaceView(context);
            } else {
                try {
                    int i22 = VideoDecoderGLSurfaceView.f25445b;
                    this.f24660e = (View) VideoDecoderGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                } catch (Exception e11) {
                    throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e11);
                }
            }
            z17 = false;
            this.f24660e.setLayoutParams(layoutParams);
            this.f24660e.setOnClickListener(aVar);
            this.f24660e.setClickable(false);
            aspectRatioFrameLayout.addView(this.f24660e, 0);
            z16 = z17;
        } else {
            this.f24660e = null;
            z16 = false;
        }
        this.f24661f = z16;
        this.f24667l = (FrameLayout) findViewById(R$id.f24532a);
        this.f24668m = (FrameLayout) findViewById(R$id.A);
        ImageView imageView2 = (ImageView) findViewById(R$id.f24533b);
        this.f24662g = imageView2;
        this.f24672q = z14 && imageView2 != null;
        if (i15 != 0) {
            this.f24673r = ContextCompat.getDrawable(getContext(), i15);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R$id.R);
        this.f24663h = subtitleView;
        if (subtitleView != null) {
            subtitleView.setUserDefaultStyle();
            subtitleView.setUserDefaultTextSize();
        }
        View viewFindViewById2 = findViewById(R$id.f24537f);
        this.f24664i = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.f24674s = integer;
        TextView textView = (TextView) findViewById(R$id.f24545n);
        this.f24665j = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        p pVar = (p) findViewById(R$id.f24541j);
        View viewFindViewById3 = findViewById(R$id.f24542k);
        if (pVar != null) {
            this.f24666k = pVar;
            i16 = 0;
        } else if (viewFindViewById3 != null) {
            i16 = 0;
            p pVar2 = new p(context, null, 0, attributeSet);
            this.f24666k = pVar2;
            pVar2.setId(R$id.f24541j);
            pVar2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(pVar2, iIndexOfChild);
        } else {
            i16 = 0;
            this.f24666k = null;
        }
        p pVar3 = this.f24666k;
        this.f24677v = pVar3 != null ? i11 : i16;
        this.f24680y = z12;
        this.f24678w = z10;
        this.f24679x = z11;
        this.f24670o = (!z15 || pVar3 == null) ? i16 : 1;
        if (pVar3 != null) {
            pVar3.hideImmediately();
            this.f24666k.addVisibilityListener(aVar);
        }
        if (z15) {
            setClickable(true);
        }
        H();
    }
}
