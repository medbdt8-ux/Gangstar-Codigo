package io.odeeo.sdk;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.VisibleForTesting;
import androidx.webkit.ProxyConfig;
import com.facebook.internal.AnalyticsEvents;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import io.odeeo.internal.l2.c;
import io.odeeo.sdk.advertisement.data.AdInfo;
import java.net.URI;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class v extends FrameLayout {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public static final a f76907u = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.l2.l f76908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.l2.k f76909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final v f76910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.s f76911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f76912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f76913f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f76914g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f76915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public b f76916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f76917j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f76918k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f76919l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f76920m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public FrameLayout.LayoutParams f76921n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public c f76922o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public io.odeeo.internal.l2.g f76923p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f76924q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f76925r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f76926s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public AdInfo f76927t;

    public static final class a {

        /* JADX INFO: renamed from: io.odeeo.sdk.v$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C1061a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f76928a;

            static {
                int[] iArr = new int[io.odeeo.internal.v1.b.values().length];
                iArr[io.odeeo.internal.v1.b.AudioIconAd.ordinal()] = 1;
                iArr[io.odeeo.internal.v1.b.RewardedAudioIconAd.ordinal()] = 2;
                iArr[io.odeeo.internal.v1.b.AudioBannerAd.ordinal()] = 3;
                iArr[io.odeeo.internal.v1.b.RewardedAudioBannerAd.ordinal()] = 4;
                f76928a = iArr;
            }
        }

        public a() {
        }

        @NotNull
        public final String debugErrorToStr(int i10) {
            if (i10 == 0) {
                return "No error";
            }
            if (i10 == 8001) {
                return "Unknown host";
            }
            if (i10 == 8006) {
                return "Load called after released";
            }
            if (i10 == 8054) {
                return "Network not available";
            }
            if (i10 == 8003) {
                return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
            }
            if (i10 == 8004) {
                return "No ad inventory";
            }
            switch (i10) {
                case AdUnit.ERROR_STOPPED_MANUALLY /* 8010 */:
                    return "No ads";
                case AdUnit.ERROR_PAUSE_EXPIRED /* 8011 */:
                    return "No ad with right size";
                case AdUnit.ERROR_STOPPED_CLOSEBTN /* 8012 */:
                    return "Ad size not set";
                case 8013:
                    return AndroidInitializeBoldSDK.MSG_TIMEOUT;
                default:
                    return "Unknown error";
            }
        }

        public final int getLineBarHeight$odeeoSdk_release(@NotNull io.odeeo.internal.v1.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "<this>");
            int i10 = C1061a.f76928a[bVar.ordinal()];
            if (i10 == 1 || i10 == 2) {
                return 48;
            }
            if (i10 == 3 || i10 == 4) {
                return 33;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final int getLineBarLinesNumber$odeeoSdk_release(@NotNull io.odeeo.internal.v1.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "<this>");
            int i10 = C1061a.f76928a[bVar.ordinal()];
            if (i10 == 1 || i10 == 2) {
                return 3;
            }
            if (i10 == 3 || i10 == 4) {
                return 7;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final int getLineBarWidth$odeeoSdk_release(@NotNull io.odeeo.internal.v1.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "<this>");
            int i10 = C1061a.f76928a[bVar.ordinal()];
            if (i10 == 1 || i10 == 2) {
                return 48;
            }
            if (i10 == 3 || i10 == 4) {
                return 88;
            }
            throw new NoWhenBranchMatchedException();
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public interface b {
        void onViewCleared(@NotNull v vVar);

        void onViewClicked(@NotNull v vVar);

        void onViewError(@NotNull v vVar, int i10);

        void onViewLoaded(@NotNull v vVar);
    }

    public class c extends WebViewClient implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public String f76929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public AtomicBoolean f76930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f76931c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f76932d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ v f76933e;

        @SuppressLint({"ClickableViewAccessibility"})
        public c(v this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f76933e = this$0;
            this.f76930b = new AtomicBoolean(false);
            io.odeeo.internal.l2.l webView$odeeoSdk_release = this$0.getWebView$odeeoSdk_release();
            if (webView$odeeoSdk_release == null) {
                return;
            }
            webView$odeeoSdk_release.setOnTouchListener(this);
        }

        public final void SetClickURL(@Nullable String str) {
            this.f76929a = str;
        }

        public final int a(int i10) {
            if (i10 != -8) {
                return i10 != -2 ? -1 : 8001;
            }
            return -8;
        }

        public final void clearAd() {
            loadAd(AndroidWebViewClient.BLANK_PAGE);
        }

        @NotNull
        public final AtomicBoolean getMWebViewClicked$odeeoSdk_release() {
            return this.f76930b;
        }

        public final boolean isMovedTooFar$odeeoSdk_release(float f10, float f11) {
            return Math.abs(f10 - f11) > 5.0f;
        }

        public final void loadAd(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            if (this.f76933e.getWebView$odeeoSdk_release() == null) {
                this.f76933e.a(AdUnit.ERROR_LOAD_AFTER_RELEASE);
                return;
            }
            this.f76930b.set(false);
            io.odeeo.internal.k2.r rVar = io.odeeo.internal.k2.r.f72921a;
            String str = "<html><head><meta name='viewport' content='width=" + rVar.densityPixelsToPixels(this.f76933e.f76915h, this.f76933e.getAdWidth()) + ", height=" + rVar.densityPixelsToPixels(this.f76933e.f76915h, this.f76933e.getAdHeight()) + "'/></head><body style=\"margin: 0px;\"><img id=\"resizeImage\" src=\"" + url + "\" height=100% width=100% border=0px alt=\"\" align=\"center\" /></body></html>";
            io.odeeo.internal.l2.l webView$odeeoSdk_release = this.f76933e.getWebView$odeeoSdk_release();
            Intrinsics.checkNotNull(webView$odeeoSdk_release);
            webView$odeeoSdk_release.loadData(str, "text/html; charset=UTF-8", null);
        }

        public final void loadHTML(@NotNull String html) {
            Intrinsics.checkNotNullParameter(html, "html");
            if (this.f76933e.getWebView$odeeoSdk_release() == null) {
                this.f76933e.a(AdUnit.ERROR_LOAD_AFTER_RELEASE);
                return;
            }
            io.odeeo.internal.w1.b.f76269a.d("Loading ad html ");
            this.f76930b.set(false);
            io.odeeo.internal.l2.l webView$odeeoSdk_release = this.f76933e.getWebView$odeeoSdk_release();
            Intrinsics.checkNotNull(webView$odeeoSdk_release);
            webView$odeeoSdk_release.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null);
        }

        @Override // android.webkit.WebViewClient
        public synchronized void onPageFinished(@NotNull WebView webView, @Nullable String str) {
            try {
                Intrinsics.checkNotNullParameter(webView, "webView");
                boolean z10 = true;
                boolean z11 = str == null || str.length() == 0 || Intrinsics.areEqual(str, AndroidWebViewClient.BLANK_PAGE);
                String companionHtml$odeeoSdk_release = this.f76933e.getAdInfo().getCompanionHtml$odeeoSdk_release();
                if (companionHtml$odeeoSdk_release != null && companionHtml$odeeoSdk_release.length() != 0) {
                    z10 = false;
                }
                if (z11 && z10) {
                    this.f76933e.hideWebView$odeeoSdk_release();
                    this.f76933e.b();
                } else {
                    this.f76933e.showWebView$odeeoSdk_release();
                    this.f76933e.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // android.webkit.WebViewClient
        public synchronized void onReceivedError(@NotNull WebView webView, int i10, @NotNull String description, @NotNull String failingUrl) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
            io.odeeo.internal.w1.b.f76269a.w("Ad error: " + failingUrl + " Description:" + description);
            this.f76933e.hideWebView$odeeoSdk_release();
            this.f76933e.a(a(i10));
            clearAd();
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(@NotNull View webView, @NotNull MotionEvent event) {
            String str;
            Intrinsics.checkNotNullParameter(webView, "webView");
            Intrinsics.checkNotNullParameter(event, "event");
            int action = event.getAction();
            if (action == 0) {
                this.f76930b.set(true);
                this.f76931c = event.getRawX();
                this.f76932d = event.getRawY();
            } else if (action == 1) {
                if (this.f76930b.get() && (str = this.f76929a) != null) {
                    this.f76933e.onAdClicked$odeeoSdk_release(str);
                }
                this.f76933e.performClick();
            } else if (action == 2) {
                if (isMovedTooFar$odeeoSdk_release(this.f76931c, event.getRawX())) {
                    this.f76930b.set(false);
                }
                if (isMovedTooFar$odeeoSdk_release(this.f76932d, event.getRawY())) {
                    this.f76930b.set(false);
                }
            }
            return false;
        }

        public final void setMWebViewClicked$odeeoSdk_release(@NotNull AtomicBoolean atomicBoolean) {
            Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
            this.f76930b = atomicBoolean;
        }

        @Override // android.webkit.WebViewClient
        public synchronized boolean shouldOverrideKeyEvent(@NotNull WebView view, @NotNull KeyEvent event) {
            boolean z10;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(event, "event");
            z10 = true;
            if (event.getKeyCode() == 23) {
                this.f76930b.set(true);
                z10 = false;
            }
            return z10;
        }

        @Override // android.webkit.WebViewClient
        public synchronized boolean shouldOverrideUrlLoading(@NotNull WebView webView, @NotNull String url) {
            boolean z10;
            Intrinsics.checkNotNullParameter(webView, "webView");
            Intrinsics.checkNotNullParameter(url, "url");
            if (this.f76930b.get()) {
                this.f76933e.onAdClicked$odeeoSdk_release(url);
                z10 = true;
            } else {
                z10 = false;
            }
            return z10;
        }
    }

    @TargetApi(11)
    public class d extends c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ v f76934f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(v this$0) {
            super(this$0);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f76934f = this$0;
        }

        @Override // android.webkit.WebViewClient
        @Nullable
        public synchronized WebResourceResponse shouldInterceptRequest(@NotNull WebView webView, @NotNull String url) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            Intrinsics.checkNotNullParameter(url, "url");
            if (getMWebViewClicked$odeeoSdk_release().get()) {
                this.f76934f.onAdClicked$odeeoSdk_release(url);
            }
            return null;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.OdeeoWebView$createWebViewIfNeeded$2", f = "OdeeoWebView.kt", i = {}, l = {323}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76935a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f76937c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ oc.a f76938d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, oc.a aVar, jc.c<? super e> cVar) {
            super(2, cVar);
            this.f76937c = str;
            this.f76938d = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return v.this.new e(this.f76937c, this.f76938d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f76935a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                v vVar = v.this;
                String str = this.f76937c;
                this.f76935a = 1;
                obj = vVar.loadImage$odeeoSdk_release(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Drawable drawable = (Drawable) obj;
            if (drawable != null) {
                v vVar2 = v.this;
                oc.a aVar = this.f76938d;
                io.odeeo.internal.l2.k imageView$odeeoSdk_release = vVar2.getImageView$odeeoSdk_release();
                if (imageView$odeeoSdk_release != null) {
                    imageView$odeeoSdk_release.setImageDrawable(drawable);
                }
                io.odeeo.internal.l2.k imageView$odeeoSdk_release2 = vVar2.getImageView$odeeoSdk_release();
                if (imageView$odeeoSdk_release2 != null) {
                    imageView$odeeoSdk_release2.setVisibility(0);
                }
                aVar.invoke();
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((e) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public static final class f extends d {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ oc.a f76940h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(oc.a aVar) {
            super(v.this);
            this.f76940h = aVar;
        }

        @Override // io.odeeo.sdk.v.c, android.webkit.WebViewClient
        public void onPageFinished(@NotNull WebView webView, @Nullable String str) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            super.onPageFinished(webView, str);
            this.f76940h.invoke();
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.OdeeoWebView$loadImage$2", f = "OdeeoWebView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f76942b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, jc.c<? super g> cVar) {
            super(2, cVar);
            this.f76942b = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new g(this.f76942b, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f76941a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.f76942b;
            if (str == null || str.length() == 0) {
                return null;
            }
            return io.odeeo.internal.k2.z.f72933a.loadImage$odeeoSdk_release(URI.create(this.f76942b).toURL());
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super Drawable> cVar) {
            return ((g) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v(@NotNull Context context) {
        this(context, null, 0, null, null, 30, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void a(v this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        io.odeeo.internal.l2.k kVar = this$0.f76909b;
        Drawable drawable = kVar == null ? null : kVar.getDrawable();
        pl.droidsonroids.gif.a aVar = drawable instanceof pl.droidsonroids.gif.a ? (pl.droidsonroids.gif.a) drawable : null;
        if (aVar != null) {
            aVar.pause();
        }
        io.odeeo.internal.l2.l lVar = this$0.f76908a;
        if (lVar != null) {
            lVar.onPause();
        }
        this$0.f76923p.pause$odeeoSdk_release();
    }

    public static final void b(v this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        io.odeeo.internal.l2.k kVar = this$0.f76909b;
        Drawable drawable = kVar == null ? null : kVar.getDrawable();
        pl.droidsonroids.gif.a aVar = drawable instanceof pl.droidsonroids.gif.a ? (pl.droidsonroids.gif.a) drawable : null;
        if (aVar != null) {
            aVar.start();
        }
        io.odeeo.internal.l2.l lVar = this$0.f76908a;
        if (lVar != null) {
            lVar.onResume();
        }
        this$0.f76923p.resume$odeeoSdk_release();
    }

    public static final void c(v this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CoroutineScopeKt.cancel$default(this$0.f76911d, null, 1, null);
        this$0.f76918k = true;
        io.odeeo.internal.l2.l lVar = this$0.f76908a;
        if (lVar != null) {
            this$0.removeView(lVar);
            lVar.destroy();
            this$0.setWebView$odeeoSdk_release(null);
        }
        View view = this$0.f76909b;
        if (view == null) {
            return;
        }
        this$0.removeView(view);
        this$0.setImageView$odeeoSdk_release(null);
    }

    public static /* synthetic */ boolean isHtmlAd$odeeoSdk_release$default(v vVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = vVar.f76927t.getCompanionHtml$odeeoSdk_release();
        }
        return vVar.isHtmlAd$odeeoSdk_release(str);
    }

    public static /* synthetic */ void setAdSize$default(v vVar, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i12 = 0;
        }
        vVar.setAdSize(i10, i11, i12);
    }

    public static /* synthetic */ void showAd$odeeoSdk_release$default(v vVar, AdInfo adInfo, int i10, int i11, io.odeeo.internal.v1.b bVar, int i12, oc.a aVar, int i13, Object obj) {
        if ((i13 & 16) != 0) {
            i12 = 0;
        }
        vVar.showAd$odeeoSdk_release(adInfo, i10, i11, bVar, i12, aVar);
    }

    public final void blockAdClicks$odeeoSdk_release() {
        this.f76914g = true;
    }

    public final void clearAd() {
        io.odeeo.internal.w1.b.f76269a.i("clearAd");
        if (this.f76918k) {
            return;
        }
        hideWebView$odeeoSdk_release();
        this.f76917j = 0;
        a();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    @VisibleForTesting(otherwise = 2)
    public final void createWebViewIfNeeded$odeeoSdk_release(@Nullable String str, @NotNull io.odeeo.internal.v1.b placementType, @NotNull oc.a onPageLoaded) {
        String companionHtml$odeeoSdk_release;
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        Intrinsics.checkNotNullParameter(onPageLoaded, "onPageLoaded");
        boolean z10 = str == null && ((companionHtml$odeeoSdk_release = this.f76927t.getCompanionHtml$odeeoSdk_release()) == null || companionHtml$odeeoSdk_release.length() == 0);
        if (z10 || !(str == null || isVideoByExtension(str))) {
            if (this.f76909b == null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                io.odeeo.internal.l2.k kVar = new io.odeeo.internal.l2.k(context);
                this.f76909b = kVar;
                Intrinsics.checkNotNull(kVar);
                kVar.setFocusable(false);
                io.odeeo.internal.l2.k kVar2 = this.f76909b;
                Intrinsics.checkNotNull(kVar2);
                kVar2.setVisibility(8);
                io.odeeo.internal.l2.k kVar3 = this.f76909b;
                Intrinsics.checkNotNull(kVar3);
                kVar3.setScaleType(ImageView.ScaleType.FIT_XY);
                io.odeeo.internal.l2.k kVar4 = this.f76909b;
                Intrinsics.checkNotNull(kVar4);
                kVar4.setOnClickListener(new View.OnClickListener() { // from class: io.odeeo.sdk.t0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        v.a(this.f76878a, view);
                    }
                });
                addView(this.f76909b, this.f76921n);
            }
            if (z10) {
                io.odeeo.internal.l2.k kVar5 = this.f76909b;
                Intrinsics.checkNotNull(kVar5);
                kVar5.setImageDrawable(getGradient$odeeoSdk_release());
                io.odeeo.internal.l2.k kVar6 = this.f76909b;
                Intrinsics.checkNotNull(kVar6);
                kVar6.setVisibility(0);
                this.f76923p.setVisibility(0);
                onPageLoaded.invoke();
            } else {
                BuildersKt__Builders_commonKt.launch$default(this.f76911d, null, null, new e(str, onPageLoaded, null), 3, null);
                this.f76923p.setVisibility(8);
            }
        } else {
            if (this.f76908a == null) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                io.odeeo.internal.l2.l lVar = new io.odeeo.internal.l2.l(context2);
                this.f76908a = lVar;
                Intrinsics.checkNotNull(lVar);
                lVar.setFocusable(false);
                io.odeeo.internal.l2.l lVar2 = this.f76908a;
                Intrinsics.checkNotNull(lVar2);
                lVar2.setHorizontalScrollBarEnabled(false);
                io.odeeo.internal.l2.l lVar3 = this.f76908a;
                Intrinsics.checkNotNull(lVar3);
                lVar3.setOverScrollMode(2);
                io.odeeo.internal.l2.l lVar4 = this.f76908a;
                Intrinsics.checkNotNull(lVar4);
                lVar4.setScrollBarStyle(33554432);
                io.odeeo.internal.l2.l lVar5 = this.f76908a;
                Intrinsics.checkNotNull(lVar5);
                lVar5.setVerticalScrollBarEnabled(false);
                io.odeeo.internal.l2.l lVar6 = this.f76908a;
                Intrinsics.checkNotNull(lVar6);
                lVar6.setVisibility(8);
                io.odeeo.internal.l2.l lVar7 = this.f76908a;
                Intrinsics.checkNotNull(lVar7);
                lVar7.getSettings().setUseWideViewPort(true);
                io.odeeo.internal.l2.l lVar8 = this.f76908a;
                Intrinsics.checkNotNull(lVar8);
                lVar8.getSettings().setLoadWithOverviewMode(true);
                io.odeeo.internal.l2.l lVar9 = this.f76908a;
                Intrinsics.checkNotNull(lVar9);
                lVar9.setLayerType(1, null);
                this.f76922o = new f(onPageLoaded);
                io.odeeo.internal.l2.l lVar10 = this.f76908a;
                Intrinsics.checkNotNull(lVar10);
                c cVar = this.f76922o;
                if (cVar == null) {
                    throw new NullPointerException("null cannot be cast to non-null type io.odeeo.sdk.OdeeoWebView.WebClient");
                }
                lVar10.setWebViewClient(cVar);
                io.odeeo.internal.l2.l lVar11 = this.f76908a;
                Intrinsics.checkNotNull(lVar11);
                WebSettings settings = lVar11.getSettings();
                Intrinsics.checkNotNullExpressionValue(settings, "webView!!.settings");
                settings.setJavaScriptEnabled(true);
                settings.setSupportZoom(false);
                settings.setDisplayZoomControls(false);
                addView(this.f76908a, this.f76921n);
            }
            io.odeeo.internal.l2.l lVar12 = this.f76908a;
            Intrinsics.checkNotNull(lVar12);
            lVar12.setVisibility(0);
            this.f76923p.setVisibility(8);
        }
        this.f76923p.setColor(this.f76924q);
        a aVar = f76907u;
        int lineBarWidth$odeeoSdk_release = aVar.getLineBarWidth$odeeoSdk_release(placementType);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        int iDpToPx = io.odeeo.internal.k2.s.dpToPx(lineBarWidth$odeeoSdk_release, context3);
        int lineBarHeight$odeeoSdk_release = aVar.getLineBarHeight$odeeoSdk_release(placementType);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        addView(this.f76923p, new FrameLayout.LayoutParams(iDpToPx, io.odeeo.internal.k2.s.dpToPx(lineBarHeight$odeeoSdk_release, context4), 17));
    }

    public final int getAdHeight() {
        return this.f76920m;
    }

    @NotNull
    public final AdInfo getAdInfo() {
        return this.f76927t;
    }

    public final int getAdWidth() {
        return this.f76919l;
    }

    @NotNull
    public final io.odeeo.internal.l2.g getAudioOnlyVisualizer$odeeoSdk_release() {
        return this.f76923p;
    }

    @NotNull
    public final GradientDrawable getGradient$odeeoSdk_release() {
        return new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{this.f76925r, this.f76926s});
    }

    @Nullable
    public final io.odeeo.internal.l2.k getImageView$odeeoSdk_release() {
        return this.f76909b;
    }

    @Nullable
    public final b getListener() {
        return this.f76916i;
    }

    @Nullable
    public final io.odeeo.internal.l2.l getWebView$odeeoSdk_release() {
        return this.f76908a;
    }

    public final void hideWebView$odeeoSdk_release() {
        io.odeeo.internal.l2.l lVar = this.f76908a;
        if (lVar != null) {
            lVar.setVisibility(8);
        }
        io.odeeo.internal.l2.k kVar = this.f76909b;
        if (kVar == null) {
            return;
        }
        kVar.setVisibility(8);
    }

    public final boolean isAdHasCompanionUrl$odeeoSdk_release() {
        String companionUrl$odeeoSdk_release = this.f76927t.getCompanionUrl$odeeoSdk_release();
        return !(companionUrl$odeeoSdk_release == null || companionUrl$odeeoSdk_release.length() == 0);
    }

    public final boolean isAdLoaded() {
        io.odeeo.internal.l2.k kVar;
        io.odeeo.internal.l2.l lVar = this.f76908a;
        return (lVar != null && lVar.getVisibility() == 0) || ((kVar = this.f76909b) != null && kVar.getVisibility() == 0);
    }

    public final boolean isHtmlAd$odeeoSdk_release(@Nullable String str) {
        if (str == null) {
            return false;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase != null && kotlin.text.j.contains$default((CharSequence) lowerCase, (CharSequence) "<html", false, 2, (Object) null);
    }

    public final boolean isVideoByExtension(@Nullable String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        List listListOf = kotlin.collections.b0.listOf((Object[]) new String[]{".mp4", ".webm", ".apng", ".swf", ".flv", ".mov", ".avi", ".wmv", ".mkv", ".webp"});
        String strA = a(str);
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            return false;
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            if (kotlin.text.j.endsWith(strA, (String) it.next(), true)) {
                return true;
            }
        }
        return false;
    }

    public final void launchBrowser$odeeoSdk_release(@NotNull String externalUrl) {
        Intrinsics.checkNotNullParameter(externalUrl, "externalUrl");
        if (externalUrl.length() == 0) {
            return;
        }
        io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("Launching external ad: ", externalUrl));
        try {
            Uri uri = Uri.parse(externalUrl);
            boolean z10 = (uri.getScheme() == null || Intrinsics.areEqual(uri.getScheme(), ProxyConfig.MATCH_HTTP) || Intrinsics.areEqual(uri.getScheme(), "https")) ? false : true;
            String scheme = uri.getScheme();
            if (scheme == null || scheme.length() == 0) {
                uri = Uri.parse(Intrinsics.stringPlus("http://", externalUrl));
            }
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            if (!z10) {
                intent.setFlags(268468224);
            }
            getContext().startActivity(intent);
        } catch (ActivityNotFoundException e10) {
            io.odeeo.internal.w1.b.f76269a.w(Intrinsics.stringPlus("ClickThroughURL Issue: ", e10.getMessage()));
        }
    }

    @Nullable
    public final Object loadImage$odeeoSdk_release(@Nullable String str, @NotNull jc.c<? super Drawable> cVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new g(str, null), cVar);
    }

    public final synchronized void onAdClicked$odeeoSdk_release(@NotNull String externalUrl) {
        Intrinsics.checkNotNullParameter(externalUrl, "externalUrl");
        io.odeeo.internal.w1.b bVar = io.odeeo.internal.w1.b.f76269a;
        bVar.d(Intrinsics.stringPlus("onAdClicked externalUrl: ", externalUrl));
        if (SystemClock.elapsedRealtime() - this.f76912e >= this.f76913f && !this.f76914g) {
            b bVar2 = this.f76916i;
            if (bVar2 != null) {
                bVar2.onViewClicked(this.f76910c);
            }
            launchBrowser$odeeoSdk_release(externalUrl);
            return;
        }
        bVar.d("onAdClicked: Click blocked");
    }

    public final void onPause() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.odeeo.sdk.u0
            @Override // java.lang.Runnable
            public final void run() {
                v.a(this.f76906a);
            }
        });
    }

    public final void onResume() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.odeeo.sdk.s0
            @Override // java.lang.Runnable
            public final void run() {
                v.b(this.f76876a);
            }
        });
    }

    public final void release() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.odeeo.sdk.r0
            @Override // java.lang.Runnable
            public final void run() {
                v.c(this.f76873a);
            }
        });
    }

    public final void setAdInfo(@NotNull AdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "<set-?>");
        this.f76927t = adInfo;
    }

    public final void setAdSize(int i10, int i11, int i12) {
        if (this.f76919l == i10 && this.f76920m == i11) {
            return;
        }
        this.f76919l = i10;
        this.f76920m = i11;
        this.f76921n = new FrameLayout.LayoutParams(-1, -1, 17);
        int iDensityPixelsToPixels = io.odeeo.internal.k2.r.f72921a.densityPixelsToPixels(this.f76915h, i12);
        setPadding(iDensityPixelsToPixels, iDensityPixelsToPixels, iDensityPixelsToPixels, iDensityPixelsToPixels);
    }

    public final void setAudioOnlyVisualizer$odeeoSdk_release(@NotNull io.odeeo.internal.l2.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<set-?>");
        this.f76923p = gVar;
    }

    public final void setAudioOnlyVisualizerColor(int i10) {
        this.f76924q = i10;
    }

    public final void setGradientBackgroundColor(int i10, int i11) {
        this.f76925r = i10;
        this.f76926s = i11;
    }

    public final void setImageView$odeeoSdk_release(@Nullable io.odeeo.internal.l2.k kVar) {
        this.f76909b = kVar;
    }

    public final void setListener(@Nullable b bVar) {
        this.f76916i = bVar;
    }

    public final void setPositionChangeTimestamp() {
        this.f76912e = SystemClock.elapsedRealtime();
    }

    public final void setWebView$odeeoSdk_release(@Nullable io.odeeo.internal.l2.l lVar) {
        this.f76908a = lVar;
    }

    public final void setWebViewCornerRadius(int i10) {
        io.odeeo.internal.l2.l lVar = this.f76908a;
        if (lVar != null) {
            lVar.setRadius(i10);
        }
        io.odeeo.internal.l2.k kVar = this.f76909b;
        if (kVar == null) {
            return;
        }
        kVar.setRadius(i10);
    }

    public final void showAd$odeeoSdk_release(@NotNull AdInfo ad2, int i10, int i11, @NotNull io.odeeo.internal.v1.b placementType, int i12, @NotNull oc.a onPageLoaded) {
        String onClickTroughEvent$odeeoSdk_release;
        c cVar;
        Intrinsics.checkNotNullParameter(ad2, "ad");
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        Intrinsics.checkNotNullParameter(onPageLoaded, "onPageLoaded");
        io.odeeo.internal.k2.t.f72922a.checkNotNull(ad2);
        this.f76927t = ad2;
        setAdSize(i10, i11, i12);
        String companionUrl$odeeoSdk_release = this.f76927t.getCompanionUrl$odeeoSdk_release();
        if (companionUrl$odeeoSdk_release == null || companionUrl$odeeoSdk_release.length() == 0) {
            a(this.f76927t.getCompanionHtml$odeeoSdk_release(), placementType, onPageLoaded);
        } else {
            b(companionUrl$odeeoSdk_release, placementType, onPageLoaded);
        }
        io.odeeo.internal.l2.l lVar = this.f76908a;
        if (lVar != null) {
            Intrinsics.checkNotNull(lVar);
            lVar.setLayoutParams(this.f76921n);
            if (companionUrl$odeeoSdk_release == null || (onClickTroughEvent$odeeoSdk_release = this.f76927t.getOnClickTroughEvent$odeeoSdk_release()) == null || onClickTroughEvent$odeeoSdk_release.length() == 0 || (cVar = this.f76922o) == null) {
                return;
            }
            cVar.SetClickURL(onClickTroughEvent$odeeoSdk_release);
        }
    }

    public final void showWebView$odeeoSdk_release() {
        io.odeeo.internal.l2.l lVar = this.f76908a;
        if (lVar != null) {
            lVar.setVisibility(0);
        }
        io.odeeo.internal.l2.k kVar = this.f76909b;
        if (kVar == null) {
            return;
        }
        kVar.setVisibility(0);
    }

    public final void timerTick() {
        if (this.f76923p.getVisibility() == 0) {
            this.f76923p.invalidate();
        }
    }

    public final void unblockAdClicks$odeeoSdk_release() {
        this.f76914g = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, null, null, 28, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, null, null, 24, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, @Nullable io.odeeo.internal.l2.l lVar) {
        this(context, attributeSet, i10, lVar, null, 16, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ v(Context context, AttributeSet attributeSet, int i10, io.odeeo.internal.l2.l lVar, io.odeeo.internal.l2.k kVar, int i11, kotlin.jvm.internal.l lVar2) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? null : lVar, (i11 & 16) != 0 ? null : kVar);
    }

    public final void a(int i10) {
        a();
        if (this.f76917j != 0 || i10 == 0) {
            return;
        }
        String strStringPlus = Intrinsics.stringPlus("Error: ", f76907u.debugErrorToStr(i10));
        if (i10 == 8011) {
            strStringPlus = Intrinsics.stringPlus(strStringPlus + " (" + this.f76919l + 'x' + this.f76920m, ")");
        }
        io.odeeo.internal.w1.b.f76269a.w(strStringPlus);
        this.f76917j = i10;
        b bVar = this.f76916i;
        if (bVar != null) {
            Intrinsics.checkNotNull(bVar);
            bVar.onViewError(this, i10);
        }
    }

    public final void b() {
        b bVar;
        if (this.f76917j != 0 || (bVar = this.f76916i) == null) {
            return;
        }
        bVar.onViewCleared(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, @Nullable io.odeeo.internal.l2.l lVar, @Nullable io.odeeo.internal.l2.k kVar) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76908a = lVar;
        this.f76909b = kVar;
        this.f76910c = this;
        this.f76911d = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release()));
        this.f76913f = 1000L;
        this.f76915h = io.odeeo.internal.k2.r.f72921a.getDeviceDensityPixelScale(context);
        this.f76923p = new io.odeeo.internal.l2.g(context);
        this.f76924q = -1;
        c.b bVar = io.odeeo.internal.l2.c.f73155p;
        this.f76925r = bVar.getCOLOR_DEFAULT_FROM$odeeoSdk_release();
        this.f76926s = bVar.getCOLOR_DEFAULT_TO$odeeoSdk_release();
        this.f76927t = new AdInfo(null, 1, null);
    }

    public final void b(String str, io.odeeo.internal.v1.b bVar, oc.a aVar) {
        createWebViewIfNeeded$odeeoSdk_release(str, bVar, aVar);
        c cVar = this.f76922o;
        if (cVar == null) {
            return;
        }
        cVar.loadAd(str);
    }

    public final void c() {
        b bVar;
        if (this.f76917j != 0 || (bVar = this.f76916i) == null) {
            return;
        }
        bVar.onViewLoaded(this);
    }

    public final void a() {
        c cVar = this.f76922o;
        if (cVar == null) {
            b();
        } else {
            cVar.clearAd();
        }
    }

    public final void a(String str, io.odeeo.internal.v1.b bVar, oc.a aVar) {
        io.odeeo.internal.w1.b.f76269a.d("loadHTML html: " + ((Object) str) + " placementType: " + bVar);
        createWebViewIfNeeded$odeeoSdk_release(null, bVar, aVar);
        c cVar = this.f76922o;
        if (cVar == null || str == null) {
            return;
        }
        cVar.loadHTML(str);
    }

    public static final void a(v this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String onClickTroughEvent$odeeoSdk_release = this$0.f76927t.getOnClickTroughEvent$odeeoSdk_release();
        if (onClickTroughEvent$odeeoSdk_release == null) {
            return;
        }
        this$0.onAdClicked$odeeoSdk_release(onClickTroughEvent$odeeoSdk_release);
    }

    public final String a(String str) {
        return kotlin.text.j.substringBefore$default(str, "?", (String) null, 2, (Object) null);
    }
}
