package io.bidmachine.nativead.view;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.iab.utils.Assets;
import io.bidmachine.iab.vast.TrackingEvent;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.iab.vast.processor.VastAd;
import io.bidmachine.internal.BidMachineAssetCacheInitializer;
import io.bidmachine.nativead.tasks.DownloadVastVideoTask;
import io.bidmachine.nativead.tasks.DownloadVideoTask;
import io.bidmachine.nativead.utils.ImageHelper;
import io.bidmachine.nativead.utils.NativeNetworkExecutor;
import io.bidmachine.nativead.view.MediaView;
import io.bidmachine.nativead.view.VideoPlayerActivity;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.util.Tag;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class MediaView extends RelativeLayout implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, TextureView.SurfaceTextureListener, VideoPlayerActivity.c {
    public static final a D = new a(null);
    public static VideoPlayerActivity.c E;
    private boolean A;
    private NativeState B;
    private final kotlin.f C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private io.bidmachine.nativead.i f63440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.bidmachine.nativead.l f63441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.bidmachine.nativead.j f63442c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f63443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f63444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ProgressBar f63445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f63446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private h7.a f63447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MediaPlayer f63448j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextureView f63449k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Timer f63450l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f63451m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f63452n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f63453o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f63454p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f63455q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f63456r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f63457s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f63458t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile boolean f63459u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f63460v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f63461w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f63462x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f63463y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f63464z;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NativeState.values().length];
            try {
                iArr[NativeState.Image.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NativeState.Loading.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NativeState.Playing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NativeState.Paused.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class c implements DownloadVideoTask.a {
        c() {
        }

        @Override // io.bidmachine.nativead.tasks.DownloadVideoTask.a
        public void onVideoLoaded(@NotNull DownloadVideoTask task, @NotNull Uri videoFileUri) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(videoFileUri, "videoFileUri");
            Logger.d("MediaView video is loaded");
            io.bidmachine.nativead.l nativeMediaData = MediaView.this.getNativeMediaData();
            if (nativeMediaData != null) {
                nativeMediaData.setVideoUri(videoFileUri);
            }
            MediaView.this.z();
        }

        @Override // io.bidmachine.nativead.tasks.DownloadVideoTask.a
        public void onVideoLoadingError(@NotNull DownloadVideoTask task) {
            Intrinsics.checkNotNullParameter(task, "task");
            Logger.d("MediaView video is not loaded");
            MediaView.this.H(NativeState.Image);
            MediaView.this.f63458t = false;
        }
    }

    public static final class d implements DownloadVastVideoTask.a {
        d() {
        }

        @Override // io.bidmachine.nativead.tasks.DownloadVastVideoTask.a
        public void onVideoLoaded(@NotNull DownloadVastVideoTask task, @NotNull Uri videoFileUri, @NotNull VastRequest vastRequest) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(videoFileUri, "videoFileUri");
            Intrinsics.checkNotNullParameter(vastRequest, "vastRequest");
            Logger.d("MediaView video is loaded");
            io.bidmachine.nativead.l nativeMediaData = MediaView.this.getNativeMediaData();
            if (nativeMediaData != null) {
                nativeMediaData.setVideoUri(videoFileUri);
            }
            io.bidmachine.nativead.l nativeMediaData2 = MediaView.this.getNativeMediaData();
            if (nativeMediaData2 != null) {
                nativeMediaData2.setVastRequest(vastRequest);
            }
            MediaView.this.z();
        }

        @Override // io.bidmachine.nativead.tasks.DownloadVastVideoTask.a
        public void onVideoLoadingError(@NotNull DownloadVastVideoTask task) {
            Intrinsics.checkNotNullParameter(task, "task");
            Logger.d("MediaView video is not loaded");
            MediaView.this.H(NativeState.Image);
            MediaView.this.f63458t = false;
        }
    }

    public static final class e extends TimerTask {
        e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(MediaView this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.y();
            if (this$0.f63460v) {
                this$0.stopVideoVisibilityCheckerTimer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String h(int i10) {
            return "Video started: " + i10 + '%';
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String i(int i10) {
            return "Video at first quartile: " + i10 + '%';
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String j(int i10) {
            return "Video at midpoint: " + i10 + '%';
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String k(int i10) {
            return "Video at third quartile: " + i10 + '%';
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void l(MediaView this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.E();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            final int currentPosition;
            try {
                if (MediaView.this.f63459u) {
                    MediaView.this.i();
                    return;
                }
                if (!MediaView.this.u()) {
                    final MediaView mediaView = MediaView.this;
                    Utils.onUiThread(new Runnable() { // from class: io.bidmachine.nativead.view.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaView.e.g(mediaView);
                        }
                    });
                    return;
                }
                try {
                    MediaPlayer mediaPlayer = MediaView.this.f63448j;
                    if (mediaPlayer != null && MediaView.this.v() && !MediaView.this.f63459u && mediaPlayer.isPlaying()) {
                        if (MediaView.this.f63461w == 0) {
                            MediaView.this.f63461w = mediaPlayer.getDuration();
                        }
                        if (MediaView.this.f63461w != 0 && (currentPosition = (mediaPlayer.getCurrentPosition() * 100) / MediaView.this.f63461w) >= MediaView.this.f63462x * 25) {
                            if (MediaView.this.f63462x == 0) {
                                Logger.d(new ga.b() { // from class: io.bidmachine.nativead.view.h
                                    @Override // ga.b
                                    public final Object get() {
                                        return MediaView.e.h(currentPosition);
                                    }
                                });
                                MediaView.this.B(TrackingEvent.start);
                            } else if (MediaView.this.f63462x == 1) {
                                Logger.d(new ga.b() { // from class: io.bidmachine.nativead.view.i
                                    @Override // ga.b
                                    public final Object get() {
                                        return MediaView.e.i(currentPosition);
                                    }
                                });
                                MediaView.this.B(TrackingEvent.firstQuartile);
                            } else if (MediaView.this.f63462x == 2) {
                                Logger.d(new ga.b() { // from class: io.bidmachine.nativead.view.j
                                    @Override // ga.b
                                    public final Object get() {
                                        return MediaView.e.j(currentPosition);
                                    }
                                });
                                MediaView.this.B(TrackingEvent.midpoint);
                            } else if (MediaView.this.f63462x == 3) {
                                Logger.d(new ga.b() { // from class: io.bidmachine.nativead.view.k
                                    @Override // ga.b
                                    public final Object get() {
                                        return MediaView.e.k(currentPosition);
                                    }
                                });
                                MediaView.this.B(TrackingEvent.thirdQuartile);
                            }
                            MediaView.this.f63462x++;
                        }
                    }
                    Logger.d("MediaView is on screen");
                    final MediaView mediaView2 = MediaView.this;
                    Utils.onUiThread(new Runnable() { // from class: io.bidmachine.nativead.view.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaView.e.l(mediaView2);
                        }
                    });
                } catch (IllegalStateException unused) {
                    MediaView.this.i();
                }
            } catch (Throwable unused2) {
                MediaView.this.i();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaView(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void A() {
        VastRequest vastRequest;
        io.bidmachine.nativead.l lVar = this.f63441b;
        if (lVar == null || (vastRequest = lVar.getVastRequest()) == null) {
            return;
        }
        vastRequest.sendVastSpecError(f7.d.f54753l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(TrackingEvent trackingEvent) {
        io.bidmachine.nativead.j jVar;
        VastRequest vastRequest;
        VastAd vastAd;
        Map<TrackingEvent, List<String>> trackingEventListMap;
        io.bidmachine.nativead.l lVar = this.f63441b;
        if (lVar != null && (vastRequest = lVar.getVastRequest()) != null && (vastAd = vastRequest.getVastAd()) != null && (trackingEventListMap = vastAd.getTrackingEventListMap()) != null) {
            t(trackingEventListMap.get(trackingEvent));
        }
        if (trackingEvent != TrackingEvent.complete || (jVar = this.f63442c) == null) {
            return;
        }
        jVar.dispatchVideoPlayFinished();
    }

    private final void C() {
        VastRequest vastRequest;
        VastAd vastAd;
        List<String> impressionUrlList;
        io.bidmachine.nativead.l lVar = this.f63441b;
        if (lVar == null || (vastRequest = lVar.getVastRequest()) == null || (vastAd = vastRequest.getVastAd()) == null || (impressionUrlList = vastAd.getImpressionUrlList()) == null) {
            return;
        }
        t(impressionUrlList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(MediaView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        try {
            MediaPlayer mediaPlayerL = this.f63448j;
            if (mediaPlayerL == null) {
                mediaPlayerL = l();
            }
            if (!this.f63454p) {
                z();
            }
            if (v() && this.f63454p && this.f63456r && u()) {
                if (!mediaPlayerL.isPlaying()) {
                    mediaPlayerL.start();
                    x();
                    if (this.f63450l == null) {
                        startVideoVisibilityCheckerTimer();
                    }
                }
                if (mediaPlayerL.getCurrentPosition() > 0) {
                    NativeState nativeState = this.B;
                    NativeState nativeState2 = NativeState.Playing;
                    if (nativeState != nativeState2) {
                        H(nativeState2);
                    }
                }
            }
        } catch (Exception e10) {
            Logger.w(e10);
            i();
        }
    }

    private final void F() {
        if (this.f63453o) {
            h7.a aVar = this.f63447i;
            if (aVar != null) {
                aVar.setImage(Assets.getBitmapFromBase64("iVBORw0KGgoAAAANSUhEUgAAAJAAAACQCAMAAADQmBKKAAAAwFBMVEUAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAALOy8QAAAAQHRSTlMAT5vPRxSr/1OTn4c4s9cYEMu/XwTDu3fbYwjvt+NA8wwg3/fHKOdLj/tbPDBv03+jl4sca2d7NCTrLINDr6dz72VdRQAAA8FJREFUeAHt2dWW6zgURdEd3GFmZqZi7O7//6rmW7ZiK2VHkYo8X0MreI5GENAiEAgEAoFAIBAIhSORcBSfRSzOf8VjOFMimUpncDFZ/i+XxzkKRZJkKYrLKJNKRZUq/xdJVKAONaoV1WlpNFtQ1qZaUYd23R5U9alUVOlTlBxATZVKRUMeG/WgpE61ojEF6i9SJaJWNKHTKAMF05lSUYgu+vMPLFrQxXJlpGhdLm/gsG3TxVZ/UbRLkrsejhX2bkkL3UVb/meZgLekQ0VrUb7P/43z8JZ0Ba1F67eia7i5qfFY01DRBO5uxxQte2aK2pCYFimaDc0UQaaSpCgyMFIEuT1FcZgowglbiu5MFOGU1ZJ27ZiBIpyUEIvC0F+E0+5pt3zQX4R3xGk3gfYivGOwo11TU5EPj23aPBVMFk0e4CJBuz0MFpHh2DvnT3YrBotIjjZweF7SZg5zRSQ5LsMhSZsslKV4XDSAK9kGXXiizRCKFnSouhdRVnRHmzQ8qzRrI0p4KZIO0VabllkFHuWLFPgukk+IJG1C8KhEqhXxl9EAoudzFv47UrGIbw6njv0ReFOjalGfb9YQlWlTgCdtqhatraISRK2x/w8Recmi0IkPaNp/kHpRCaIX/1sRL1s0hCBKy7LlP0i9aA9BgTYZfUHyohxEEVrKGoPkRTH5j/WtziBp0Vx+jt1rDZIVvcgHwZXeIElRHIIVLQe9QZKiEgQ9Wkp6gyRFOwg2vscrL1w0kv8TMtIYJC/KQXBDS1djkLxoqucVUijSH6RUtKZlpx6kXhTS8rVXKLqlJaUepF6UpOVaPUi9qErLncagmdeiPi2vGoOmHos2tIlpDILHojtautAZ5LEoS8tveoM8FbX6tNThSYPngLeikP9DB154DngpEq/RhjeFEc8A/0UHeDSN0D/4L1rBq0q92qdP8F00HkDNgqfAd9HvgM4i+C6KQmsR/BZ1Aa1F8Fv0B/QWwWdRrgC9RfBZNAD0FsFvETQX4bMV4bMV4bMV4bMV4bMV4bMV4bMV4ZMVtSHxyo8pKsLd/IkfU5SEm1iKFqNFy0c4VZpP5AcVNeEU2pE0XXQ3JsluAsdazRwtBosGq/19tIVjqyeSxovk7kl+pqIH8nMVxen01JxRlIQxT3So3jinyBqm8NjyvgI4ihYwpU9RceM6aaswpUO79l0FEIqMB73SMl4UZNvIAsak33KSefl+tIY5t22SnL2IOWJREia1Qvf3vRZcPE74r9QAn0TlNvvUiEcRCAQCgUAgEAgEdPgLbm7XQrhD8bcAAAAASUVORK5CYII="));
                return;
            }
            return;
        }
        h7.a aVar2 = this.f63447i;
        if (aVar2 != null) {
            aVar2.setImage(Assets.getBitmapFromBase64("iVBORw0KGgoAAAANSUhEUgAAAJAAAACQCAMAAADQmBKKAAAAw1BMVEUAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAABAcKsgAAAAQXRSTlMABFeXn38wGNP/u0AMw8tP11+/3/eTOPNH+0tnc3fvb+tDi49TEKMcY8drKCCvFJt7qyQ047eHCCw8g89bp9vns9m2qsEAAAOSSURBVHgB7drVYuNKEEXR03YMJ0aBQXHAYWbm/P9PXZyZBimOHiTVQK9H4zZDFTzP8zzP8zzP83JQtfpSo4mfRqvNfy138HPo9vhNf4CfQYPaMFAQF9IUdSAtpm3UhSza5O+kmBb5O6nPtGgMOQNmmEwhp84MSQ0VUCuz1bGCQ62tM8MGSlebk+RwE67WVlbSNkq2xf8lO0jZbWQk7SmUaZvfxS3kS6pX00NuIct+SNdBNT08RLajmLakU0kP1/GJ40Pa5idV9JD4jBrR1u5W0UN8rkHbaRU9xAIbtM0q6CEWqSU0rZ+V30MstGMXnZffQyx2Qcu49B7iC5c09UvvIb7QbdN0UHYP8ZWrdRrmuyX3EIbDa2TYoalRcg9hIM/PkLZMw40qt8cJYtREynFCw6DcHjeIcfDF+W/L7UkFkRtw7c5pOCm1xw3KLprRcIfc1MFyxMXyBHEGx/06tfk9cmr1SRYRlFzDMaJhBzmFLCiIURe2BxrqyGfGwoK4B8chtTbyWS4wiI+wBTTsIpf1IoNC2O5jagPkwiKDOFjwBN2SCAphe6J2KBHEE1im1JJ7iaAGLLs0jCWChrA9UwskgngGy4jakUjQCiwNag2RoCdYZtTqIkGXsLxQ2xMJCmHpUAtFgtqwNKk9iwRFsJxQi0SCbmDZt46SCBrC8uA+mv5JfQpLjdqrSNAWLAfUzkWCBj/bR8c+LNvUNiSCItgOpb9+bMHSTah1JIIeYOnQsCsQ1IftgtozBIIC2G6pbQsEPStY1IRaDbm8FRm0AtsODS3k8lRg0C0WPGJvyGc3KizovQXbCQ1LyOn4uaigKRx3NATIS631JkUEPcGh3qlNulX/6bkNV42GUdV/C6d77iMaHqr94zy5+GJodljtaGG+iZT9mIaXSocvp/tIe6Vhfl/heGq4iQwdmraqHOApZGjd0DDZlx5xqpCmNfEh8IimNyU9Jg9omUovEjzGNJ1Kr1o8TmiKT4SXUXYSWi6E13UCp6enRBeasErbTUt05evskrZJE6igqI9sK3M6akAVRSNk6S7R1QCqKEqukKaCiK5ToJKig6ycN6aEXZRrFpPkzQ5c90dvTLtUKFv3pXExvYfrJWKGbQUh28yy9nOtwCcHENNj2voAciZM+diHILrWA4gSv3tc7/J3j61u5jTOIG5/zm/eN+7xM7i+4b/eAoWfRHf1I1wawPM8z/M8z/M872/KUtAsVj+VvQAAAABJRU5ErkJggg=="));
        }
    }

    private final void G() {
        int width = getWidth();
        int height = getHeight();
        if (width == 0 || height == 0 || !this.A || this.f63463y == 0 || this.f63464z == 0) {
            return;
        }
        this.A = false;
        TextureView textureView = this.f63449k;
        if (textureView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = textureView.getLayoutParams();
        int i10 = this.f63463y;
        int i11 = this.f63464z;
        if (i10 > i11) {
            layoutParams.width = width;
            layoutParams.height = (width * i11) / i10;
        } else {
            layoutParams.width = (i10 * height) / i11;
            layoutParams.height = height;
        }
        textureView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(NativeState nativeState) {
        this.B = nativeState;
        int i10 = b.$EnumSwitchMapping$0[nativeState.ordinal()];
        if (i10 == 1) {
            ImageView imageView = this.f63444f;
            if (imageView != null) {
                imageView.setVisibility(0);
                imageView.bringToFront();
            }
            if (this.f63458t) {
                TextureView textureView = this.f63449k;
                if (textureView != null) {
                    textureView.setVisibility(4);
                }
                ProgressBar progressBar = this.f63445g;
                if (progressBar != null) {
                    progressBar.setVisibility(4);
                }
                ImageView imageView2 = this.f63446h;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                }
                h7.a aVar = this.f63447i;
                if (aVar == null) {
                    return;
                }
                aVar.setVisibility(4);
                return;
            }
            return;
        }
        if (i10 == 2) {
            ImageView imageView3 = this.f63444f;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
                imageView3.bringToFront();
            }
            if (this.f63458t) {
                ProgressBar progressBar2 = this.f63445g;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(0);
                }
                ProgressBar progressBar3 = this.f63445g;
                if (progressBar3 != null) {
                    progressBar3.bringToFront();
                }
                TextureView textureView2 = this.f63449k;
                if (textureView2 != null) {
                    textureView2.setVisibility(4);
                }
                ImageView imageView4 = this.f63446h;
                if (imageView4 != null) {
                    imageView4.setVisibility(4);
                }
                h7.a aVar2 = this.f63447i;
                if (aVar2 == null) {
                    return;
                }
                aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                return;
            }
            ImageView imageView5 = this.f63444f;
            if (imageView5 != null) {
                imageView5.setVisibility(0);
                imageView5.bringToFront();
            }
            if (this.f63458t) {
                ImageView imageView6 = this.f63446h;
                if (imageView6 != null) {
                    imageView6.setVisibility(0);
                }
                ImageView imageView7 = this.f63446h;
                if (imageView7 != null) {
                    imageView7.bringToFront();
                }
                TextureView textureView3 = this.f63449k;
                if (textureView3 != null) {
                    textureView3.setVisibility(4);
                }
                ProgressBar progressBar4 = this.f63445g;
                if (progressBar4 != null) {
                    progressBar4.setVisibility(4);
                }
                h7.a aVar3 = this.f63447i;
                if (aVar3 == null) {
                    return;
                }
                aVar3.setVisibility(4);
                return;
            }
            return;
        }
        ImageView imageView8 = this.f63444f;
        if (imageView8 != null) {
            imageView8.setVisibility(4);
        }
        if (this.f63458t) {
            TextureView textureView4 = this.f63449k;
            if (textureView4 != null) {
                textureView4.setVisibility(0);
            }
            TextureView textureView5 = this.f63449k;
            if (textureView5 != null) {
                textureView5.bringToFront();
            }
            h7.a aVar4 = this.f63447i;
            if (aVar4 != null) {
                aVar4.setVisibility(0);
            }
            h7.a aVar5 = this.f63447i;
            if (aVar5 != null) {
                aVar5.bringToFront();
            }
            F();
            ProgressBar progressBar5 = this.f63445g;
            if (progressBar5 != null) {
                progressBar5.setVisibility(4);
            }
            ImageView imageView9 = this.f63446h;
            if (imageView9 == null) {
                return;
            }
            imageView9.setVisibility(4);
        }
    }

    private final void I() {
        if (v()) {
            if (this.f63453o) {
                MediaPlayer mediaPlayer = this.f63448j;
                if (mediaPlayer != null) {
                    mediaPlayer.setVolume(0.0f, 0.0f);
                    return;
                }
                return;
            }
            MediaPlayer mediaPlayer2 = this.f63448j;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setVolume(1.0f, 1.0f);
            }
        }
    }

    private final void J() {
        MediaPlayer mediaPlayer;
        w();
        stopVideoVisibilityCheckerTimer();
        y();
        if (v() && (mediaPlayer = this.f63448j) != null) {
            mediaPlayer.seekTo(0);
        }
        this.f63460v = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String K(int i10, boolean z10) {
        return "MediaView videoPlayerActivityClosed, position: " + i10 + ", finished: " + z10;
    }

    private final void g(Object obj, io.bidmachine.nativead.i iVar, io.bidmachine.nativead.l lVar, io.bidmachine.nativead.j jVar) {
        String videoUrl;
        String videoAdm;
        this.f63440a = iVar;
        this.f63441b = lVar;
        this.f63442c = jVar;
        if (lVar.getVideoUri() != null || (((videoUrl = iVar.getVideoUrl()) != null && !kotlin.text.j.isBlank(videoUrl)) || ((videoAdm = iVar.getVideoAdm()) != null && !kotlin.text.j.isBlank(videoAdm)))) {
            this.f63458t = true;
        }
        r(obj);
    }

    private final io.bidmachine.rendering.a getRepository() {
        return (io.bidmachine.rendering.a) this.C.getValue();
    }

    private final void h() {
        MediaPlayer mediaPlayer = this.f63448j;
        if (mediaPlayer == null) {
            return;
        }
        this.f63448j = null;
        try {
            if (!this.f63459u) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.reset();
            }
            mediaPlayer.setOnCompletionListener(null);
            mediaPlayer.setOnErrorListener(null);
            mediaPlayer.setOnPreparedListener(null);
            mediaPlayer.setOnVideoSizeChangedListener(null);
            mediaPlayer.release();
        } catch (Throwable th) {
            Logger.w(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        Utils.onUiThread(new Runnable() { // from class: io.bidmachine.nativead.view.b
            @Override // java.lang.Runnable
            public final void run() {
                MediaView.j(this.f63480a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(MediaView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.f63457s = false;
            this$0.h();
            this$0.H(NativeState.Image);
            this$0.stopVideoVisibilityCheckerTimer();
            this$0.f63459u = true;
            this$0.f63458t = false;
            this$0.A();
        } catch (Exception e10) {
            Logger.w(e10);
        }
    }

    private final void k() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setAdjustViewBounds(true);
        this.f63444f = imageView;
        addView(imageView);
    }

    private final MediaPlayer l() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setOnCompletionListener(this);
        mediaPlayer.setOnErrorListener(this);
        mediaPlayer.setOnPreparedListener(this);
        mediaPlayer.setOnVideoSizeChangedListener(this);
        mediaPlayer.setAudioStreamType(3);
        this.f63448j = mediaPlayer;
        I();
        return mediaPlayer;
    }

    private final void m() {
        Context context = getContext();
        float screenDensity = Utils.getScreenDensity(context);
        int iRoundToInt = kotlin.math.b.roundToInt(40 * screenDensity);
        int iRoundToInt2 = kotlin.math.b.roundToInt(8 * screenDensity);
        h7.a aVar = new h7.a(context);
        aVar.setColors(Assets.f56723a, Assets.f56725c);
        aVar.setPadding(iRoundToInt2, iRoundToInt2, iRoundToInt2, iRoundToInt2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iRoundToInt, iRoundToInt);
        layoutParams.addRule(9);
        layoutParams.addRule(10);
        aVar.setLayoutParams(layoutParams);
        aVar.setOnClickListener(new View.OnClickListener() { // from class: io.bidmachine.nativead.view.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaView.n(this.f63485a, view);
            }
        });
        this.f63447i = aVar;
        F();
        addView(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(MediaView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.v()) {
            if (this$0.f63453o) {
                MediaPlayer mediaPlayer = this$0.f63448j;
                if (mediaPlayer != null) {
                    mediaPlayer.setVolume(1.0f, 1.0f);
                }
                this$0.f63453o = false;
            } else {
                MediaPlayer mediaPlayer2 = this$0.f63448j;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setVolume(0.0f, 0.0f);
                }
                this$0.f63453o = true;
            }
            this$0.F();
        }
    }

    private final void o(Object obj) {
        Uri videoUri;
        int iRoundToInt = kotlin.math.b.roundToInt(50 * Utils.getScreenDensity(getContext()));
        String path = null;
        ProgressBar progressBar = new ProgressBar(getContext(), null, R.attr.progressBarStyleLarge);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iRoundToInt, iRoundToInt);
        layoutParams.addRule(13, -1);
        progressBar.setLayoutParams(layoutParams);
        Integer colorARGBSafely = io.bidmachine.util.Utils.parseColorARGBSafely("#6b000000");
        if (colorARGBSafely != null) {
            progressBar.setBackgroundColor(colorARGBSafely.intValue());
        }
        progressBar.setVisibility(4);
        this.f63445g = progressBar;
        addView(progressBar);
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.ic_media_play);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iRoundToInt, iRoundToInt);
        layoutParams2.addRule(13, -1);
        imageView.setLayoutParams(layoutParams2);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: io.bidmachine.nativead.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaView.p(this.f63481a, view);
            }
        });
        imageView.setVisibility(4);
        this.f63446h = imageView;
        addView(imageView);
        final TextureView textureView = new TextureView(getContext());
        textureView.setSurfaceTextureListener(this);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams3.addRule(13);
        textureView.setLayoutParams(layoutParams3);
        textureView.setOnClickListener(new View.OnClickListener() { // from class: io.bidmachine.nativead.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaView.q(this.f63482a, textureView, view);
            }
        });
        this.f63449k = textureView;
        addView(textureView);
        m();
        l();
        io.bidmachine.nativead.i iVar = this.f63440a;
        io.bidmachine.nativead.l lVar = this.f63441b;
        if (lVar != null && (videoUri = lVar.getVideoUri()) != null) {
            path = videoUri.getPath();
        }
        if (path != null && new File(path).exists()) {
            this.f63457s = true;
            return;
        }
        if (iVar != null) {
            H(NativeState.Loading);
            String videoUrl = iVar.getVideoUrl();
            String videoAdm = iVar.getVideoAdm();
            if (videoUrl != null && !kotlin.text.j.isBlank(videoUrl)) {
                s(new DownloadVideoTask(obj, getRepository(), new c(), videoUrl, null, 16, null));
                return;
            }
            if (videoAdm == null || kotlin.text.j.isBlank(videoAdm)) {
                return;
            }
            d dVar = new d();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            s(new DownloadVastVideoTask(context, obj, getRepository(), dVar, videoAdm, null, 32, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(MediaView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f63457s = true;
        this$0.E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(MediaView this$0, TextureView this_apply, View view) {
        Uri videoUri;
        String path;
        MediaPlayer mediaPlayer;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        io.bidmachine.nativead.l lVar = this$0.f63441b;
        if (lVar == null || (videoUri = lVar.getVideoUri()) == null || (path = videoUri.getPath()) == null || (mediaPlayer = this$0.f63448j) == null) {
            return;
        }
        Logger.d("Video has been clicked");
        E = this$0;
        this$0.f63460v = true;
        int currentPosition = (this$0.v() && mediaPlayer.isPlaying()) ? mediaPlayer.getCurrentPosition() : 0;
        this$0.y();
        Utils.startActivity(this_apply.getContext(), VideoPlayerActivity.getIntent(this_apply.getContext(), path, currentPosition));
    }

    private final void r(Object obj) {
        if (!this.f63443e) {
            this.f63443e = true;
            k();
            if (this.f63458t) {
                o(obj);
            } else {
                H(NativeState.Image);
            }
        }
        io.bidmachine.nativead.l lVar = this.f63441b;
        ImageView imageView = this.f63444f;
        if (lVar == null || imageView == null) {
            return;
        }
        ImageHelper.fillImageView(getContext(), imageView, lVar.getImageUri(), lVar.getImageDrawable());
    }

    private final void s(Runnable runnable) {
        NativeNetworkExecutor.getInstance().execute(runnable);
    }

    private final void t(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Utils.simpleTrackUrl((String) it.next(), NativeNetworkExecutor.getInstance());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u() {
        return getGlobalVisibleRect(new Rect()) && isShown() && hasWindowFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean v() {
        return (this.f63459u || this.f63448j == null) ? false : true;
    }

    private final void w() {
        if (this.f63452n) {
            return;
        }
        B(TrackingEvent.complete);
        this.f63452n = true;
        Logger.d("MediaView: video finished");
    }

    private final void x() {
        if (this.f63451m) {
            return;
        }
        C();
        this.f63451m = true;
        Logger.d("MediaView: video started");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y() {
        try {
            MediaPlayer mediaPlayer = this.f63448j;
            if (mediaPlayer == null) {
                return;
            }
            if (v() && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
            if (this.B != NativeState.Loading) {
                H(NativeState.Paused);
            }
        } catch (Exception e10) {
            Logger.w(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z() {
        Uri videoUri;
        try {
            io.bidmachine.nativead.l lVar = this.f63441b;
            if (lVar == null || (videoUri = lVar.getVideoUri()) == null || this.f63454p || this.f63455q || this.f63459u) {
                return;
            }
            MediaPlayer mediaPlayer = this.f63448j;
            if (mediaPlayer != null) {
                mediaPlayer.setDataSource(getContext(), videoUri);
                mediaPlayer.prepareAsync();
            }
            this.f63455q = true;
        } catch (Exception e10) {
            Logger.w(e10);
        }
    }

    @Nullable
    public final io.bidmachine.nativead.i getNativeData() {
        return this.f63440a;
    }

    @Nullable
    public final io.bidmachine.nativead.j getNativeInteractor() {
        return this.f63442c;
    }

    @Nullable
    public final io.bidmachine.nativead.l getNativeMediaData() {
        return this.f63441b;
    }

    public final boolean isInitialized() {
        return this.f63443e;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(@Nullable MediaPlayer mediaPlayer) {
        J();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(@Nullable MediaPlayer mediaPlayer, int i10, int i11) {
        Logger.d("MediaView: onError");
        i();
        return true;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        G();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(size, measuredWidth);
        } else if (mode != 1073741824) {
            size = measuredWidth;
        }
        int i12 = (int) (size * 0.5625f);
        if (mode2 != 1073741824 || size2 >= i12) {
            size2 = i12;
        } else {
            size = (int) (size2 * 1.7777778f);
        }
        if (Math.abs(size2 - measuredHeight) >= 2 || Math.abs(size - measuredWidth) >= 2) {
            getLayoutParams().width = size;
            getLayoutParams().height = size2;
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(@Nullable MediaPlayer mediaPlayer) {
        Logger.d("MediaView: onPrepared");
        this.f63454p = true;
        if (this.f63457s) {
            E();
        } else {
            H(NativeState.Paused);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(@NotNull SurfaceTexture surfaceTexture, int i10, int i11) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        try {
            MediaPlayer mediaPlayerL = this.f63448j;
            if (mediaPlayerL == null) {
                mediaPlayerL = l();
            }
            mediaPlayerL.setSurface(new Surface(surfaceTexture));
            z();
        } catch (Exception e10) {
            Logger.w(e10);
            H(NativeState.Image);
            this.f63458t = false;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(@NotNull SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(@NotNull SurfaceTexture surface, int i10, int i11) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(@NotNull SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(@Nullable MediaPlayer mediaPlayer, int i10, int i11) {
        this.f63463y = i10;
        this.f63464z = i11;
        this.A = true;
        G();
    }

    public final void onViewAppearOnScreen() {
        Logger.d("MediaView: onViewAppearOnScreen");
        this.f63456r = true;
        if (this.f63457s) {
            E();
        } else if (this.B != NativeState.Loading) {
            H(NativeState.Paused);
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        if (i10 != 0) {
            y();
        } else if (this.f63457s) {
            E();
        }
        super.onWindowVisibilityChanged(i10);
    }

    public final void release() {
        new Thread(new Runnable() { // from class: io.bidmachine.nativead.view.e
            @Override // java.lang.Runnable
            public final void run() {
                MediaView.D(this.f63484a);
            }
        }).start();
    }

    public final void setInitialized(boolean z10) {
        this.f63443e = z10;
    }

    public final void setNativeAdObject(@NotNull io.bidmachine.nativead.f nativeAdObject) {
        Intrinsics.checkNotNullParameter(nativeAdObject, "nativeAdObject");
        Tag tag = nativeAdObject.getTag();
        Intrinsics.checkNotNullExpressionValue(tag, "nativeAdObject.tag");
        g(tag, nativeAdObject, nativeAdObject, nativeAdObject);
    }

    public final void setNativeData(@Nullable io.bidmachine.nativead.i iVar) {
        this.f63440a = iVar;
    }

    public final void setNativeInteractor(@Nullable io.bidmachine.nativead.j jVar) {
        this.f63442c = jVar;
    }

    public final void setNativeMediaData(@Nullable io.bidmachine.nativead.l lVar) {
        this.f63441b = lVar;
    }

    public final void startVideoVisibilityCheckerTimer() {
        if (this.f63458t) {
            Timer timer = new Timer();
            this.f63450l = timer;
            timer.schedule(new e(), 0L, 500);
        }
    }

    public final void stopVideoVisibilityCheckerTimer() {
        Timer timer = this.f63450l;
        if (timer != null) {
            timer.cancel();
        }
        this.f63450l = null;
    }

    @Override // io.bidmachine.nativead.view.VideoPlayerActivity.c
    public void videoPlayerActivityClosed(final int i10, final boolean z10) {
        MediaPlayer mediaPlayer;
        Logger.d(new ga.b() { // from class: io.bidmachine.nativead.view.a
            @Override // ga.b
            public final Object get() {
                return MediaView.K(i10, z10);
            }
        });
        try {
            if (z10) {
                J();
            } else if (v() && (mediaPlayer = this.f63448j) != null) {
                mediaPlayer.seekTo(i10);
            }
        } catch (Exception e10) {
            Logger.w(e10);
        }
        E = null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f63453o = true;
        this.A = true;
        this.B = NativeState.Image;
        this.C = kotlin.g.lazy(new oc.a() { // from class: io.bidmachine.nativead.view.MediaView$repository$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final io.bidmachine.rendering.a invoke() {
                Rendering rendering = Rendering.f63546a;
                Context context2 = this.this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                return rendering.createRepository(BidMachineAssetCacheInitializer.getMediaFileCacheManager(context2));
            }
        });
    }

    public /* synthetic */ MediaView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, kotlin.jvm.internal.l lVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }
}
