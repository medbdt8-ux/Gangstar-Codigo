package io.bidmachine.media3.ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.AttachedSurfaceControl;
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
import android.window.SurfaceSyncGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.DeviceInfo;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.PlaybackException;
import io.bidmachine.media3.common.PlaybackParameters;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.TrackSelectionParameters;
import io.bidmachine.media3.common.Tracks;
import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.common.a;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.ExoPlayer;
import io.bidmachine.media3.exoplayer.image.ImageOutput;
import io.bidmachine.media3.exoplayer.video.VideoDecoderGLSurfaceView;
import io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import io.bidmachine.media3.ui.AspectRatioFrameLayout;
import io.bidmachine.media3.ui.PlayerView;
import io.bidmachine.media3.ui.j;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class PlayerView extends FrameLayout implements io.bidmachine.media3.common.b {
    private boolean A;
    private CharSequence B;
    private int C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f62936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AspectRatioFrameLayout f62937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f62938c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final View f62939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f62940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f62941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ImageView f62942h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ImageView f62943i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final SubtitleView f62944j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View f62945k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final TextView f62946l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final j f62947m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final FrameLayout f62948n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final FrameLayout f62949o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Handler f62950p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Class f62951q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Method f62952r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f62953s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Player f62954t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f62955u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private j.m f62956v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f62957w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f62958x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f62959y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f62960z;

    @RequiresApi(34)
    private static class Api34 {
        public static void setSurfaceLifecycleToFollowsAttachment(SurfaceView surfaceView) {
            surfaceView.setSurfaceLifecycle(2);
        }
    }

    private final class b implements Player.c, View.OnClickListener, j.m, j.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Timeline.Period f62961a = new Timeline.Period();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f62962b;

        public b() {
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
            PlayerView.this.U();
        }

        @Override // io.bidmachine.media3.common.Player.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onCues(List list) {
            super.onCues((List<Cue>) list);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            super.onDeviceInfoChanged(deviceInfo);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
            super.onDeviceVolumeChanged(i10, z10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onEvents(Player player, Player.b bVar) {
            super.onEvents(player, bVar);
        }

        @Override // io.bidmachine.media3.ui.j.d
        public void onFullScreenModeChanged(boolean z10) {
            PlayerView.p(PlayerView.this);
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
        public void onPlayWhenReadyChanged(boolean z10, int i10) {
            PlayerView.this.W();
            PlayerView.this.Y();
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            super.onPlaybackParametersChanged(playbackParameters);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public void onPlaybackStateChanged(int i10) {
            PlayerView.this.W();
            PlayerView.this.Z();
            PlayerView.this.Y();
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
        public void onRenderedFirstFrame() {
            if (PlayerView.this.f62938c != null) {
                PlayerView.this.f62938c.setVisibility(4);
                if (PlayerView.this.B()) {
                    PlayerView.this.F();
                } else {
                    PlayerView.this.D();
                }
            }
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i10) {
            super.onRepeatModeChanged(i10);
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
        public void onSurfaceSizeChanged(int i10, int i11) {
            if (Util.f58026a == 34 && (PlayerView.this.f62939e instanceof SurfaceView) && PlayerView.this.G) {
                e eVar = (e) Assertions.checkNotNull(PlayerView.this.f62941g);
                Handler handler = PlayerView.this.f62950p;
                SurfaceView surfaceView = (SurfaceView) PlayerView.this.f62939e;
                final PlayerView playerView = PlayerView.this;
                eVar.postRegister(handler, surfaceView, new Runnable() { // from class: io.bidmachine.media3.ui.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        playerView.invalidate();
                    }
                });
            }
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
        public void onTracksChanged(Tracks tracks) {
            Player player = (Player) Assertions.checkNotNull(PlayerView.this.f62954t);
            Timeline currentTimeline = player.isCommandAvailable(17) ? player.getCurrentTimeline() : Timeline.f57639a;
            if (currentTimeline.isEmpty()) {
                this.f62962b = null;
            } else if (!player.isCommandAvailable(30) || player.getCurrentTracks().isEmpty()) {
                Object obj = this.f62962b;
                if (obj != null) {
                    int indexOfPeriod = currentTimeline.getIndexOfPeriod(obj);
                    if (indexOfPeriod != -1) {
                        if (player.getCurrentMediaItemIndex() == currentTimeline.getPeriod(indexOfPeriod, this.f62961a).f57650c) {
                            return;
                        }
                    }
                    this.f62962b = null;
                }
            } else {
                this.f62962b = currentTimeline.getPeriod(player.getCurrentPeriodIndex(), this.f62961a, true).f57649b;
            }
            PlayerView.this.a0(false);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public void onVideoSizeChanged(VideoSize videoSize) {
            if (videoSize.equals(VideoSize.f57785e) || PlayerView.this.f62954t == null || PlayerView.this.f62954t.getPlaybackState() == 1) {
                return;
            }
            PlayerView.this.V();
        }

        @Override // io.bidmachine.media3.ui.j.m
        public void onVisibilityChange(int i10) {
            PlayerView.this.X();
            PlayerView.o(PlayerView.this);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public /* bridge */ /* synthetic */ void onVolumeChanged(float f10) {
            super.onVolumeChanged(f10);
        }

        @Override // io.bidmachine.media3.common.Player.c
        public void onCues(CueGroup cueGroup) {
            if (PlayerView.this.f62944j != null) {
                PlayerView.this.f62944j.setCues(cueGroup.f57955a);
            }
        }

        @Override // io.bidmachine.media3.common.Player.c
        public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i10) {
            if (PlayerView.this.I() && PlayerView.this.E) {
                PlayerView.this.hideController();
            }
        }
    }

    public interface c {
    }

    public interface d {
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SurfaceSyncGroup f62964a;

        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(SurfaceView surfaceView, Runnable runnable) {
            AttachedSurfaceControl rootSurfaceControl = surfaceView.getRootSurfaceControl();
            if (rootSurfaceControl == null) {
                return;
            }
            SurfaceSyncGroup surfaceSyncGroupA = h0.a("exo-sync-b-334901521");
            this.f62964a = surfaceSyncGroupA;
            Assertions.checkState(surfaceSyncGroupA.add(rootSurfaceControl, new Runnable() { // from class: io.bidmachine.media3.ui.o0
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerView.e.c();
                }
            }));
            runnable.run();
            rootSurfaceControl.applyTransactionOnDraw(i0.a());
        }

        public void maybeMarkSyncReadyAndClear() {
            SurfaceSyncGroup surfaceSyncGroup = this.f62964a;
            if (surfaceSyncGroup != null) {
                surfaceSyncGroup.markSyncReady();
                this.f62964a = null;
            }
        }

        public void postRegister(Handler handler, final SurfaceView surfaceView, final Runnable runnable) {
            handler.post(new Runnable() { // from class: io.bidmachine.media3.ui.n0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f63294a.d(surfaceView, runnable);
                }
            });
        }
    }

    public PlayerView(Context context) {
        this(context, null);
    }

    private static void A(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(Util.getDrawable(context, resources, R$drawable.f62971a));
        imageView.setBackgroundColor(resources.getColor(R$color.f62966a, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean B() {
        Player player = this.f62954t;
        return player != null && this.f62953s != null && player.isCommandAvailable(30) && player.getCurrentTracks().isTypeSelected(4);
    }

    private boolean C() {
        Player player = this.f62954t;
        return player != null && player.isCommandAvailable(30) && player.getCurrentTracks().isTypeSelected(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        F();
        ImageView imageView = this.f62942h;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
        }
    }

    private void E() {
        ImageView imageView = this.f62943i;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f62943i.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        ImageView imageView = this.f62942h;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    private boolean G(int i10) {
        return i10 == 19 || i10 == 270 || i10 == 22 || i10 == 271 || i10 == 20 || i10 == 269 || i10 == 21 || i10 == 268 || i10 == 23;
    }

    private boolean H() {
        Drawable drawable;
        ImageView imageView = this.f62942h;
        return (imageView == null || (drawable = imageView.getDrawable()) == null || drawable.getAlpha() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean I() {
        Player player = this.f62954t;
        return player != null && player.isCommandAvailable(16) && this.f62954t.isPlayingAd() && this.f62954t.getPlayWhenReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object J(Object obj, Method method, Object[] objArr) {
        if (!method.getName().equals("onImageAvailable")) {
            return null;
        }
        N((Bitmap) objArr[1]);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(Bitmap bitmap) {
        setImage(new BitmapDrawable(getResources(), bitmap));
        if (C()) {
            return;
        }
        T();
        y();
    }

    private void L(boolean z10) {
        if (!(I() && this.E) && d0()) {
            boolean z11 = this.f62947m.isFullyVisible() && this.f62947m.getShowTimeoutMs() <= 0;
            boolean zR = R();
            if (z10 || z11 || zR) {
                S(zR);
            }
        }
    }

    private void N(final Bitmap bitmap) {
        this.f62950p.post(new Runnable() { // from class: io.bidmachine.media3.ui.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.f63209a.K(bitmap);
            }
        });
    }

    private boolean O(Player player) {
        byte[] bArr;
        if (player == null || !player.isCommandAvailable(18) || (bArr = player.getMediaMetadata().f57534k) == null) {
            return false;
        }
        return P(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    private boolean P(Drawable drawable) {
        if (this.f62943i != null && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float width = intrinsicWidth / intrinsicHeight;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                if (this.f62957w == 2) {
                    width = getWidth() / getHeight();
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
                M(this.f62937b, width);
                this.f62943i.setScaleType(scaleType);
                this.f62943i.setImageDrawable(drawable);
                this.f62943i.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private static void Q(AspectRatioFrameLayout aspectRatioFrameLayout, int i10) {
        aspectRatioFrameLayout.setResizeMode(i10);
    }

    private boolean R() {
        Player player = this.f62954t;
        if (player == null) {
            return true;
        }
        int playbackState = player.getPlaybackState();
        return this.D && !(this.f62954t.isCommandAvailable(17) && this.f62954t.getCurrentTimeline().isEmpty()) && (playbackState == 1 || playbackState == 4 || !((Player) Assertions.checkNotNull(this.f62954t)).getPlayWhenReady());
    }

    private void S(boolean z10) {
        if (d0()) {
            this.f62947m.setShowTimeoutMs(z10 ? 0 : this.C);
            this.f62947m.show();
        }
    }

    private void T() {
        ImageView imageView = this.f62942h;
        if (imageView != null) {
            imageView.setVisibility(0);
            b0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        if (!d0() || this.f62954t == null) {
            return;
        }
        if (!this.f62947m.isFullyVisible()) {
            L(true);
        } else if (this.F) {
            this.f62947m.hide();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        Player player = this.f62954t;
        VideoSize videoSize = player != null ? player.getVideoSize() : VideoSize.f57785e;
        int i10 = videoSize.f57789a;
        int i11 = videoSize.f57790b;
        M(this.f62937b, this.f62940f ? 0.0f : (i11 == 0 || i10 == 0) ? 0.0f : (i10 * videoSize.f57792d) / i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void W() {
        /*
            r4 = this;
            android.view.View r0 = r4.f62945k
            if (r0 == 0) goto L2b
            io.bidmachine.media3.common.Player r0 = r4.f62954t
            r1 = 0
            if (r0 == 0) goto L20
            int r0 = r0.getPlaybackState()
            r2 = 2
            if (r0 != r2) goto L20
            int r0 = r4.f62960z
            r3 = 1
            if (r0 == r2) goto L21
            if (r0 != r3) goto L20
            io.bidmachine.media3.common.Player r0 = r4.f62954t
            boolean r0 = r0.getPlayWhenReady()
            if (r0 == 0) goto L20
            goto L21
        L20:
            r3 = r1
        L21:
            android.view.View r0 = r4.f62945k
            if (r3 == 0) goto L26
            goto L28
        L26:
            r1 = 8
        L28:
            r0.setVisibility(r1)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.ui.PlayerView.W():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        j jVar = this.f62947m;
        if (jVar == null || !this.f62955u) {
            setContentDescription(null);
        } else if (jVar.isFullyVisible()) {
            setContentDescription(this.F ? getResources().getString(R$string.f63031e) : null);
        } else {
            setContentDescription(getResources().getString(R$string.f63038l));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        if (I() && this.E) {
            hideController();
        } else {
            L(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        TextView textView = this.f62946l;
        if (textView != null) {
            CharSequence charSequence = this.B;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f62946l.setVisibility(0);
            } else {
                Player player = this.f62954t;
                if (player != null) {
                    player.getPlayerError();
                }
                this.f62946l.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(boolean z10) {
        Player player = this.f62954t;
        boolean z11 = false;
        boolean z12 = (player == null || !player.isCommandAvailable(30) || player.getCurrentTracks().isEmpty()) ? false : true;
        if (!this.A && (!z12 || z10)) {
            E();
            y();
            D();
        }
        if (z12) {
            boolean zC = C();
            boolean zB = B();
            if (!zC && !zB) {
                y();
                D();
            }
            View view = this.f62938c;
            if (view != null && view.getVisibility() == 4 && H()) {
                z11 = true;
            }
            if (zB && !zC && z11) {
                y();
                T();
            } else if (zC && !zB && z11) {
                D();
            }
            if (zC || zB || !c0() || !(O(player) || P(this.f62959y))) {
                E();
            }
        }
    }

    private void b0() {
        Drawable drawable;
        ImageView imageView = this.f62942h;
        if (imageView == null || (drawable = imageView.getDrawable()) == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return;
        }
        float width = intrinsicWidth / intrinsicHeight;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        if (this.f62958x == 1) {
            width = getWidth() / getHeight();
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        if (this.f62942h.getVisibility() == 0) {
            M(this.f62937b, width);
        }
        this.f62942h.setScaleType(scaleType);
    }

    private boolean c0() {
        if (this.f62957w == 0) {
            return false;
        }
        Assertions.checkStateNotNull(this.f62943i);
        return true;
    }

    private boolean d0() {
        if (!this.f62955u) {
            return false;
        }
        Assertions.checkStateNotNull(this.f62947m);
        return true;
    }

    static /* synthetic */ c o(PlayerView playerView) {
        playerView.getClass();
        return null;
    }

    static /* synthetic */ d p(PlayerView playerView) {
        playerView.getClass();
        return null;
    }

    private void setImage(Drawable drawable) {
        ImageView imageView = this.f62942h;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        b0();
    }

    private void setImageOutput(Player player) {
        Class cls = this.f62951q;
        if (cls == null || !cls.isAssignableFrom(player.getClass())) {
            return;
        }
        try {
            ((Method) Assertions.checkNotNull(this.f62952r)).invoke(player, Assertions.checkNotNull(this.f62953s));
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static void switchTargetView(Player player, @Nullable PlayerView playerView, @Nullable PlayerView playerView2) {
        if (playerView == playerView2) {
            return;
        }
        if (playerView2 != null) {
            playerView2.setPlayer(player);
        }
        if (playerView != null) {
            playerView.setPlayer(null);
        }
    }

    private void x(Player player) {
        Class cls = this.f62951q;
        if (cls == null || !cls.isAssignableFrom(player.getClass())) {
            return;
        }
        try {
            ((Method) Assertions.checkNotNull(this.f62952r)).invoke(player, null);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    private void y() {
        View view = this.f62938c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private static void z(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(Util.getDrawable(context, resources, R$drawable.f62971a));
        imageView.setBackgroundColor(resources.getColor(R$color.f62966a));
    }

    protected void M(AspectRatioFrameLayout aspectRatioFrameLayout, float f10) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        e eVar;
        super.dispatchDraw(canvas);
        if (Util.f58026a == 34 && (eVar = this.f62941g) != null && this.G) {
            eVar.maybeMarkSyncReadyAndClear();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Player player = this.f62954t;
        if (player != null && player.isCommandAvailable(16) && this.f62954t.isPlayingAd()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zG = G(keyEvent.getKeyCode());
        if (zG && d0() && !this.f62947m.isFullyVisible()) {
            L(true);
            return true;
        }
        if (dispatchMediaKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            L(true);
            return true;
        }
        if (zG && d0()) {
            L(true);
        }
        return false;
    }

    public boolean dispatchMediaKeyEvent(KeyEvent keyEvent) {
        return d0() && this.f62947m.dispatchMediaKeyEvent(keyEvent);
    }

    @Override // io.bidmachine.media3.common.b
    public List<io.bidmachine.media3.common.a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f62949o;
        if (frameLayout != null) {
            arrayList.add(new a.C0827a(frameLayout, 4).setDetailedReason("Transparent overlay does not impact viewability").build());
        }
        j jVar = this.f62947m;
        if (jVar != null) {
            arrayList.add(new a.C0827a(jVar, 1).build());
        }
        return ImmutableList.copyOf((Collection) arrayList);
    }

    @Override // io.bidmachine.media3.common.b
    public ViewGroup getAdViewGroup() {
        return (ViewGroup) Assertions.checkStateNotNull(this.f62948n, "exo_ad_overlay must be present for ad playback");
    }

    public int getArtworkDisplayMode() {
        return this.f62957w;
    }

    public boolean getControllerAutoShow() {
        return this.D;
    }

    public boolean getControllerHideOnTouch() {
        return this.F;
    }

    public int getControllerShowTimeoutMs() {
        return this.C;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.f62959y;
    }

    public int getImageDisplayMode() {
        return this.f62958x;
    }

    @Nullable
    public FrameLayout getOverlayFrameLayout() {
        return this.f62949o;
    }

    @Nullable
    public Player getPlayer() {
        return this.f62954t;
    }

    public int getResizeMode() {
        Assertions.checkStateNotNull(this.f62937b);
        return this.f62937b.getResizeMode();
    }

    @Nullable
    public SubtitleView getSubtitleView() {
        return this.f62944j;
    }

    @Deprecated
    public boolean getUseArtwork() {
        return this.f62957w != 0;
    }

    public boolean getUseController() {
        return this.f62955u;
    }

    @Nullable
    public View getVideoSurfaceView() {
        return this.f62939e;
    }

    public void hideController() {
        j jVar = this.f62947m;
        if (jVar != null) {
            jVar.hide();
        }
    }

    public boolean isControllerFullyVisible() {
        j jVar = this.f62947m;
        return jVar != null && jVar.isFullyVisible();
    }

    public void onPause() {
        View view = this.f62939e;
        if (view instanceof GLSurfaceView) {
            ((GLSurfaceView) view).onPause();
        }
    }

    public void onResume() {
        View view = this.f62939e;
        if (view instanceof GLSurfaceView) {
            ((GLSurfaceView) view).onResume();
        }
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!d0() || this.f62954t == null) {
            return false;
        }
        L(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        U();
        return super.performClick();
    }

    public void setArtworkDisplayMode(int i10) {
        Assertions.checkState(i10 == 0 || this.f62943i != null);
        if (this.f62957w != i10) {
            this.f62957w = i10;
            a0(false);
        }
    }

    public void setAspectRatioListener(@Nullable AspectRatioFrameLayout.b bVar) {
        Assertions.checkStateNotNull(this.f62937b);
        this.f62937b.setAspectRatioListener(bVar);
    }

    public void setControllerAnimationEnabled(boolean z10) {
        Assertions.checkStateNotNull(this.f62947m);
        this.f62947m.setAnimationEnabled(z10);
    }

    public void setControllerAutoShow(boolean z10) {
        this.D = z10;
    }

    public void setControllerHideDuringAds(boolean z10) {
        this.E = z10;
    }

    public void setControllerHideOnTouch(boolean z10) {
        Assertions.checkStateNotNull(this.f62947m);
        this.F = z10;
        X();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(@Nullable j.d dVar) {
        Assertions.checkStateNotNull(this.f62947m);
        this.f62947m.setOnFullScreenModeChangedListener(dVar);
    }

    public void setControllerShowTimeoutMs(int i10) {
        Assertions.checkStateNotNull(this.f62947m);
        this.C = i10;
        if (this.f62947m.isFullyVisible()) {
            showController();
        }
    }

    public void setControllerVisibilityListener(@Nullable c cVar) {
        if (cVar != null) {
            setControllerVisibilityListener((j.m) null);
        }
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        Assertions.checkState(this.f62946l != null);
        this.B = charSequence;
        Z();
    }

    public void setDefaultArtwork(@Nullable Drawable drawable) {
        if (this.f62959y != drawable) {
            this.f62959y = drawable;
            a0(false);
        }
    }

    public void setEnableComposeSurfaceSyncWorkaround(boolean z10) {
        this.G = z10;
    }

    public void setErrorMessageProvider(@Nullable io.bidmachine.media3.common.i iVar) {
        if (iVar != null) {
            Z();
        }
    }

    public void setExtraAdGroupMarkers(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        Assertions.checkStateNotNull(this.f62947m);
        this.f62947m.setExtraAdGroupMarkers(jArr, zArr);
    }

    public void setFullscreenButtonClickListener(@Nullable d dVar) {
        Assertions.checkStateNotNull(this.f62947m);
        this.f62947m.setOnFullScreenModeChangedListener(this.f62936a);
    }

    public void setFullscreenButtonState(boolean z10) {
        Assertions.checkStateNotNull(this.f62947m);
        this.f62947m.updateIsFullscreen(z10);
    }

    public void setImageDisplayMode(int i10) {
        Assertions.checkState(this.f62942h != null);
        if (this.f62958x != i10) {
            this.f62958x = i10;
            b0();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z10) {
        if (this.A != z10) {
            this.A = z10;
            a0(false);
        }
    }

    public void setPlayer(@Nullable Player player) {
        Assertions.checkState(Looper.myLooper() == Looper.getMainLooper());
        Assertions.checkArgument(player == null || player.getApplicationLooper() == Looper.getMainLooper());
        Player player2 = this.f62954t;
        if (player2 == player) {
            return;
        }
        if (player2 != null) {
            player2.removeListener(this.f62936a);
            if (player2.isCommandAvailable(27)) {
                View view = this.f62939e;
                if (view instanceof TextureView) {
                    player2.clearVideoTextureView((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    player2.clearVideoSurfaceView((SurfaceView) view);
                }
            }
            x(player2);
        }
        SubtitleView subtitleView = this.f62944j;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f62954t = player;
        if (d0()) {
            this.f62947m.setPlayer(player);
        }
        W();
        Z();
        a0(true);
        if (player == null) {
            hideController();
            return;
        }
        if (player.isCommandAvailable(27)) {
            View view2 = this.f62939e;
            if (view2 instanceof TextureView) {
                player.setVideoTextureView((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                player.setVideoSurfaceView((SurfaceView) view2);
            }
            if (!player.isCommandAvailable(30) || player.getCurrentTracks().isTypeSupported(2)) {
                V();
            }
        }
        if (this.f62944j != null && player.isCommandAvailable(28)) {
            this.f62944j.setCues(player.getCurrentCues().f57955a);
        }
        player.addListener(this.f62936a);
        setImageOutput(player);
        L(false);
    }

    public void setRepeatToggleModes(int i10) {
        Assertions.checkStateNotNull(this.f62947m);
        this.f62947m.setRepeatToggleModes(i10);
    }

    public void setResizeMode(int i10) {
        Assertions.checkStateNotNull(this.f62937b);
        this.f62937b.setResizeMode(i10);
    }

    public void setShowBuffering(int i10) {
        if (this.f62960z != i10) {
            this.f62960z = i10;
            W();
        }
    }

    public void setShowFastForwardButton(boolean z10) {
        Assertions.checkStateNotNull(this.f62947m);
        this.f62947m.setShowFastForwardButton(z10);
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z10) {
        Assertions.checkStateNotNull(this.f62947m);
        this.f62947m.setShowMultiWindowTimeBar(z10);
    }

    public void setShowNextButton(boolean z10) {
        Assertions.checkStateNotNull(this.f62947m);
        this.f62947m.setShowNextButton(z10);
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z10) {
        Assertions.checkStateNotNull(this.f62947m);
        this.f62947m.setShowPlayButtonIfPlaybackIsSuppressed(z10);
    }

    public void setShowPreviousButton(boolean z10) {
        Assertions.checkStateNotNull(this.f62947m);
        this.f62947m.setShowPreviousButton(z10);
    }

    public void setShowRewindButton(boolean z10) {
        Assertions.checkStateNotNull(this.f62947m);
        this.f62947m.setShowRewindButton(z10);
    }

    public void setShowShuffleButton(boolean z10) {
        Assertions.checkStateNotNull(this.f62947m);
        this.f62947m.setShowShuffleButton(z10);
    }

    public void setShowSubtitleButton(boolean z10) {
        Assertions.checkStateNotNull(this.f62947m);
        this.f62947m.setShowSubtitleButton(z10);
    }

    public void setShowVrButton(boolean z10) {
        Assertions.checkStateNotNull(this.f62947m);
        this.f62947m.setShowVrButton(z10);
    }

    public void setShutterBackgroundColor(@ColorInt int i10) {
        View view = this.f62938c;
        if (view != null) {
            view.setBackgroundColor(i10);
        }
    }

    @Deprecated
    public void setUseArtwork(boolean z10) {
        setArtworkDisplayMode(!z10 ? 1 : 0);
    }

    public void setUseController(boolean z10) {
        boolean z11 = true;
        Assertions.checkState((z10 && this.f62947m == null) ? false : true);
        if (!z10 && !hasOnClickListeners()) {
            z11 = false;
        }
        setClickable(z11);
        if (this.f62955u == z10) {
            return;
        }
        this.f62955u = z10;
        if (d0()) {
            this.f62947m.setPlayer(this.f62954t);
        } else {
            j jVar = this.f62947m;
            if (jVar != null) {
                jVar.hide();
                this.f62947m.setPlayer(null);
            }
        }
        X();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        View view = this.f62939e;
        if (view instanceof SurfaceView) {
            view.setVisibility(i10);
        }
    }

    public void showController() {
        S(R());
    }

    public PlayerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Deprecated
    public void setControllerVisibilityListener(@Nullable j.m mVar) {
        Assertions.checkStateNotNull(this.f62947m);
        j.m mVar2 = this.f62956v;
        if (mVar2 == mVar) {
            return;
        }
        if (mVar2 != null) {
            this.f62947m.removeVisibilityListener(mVar2);
        }
        this.f62956v = mVar;
        if (mVar != null) {
            this.f62947m.addVisibilityListener(mVar);
            setControllerVisibilityListener((c) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z12;
        int i18;
        boolean z13;
        int i19;
        boolean z14;
        boolean z15;
        a aVar;
        boolean z16;
        Class<ExoPlayer> cls;
        Object objNewProxyInstance;
        Method method;
        int i20;
        super(context, attributeSet, i10);
        b bVar = new b();
        this.f62936a = bVar;
        this.f62950p = new Handler(Looper.getMainLooper());
        if (isInEditMode()) {
            this.f62937b = null;
            this.f62938c = null;
            this.f62939e = null;
            this.f62940f = false;
            this.f62941g = null;
            this.f62942h = null;
            this.f62943i = null;
            this.f62944j = null;
            this.f62945k = null;
            this.f62946l = null;
            this.f62947m = null;
            this.f62948n = null;
            this.f62949o = null;
            this.f62951q = null;
            this.f62952r = null;
            this.f62953s = null;
            ImageView imageView = new ImageView(context);
            if (Util.f58026a >= 23) {
                A(context, getResources(), imageView);
            } else {
                z(context, getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i21 = R$layout.f63021c;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.f63057b0, i10, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.f63081n0);
                int color = typedArrayObtainStyledAttributes.getColor(R$styleable.f63081n0, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.f63073j0, i21);
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f63085p0, true);
                int i22 = typedArrayObtainStyledAttributes.getInt(R$styleable.f63059c0, 1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.f63063e0, 0);
                int i23 = typedArrayObtainStyledAttributes.getInt(R$styleable.f63069h0, 0);
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f63087q0, true);
                int i24 = typedArrayObtainStyledAttributes.getInt(R$styleable.f63083o0, 1);
                int i25 = typedArrayObtainStyledAttributes.getInt(R$styleable.f63075k0, 0);
                i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.f63079m0, 5000);
                boolean z19 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f63067g0, true);
                z15 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f63061d0, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.f63077l0, 0);
                this.A = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f63071i0, this.A);
                boolean z20 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.f63065f0, true);
                typedArrayObtainStyledAttributes.recycle();
                i15 = resourceId2;
                z11 = z19;
                z14 = z20;
                z13 = z17;
                i12 = resourceId;
                z10 = z18;
                z12 = zHasValue;
                i16 = i25;
                i13 = i23;
                i19 = i22;
                i18 = color;
                i17 = i24;
                i14 = integer;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i11 = 5000;
            i12 = i21;
            z10 = true;
            z11 = true;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
            i17 = 1;
            z12 = false;
            i18 = 0;
            z13 = true;
            i19 = 1;
            z14 = true;
            z15 = true;
        }
        LayoutInflater.from(context).inflate(i12, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R$id.f62999i);
        this.f62937b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            Q(aspectRatioFrameLayout, i16);
        }
        View viewFindViewById = findViewById(R$id.N);
        this.f62938c = viewFindViewById;
        if (viewFindViewById != null && z12) {
            viewFindViewById.setBackgroundColor(i18);
        }
        if (aspectRatioFrameLayout != null && i17 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i17 == 2) {
                this.f62939e = new TextureView(context);
            } else if (i17 == 3) {
                try {
                    int i26 = SphericalGLSurfaceView.f61338n;
                    this.f62939e = (View) SphericalGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                    z16 = true;
                    this.f62939e.setLayoutParams(layoutParams);
                    this.f62939e.setOnClickListener(bVar);
                    this.f62939e.setClickable(false);
                    aspectRatioFrameLayout.addView(this.f62939e, 0);
                    aVar = null;
                } catch (Exception e10) {
                    throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e10);
                }
            } else if (i17 != 4) {
                SurfaceView surfaceView = new SurfaceView(context);
                if (Util.f58026a >= 34) {
                    Api34.setSurfaceLifecycleToFollowsAttachment(surfaceView);
                }
                this.f62939e = surfaceView;
            } else {
                try {
                    int i27 = VideoDecoderGLSurfaceView.f61157b;
                    this.f62939e = (View) VideoDecoderGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                } catch (Exception e11) {
                    throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e11);
                }
            }
            z16 = false;
            this.f62939e.setLayoutParams(layoutParams);
            this.f62939e.setOnClickListener(bVar);
            this.f62939e.setClickable(false);
            aspectRatioFrameLayout.addView(this.f62939e, 0);
            aVar = null;
        } else {
            aVar = null;
            this.f62939e = null;
            z16 = false;
        }
        this.f62940f = z16;
        this.f62941g = Util.f58026a == 34 ? new e() : null;
        this.f62948n = (FrameLayout) findViewById(R$id.f62991a);
        this.f62949o = (FrameLayout) findViewById(R$id.B);
        this.f62942h = (ImageView) findViewById(R$id.f63011u);
        this.f62958x = i13;
        try {
            cls = ExoPlayer.class;
            ImageOutput imageOutput = ImageOutput.f59882a;
            method = cls.getMethod("setImageOutput", ImageOutput.class);
            objNewProxyInstance = Proxy.newProxyInstance(ImageOutput.class.getClassLoader(), new Class[]{ImageOutput.class}, new InvocationHandler() { // from class: io.bidmachine.media3.ui.d0
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    return this.f63183a.J(obj, method2, objArr);
                }
            });
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            objNewProxyInstance = null;
            method = null;
        }
        this.f62951q = cls;
        this.f62952r = method;
        this.f62953s = objNewProxyInstance;
        ImageView imageView2 = (ImageView) findViewById(R$id.f62992b);
        this.f62943i = imageView2;
        this.f62957w = (!z13 || i19 == 0 || imageView2 == null) ? 0 : i19;
        if (i15 != 0) {
            this.f62959y = ContextCompat.getDrawable(getContext(), i15);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R$id.Q);
        this.f62944j = subtitleView;
        if (subtitleView != null) {
            subtitleView.setUserDefaultStyle();
            subtitleView.setUserDefaultTextSize();
        }
        View viewFindViewById2 = findViewById(R$id.f62996f);
        this.f62945k = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.f62960z = i14;
        TextView textView = (TextView) findViewById(R$id.f63004n);
        this.f62946l = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        j jVar = (j) findViewById(R$id.f63000j);
        View viewFindViewById3 = findViewById(R$id.f63001k);
        if (jVar != null) {
            this.f62947m = jVar;
            i20 = 0;
        } else if (viewFindViewById3 != null) {
            i20 = 0;
            j jVar2 = new j(context, null, 0, attributeSet);
            this.f62947m = jVar2;
            jVar2.setId(R$id.f63000j);
            jVar2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(jVar2, iIndexOfChild);
        } else {
            i20 = 0;
            this.f62947m = null;
        }
        j jVar3 = this.f62947m;
        this.C = jVar3 != null ? i11 : i20;
        this.F = z11;
        this.D = z15;
        this.E = z14;
        this.f62955u = (!z10 || jVar3 == null) ? i20 : 1;
        if (jVar3 != null) {
            jVar3.hideImmediately();
            this.f62947m.addVisibilityListener(this.f62936a);
        }
        if (z10) {
            setClickable(true);
        }
        X();
    }
}
