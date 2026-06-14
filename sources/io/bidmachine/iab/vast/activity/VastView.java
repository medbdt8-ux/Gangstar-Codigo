package io.bidmachine.iab.vast.activity;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.ironsource.D5;
import f7.b;
import i7.a;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.measurer.MraidAdMeasurer;
import io.bidmachine.iab.measurer.VastAdMeasurer;
import io.bidmachine.iab.mraid.MraidInterstitial;
import io.bidmachine.iab.utils.Assets;
import io.bidmachine.iab.utils.IabElementStyle;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.iab.vast.TrackingEvent;
import io.bidmachine.iab.vast.VastHelper;
import io.bidmachine.iab.vast.VastLog;
import io.bidmachine.iab.vast.VastPlaybackListener;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.iab.vast.VastRequestManager;
import io.bidmachine.iab.vast.VideoType;
import io.bidmachine.iab.vast.processor.VastAd;
import io.bidmachine.iab.vast.tags.AppodealExtensionTag;
import io.bidmachine.iab.vast.tags.CompanionTag;
import io.bidmachine.iab.vast.tags.PostBannerTag;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.util.ViewUtils;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class VastView extends RelativeLayout implements e7.d {
    private b0 A;
    private int B;
    private int C;
    private int D;
    private int E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean O;
    private final List P;
    private final List Q;
    private final Runnable R;
    private final Runnable S;
    private final a T;
    private final a U;
    private final LinkedList V;
    private int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f56882a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f56883a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    h7.c f56884b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final a f56885b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    FrameLayout f56886c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final TextureView.SurfaceTextureListener f56887c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final MediaPlayer.OnCompletionListener f56888d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Surface f56889e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final MediaPlayer.OnErrorListener f56890e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    FrameLayout f56891f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final MediaPlayer.OnPreparedListener f56892f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    i7.a f56893g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final MediaPlayer.OnVideoSizeChangedListener f56894g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    e7.e f56895h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private VastHelper.a f56896h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    e7.f f56897i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final View.OnTouchListener f56898i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    e7.m f56899j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final WebChromeClient f56900j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    e7.k f56901k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final WebViewClient f56902k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    e7.j f56903l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    e7.l f56904m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    e7.g f56905n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    MediaPlayer f56906o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f56907p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    CompanionTag f56908q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    CompanionTag f56909r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ImageView f56910s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    MraidInterstitial f56911t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    VastRequest f56912u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    B f56913v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private f7.f f56914w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private VastPlaybackListener f56915x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private VastAdMeasurer f56916y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private MraidAdMeasurer f56917z;

    private static class PostBannerAdMeasurer implements MraidAdMeasurer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final VastView f56932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MraidAdMeasurer f56933b;

        public PostBannerAdMeasurer(@NonNull VastView vastView, @NonNull MraidAdMeasurer mraidAdMeasurer) {
            this.f56932a = vastView;
            this.f56933b = mraidAdMeasurer;
        }

        @Override // io.bidmachine.iab.measurer.MraidAdMeasurer, io.bidmachine.iab.measurer.AdMeasurer
        public void onAdClicked() {
            this.f56933b.onAdClicked();
        }

        @Override // io.bidmachine.iab.measurer.MraidAdMeasurer, io.bidmachine.iab.measurer.AdMeasurer
        public void onAdShown() {
            this.f56933b.onAdShown();
        }

        @Override // io.bidmachine.iab.measurer.MraidAdMeasurer, io.bidmachine.iab.measurer.AdMeasurer
        public void onError(@NonNull IabError iabError) {
            this.f56933b.onError(iabError);
        }

        @Override // io.bidmachine.iab.measurer.MraidAdMeasurer
        @NonNull
        public String prepareCreativeForMeasure(@NonNull String str) {
            return this.f56933b.prepareCreativeForMeasure(str);
        }

        @Override // io.bidmachine.iab.measurer.MraidAdMeasurer, io.bidmachine.iab.measurer.AdMeasurer
        public void registerAdContainer(@NonNull ViewGroup viewGroup) {
            this.f56933b.registerAdContainer(this.f56932a);
        }

        @Override // io.bidmachine.iab.measurer.MraidAdMeasurer, io.bidmachine.iab.measurer.AdMeasurer
        public void onAdViewReady(@NonNull WebView webView) {
            this.f56933b.onAdViewReady(webView);
        }

        @Override // io.bidmachine.iab.measurer.MraidAdMeasurer, io.bidmachine.iab.measurer.AdMeasurer
        public void registerAdView(@NonNull WebView webView) {
            this.f56933b.registerAdView(webView);
        }
    }

    private interface a {
        void a(int i10, int i11, float f10);
    }

    private final class a0 implements io.bidmachine.iab.mraid.f {
        private a0() {
        }

        @Override // io.bidmachine.iab.mraid.f
        public void onClose(MraidInterstitial mraidInterstitial) {
            VastView.this.h0();
        }

        @Override // io.bidmachine.iab.mraid.f
        public void onExpired(MraidInterstitial mraidInterstitial, IabError iabError) {
            VastView.this.o(iabError);
        }

        @Override // io.bidmachine.iab.mraid.f
        public void onLoadFailed(MraidInterstitial mraidInterstitial, IabError iabError) {
            VastView.this.L(iabError);
        }

        @Override // io.bidmachine.iab.mraid.f
        public void onLoaded(MraidInterstitial mraidInterstitial) {
            VastView vastView = VastView.this;
            if (vastView.f56913v.f56927k) {
                vastView.setLoadingViewVisibility(false);
                mraidInterstitial.showInView(VastView.this, false);
            }
        }

        @Override // io.bidmachine.iab.mraid.f
        public void onOpenPrivacySheet(MraidInterstitial mraidInterstitial, PrivacySheetParams privacySheetParams) {
        }

        @Override // io.bidmachine.iab.mraid.f
        public void onOpenUrl(MraidInterstitial mraidInterstitial, String str, e7.d dVar) {
            dVar.clickHandled();
            VastView vastView = VastView.this;
            vastView.F(vastView.f56909r, str);
        }

        @Override // io.bidmachine.iab.mraid.f
        public void onPlayVideo(MraidInterstitial mraidInterstitial, String str) {
        }

        @Override // io.bidmachine.iab.mraid.f
        public void onShowFailed(MraidInterstitial mraidInterstitial, IabError iabError) {
            VastView.this.L(iabError);
        }

        @Override // io.bidmachine.iab.mraid.f
        public void onShown(MraidInterstitial mraidInterstitial) {
        }

        /* synthetic */ a0(VastView vastView, m mVar) {
            this();
        }

        @Override // io.bidmachine.iab.mraid.f
        public void onCalendarEvent(MraidInterstitial mraidInterstitial, String str, e7.d dVar) {
        }

        @Override // io.bidmachine.iab.mraid.f
        public void onStorePicture(MraidInterstitial mraidInterstitial, String str, e7.d dVar) {
        }
    }

    private static abstract class b0 extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f56935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f56936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f56937c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f56938e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f56939f;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b0 b0Var = b0.this;
                b0Var.c(b0Var.f56938e);
            }
        }

        b0(Context context, Uri uri, String str) {
            this.f56935a = new WeakReference(context);
            this.f56936b = uri;
            this.f56937c = str;
            if (str == null && (uri == null || TextUtils.isEmpty(uri.getPath()) || !new File(uri.getPath()).exists())) {
                c(null);
            } else {
                start();
            }
        }

        void b() {
            this.f56939f = true;
        }

        abstract void c(Bitmap bitmap);

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Context context = (Context) this.f56935a.get();
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            if (context != null) {
                try {
                    Uri uri = this.f56936b;
                    if (uri != null) {
                        mediaMetadataRetriever.setDataSource(context, uri);
                    } else {
                        String str = this.f56937c;
                        if (str != null) {
                            mediaMetadataRetriever.setDataSource(str, new HashMap());
                        }
                    }
                    this.f56938e = mediaMetadataRetriever.getFrameAtTime((Long.parseLong(mediaMetadataRetriever.extractMetadata(9)) / 2) * 1000, 2);
                } catch (Exception e10) {
                    VastLog.e("MediaFrameRetriever", e10.getMessage(), new Object[0]);
                }
            }
            try {
                mediaMetadataRetriever.release();
            } catch (IOException e11) {
                VastLog.e("MediaFrameRetriever", e11.getMessage(), new Object[0]);
            }
            if (this.f56939f) {
                return;
            }
            Utils.onUiThread(new a());
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VastView.this.isPlaybackStarted()) {
                VastView.this.Z();
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (VastView.this.isPlaybackStarted() && VastView.this.f56906o.isPlaying()) {
                    int duration = VastView.this.f56906o.getDuration();
                    int currentPosition = VastView.this.f56906o.getCurrentPosition();
                    if (currentPosition > 0) {
                        float f10 = (currentPosition * 100.0f) / duration;
                        VastView.this.T.a(duration, currentPosition, f10);
                        VastView.this.U.a(duration, currentPosition, f10);
                        VastView.this.f56885b0.a(duration, currentPosition, f10);
                        if (f10 > 105.0f) {
                            VastLog.e(VastView.this.f56882a, "Playback tracking: video hang detected", new Object[0]);
                            VastView.this.k0();
                        }
                    }
                }
            } catch (Exception e10) {
                VastLog.e(VastView.this.f56882a, "Playback tracking exception: %s", e10.getMessage());
            }
            VastView.this.postDelayed(this, 16L);
        }
    }

    class e implements a {
        e() {
        }

        @Override // io.bidmachine.iab.vast.activity.VastView.a
        public void a(int i10, int i11, float f10) {
            e7.f fVar;
            VastView vastView = VastView.this;
            B b10 = vastView.f56913v;
            if (b10.f56926j || b10.f56919b == 0.0f || !vastView.B(vastView.f56912u)) {
                return;
            }
            VastView vastView2 = VastView.this;
            float f11 = vastView2.f56913v.f56919b * 1000.0f;
            float f12 = i11;
            float f13 = f11 - f12;
            int i12 = (int) ((f12 * 100.0f) / f11);
            VastLog.d(vastView2.f56882a, "Skip percent: %s", Integer.valueOf(i12));
            if (i12 < 100 && (fVar = VastView.this.f56897i) != null) {
                fVar.changePercentage(i12, (int) Math.ceil(((double) f13) / 1000.0d));
            }
            if (f13 <= 0.0f) {
                VastView vastView3 = VastView.this;
                B b11 = vastView3.f56913v;
                b11.f56919b = 0.0f;
                b11.f56926j = true;
                vastView3.setCloseControlsVisible(true);
            }
        }
    }

    class f implements a {
        f() {
        }

        @Override // io.bidmachine.iab.vast.activity.VastView.a
        public void a(int i10, int i11, float f10) {
            VastView vastView = VastView.this;
            B b10 = vastView.f56913v;
            if (b10.f56925i && b10.f56920c == 3) {
                return;
            }
            if (vastView.f56912u.getMaxDurationMillis() > 0 && i11 > VastView.this.f56912u.getMaxDurationMillis() && VastView.this.f56912u.getVideoType() == VideoType.Rewarded) {
                VastView vastView2 = VastView.this;
                vastView2.f56913v.f56926j = true;
                vastView2.setCloseControlsVisible(true);
            }
            VastView vastView3 = VastView.this;
            int i12 = vastView3.f56913v.f56920c;
            if (f10 > i12 * 25.0f) {
                if (i12 == 3) {
                    VastLog.d(vastView3.f56882a, "Video at third quartile: (%s)", Float.valueOf(f10));
                    VastView.this.V(TrackingEvent.thirdQuartile);
                    if (VastView.this.f56915x != null) {
                        VastView.this.f56915x.onVideoThirdQuartile();
                    }
                } else if (i12 == 0) {
                    VastLog.d(vastView3.f56882a, "Video at start: (%s)", Float.valueOf(f10));
                    VastView.this.V(TrackingEvent.start);
                    if (VastView.this.f56915x != null) {
                        VastView.this.f56915x.onVideoStarted(i10, VastView.this.f56913v.f56923g ? 0.0f : 1.0f);
                    }
                } else if (i12 == 1) {
                    VastLog.d(vastView3.f56882a, "Video at first quartile: (%s)", Float.valueOf(f10));
                    VastView.this.V(TrackingEvent.firstQuartile);
                    if (VastView.this.f56915x != null) {
                        VastView.this.f56915x.onVideoFirstQuartile();
                    }
                } else if (i12 == 2) {
                    VastLog.d(vastView3.f56882a, "Video at midpoint: (%s)", Float.valueOf(f10));
                    VastView.this.V(TrackingEvent.midpoint);
                    if (VastView.this.f56915x != null) {
                        VastView.this.f56915x.onVideoMidpoint();
                    }
                }
                VastView.this.f56913v.f56920c++;
            }
        }
    }

    class g implements a {
        g() {
        }

        @Override // io.bidmachine.iab.vast.activity.VastView.a
        public void a(int i10, int i11, float f10) {
            if (VastView.this.V.size() == 2 && ((Integer) VastView.this.V.getFirst()).intValue() > ((Integer) VastView.this.V.getLast()).intValue()) {
                VastLog.e(VastView.this.f56882a, "Playing progressing error: seek", new Object[0]);
                VastView.this.V.removeFirst();
            }
            if (VastView.this.V.size() == 19) {
                Integer num = (Integer) VastView.this.V.getFirst();
                int iIntValue = num.intValue();
                Integer num2 = (Integer) VastView.this.V.getLast();
                int iIntValue2 = num2.intValue();
                VastLog.d(VastView.this.f56882a, "Playing progressing position: last=%d, first=%d)", num2, num);
                if (iIntValue2 > iIntValue) {
                    VastView.this.V.removeFirst();
                } else {
                    VastView.x0(VastView.this);
                    if (VastView.this.W >= 3) {
                        VastView.this.U(IabError.internal("Playing progressing error: video hang detected"));
                        return;
                    }
                }
            }
            try {
                VastView.this.V.addLast(Integer.valueOf(i11));
                if (i10 == 0 || i11 <= 0) {
                    return;
                }
                VastView vastView = VastView.this;
                if (vastView.f56904m != null) {
                    VastLog.d(vastView.f56882a, "Playing progressing percent: %s", Float.valueOf(f10));
                    if (VastView.this.f56883a0 < f10) {
                        VastView.this.f56883a0 = f10;
                        int i12 = i10 / 1000;
                        VastView.this.f56904m.changePercentage(f10, Math.min(i12, (int) Math.ceil(i11 / 1000.0f)), i12);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    class h implements TextureView.SurfaceTextureListener {
        h() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            VastLog.d(VastView.this.f56882a, "onSurfaceTextureAvailable", new Object[0]);
            VastView.this.f56889e = new Surface(surfaceTexture);
            VastView.this.H = true;
            if (VastView.this.I) {
                VastView.this.I = false;
                VastView.this.startPlayback("onSurfaceTextureAvailable");
            } else if (VastView.this.isPlaybackStarted()) {
                VastView vastView = VastView.this;
                vastView.f56906o.setSurface(vastView.f56889e);
                VastView.this.J0();
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            VastLog.d(VastView.this.f56882a, "onSurfaceTextureDestroyed", new Object[0]);
            VastView vastView = VastView.this;
            vastView.f56889e = null;
            vastView.H = false;
            if (VastView.this.isPlaybackStarted()) {
                VastView.this.f56906o.setSurface(null);
                VastView.this.y0();
            }
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            VastLog.d(VastView.this.f56882a, "onSurfaceTextureSizeChanged: %d/%d", Integer.valueOf(i10), Integer.valueOf(i11));
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    class i implements MediaPlayer.OnCompletionListener {
        i() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            VastLog.d(VastView.this.f56882a, "MediaPlayer - onCompletion", new Object[0]);
            VastView.this.k0();
        }
    }

    class j implements MediaPlayer.OnErrorListener {
        j() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
            VastView.this.U(IabError.internal(String.format("MediaPlayer - onError: what - %s, extra - %s", Integer.valueOf(i10), Integer.valueOf(i11))));
            return true;
        }
    }

    class k implements MediaPlayer.OnPreparedListener {
        k() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            VastLog.d(VastView.this.f56882a, "MediaPlayer - onPrepared", new Object[0]);
            VastView vastView = VastView.this;
            if (vastView.f56913v.f56927k) {
                return;
            }
            vastView.V(TrackingEvent.creativeView);
            VastView.this.V(TrackingEvent.fullscreen);
            VastView.this.X0();
            VastView.this.setLoadingViewVisibility(false);
            VastView.this.K = true;
            if (!VastView.this.f56913v.f56924h) {
                mediaPlayer.start();
                VastView.this.P0();
            }
            VastView.this.V0();
            int i10 = VastView.this.f56913v.f56921e;
            if (i10 > 0) {
                mediaPlayer.seekTo(i10);
                VastView.this.V(TrackingEvent.resume);
                if (VastView.this.f56915x != null) {
                    VastView.this.f56915x.onVideoResumed();
                }
            }
            VastView vastView2 = VastView.this;
            if (!vastView2.f56913v.f56930n) {
                vastView2.y0();
            }
            VastView vastView3 = VastView.this;
            if (vastView3.f56913v.f56928l) {
                return;
            }
            vastView3.o0();
            if (VastView.this.f56912u.shouldPreloadCompanion()) {
                VastView.this.A(false);
            }
        }
    }

    class l implements MediaPlayer.OnVideoSizeChangedListener {
        l() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i10, int i11) {
            VastLog.d(VastView.this.f56882a, "onVideoSizeChanged", new Object[0]);
            VastView.this.D = i10;
            VastView.this.E = i11;
            VastView.this.Z();
        }
    }

    class m implements View.OnClickListener {
        m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (VastView.this.isPlaybackStarted() || VastView.this.f56913v.f56927k) {
                VastView.this.N0();
            }
        }
    }

    class n implements VastHelper.a {
        n() {
        }

        @Override // io.bidmachine.iab.vast.VastHelper.a
        public void onScreenStateChange(boolean z10) {
            VastView.this.Z0();
        }
    }

    class o implements View.OnTouchListener {
        o() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0 && action != 1) {
                return false;
            }
            VastView.this.P.add(view);
            if (view.hasFocus()) {
                return false;
            }
            view.requestFocus();
            return false;
        }
    }

    class p extends WebChromeClient {
        p() {
        }

        private boolean a(JsResult jsResult) {
            jsResult.cancel();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            VastLog.d("JS alert", str2, new Object[0]);
            return a(jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
            VastLog.d("JS confirm", str2, new Object[0]);
            return a(jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            VastLog.d("JS prompt", str2, new Object[0]);
            return a(jsPromptResult);
        }
    }

    class r implements f7.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f56956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CacheControl f56957b;

        r(boolean z10, CacheControl cacheControl) {
            this.f56956a = z10;
            this.f56957b = cacheControl;
        }

        @Override // f7.e
        public void onError(VastRequest vastRequest, IabError iabError) {
            VastView vastView = VastView.this;
            vastView.K(vastView.f56914w, vastRequest, IabError.placeholder(String.format("Error loading video after showing with %s - %s", this.f56957b, iabError)));
        }

        @Override // f7.e
        public void onSuccess(VastRequest vastRequest, VastAd vastAd) {
            VastView.this.r(vastRequest, vastAd, this.f56956a);
        }
    }

    class s implements a.InterfaceC0782a {
        s() {
        }

        @Override // i7.a.InterfaceC0782a
        public void onCloseClick() {
            VastView vastView = VastView.this;
            vastView.K(vastView.f56914w, VastView.this.f56912u, IabError.placeholder("Close button clicked"));
        }

        @Override // i7.a.InterfaceC0782a
        public void onCountDownFinish() {
        }
    }

    class t implements View.OnClickListener {
        t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VastView.this.s0();
        }
    }

    class u implements View.OnClickListener {
        u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VastRequest vastRequest = VastView.this.f56912u;
            if (vastRequest != null && vastRequest.isR1()) {
                VastView vastView = VastView.this;
                if (!vastView.f56913v.f56929m && vastView.s0()) {
                    return;
                }
            }
            if (VastView.this.J) {
                VastView.this.d0();
            } else {
                VastView.this.handleBackPress();
            }
        }
    }

    class v implements View.OnClickListener {
        v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VastView.this.a();
        }
    }

    class w implements View.OnClickListener {
        w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VastView.this.H0();
        }
    }

    class x implements View.OnClickListener {
        x() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VastView.this.s0();
        }
    }

    class y extends b0 {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ WeakReference f56965g;

        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VastView.this.s0();
                VastView.this.d0();
            }
        }

        class b extends AnimatorListenerAdapter {
            b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                VastView.this.f56886c.setVisibility(8);
            }
        }

        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VastView.this.s0();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(Context context, Uri uri, String str, WeakReference weakReference) {
            super(context, uri, str);
            this.f56965g = weakReference;
        }

        @Override // io.bidmachine.iab.vast.activity.VastView.b0
        void c(Bitmap bitmap) {
            ImageView imageView = (ImageView) this.f56965g.get();
            if (imageView != null) {
                if (bitmap == null) {
                    imageView.setOnClickListener(new a());
                    return;
                }
                imageView.setImageBitmap(bitmap);
                imageView.setAlpha(0.0f);
                imageView.animate().alpha(1.0f).setDuration(100L).setListener(new b()).start();
                imageView.setOnClickListener(new c());
            }
        }
    }

    public VastView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(boolean z10) {
        if (isLoaded()) {
            m mVar = null;
            if (!z10) {
                CompanionTag companion = this.f56912u.getVastAd().getCompanion(getAvailableWidth(), getAvailableHeight());
                if (this.f56909r != companion) {
                    if (companion == null || !this.f56912u.shouldUseScreenSizeForCompanionOrientation()) {
                        this.C = this.B;
                    } else {
                        this.C = Utils.orientationBySize(companion.getWidth(), companion.getHeight());
                    }
                    this.f56909r = companion;
                    MraidInterstitial mraidInterstitial = this.f56911t;
                    if (mraidInterstitial != null) {
                        mraidInterstitial.destroy();
                        this.f56911t = null;
                    }
                }
            }
            if (this.f56909r == null) {
                if (this.f56910s == null) {
                    this.f56910s = h(getContext());
                    return;
                }
                return;
            }
            if (this.f56911t == null) {
                F0();
                String htmlForMraid = this.f56909r.getHtmlForMraid();
                if (htmlForMraid == null) {
                    L(IabError.badContent("Companion creative is null"));
                    return;
                }
                AppodealExtensionTag appodealExtension = this.f56912u.getVastAd().getAppodealExtension();
                PostBannerTag postBannerTag = appodealExtension != null ? appodealExtension.getPostBannerTag() : null;
                MraidInterstitial.a listener = MraidInterstitial.newBuilder().setBaseUrl(null).setCacheControl(CacheControl.FullLoad).setCloseTime(this.f56912u.getCompanionCloseTime()).forceUseNativeCloseButton(this.f56912u.isForceUseNativeCloseTime()).setIsTag(false).setAdMeasurer(this.f56917z).setListener(new a0(this, mVar));
                if (postBannerTag != null) {
                    listener.setCloseStyle(postBannerTag.getCloseStyle());
                    listener.setCountDownStyle(postBannerTag.getCountDownStyle());
                    listener.setLoadingStyle(postBannerTag.getLoadingStyle());
                    listener.setProgressStyle(postBannerTag.getProgressStyle());
                    listener.setDurationSec(postBannerTag.getDurationSec());
                    listener.setProductLink(postBannerTag.getProductLink());
                    if (postBannerTag.isForceUseNativeClose()) {
                        listener.forceUseNativeCloseButton(true);
                    }
                    listener.setR1(postBannerTag.isR1());
                    listener.setR2(postBannerTag.isR2());
                }
                try {
                    MraidInterstitial mraidInterstitialBuild = listener.build(getContext());
                    this.f56911t = mraidInterstitialBuild;
                    mraidInterstitialBuild.load(htmlForMraid);
                } catch (Throwable th) {
                    L(IabError.throwable("Exception during companion creation", th));
                }
            }
        }
    }

    private void A0() {
        VastLog.e(this.f56882a, "performVideoCloseClick", new Object[0]);
        stopPlayback();
        if (this.L) {
            d0();
            return;
        }
        if (!this.f56913v.f56925i) {
            V(TrackingEvent.skip);
            VastPlaybackListener vastPlaybackListener = this.f56915x;
            if (vastPlaybackListener != null) {
                vastPlaybackListener.onVideoSkipped();
            }
        }
        VastRequest vastRequest = this.f56912u;
        if (vastRequest != null && vastRequest.getVideoType() == VideoType.Rewarded) {
            VastPlaybackListener vastPlaybackListener2 = this.f56915x;
            if (vastPlaybackListener2 != null) {
                vastPlaybackListener2.onVideoCompleted();
            }
            f7.f fVar = this.f56914w;
            if (fVar != null) {
                fVar.onComplete(this, this.f56912u);
            }
        }
        u0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean B(VastRequest vastRequest) {
        return vastRequest.getVideoType() != VideoType.Rewarded || vastRequest.getMaxDurationMillis() <= 0;
    }

    private void B0() {
        try {
            if (!isLoaded() || this.f56913v.f56927k) {
                return;
            }
            if (this.f56906o == null) {
                MediaPlayer mediaPlayer = new MediaPlayer();
                this.f56906o = mediaPlayer;
                mediaPlayer.setLooping(false);
                this.f56906o.setAudioStreamType(3);
                this.f56906o.setOnCompletionListener(this.f56888d0);
                this.f56906o.setOnErrorListener(this.f56890e0);
                this.f56906o.setOnPreparedListener(this.f56892f0);
                this.f56906o.setOnVideoSizeChangedListener(this.f56894g0);
            }
            this.f56906o.setSurface(this.f56889e);
            Uri fileUri = isVideoFileLoaded() ? this.f56912u.getFileUri() : null;
            if (fileUri == null) {
                setLoadingViewVisibility(true);
                this.f56906o.setDataSource(this.f56912u.getVastAd().getPickedMediaFileTag().getText());
            } else {
                setLoadingViewVisibility(false);
                this.f56906o.setDataSource(getContext(), fileUri);
            }
            this.f56906o.prepareAsync();
        } catch (Exception e10) {
            VastLog.e(this.f56882a, e10);
            U(IabError.throwable("Exception during preparing MediaPlayer", e10));
        }
    }

    private boolean C(VastRequest vastRequest, Boolean bool, boolean z10) {
        stopPlayback();
        if (!z10) {
            this.f56913v = new B();
        }
        if (bool != null) {
            this.f56913v.f56922f = bool.booleanValue();
        }
        this.f56912u = vastRequest;
        if (vastRequest == null) {
            d0();
            VastLog.e(this.f56882a, "VastRequest is null. Stop playing...", new Object[0]);
            return false;
        }
        VastAd vastAd = vastRequest.getVastAd();
        if (vastAd == null) {
            d0();
            VastLog.e(this.f56882a, "VastAd is null. Stop playing...", new Object[0]);
            return false;
        }
        CacheControl cacheControl = vastRequest.getCacheControl();
        if (cacheControl == CacheControl.PartialLoad && !isVideoFileLoaded()) {
            q(vastRequest, vastAd, cacheControl, z10);
            return true;
        }
        if (cacheControl != CacheControl.Stream || isVideoFileLoaded()) {
            r(vastRequest, vastAd, z10);
            return true;
        }
        q(vastRequest, vastAd, cacheControl, z10);
        vastRequest.performCache(getContext().getApplicationContext(), null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0() {
        View view = this.f56907p;
        if (view != null) {
            Utils.removeFromParent(view);
            this.f56907p = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean F(CompanionTag companionTag, String str) {
        VastRequest vastRequest = this.f56912u;
        ArrayList arrayList = null;
        VastAd vastAd = vastRequest != null ? vastRequest.getVastAd() : null;
        ArrayList<String> wrapperCompanionClickTrackingUrlList = vastAd != null ? vastAd.getWrapperCompanionClickTrackingUrlList() : null;
        List<String> companionClickTrackingList = companionTag != null ? companionTag.getCompanionClickTrackingList() : null;
        if (wrapperCompanionClickTrackingUrlList != null || companionClickTrackingList != null) {
            arrayList = new ArrayList();
            if (companionClickTrackingList != null) {
                arrayList.addAll(companionClickTrackingList);
            }
            if (wrapperCompanionClickTrackingUrlList != null) {
                arrayList.addAll(wrapperCompanionClickTrackingUrlList);
            }
        }
        return G(arrayList, str);
    }

    private void F0() {
        if (this.f56910s != null) {
            I();
            removeView(this.f56910s);
            this.f56910s = null;
        }
    }

    private boolean G(List list, String str) {
        VastLog.d(this.f56882a, "processClickThroughEvent: %s", str);
        this.f56913v.f56929m = true;
        if (str == null) {
            return false;
        }
        y(list);
        VastAdMeasurer vastAdMeasurer = this.f56916y;
        if (vastAdMeasurer != null) {
            vastAdMeasurer.onAdClicked();
        }
        if (this.f56914w != null && this.f56912u != null) {
            y0();
            setLoadingViewVisibility(true);
            this.f56914w.onClick(this, this.f56912u, this, str);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0() {
        if (isLoaded()) {
            B b10 = this.f56913v;
            b10.f56927k = false;
            b10.f56921e = 0;
            w0();
            r0(this.f56912u.getVastAd().getAppodealExtension());
            startPlayback("restartPlayback");
        }
    }

    private void I() {
        b0 b0Var = this.A;
        if (b0Var != null) {
            b0Var.b();
            this.A = null;
        }
    }

    private void J(b bVar) {
        if (bVar != null && !bVar.getCountDownStyle().isVisible().booleanValue()) {
            e7.f fVar = this.f56897i;
            if (fVar != null) {
                fVar.detach();
                return;
            }
            return;
        }
        if (this.f56897i == null) {
            e7.f fVar2 = new e7.f(null);
            this.f56897i = fVar2;
            this.Q.add(fVar2);
        }
        this.f56897i.attach(getContext(), this.f56891f, i(bVar, bVar != null ? bVar.getCountDownStyle() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0() {
        B b10 = this.f56913v;
        if (!b10.f56930n) {
            if (isPlaybackStarted()) {
                this.f56906o.start();
                this.f56906o.pause();
                setLoadingViewVisibility(false);
                return;
            } else {
                if (this.f56913v.f56927k) {
                    return;
                }
                startPlayback("resumePlayback (canAutoResume: false)");
                return;
            }
        }
        if (b10.f56924h && this.F) {
            VastLog.d(this.f56882a, "resumePlayback", new Object[0]);
            this.f56913v.f56924h = false;
            if (!isPlaybackStarted()) {
                if (this.f56913v.f56927k) {
                    return;
                }
                startPlayback("resumePlayback");
                return;
            }
            this.f56906o.start();
            X0();
            P0();
            setLoadingViewVisibility(false);
            V(TrackingEvent.resume);
            VastPlaybackListener vastPlaybackListener = this.f56915x;
            if (vastPlaybackListener != null) {
                vastPlaybackListener.onVideoResumed();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(f7.f fVar, VastRequest vastRequest, IabError iabError) {
        n(fVar, vastRequest, iabError);
        if (fVar == null || vastRequest == null) {
            return;
        }
        fVar.onFinish(this, vastRequest, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(IabError iabError) {
        VastRequest vastRequest;
        VastLog.e(this.f56882a, "handleCompanionShowError - %s", iabError);
        m(f7.d.f54754m);
        n(this.f56914w, this.f56912u, iabError);
        if (this.f56909r != null) {
            w0();
            P(true);
            return;
        }
        f7.f fVar = this.f56914w;
        if (fVar == null || (vastRequest = this.f56912u) == null) {
            return;
        }
        fVar.onFinish(this, vastRequest, isFinished());
    }

    private void L0() {
        P(false);
    }

    private void M(TrackingEvent trackingEvent) {
        VastLog.d(this.f56882a, "Track Companion Event: %s", trackingEvent);
        CompanionTag companionTag = this.f56909r;
        if (companionTag != null) {
            z(companionTag.getTrackingEventListMap(), trackingEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N0() {
        Iterator it = this.Q.iterator();
        while (it.hasNext()) {
            ((e7.i) it.next()).toggleShow();
        }
    }

    private void P(boolean z10) {
        f7.f fVar;
        if (!isLoaded() || this.J) {
            return;
        }
        this.J = true;
        this.f56913v.f56927k = true;
        int i10 = getResources().getConfiguration().orientation;
        int i11 = this.C;
        if (i10 != i11 && (fVar = this.f56914w) != null) {
            fVar.onOrientationRequested(this, this.f56912u, i11);
        }
        e7.l lVar = this.f56904m;
        if (lVar != null) {
            lVar.detach();
        }
        e7.k kVar = this.f56901k;
        if (kVar != null) {
            kVar.detach();
        }
        e7.m mVar = this.f56899j;
        if (mVar != null) {
            mVar.detach();
        }
        j();
        if (this.f56913v.f56931o) {
            if (this.f56910s == null) {
                this.f56910s = h(getContext());
            }
            this.f56910s.setImageBitmap(this.f56884b.getBitmap());
            addView(this.f56910s, new FrameLayout.LayoutParams(-1, -1));
            this.f56891f.bringToFront();
            return;
        }
        A(z10);
        if (this.f56909r == null) {
            setCloseControlsVisible(true);
            if (this.f56910s != null) {
                this.A = new y(getContext(), this.f56912u.getFileUri(), this.f56912u.getVastAd().getPickedMediaFileTag().getText(), new WeakReference(this.f56910s));
            }
            addView(this.f56910s, new FrameLayout.LayoutParams(-1, -1));
        } else {
            setCloseControlsVisible(false);
            this.f56886c.setVisibility(8);
            D0();
            e7.g gVar = this.f56905n;
            if (gVar != null) {
                gVar.setVisibility(8);
            }
            MraidInterstitial mraidInterstitial = this.f56911t;
            if (mraidInterstitial == null) {
                setLoadingViewVisibility(false);
                L(IabError.internal("CompanionInterstitial is null"));
            } else if (mraidInterstitial.isReady()) {
                setLoadingViewVisibility(false);
                this.f56911t.showInView(this, false);
            } else {
                setLoadingViewVisibility(true);
            }
        }
        stopPlayback();
        this.f56891f.bringToFront();
        M(TrackingEvent.creativeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P0() {
        S0();
        S();
        this.S.run();
    }

    private void S() {
        removeCallbacks(this.S);
    }

    private void S0() {
        this.V.clear();
        this.W = 0;
        this.f56883a0 = 0.0f;
    }

    private void T(b bVar) {
        if (bVar == null || !bVar.isVideoClickable()) {
            return;
        }
        this.Q.clear();
    }

    private void T0() {
        boolean z10;
        boolean z11;
        if (this.M) {
            z10 = true;
            if (isSkipEnabled() || this.J) {
                z11 = false;
            } else {
                z11 = true;
                z10 = false;
            }
        } else {
            z11 = false;
            z10 = false;
        }
        e7.e eVar = this.f56895h;
        if (eVar != null) {
            eVar.setVisibility(z10 ? 0 : 8);
        }
        e7.f fVar = this.f56897i;
        if (fVar != null) {
            fVar.setVisibility(z11 ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(IabError iabError) {
        VastLog.e(this.f56882a, "handlePlaybackError - %s", iabError);
        this.L = true;
        m(f7.d.f54753l);
        n(this.f56914w, this.f56912u, iabError);
        u0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(TrackingEvent trackingEvent) {
        VastLog.d(this.f56882a, "Track Event: %s", trackingEvent);
        VastRequest vastRequest = this.f56912u;
        VastAd vastAd = vastRequest != null ? vastRequest.getVastAd() : null;
        if (vastAd != null) {
            z(vastAd.getTrackingEventListMap(), trackingEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0() {
        e7.k kVar;
        if (!isPlaybackStarted() || (kVar = this.f56901k) == null) {
            return;
        }
        kVar.setMuted(this.f56913v.f56923g);
        if (this.f56913v.f56923g) {
            this.f56906o.setVolume(0.0f, 0.0f);
            VastPlaybackListener vastPlaybackListener = this.f56915x;
            if (vastPlaybackListener != null) {
                vastPlaybackListener.onVideoVolumeChanged(0.0f);
                return;
            }
            return;
        }
        this.f56906o.setVolume(1.0f, 1.0f);
        VastPlaybackListener vastPlaybackListener2 = this.f56915x;
        if (vastPlaybackListener2 != null) {
            vastPlaybackListener2.onVideoVolumeChanged(1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X0() {
        if (isLoaded()) {
            N0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        int i10;
        int i11 = this.D;
        if (i11 == 0 || (i10 = this.E) == 0) {
            VastLog.d(this.f56882a, "configureVideoSurface - skip: videoWidth or videoHeight is 0", new Object[0]);
        } else {
            this.f56884b.setVideoSize(i11, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z0() {
        if (!this.F || !VastHelper.isScreenOn(getContext())) {
            y0();
            return;
        }
        if (this.G) {
            this.G = false;
            startPlayback("onWindowFocusChanged");
        } else if (this.f56913v.f56927k) {
            setLoadingViewVisibility(false);
        } else {
            J0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        setMute(!this.f56913v.f56923g);
    }

    private void a0(b bVar) {
        if (bVar == null || bVar.getLoadingStyle().isVisible().booleanValue()) {
            if (this.f56903l == null) {
                this.f56903l = new e7.j(null);
            }
            this.f56903l.attach(getContext(), this, i(bVar, bVar != null ? bVar.getLoadingStyle() : null));
        } else {
            e7.j jVar = this.f56903l;
            if (jVar != null) {
                jVar.detach();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        VastRequest vastRequest;
        VastLog.e(this.f56882a, "handleClose", new Object[0]);
        V(TrackingEvent.close);
        f7.f fVar = this.f56914w;
        if (fVar == null || (vastRequest = this.f56912u) == null) {
            return;
        }
        fVar.onFinish(this, vastRequest, isFinished());
    }

    private void e0(b bVar) {
        if (bVar != null && !bVar.getMuteStyle().isVisible().booleanValue()) {
            e7.k kVar = this.f56901k;
            if (kVar != null) {
                kVar.detach();
                return;
            }
            return;
        }
        if (this.f56901k == null) {
            e7.k kVar2 = new e7.k(new v());
            this.f56901k = kVar2;
            this.Q.add(kVar2);
        }
        this.f56901k.attach(getContext(), this.f56891f, i(bVar, bVar != null ? bVar.getMuteStyle() : null));
    }

    private View g(Context context, CompanionTag companionTag) {
        boolean zIsTablet = Utils.isTablet(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(Utils.dpToPx(context, companionTag.getWidth() > 0 ? companionTag.getWidth() : zIsTablet ? 728.0f : 320.0f), Utils.dpToPx(context, companionTag.getHeight() > 0 ? companionTag.getHeight() : zIsTablet ? 90.0f : 50.0f));
        WebView webView = new WebView(context);
        webView.setId(ViewUtils.generateViewId());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setScrollContainer(false);
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setScrollBarStyle(33554432);
        webView.setFocusableInTouchMode(false);
        webView.setBackgroundColor(0);
        webView.setOnTouchListener(this.f56898i0);
        webView.setWebViewClient(this.f56902k0);
        webView.setWebChromeClient(this.f56900j0);
        String html = companionTag.getHtml();
        if (html != null) {
            webView.loadDataWithBaseURL("", html, "text/html", D5.N, null);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(ViewUtils.generateViewId());
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.addView(webView, new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    private int getAvailableHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private int getAvailableWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private ImageView h(Context context) {
        ImageView imageView = new ImageView(context);
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0() {
        VastRequest vastRequest;
        VastLog.e(this.f56882a, "handleCompanionClose", new Object[0]);
        M(TrackingEvent.close);
        f7.f fVar = this.f56914w;
        if (fVar == null || (vastRequest = this.f56912u) == null) {
            return;
        }
        fVar.onFinish(this, vastRequest, isFinished());
    }

    private IabElementStyle i(b bVar, IabElementStyle iabElementStyle) {
        if (bVar == null) {
            return null;
        }
        if (iabElementStyle == null) {
            IabElementStyle iabElementStyle2 = new IabElementStyle();
            iabElementStyle2.setStrokeColor(bVar.getAssetsColor());
            iabElementStyle2.setFillColor(bVar.getAssetsBackgroundColor());
            return iabElementStyle2;
        }
        if (!iabElementStyle.hasStrokeColor()) {
            iabElementStyle.setStrokeColor(bVar.getAssetsColor());
        }
        if (!iabElementStyle.hasFillColor()) {
            iabElementStyle.setFillColor(bVar.getAssetsBackgroundColor());
        }
        return iabElementStyle;
    }

    private void i0(b bVar) {
        this.f56893g.setCountDownStyle(i(bVar, bVar != null ? bVar.getCountDownStyle() : null));
        if (isFullscreen()) {
            this.f56893g.setCloseStyle(i(bVar, bVar != null ? bVar.getCloseStyle() : null));
            this.f56893g.setCloseClickListener(new s());
        }
        a0(bVar);
    }

    private void j() {
        Iterator it = this.Q.iterator();
        while (it.hasNext()) {
            ((e7.i) it.next()).cancelHide();
        }
    }

    private void k(b bVar) {
        if (bVar != null && !bVar.getCloseStyle().isVisible().booleanValue()) {
            e7.e eVar = this.f56895h;
            if (eVar != null) {
                eVar.detach();
                return;
            }
            return;
        }
        if (this.f56895h == null) {
            e7.e eVar2 = new e7.e(new u());
            this.f56895h = eVar2;
            this.Q.add(eVar2);
        }
        this.f56895h.attach(getContext(), this.f56891f, i(bVar, bVar != null ? bVar.getCloseStyle() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0() {
        VastLog.d(this.f56882a, "handleComplete", new Object[0]);
        B b10 = this.f56913v;
        b10.f56926j = true;
        if (!this.L && !b10.f56925i) {
            b10.f56925i = true;
            VastPlaybackListener vastPlaybackListener = this.f56915x;
            if (vastPlaybackListener != null) {
                vastPlaybackListener.onVideoCompleted();
            }
            f7.f fVar = this.f56914w;
            if (fVar != null) {
                fVar.onComplete(this, this.f56912u);
            }
            VastRequest vastRequest = this.f56912u;
            if (vastRequest != null && vastRequest.isR2() && !this.f56913v.f56929m) {
                s0();
            }
            V(TrackingEvent.complete);
        }
        if (this.f56913v.f56925i) {
            u0();
        }
    }

    private void l(b bVar, boolean z10) {
        if (z10 || !(bVar == null || bVar.getCtaStyle().isVisible().booleanValue())) {
            e7.g gVar = this.f56905n;
            if (gVar != null) {
                gVar.detach();
                return;
            }
            return;
        }
        if (this.f56905n == null) {
            e7.g gVar2 = new e7.g(new t());
            this.f56905n = gVar2;
            this.Q.add(gVar2);
        }
        this.f56905n.attach(getContext(), this.f56891f, i(bVar, bVar != null ? bVar.getCtaStyle() : null));
    }

    private void l0(b bVar) {
        if (bVar != null && !bVar.getProgressStyle().isVisible().booleanValue()) {
            e7.l lVar = this.f56904m;
            if (lVar != null) {
                lVar.detach();
                return;
            }
            return;
        }
        if (this.f56904m == null) {
            e7.l lVar2 = new e7.l(null);
            this.f56904m = lVar2;
            this.Q.add(lVar2);
        }
        this.f56904m.attach(getContext(), this.f56891f, i(bVar, bVar != null ? bVar.getProgressStyle() : null));
        this.f56904m.changePercentage(0.0f, 0, 0);
    }

    private void m(f7.d dVar) {
        VastRequest vastRequest = this.f56912u;
        if (vastRequest != null) {
            vastRequest.sendVastSpecError(dVar);
        }
    }

    private void n(f7.f fVar, VastRequest vastRequest, IabError iabError) {
        if (fVar == null || vastRequest == null) {
            return;
        }
        fVar.onShowFailed(this, vastRequest, iabError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(IabError iabError) {
        VastLog.e(this.f56882a, "handleCompanionExpired - %s", iabError);
        m(f7.d.f54754m);
        if (this.f56909r != null) {
            w0();
            A(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0() {
        VastLog.d(this.f56882a, "handleImpressions", new Object[0]);
        VastRequest vastRequest = this.f56912u;
        if (vastRequest != null) {
            this.f56913v.f56928l = true;
            y(vastRequest.getVastAd().getImpressionUrlList());
        }
    }

    private void p(TrackingEvent trackingEvent) {
        VastLog.d(this.f56882a, "Track Banner Event: %s", trackingEvent);
        CompanionTag companionTag = this.f56908q;
        if (companionTag != null) {
            z(companionTag.getTrackingEventListMap(), trackingEvent);
        }
    }

    private void p0(b bVar) {
        if (bVar == null || !bVar.getRepeatStyle().isVisible().booleanValue()) {
            e7.m mVar = this.f56899j;
            if (mVar != null) {
                mVar.detach();
                return;
            }
            return;
        }
        if (this.f56899j == null) {
            e7.m mVar2 = new e7.m(new w());
            this.f56899j = mVar2;
            this.Q.add(mVar2);
        }
        this.f56899j.attach(getContext(), this.f56891f, i(bVar, bVar.getRepeatStyle()));
    }

    private void q(VastRequest vastRequest, VastAd vastAd, CacheControl cacheControl, boolean z10) {
        vastRequest.setVastVideoLoadedListener(new r(z10, cacheControl));
        i0(vastAd.getAppodealExtension());
        setPlaceholderViewVisible(true);
        setLoadingViewVisibility(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(VastRequest vastRequest, VastAd vastAd, boolean z10) {
        AppodealExtensionTag appodealExtension = vastAd.getAppodealExtension();
        this.B = vastRequest.getPreferredVideoOrientation();
        if (appodealExtension == null || !appodealExtension.getCtaStyle().isVisible().booleanValue()) {
            this.f56908q = null;
        } else {
            this.f56908q = appodealExtension.getCompanionTag();
        }
        if (this.f56908q == null) {
            this.f56908q = vastAd.getBanner(getContext());
        }
        r0(appodealExtension);
        l(appodealExtension, this.f56907p != null);
        k(appodealExtension);
        J(appodealExtension);
        e0(appodealExtension);
        p0(appodealExtension);
        l0(appodealExtension);
        a0(appodealExtension);
        T(appodealExtension);
        setLoadingViewVisibility(false);
        VastAdMeasurer vastAdMeasurer = this.f56916y;
        if (vastAdMeasurer != null) {
            vastAdMeasurer.registerAdContainer(this);
            this.f56916y.registerAdView(this.f56884b);
        }
        f7.f fVar = this.f56914w;
        if (fVar != null) {
            fVar.onOrientationRequested(this, vastRequest, this.f56913v.f56927k ? this.C : this.B);
        }
        if (!z10) {
            this.f56913v.f56918a = vastRequest.getId();
            B b10 = this.f56913v;
            b10.f56930n = this.N;
            b10.f56931o = this.O;
            if (appodealExtension != null) {
                b10.f56923g = appodealExtension.isMuted();
            }
            this.f56913v.f56919b = vastRequest.getFusedVideoCloseTimeSec();
            VastAdMeasurer vastAdMeasurer2 = this.f56916y;
            if (vastAdMeasurer2 != null) {
                vastAdMeasurer2.onAdViewReady(this.f56884b);
                this.f56916y.onAdShown();
            }
            f7.f fVar2 = this.f56914w;
            if (fVar2 != null) {
                fVar2.onShown(this, vastRequest);
            }
        }
        setCloseControlsVisible(B(vastRequest));
        startPlayback("load (restoring: " + z10 + ")");
    }

    private void r0(b bVar) {
        IabElementStyle iabElementStyleCopyWith;
        IabElementStyle iabElementStyleCopyWith2 = bVar != null ? Assets.f56739q.copyWith(bVar.getVideoStyle()) : Assets.f56739q;
        if (bVar == null || !bVar.isVideoClickable()) {
            this.f56886c.setOnClickListener(null);
            this.f56886c.setClickable(false);
        } else {
            this.f56886c.setOnClickListener(new x());
        }
        this.f56886c.setBackgroundColor(iabElementStyleCopyWith2.getFillColor().intValue());
        D0();
        if (this.f56908q == null || this.f56913v.f56927k) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            this.f56886c.setLayoutParams(layoutParams);
            return;
        }
        this.f56907p = g(getContext(), this.f56908q);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(this.f56907p.getLayoutParams());
        if ("inline".equals(iabElementStyleCopyWith2.getStyle())) {
            iabElementStyleCopyWith = Assets.f56734l;
            if (getResources().getConfiguration().orientation == 2) {
                layoutParams2.addRule(15);
                layoutParams3.height = -1;
                layoutParams3.addRule(10);
                layoutParams3.addRule(12);
                if (iabElementStyleCopyWith2.getHorizontalPosition().intValue() == 3) {
                    layoutParams2.addRule(9);
                    layoutParams2.addRule(0, this.f56907p.getId());
                    layoutParams3.addRule(11);
                } else {
                    layoutParams2.addRule(11);
                    layoutParams2.addRule(1, this.f56907p.getId());
                    layoutParams3.addRule(9);
                }
            } else {
                layoutParams2.addRule(14);
                layoutParams3.width = -1;
                layoutParams3.addRule(9);
                layoutParams3.addRule(11);
                if (iabElementStyleCopyWith2.getVerticalPosition().intValue() == 48) {
                    layoutParams2.addRule(10);
                    layoutParams2.addRule(2, this.f56907p.getId());
                    layoutParams3.addRule(12);
                } else {
                    layoutParams2.addRule(12);
                    layoutParams2.addRule(3, this.f56907p.getId());
                    layoutParams3.addRule(10);
                }
            }
        } else {
            IabElementStyle iabElementStyle = Assets.f56733k;
            layoutParams2.addRule(13);
            iabElementStyleCopyWith = iabElementStyle;
        }
        if (bVar != null) {
            iabElementStyleCopyWith = iabElementStyleCopyWith.copyWith(bVar.getCtaStyle());
        }
        iabElementStyleCopyWith.applyPadding(getContext(), this.f56907p);
        iabElementStyleCopyWith.applyMargin(getContext(), layoutParams3);
        iabElementStyleCopyWith.applyRelativeAlignment(layoutParams3);
        this.f56907p.setBackgroundColor(iabElementStyleCopyWith.getFillColor().intValue());
        iabElementStyleCopyWith2.applyPadding(getContext(), this.f56886c);
        iabElementStyleCopyWith2.applyMargin(getContext(), layoutParams2);
        this.f56886c.setLayoutParams(layoutParams2);
        addView(this.f56907p, layoutParams3);
        p(TrackingEvent.creativeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean s0() {
        VastLog.e(this.f56882a, "handleInfoClicked", new Object[0]);
        VastRequest vastRequest = this.f56912u;
        if (vastRequest != null) {
            return G(vastRequest.getVastAd().getClickTrackingUrlList(), this.f56912u.getVastAd().getClickThroughUrl());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCloseControlsVisible(boolean z10) {
        this.M = z10;
        T0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLoadingViewVisibility(boolean z10) {
        e7.j jVar = this.f56903l;
        if (jVar == null) {
            return;
        }
        if (!z10) {
            jVar.setVisibility(8);
        } else {
            jVar.setVisibility(0);
            this.f56903l.bringToFront();
        }
    }

    private void setMute(boolean z10) {
        this.f56913v.f56923g = z10;
        V0();
        V(this.f56913v.f56923g ? TrackingEvent.mute : TrackingEvent.unmute);
    }

    private void setPlaceholderViewVisible(boolean z10) {
        i7.a aVar = this.f56893g;
        VastRequest vastRequest = this.f56912u;
        aVar.setCloseVisibility(z10, vastRequest != null ? vastRequest.getPlaceholderTimeoutSec() : 3.0f);
    }

    private void u0() {
        VastLog.d(this.f56882a, "finishVideoPlaying", new Object[0]);
        stopPlayback();
        VastRequest vastRequest = this.f56912u;
        if (vastRequest == null || vastRequest.isAutoClose() || !(this.f56912u.getVastAd().getAppodealExtension() == null || this.f56912u.getVastAd().getAppodealExtension().getPostBannerTag().isVisible())) {
            d0();
            return;
        }
        if (isSkipEnabled()) {
            V(TrackingEvent.close);
        }
        setLoadingViewVisibility(false);
        D0();
        L0();
    }

    private void w0() {
        if (this.f56910s != null) {
            F0();
        } else {
            MraidInterstitial mraidInterstitial = this.f56911t;
            if (mraidInterstitial != null) {
                mraidInterstitial.destroy();
                this.f56911t = null;
                this.f56909r = null;
            }
        }
        this.J = false;
    }

    static /* synthetic */ int x0(VastView vastView) {
        int i10 = vastView.W;
        vastView.W = i10 + 1;
        return i10;
    }

    private void y(List list) {
        if (isLoaded()) {
            if (list == null || list.isEmpty()) {
                VastLog.d(this.f56882a, "\turl list is null", new Object[0]);
            } else {
                this.f56912u.fireUrls(list, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0() {
        if (!isPlaybackStarted() || this.f56913v.f56924h) {
            return;
        }
        VastLog.d(this.f56882a, "pausePlayback", new Object[0]);
        B b10 = this.f56913v;
        b10.f56924h = true;
        b10.f56921e = this.f56906o.getCurrentPosition();
        this.f56906o.pause();
        S();
        j();
        V(TrackingEvent.pause);
        VastPlaybackListener vastPlaybackListener = this.f56915x;
        if (vastPlaybackListener != null) {
            vastPlaybackListener.onVideoPaused();
        }
    }

    private void z(Map map, TrackingEvent trackingEvent) {
        if (map == null || map.isEmpty()) {
            VastLog.d(this.f56882a, "Processing Event - fail: %s (tracking event map is null or empty)", trackingEvent);
        } else {
            y((List) map.get(trackingEvent));
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
        this.f56891f.bringToFront();
    }

    @Override // e7.d
    public void clickHandleCanceled() {
        if (isCompanionShown()) {
            setLoadingViewVisibility(false);
        } else {
            J0();
        }
    }

    @Override // e7.d
    public void clickHandleError() {
        if (isPlaybackStarted()) {
            J0();
        } else if (isCompanionShown()) {
            h0();
        } else {
            L0();
        }
    }

    @Override // e7.d
    public void clickHandled() {
        if (isCompanionShown()) {
            setLoadingViewVisibility(false);
        } else if (this.F) {
            J0();
        } else {
            y0();
        }
    }

    public void destroy() {
        MraidInterstitial mraidInterstitial = this.f56911t;
        if (mraidInterstitial != null) {
            mraidInterstitial.destroy();
            this.f56911t = null;
            this.f56909r = null;
        }
        this.f56914w = null;
        this.f56915x = null;
        this.f56916y = null;
        this.f56917z = null;
        b0 b0Var = this.A;
        if (b0Var != null) {
            b0Var.b();
            this.A = null;
        }
    }

    public boolean display(@Nullable VastRequest vastRequest, @Nullable Boolean bool) {
        return C(vastRequest, bool, false);
    }

    @Nullable
    public f7.f getListener() {
        return this.f56914w;
    }

    public void handleBackPress() {
        if (this.f56893g.isVisible() && this.f56893g.canBeClosed()) {
            K(this.f56914w, this.f56912u, IabError.placeholder("OnBackPress event fired"));
            return;
        }
        if (isSkipEnabled()) {
            if (!isCompanionShown()) {
                A0();
                return;
            }
            VastRequest vastRequest = this.f56912u;
            if (vastRequest == null || vastRequest.getVideoType() != VideoType.NonRewarded) {
                return;
            }
            if (this.f56909r == null) {
                d0();
                return;
            }
            MraidInterstitial mraidInterstitial = this.f56911t;
            if (mraidInterstitial != null) {
                mraidInterstitial.dispatchClose();
            } else {
                h0();
            }
        }
    }

    public boolean isCompanionShown() {
        return this.f56913v.f56927k;
    }

    public boolean isFinished() {
        VastRequest vastRequest = this.f56912u;
        return vastRequest != null && ((vastRequest.getCompanionCloseTime() == 0.0f && this.f56913v.f56925i) || (this.f56912u.getCompanionCloseTime() > 0.0f && this.f56913v.f56927k));
    }

    public boolean isFullscreen() {
        return this.f56913v.f56922f;
    }

    public boolean isLoaded() {
        VastRequest vastRequest = this.f56912u;
        return (vastRequest == null || vastRequest.getVastAd() == null) ? false : true;
    }

    public boolean isPlaybackStarted() {
        return this.f56906o != null && this.K;
    }

    public boolean isSkipEnabled() {
        B b10 = this.f56913v;
        return b10.f56926j || b10.f56919b == 0.0f;
    }

    public boolean isVideoFileLoaded() {
        VastRequest vastRequest = this.f56912u;
        return vastRequest != null && vastRequest.checkFile();
    }

    public void mute() {
        setMute(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.F) {
            startPlayback("onAttachedToWindow");
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (isLoaded()) {
            r0(this.f56912u.getVastAd().getAppodealExtension());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopPlayback();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof z)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        z zVar = (z) parcelable;
        super.onRestoreInstanceState(zVar.getSuperState());
        B b10 = zVar.f56970a;
        if (b10 != null) {
            this.f56913v = b10;
        }
        VastRequest vastRequest = VastRequestManager.get(this.f56913v.f56918a);
        if (vastRequest != null) {
            C(vastRequest, null, true);
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        if (isPlaybackStarted()) {
            this.f56913v.f56921e = this.f56906o.getCurrentPosition();
        }
        z zVar = new z(super.onSaveInstanceState());
        zVar.f56970a = this.f56913v;
        return zVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        removeCallbacks(this.R);
        post(this.R);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        VastLog.d(this.f56882a, "onWindowFocusChanged: %s", Boolean.valueOf(z10));
        this.F = z10;
        Z0();
    }

    public void pause() {
        setCanAutoResume(false);
        y0();
    }

    public void resume() {
        setCanAutoResume(true);
        J0();
    }

    public void setAdMeasurer(@Nullable VastAdMeasurer vastAdMeasurer) {
        this.f56916y = vastAdMeasurer;
    }

    public void setCanAutoResume(boolean z10) {
        this.N = z10;
        this.f56913v.f56930n = z10;
    }

    public void setCanIgnorePostBanner(boolean z10) {
        this.O = z10;
        this.f56913v.f56931o = z10;
    }

    public void setListener(@Nullable f7.f fVar) {
        this.f56914w = fVar;
    }

    public void setPlaybackListener(@Nullable VastPlaybackListener vastPlaybackListener) {
        this.f56915x = vastPlaybackListener;
    }

    public void setPostBannerAdMeasurer(@Nullable MraidAdMeasurer mraidAdMeasurer) {
        this.f56917z = mraidAdMeasurer != null ? new PostBannerAdMeasurer(this, mraidAdMeasurer) : null;
    }

    public void startPlayback(String str) {
        VastLog.d(this.f56882a, "startPlayback: %s", str);
        if (isLoaded()) {
            setPlaceholderViewVisible(false);
            if (this.f56913v.f56927k) {
                L0();
                return;
            }
            if (!this.F) {
                this.G = true;
                return;
            }
            if (this.H) {
                stopPlayback();
                w0();
                Z();
                B0();
                VastHelper.addScreenStateChangeListener(this, this.f56896h0);
            } else {
                this.I = true;
            }
            if (this.f56886c.getVisibility() != 0) {
                this.f56886c.setVisibility(0);
            }
        }
    }

    public void stopPlayback() {
        this.f56913v.f56924h = false;
        if (this.f56906o != null) {
            VastLog.d(this.f56882a, "stopPlayback", new Object[0]);
            try {
                if (this.f56906o.isPlaying()) {
                    this.f56906o.stop();
                }
                this.f56906o.setSurface(null);
                this.f56906o.release();
            } catch (Exception e10) {
                VastLog.e(this.f56882a, e10);
            }
            this.f56906o = null;
            this.K = false;
            this.L = false;
            S();
            VastHelper.removeScreenStateChangeListener(this);
        }
    }

    public void unmute() {
        setMute(false);
    }

    static class z extends View.BaseSavedState {
        public static final Parcelable.Creator<z> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        B f56970a;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public z createFromParcel(Parcel parcel) {
                return new z(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public z[] newArray(int i10) {
                return new z[i10];
            }
        }

        z(Parcel parcel) {
            super(parcel);
            this.f56970a = (B) parcel.readParcelable(B.class.getClassLoader());
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f56970a, 0);
        }

        z(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public VastView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    class q extends WebViewClient {
        q() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            webView.setBackgroundColor(0);
            webView.setLayerType(1, null);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            VastView.this.D0();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if (webResourceRequest.hasGesture()) {
                VastView.this.P.add(webView);
            }
            return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!VastView.this.P.contains(webView)) {
                return true;
            }
            VastLog.d(VastView.this.f56882a, "banner clicked", new Object[0]);
            VastView vastView = VastView.this;
            vastView.F(vastView.f56908q, str);
            return true;
        }
    }

    public VastView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f56882a = "VastView-" + Integer.toHexString(hashCode());
        this.f56913v = new B();
        this.B = 0;
        this.C = 0;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = true;
        this.O = false;
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new c();
        this.S = new d();
        this.T = new e();
        this.U = new f();
        this.V = new LinkedList();
        this.W = 0;
        this.f56883a0 = 0.0f;
        this.f56885b0 = new g();
        h hVar = new h();
        this.f56887c0 = hVar;
        this.f56888d0 = new i();
        this.f56890e0 = new j();
        this.f56892f0 = new k();
        this.f56894g0 = new l();
        this.f56896h0 = new n();
        this.f56898i0 = new o();
        this.f56900j0 = new p();
        this.f56902k0 = new q();
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        setOnClickListener(new m());
        h7.c cVar = new h7.c(context);
        this.f56884b = cVar;
        cVar.setSurfaceTextureListener(hVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f56886c = frameLayout;
        frameLayout.addView(this.f56884b, new FrameLayout.LayoutParams(-1, -1, 17));
        addView(this.f56886c, new RelativeLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.f56891f = frameLayout2;
        frameLayout2.setBackgroundColor(0);
        addView(this.f56891f, new ViewGroup.LayoutParams(-1, -1));
        i7.a aVar = new i7.a(getContext());
        this.f56893g = aVar;
        aVar.setBackgroundColor(0);
        addView(this.f56893g, new ViewGroup.LayoutParams(-1, -1));
    }

    static class B implements Parcelable {
        public static final Parcelable.Creator<B> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f56918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f56919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f56920c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f56921e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f56922f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f56923g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f56924h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f56925i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f56926j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f56927k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f56928l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f56929m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f56930n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f56931o;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public B createFromParcel(Parcel parcel) {
                return new B(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public B[] newArray(int i10) {
                return new B[i10];
            }
        }

        B() {
            this.f56918a = null;
            this.f56919b = 5.0f;
            this.f56920c = 0;
            this.f56921e = 0;
            this.f56922f = true;
            this.f56923g = false;
            this.f56924h = false;
            this.f56925i = false;
            this.f56926j = false;
            this.f56927k = false;
            this.f56928l = false;
            this.f56929m = false;
            this.f56930n = true;
            this.f56931o = false;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f56918a);
            parcel.writeFloat(this.f56919b);
            parcel.writeInt(this.f56920c);
            parcel.writeInt(this.f56921e);
            parcel.writeByte(this.f56922f ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f56923g ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f56924h ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f56925i ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f56926j ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f56927k ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f56928l ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f56929m ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f56930n ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f56931o ? (byte) 1 : (byte) 0);
        }

        B(Parcel parcel) {
            this.f56918a = null;
            this.f56919b = 5.0f;
            this.f56920c = 0;
            this.f56921e = 0;
            this.f56922f = true;
            this.f56923g = false;
            this.f56924h = false;
            this.f56925i = false;
            this.f56926j = false;
            this.f56927k = false;
            this.f56928l = false;
            this.f56929m = false;
            this.f56930n = true;
            this.f56931o = false;
            this.f56918a = parcel.readString();
            this.f56919b = parcel.readFloat();
            this.f56920c = parcel.readInt();
            this.f56921e = parcel.readInt();
            this.f56922f = parcel.readByte() != 0;
            this.f56923g = parcel.readByte() != 0;
            this.f56924h = parcel.readByte() != 0;
            this.f56925i = parcel.readByte() != 0;
            this.f56926j = parcel.readByte() != 0;
            this.f56927k = parcel.readByte() != 0;
            this.f56928l = parcel.readByte() != 0;
            this.f56929m = parcel.readByte() != 0;
            this.f56930n = parcel.readByte() != 0;
            this.f56931o = parcel.readByte() != 0;
        }
    }
}
