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
import com.google.android.exoplayer2.ui.PlayerControlView;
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
@Deprecated
public class PlayerView extends FrameLayout implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f24478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AspectRatioFrameLayout f24479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f24480c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final View f24481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f24482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ImageView f24483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final SubtitleView f24484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View f24485i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final TextView f24486j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final PlayerControlView f24487k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final FrameLayout f24488l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final FrameLayout f24489m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a3 f24490n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f24491o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PlayerControlView.d f24492p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f24493q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f24494r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f24495s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f24496t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private CharSequence f24497u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f24498v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f24499w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f24500x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f24501y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f24502z;

    private final class a implements a3.d, View.OnLayoutChangeListener, View.OnClickListener, PlayerControlView.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s3.b f24503a = new s3.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f24504b;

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
            PlayerView.this.C();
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

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            PlayerView.o((TextureView) view, PlayerView.this.f24502z);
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
            PlayerView.this.E();
            PlayerView.this.G();
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(z2 z2Var) {
            super.onPlaybackParametersChanged(z2Var);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public void onPlaybackStateChanged(int i10) {
            PlayerView.this.E();
            PlayerView.this.H();
            PlayerView.this.G();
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
            if (PlayerView.this.f24480c != null) {
                PlayerView.this.f24480c.setVisibility(4);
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
            a3 a3Var = (a3) Assertions.checkNotNull(PlayerView.this.f24490n);
            s3 currentTimeline = a3Var.getCurrentTimeline();
            if (currentTimeline.isEmpty()) {
                this.f24504b = null;
            } else if (a3Var.getCurrentTracks().isEmpty()) {
                Object obj = this.f24504b;
                if (obj != null) {
                    int indexOfPeriod = currentTimeline.getIndexOfPeriod(obj);
                    if (indexOfPeriod != -1) {
                        if (a3Var.getCurrentMediaItemIndex() == currentTimeline.getPeriod(indexOfPeriod, this.f24503a).f23549c) {
                            return;
                        }
                    }
                    this.f24504b = null;
                }
            } else {
                this.f24504b = currentTimeline.getPeriod(a3Var.getCurrentPeriodIndex(), this.f24503a, true).f23548b;
            }
            PlayerView.this.I(false);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public void onVideoSizeChanged(com.google.android.exoplayer2.video.r rVar) {
            PlayerView.this.D();
        }

        @Override // com.google.android.exoplayer2.ui.PlayerControlView.d
        public void onVisibilityChange(int i10) {
            PlayerView.this.F();
        }

        @Override // com.google.android.exoplayer2.a3.d
        public /* bridge */ /* synthetic */ void onVolumeChanged(float f10) {
            super.onVolumeChanged(f10);
        }

        @Override // com.google.android.exoplayer2.a3.d
        public void onCues(z2.f fVar) {
            if (PlayerView.this.f24484h != null) {
                PlayerView.this.f24484h.setCues(fVar.f83498a);
            }
        }

        @Override // com.google.android.exoplayer2.a3.d
        public void onPositionDiscontinuity(a3.e eVar, a3.e eVar2, int i10) {
            if (PlayerView.this.u() && PlayerView.this.f24500x) {
                PlayerView.this.hideController();
            }
        }
    }

    public PlayerView(Context context) {
        this(context, null);
    }

    private boolean A() {
        a3 a3Var = this.f24490n;
        if (a3Var == null) {
            return true;
        }
        int playbackState = a3Var.getPlaybackState();
        return this.f24499w && (playbackState == 1 || playbackState == 4 || !this.f24490n.getPlayWhenReady());
    }

    private void B(boolean z10) {
        if (K()) {
            this.f24487k.setShowTimeoutMs(z10 ? 0 : this.f24498v);
            this.f24487k.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        if (!K() || this.f24490n == null) {
            return;
        }
        if (!this.f24487k.isVisible()) {
            v(true);
        } else if (this.f24501y) {
            this.f24487k.hide();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        a3 a3Var = this.f24490n;
        com.google.android.exoplayer2.video.r videoSize = a3Var != null ? a3Var.getVideoSize() : com.google.android.exoplayer2.video.r.f25531f;
        int i10 = videoSize.f25533a;
        int i11 = videoSize.f25534b;
        int i12 = videoSize.f25535c;
        float f10 = (i11 == 0 || i10 == 0) ? 0.0f : (i10 * videoSize.f25536e) / i11;
        View view = this.f24481e;
        if (view instanceof TextureView) {
            if (f10 > 0.0f && (i12 == 90 || i12 == 270)) {
                f10 = 1.0f / f10;
            }
            if (this.f24502z != 0) {
                view.removeOnLayoutChangeListener(this.f24478a);
            }
            this.f24502z = i12;
            if (i12 != 0) {
                this.f24481e.addOnLayoutChangeListener(this.f24478a);
            }
            o((TextureView) this.f24481e, this.f24502z);
        }
        w(this.f24479b, this.f24482f ? 0.0f : f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void E() {
        /*
            r4 = this;
            android.view.View r0 = r4.f24485i
            if (r0 == 0) goto L2b
            com.google.android.exoplayer2.a3 r0 = r4.f24490n
            r1 = 0
            if (r0 == 0) goto L20
            int r0 = r0.getPlaybackState()
            r2 = 2
            if (r0 != r2) goto L20
            int r0 = r4.f24495s
            r3 = 1
            if (r0 == r2) goto L21
            if (r0 != r3) goto L20
            com.google.android.exoplayer2.a3 r0 = r4.f24490n
            boolean r0 = r0.getPlayWhenReady()
            if (r0 == 0) goto L20
            goto L21
        L20:
            r3 = r1
        L21:
            android.view.View r0 = r4.f24485i
            if (r3 == 0) goto L26
            goto L28
        L26:
            r1 = 8
        L28:
            r0.setVisibility(r1)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.PlayerView.E():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        PlayerControlView playerControlView = this.f24487k;
        if (playerControlView == null || !this.f24491o) {
            setContentDescription(null);
        } else if (playerControlView.getVisibility() == 0) {
            setContentDescription(this.f24501y ? getResources().getString(R$string.f24574e) : null);
        } else {
            setContentDescription(getResources().getString(R$string.f24581l));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        if (u() && this.f24500x) {
            hideController();
        } else {
            v(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        TextView textView = this.f24486j;
        if (textView != null) {
            CharSequence charSequence = this.f24497u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f24486j.setVisibility(0);
            } else {
                a3 a3Var = this.f24490n;
                if (a3Var != null) {
                    a3Var.getPlayerError();
                }
                this.f24486j.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(boolean z10) {
        a3 a3Var = this.f24490n;
        if (a3Var == null || !a3Var.isCommandAvailable(30) || a3Var.getCurrentTracks().isEmpty()) {
            if (this.f24496t) {
                return;
            }
            s();
            p();
            return;
        }
        if (z10 && !this.f24496t) {
            p();
        }
        if (a3Var.getCurrentTracks().isTypeSelected(2)) {
            s();
            return;
        }
        p();
        if (J() && (x(a3Var.getMediaMetadata()) || y(this.f24494r))) {
            return;
        }
        s();
    }

    private boolean J() {
        if (!this.f24493q) {
            return false;
        }
        Assertions.checkStateNotNull(this.f24483g);
        return true;
    }

    private boolean K() {
        if (!this.f24491o) {
            return false;
        }
        Assertions.checkStateNotNull(this.f24487k);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o(TextureView textureView, int i10) {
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

    private void p() {
        View view = this.f24480c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private static void q(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R$drawable.f24517f));
        imageView.setBackgroundColor(resources.getColor(R$color.f24507a));
    }

    private static void r(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R$drawable.f24517f, null));
        imageView.setBackgroundColor(resources.getColor(R$color.f24507a, null));
    }

    private void s() {
        ImageView imageView = this.f24483g;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f24483g.setVisibility(4);
        }
    }

    public static void switchTargetView(a3 a3Var, @Nullable PlayerView playerView, @Nullable PlayerView playerView2) {
        if (playerView == playerView2) {
            return;
        }
        if (playerView2 != null) {
            playerView2.setPlayer(a3Var);
        }
        if (playerView != null) {
            playerView.setPlayer(null);
        }
    }

    private boolean t(int i10) {
        return i10 == 19 || i10 == 270 || i10 == 22 || i10 == 271 || i10 == 20 || i10 == 269 || i10 == 21 || i10 == 268 || i10 == 23;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean u() {
        a3 a3Var = this.f24490n;
        return a3Var != null && a3Var.isPlayingAd() && this.f24490n.getPlayWhenReady();
    }

    private void v(boolean z10) {
        if (!(u() && this.f24500x) && K()) {
            boolean z11 = this.f24487k.isVisible() && this.f24487k.getShowTimeoutMs() <= 0;
            boolean zA = A();
            if (z10 || z11 || zA) {
                B(zA);
            }
        }
    }

    private boolean x(n2 n2Var) {
        byte[] bArr = n2Var.f23272k;
        if (bArr == null) {
            return false;
        }
        return y(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    private boolean y(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                w(this.f24479b, intrinsicWidth / intrinsicHeight);
                this.f24483g.setImageDrawable(drawable);
                this.f24483g.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private static void z(AspectRatioFrameLayout aspectRatioFrameLayout, int i10) {
        aspectRatioFrameLayout.setResizeMode(i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        a3 a3Var = this.f24490n;
        if (a3Var != null && a3Var.isPlayingAd()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zT = t(keyEvent.getKeyCode());
        if (zT && K() && !this.f24487k.isVisible()) {
            v(true);
            return true;
        }
        if (dispatchMediaKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            v(true);
            return true;
        }
        if (zT && K()) {
            v(true);
        }
        return false;
    }

    public boolean dispatchMediaKeyEvent(KeyEvent keyEvent) {
        return K() && this.f24487k.dispatchMediaKeyEvent(keyEvent);
    }

    @Override // com.google.android.exoplayer2.ui.b
    public List<com.google.android.exoplayer2.ui.a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f24489m;
        if (frameLayout != null) {
            arrayList.add(new com.google.android.exoplayer2.ui.a(frameLayout, 4, "Transparent overlay does not impact viewability"));
        }
        PlayerControlView playerControlView = this.f24487k;
        if (playerControlView != null) {
            arrayList.add(new com.google.android.exoplayer2.ui.a(playerControlView, 1));
        }
        return ImmutableList.copyOf((Collection) arrayList);
    }

    @Override // com.google.android.exoplayer2.ui.b
    public ViewGroup getAdViewGroup() {
        return (ViewGroup) Assertions.checkStateNotNull(this.f24488l, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.f24499w;
    }

    public boolean getControllerHideOnTouch() {
        return this.f24501y;
    }

    public int getControllerShowTimeoutMs() {
        return this.f24498v;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.f24494r;
    }

    @Nullable
    public FrameLayout getOverlayFrameLayout() {
        return this.f24489m;
    }

    @Nullable
    public a3 getPlayer() {
        return this.f24490n;
    }

    public int getResizeMode() {
        Assertions.checkStateNotNull(this.f24479b);
        return this.f24479b.getResizeMode();
    }

    @Nullable
    public SubtitleView getSubtitleView() {
        return this.f24484h;
    }

    public boolean getUseArtwork() {
        return this.f24493q;
    }

    public boolean getUseController() {
        return this.f24491o;
    }

    @Nullable
    public View getVideoSurfaceView() {
        return this.f24481e;
    }

    public void hideController() {
        PlayerControlView playerControlView = this.f24487k;
        if (playerControlView != null) {
            playerControlView.hide();
        }
    }

    public boolean isControllerVisible() {
        PlayerControlView playerControlView = this.f24487k;
        return playerControlView != null && playerControlView.isVisible();
    }

    public void onPause() {
        View view = this.f24481e;
        if (view instanceof GLSurfaceView) {
            ((GLSurfaceView) view).onPause();
        }
    }

    public void onResume() {
        View view = this.f24481e;
        if (view instanceof GLSurfaceView) {
            ((GLSurfaceView) view).onResume();
        }
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!K() || this.f24490n == null) {
            return false;
        }
        v(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        C();
        return super.performClick();
    }

    public void setAspectRatioListener(@Nullable AspectRatioFrameLayout.b bVar) {
        Assertions.checkStateNotNull(this.f24479b);
        this.f24479b.setAspectRatioListener(bVar);
    }

    public void setControllerAutoShow(boolean z10) {
        this.f24499w = z10;
    }

    public void setControllerHideDuringAds(boolean z10) {
        this.f24500x = z10;
    }

    public void setControllerHideOnTouch(boolean z10) {
        Assertions.checkStateNotNull(this.f24487k);
        this.f24501y = z10;
        F();
    }

    public void setControllerShowTimeoutMs(int i10) {
        Assertions.checkStateNotNull(this.f24487k);
        this.f24498v = i10;
        if (this.f24487k.isVisible()) {
            showController();
        }
    }

    public void setControllerVisibilityListener(@Nullable PlayerControlView.d dVar) {
        Assertions.checkStateNotNull(this.f24487k);
        PlayerControlView.d dVar2 = this.f24492p;
        if (dVar2 == dVar) {
            return;
        }
        if (dVar2 != null) {
            this.f24487k.removeVisibilityListener(dVar2);
        }
        this.f24492p = dVar;
        if (dVar != null) {
            this.f24487k.addVisibilityListener(dVar);
        }
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        Assertions.checkState(this.f24486j != null);
        this.f24497u = charSequence;
        H();
    }

    public void setDefaultArtwork(@Nullable Drawable drawable) {
        if (this.f24494r != drawable) {
            this.f24494r = drawable;
            I(false);
        }
    }

    public void setErrorMessageProvider(@Nullable com.google.android.exoplayer2.util.g gVar) {
        if (gVar != null) {
            H();
        }
    }

    public void setExtraAdGroupMarkers(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        Assertions.checkStateNotNull(this.f24487k);
        this.f24487k.setExtraAdGroupMarkers(jArr, zArr);
    }

    public void setKeepContentOnPlayerReset(boolean z10) {
        if (this.f24496t != z10) {
            this.f24496t = z10;
            I(false);
        }
    }

    public void setPlayer(@Nullable a3 a3Var) {
        Assertions.checkState(Looper.myLooper() == Looper.getMainLooper());
        Assertions.checkArgument(a3Var == null || a3Var.getApplicationLooper() == Looper.getMainLooper());
        a3 a3Var2 = this.f24490n;
        if (a3Var2 == a3Var) {
            return;
        }
        if (a3Var2 != null) {
            a3Var2.removeListener(this.f24478a);
            if (a3Var2.isCommandAvailable(27)) {
                View view = this.f24481e;
                if (view instanceof TextureView) {
                    a3Var2.clearVideoTextureView((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    a3Var2.clearVideoSurfaceView((SurfaceView) view);
                }
            }
        }
        SubtitleView subtitleView = this.f24484h;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f24490n = a3Var;
        if (K()) {
            this.f24487k.setPlayer(a3Var);
        }
        E();
        H();
        I(true);
        if (a3Var == null) {
            hideController();
            return;
        }
        if (a3Var.isCommandAvailable(27)) {
            View view2 = this.f24481e;
            if (view2 instanceof TextureView) {
                a3Var.setVideoTextureView((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                a3Var.setVideoSurfaceView((SurfaceView) view2);
            }
            D();
        }
        if (this.f24484h != null && a3Var.isCommandAvailable(28)) {
            this.f24484h.setCues(a3Var.getCurrentCues().f83498a);
        }
        a3Var.addListener(this.f24478a);
        v(false);
    }

    public void setRepeatToggleModes(int i10) {
        Assertions.checkStateNotNull(this.f24487k);
        this.f24487k.setRepeatToggleModes(i10);
    }

    public void setResizeMode(int i10) {
        Assertions.checkStateNotNull(this.f24479b);
        this.f24479b.setResizeMode(i10);
    }

    public void setShowBuffering(int i10) {
        if (this.f24495s != i10) {
            this.f24495s = i10;
            E();
        }
    }

    public void setShowFastForwardButton(boolean z10) {
        Assertions.checkStateNotNull(this.f24487k);
        this.f24487k.setShowFastForwardButton(z10);
    }

    public void setShowMultiWindowTimeBar(boolean z10) {
        Assertions.checkStateNotNull(this.f24487k);
        this.f24487k.setShowMultiWindowTimeBar(z10);
    }

    public void setShowNextButton(boolean z10) {
        Assertions.checkStateNotNull(this.f24487k);
        this.f24487k.setShowNextButton(z10);
    }

    public void setShowPreviousButton(boolean z10) {
        Assertions.checkStateNotNull(this.f24487k);
        this.f24487k.setShowPreviousButton(z10);
    }

    public void setShowRewindButton(boolean z10) {
        Assertions.checkStateNotNull(this.f24487k);
        this.f24487k.setShowRewindButton(z10);
    }

    public void setShowShuffleButton(boolean z10) {
        Assertions.checkStateNotNull(this.f24487k);
        this.f24487k.setShowShuffleButton(z10);
    }

    public void setShutterBackgroundColor(int i10) {
        View view = this.f24480c;
        if (view != null) {
            view.setBackgroundColor(i10);
        }
    }

    public void setUseArtwork(boolean z10) {
        Assertions.checkState((z10 && this.f24483g == null) ? false : true);
        if (this.f24493q != z10) {
            this.f24493q = z10;
            I(false);
        }
    }

    public void setUseController(boolean z10) {
        boolean z11 = true;
        Assertions.checkState((z10 && this.f24487k == null) ? false : true);
        if (!z10 && !hasOnClickListeners()) {
            z11 = false;
        }
        setClickable(z11);
        if (this.f24491o == z10) {
            return;
        }
        this.f24491o = z10;
        if (K()) {
            this.f24487k.setPlayer(this.f24490n);
        } else {
            PlayerControlView playerControlView = this.f24487k;
            if (playerControlView != null) {
                playerControlView.hide();
                this.f24487k.setPlayer(null);
            }
        }
        F();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        View view = this.f24481e;
        if (view instanceof SurfaceView) {
            view.setVisibility(i10);
        }
    }

    public void showController() {
        B(A());
    }

    protected void w(AspectRatioFrameLayout aspectRatioFrameLayout, float f10) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f10);
        }
    }

    public PlayerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, @Nullable AttributeSet attributeSet, int i10) {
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
        this.f24478a = aVar;
        if (isInEditMode()) {
            this.f24479b = null;
            this.f24480c = null;
            this.f24481e = null;
            this.f24482f = false;
            this.f24483g = null;
            this.f24484h = null;
            this.f24485i = null;
            this.f24486j = null;
            this.f24487k = null;
            this.f24488l = null;
            this.f24489m = null;
            ImageView imageView = new ImageView(context);
            if (Util.f25287a >= 23) {
                r(getResources(), imageView);
            } else {
                q(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i17 = R$layout.f24562c;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.H, i10, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.R);
                int color = typedArrayObtainStyledAttributes.getColor(R$styleable.R, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.N, i17);
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.T, true);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.J, 0);
                boolean z19 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.U, true);
                int i18 = typedArrayObtainStyledAttributes.getInt(R$styleable.S, 1);
                int i19 = typedArrayObtainStyledAttributes.getInt(R$styleable.O, 0);
                int i20 = typedArrayObtainStyledAttributes.getInt(R$styleable.Q, 5000);
                boolean z20 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.L, true);
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.I, true);
                integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.P, 0);
                this.f24496t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.M, this.f24496t);
                boolean z22 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.K, true);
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
        this.f24479b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            z(aspectRatioFrameLayout, i12);
        }
        View viewFindViewById = findViewById(R$id.O);
        this.f24480c = viewFindViewById;
        if (viewFindViewById != null && z13) {
            viewFindViewById.setBackgroundColor(i14);
        }
        if (aspectRatioFrameLayout != null && i13 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i13 == 2) {
                this.f24481e = new TextureView(context);
            } else if (i13 == 3) {
                try {
                    int i21 = SphericalGLSurfaceView.f25568n;
                    this.f24481e = (View) SphericalGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                    z17 = true;
                    this.f24481e.setLayoutParams(layoutParams);
                    this.f24481e.setOnClickListener(aVar);
                    this.f24481e.setClickable(false);
                    aspectRatioFrameLayout.addView(this.f24481e, 0);
                    z16 = z17;
                } catch (Exception e10) {
                    throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e10);
                }
            } else if (i13 != 4) {
                this.f24481e = new SurfaceView(context);
            } else {
                try {
                    int i22 = VideoDecoderGLSurfaceView.f25445b;
                    this.f24481e = (View) VideoDecoderGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                } catch (Exception e11) {
                    throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e11);
                }
            }
            z17 = false;
            this.f24481e.setLayoutParams(layoutParams);
            this.f24481e.setOnClickListener(aVar);
            this.f24481e.setClickable(false);
            aspectRatioFrameLayout.addView(this.f24481e, 0);
            z16 = z17;
        } else {
            this.f24481e = null;
            z16 = false;
        }
        this.f24482f = z16;
        this.f24488l = (FrameLayout) findViewById(R$id.f24532a);
        this.f24489m = (FrameLayout) findViewById(R$id.A);
        ImageView imageView2 = (ImageView) findViewById(R$id.f24533b);
        this.f24483g = imageView2;
        this.f24493q = z14 && imageView2 != null;
        if (i15 != 0) {
            this.f24494r = ContextCompat.getDrawable(getContext(), i15);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R$id.R);
        this.f24484h = subtitleView;
        if (subtitleView != null) {
            subtitleView.setUserDefaultStyle();
            subtitleView.setUserDefaultTextSize();
        }
        View viewFindViewById2 = findViewById(R$id.f24537f);
        this.f24485i = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.f24495s = integer;
        TextView textView = (TextView) findViewById(R$id.f24545n);
        this.f24486j = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(R$id.f24541j);
        View viewFindViewById3 = findViewById(R$id.f24542k);
        if (playerControlView != null) {
            this.f24487k = playerControlView;
            i16 = 0;
        } else if (viewFindViewById3 != null) {
            i16 = 0;
            PlayerControlView playerControlView2 = new PlayerControlView(context, null, 0, attributeSet);
            this.f24487k = playerControlView2;
            playerControlView2.setId(R$id.f24541j);
            playerControlView2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(playerControlView2, iIndexOfChild);
        } else {
            i16 = 0;
            this.f24487k = null;
        }
        PlayerControlView playerControlView3 = this.f24487k;
        this.f24498v = playerControlView3 != null ? i11 : i16;
        this.f24501y = z12;
        this.f24499w = z10;
        this.f24500x = z11;
        this.f24491o = (!z15 || playerControlView3 == null) ? i16 : 1;
        if (playerControlView3 != null) {
            playerControlView3.hide();
            this.f24487k.addVisibilityListener(aVar);
        }
        if (z15) {
            setClickable(true);
        }
        F();
    }
}
