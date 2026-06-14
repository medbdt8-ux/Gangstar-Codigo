package com.vungle.ads.internal.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import androidx.annotation.VisibleForTesting;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.presenter.WebViewManager;
import com.vungle.ads.internal.ui.view.MRAIDAdWidget;
import com.vungle.ads.internal.util.Logger;
import com.vungle.ads.internal.util.n;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MRAIDAdWidget extends RelativeLayout {

    @NotNull
    public static final b Companion = new b(null);

    @NotNull
    private static final String TAG = "MRAIDAdWidget";

    @Nullable
    private a closeDelegate;

    @Nullable
    private final String eventId;

    @Nullable
    private d onViewTouchListener;

    @Nullable
    private e orientationDelegate;

    @Nullable
    private WebView webView;

    public interface a {
        void close();
    }

    public static final class b {
        public /* synthetic */ b(l lVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c implements Runnable {
        private final boolean isMaliBuggy;

        @NotNull
        private final MRAIDAdWidget widget;

        public c(@NotNull MRAIDAdWidget widget, boolean z10) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            this.widget = widget;
            this.isMaliBuggy = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: run$lambda-0, reason: not valid java name */
        public static final void m7935run$lambda0(c this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.run();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: run$lambda-10, reason: not valid java name */
        public static final void m7936run$lambda10(WebView wv, c this$0) {
            Intrinsics.checkNotNullParameter(wv, "$wv");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            try {
                wv.destroy();
                String eventId = this$0.widget.getEventId();
                if (eventId != null) {
                    WebViewManager.INSTANCE.destroyWebView(eventId);
                }
                this$0.widget.webView = null;
            } catch (Throwable th) {
                Logger.Companion.e(MRAIDAdWidget.TAG, "Destroy webview " + th.getMessage());
            }
        }

        public final boolean isMaliBuggy() {
            return this.isMaliBuggy;
        }

        @Override // java.lang.Runnable
        public void run() {
            final WebView webView = this.widget.webView;
            if (webView == null) {
                return;
            }
            if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.vungle.ads.internal.ui.view.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        MRAIDAdWidget.c.m7935run$lambda0(this.f54186a);
                    }
                });
                return;
            }
            try {
                try {
                    Result.a aVar = Result.f77513a;
                    webView.onPause();
                    Result.m8231constructorimpl(m.f77947a);
                } catch (Throwable th) {
                    Result.a aVar2 = Result.f77513a;
                    Result.m8231constructorimpl(ResultKt.createFailure(th));
                }
                try {
                    webView.stopLoading();
                    Result.m8231constructorimpl(m.f77947a);
                } catch (Throwable th2) {
                    Result.a aVar3 = Result.f77513a;
                    Result.m8231constructorimpl(ResultKt.createFailure(th2));
                }
                try {
                    webView.setWebChromeClient(null);
                    Result.m8231constructorimpl(m.f77947a);
                } catch (Throwable th3) {
                    Result.a aVar4 = Result.f77513a;
                    Result.m8231constructorimpl(ResultKt.createFailure(th3));
                }
                try {
                    webView.setWebViewClient(new WebViewClient());
                    Result.m8231constructorimpl(m.f77947a);
                } catch (Throwable th4) {
                    Result.a aVar5 = Result.f77513a;
                    Result.m8231constructorimpl(ResultKt.createFailure(th4));
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    try {
                        webView.setWebViewRenderProcessClient(null);
                        Result.m8231constructorimpl(m.f77947a);
                    } catch (Throwable th5) {
                        Result.a aVar6 = Result.f77513a;
                        Result.m8231constructorimpl(ResultKt.createFailure(th5));
                    }
                }
                webView.setVisibility(8);
                if (this.isMaliBuggy) {
                    webView.setLayerType(1, null);
                }
                try {
                    webView.loadUrl(AndroidWebViewClient.BLANK_PAGE);
                    Result.m8231constructorimpl(m.f77947a);
                } catch (Throwable th6) {
                    Result.a aVar7 = Result.f77513a;
                    Result.m8231constructorimpl(ResultKt.createFailure(th6));
                }
                try {
                    webView.clearHistory();
                    Result.m8231constructorimpl(m.f77947a);
                } catch (Throwable th7) {
                    Result.a aVar8 = Result.f77513a;
                    Result.m8231constructorimpl(ResultKt.createFailure(th7));
                }
                try {
                    webView.removeAllViews();
                    Result.m8231constructorimpl(m.f77947a);
                } catch (Throwable th8) {
                    Result.a aVar9 = Result.f77513a;
                    Result.m8231constructorimpl(ResultKt.createFailure(th8));
                }
                new com.vungle.ads.internal.util.c().schedule(new Runnable() { // from class: com.vungle.ads.internal.ui.view.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        MRAIDAdWidget.c.m7936run$lambda10(webView, this);
                    }
                }, this.isMaliBuggy ? 300L : 100L);
            } catch (Throwable th9) {
                Logger.Companion.e(MRAIDAdWidget.TAG, "Destroy webview: " + th9.getMessage());
            }
        }
    }

    public interface d {
        boolean onTouch(@Nullable MotionEvent motionEvent);
    }

    public interface e {
        void setOrientation(int i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MRAIDAdWidget(@NotNull Context context) throws InstantiationException {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void bindListeners() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.vungle.ads.internal.ui.view.a
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return MRAIDAdWidget.m7934bindListeners$lambda0(this.f54185a, view, motionEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bindListeners$lambda-0, reason: not valid java name */
    public static final boolean m7934bindListeners$lambda0(MRAIDAdWidget this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        d dVar = this$0.onViewTouchListener;
        if (dVar != null) {
            return dVar.onTouch(motionEvent);
        }
        return false;
    }

    public static /* synthetic */ void destroyWebView$default(MRAIDAdWidget mRAIDAdWidget, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        mRAIDAdWidget.destroyWebView(j10, z10);
    }

    @VisibleForTesting
    public static /* synthetic */ void getCloseDelegate$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getOnViewTouchListener$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getOrientationDelegate$vungle_ads_release$annotations() {
    }

    private final void prepare() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.setLayerType(2, null);
            webView.setBackgroundColor(0);
            webView.setVisibility(8);
        }
    }

    public final void close() {
        a aVar = this.closeDelegate;
        if (aVar != null) {
            aVar.close();
        }
    }

    public final void destroyWebView(long j10, boolean z10) {
        try {
            Result.a aVar = Result.f77513a;
            ViewParent parent = getParent();
            m mVar = null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this);
                mVar = m.f77947a;
            }
            Result.m8231constructorimpl(mVar);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        try {
            removeAllViews();
            Result.m8231constructorimpl(m.f77947a);
        } catch (Throwable th2) {
            Result.a aVar3 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th2));
        }
        if (j10 <= 0) {
            new c(this, z10).run();
        } else {
            new com.vungle.ads.internal.util.c().schedule(new c(this, z10), j10);
        }
    }

    @Nullable
    public final a getCloseDelegate$vungle_ads_release() {
        return this.closeDelegate;
    }

    @Nullable
    public final String getEventId() {
        return this.eventId;
    }

    @Nullable
    public final d getOnViewTouchListener$vungle_ads_release() {
        return this.onViewTouchListener;
    }

    @Nullable
    public final e getOrientationDelegate$vungle_ads_release() {
        return this.orientationDelegate;
    }

    @Nullable
    public final String getUrl() {
        WebView webView = this.webView;
        if (webView != null) {
            return webView.getUrl();
        }
        return null;
    }

    public final void linkWebView(@NotNull WebViewClient vngWebViewClient, @Nullable AdPayload.WebViewSettings webViewSettings) {
        Intrinsics.checkNotNullParameter(vngWebViewClient, "vngWebViewClient");
        WebView webView = this.webView;
        if (webView != null) {
            com.vungle.ads.internal.platform.e.INSTANCE.applyWebSettings(webView, webViewSettings);
            webView.setWebViewClient(vngWebViewClient);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        ViewGroup.LayoutParams layoutParams;
        super.onAttachedToWindow();
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = -1;
            layoutParams2.width = -1;
        }
        WebView webView = this.webView;
        if (webView == null || (layoutParams = webView.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = -1;
        layoutParams.width = -1;
    }

    public final void pauseWeb() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.onPause();
        }
    }

    public final void resumeWeb() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.setVisibility(0);
        }
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.onResume();
        }
    }

    public final void setCloseDelegate(@NotNull a closeDelegate) {
        Intrinsics.checkNotNullParameter(closeDelegate, "closeDelegate");
        this.closeDelegate = closeDelegate;
    }

    public final void setCloseDelegate$vungle_ads_release(@Nullable a aVar) {
        this.closeDelegate = aVar;
    }

    public final void setOnViewTouchListener(@Nullable d dVar) {
        this.onViewTouchListener = dVar;
    }

    public final void setOnViewTouchListener$vungle_ads_release(@Nullable d dVar) {
        this.onViewTouchListener = dVar;
    }

    public final void setOrientation(int i10) {
        e eVar = this.orientationDelegate;
        if (eVar != null) {
            eVar.setOrientation(i10);
        }
    }

    public final void setOrientationDelegate(@Nullable e eVar) {
        this.orientationDelegate = eVar;
    }

    public final void setOrientationDelegate$vungle_ads_release(@Nullable e eVar) {
        this.orientationDelegate = eVar;
    }

    public final void showWebsite(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Logger.Companion.d(TAG, "loadUrl: " + url);
        WebView webView = this.webView;
        if (webView != null) {
            webView.loadUrl(url);
        }
    }

    public /* synthetic */ MRAIDAdWidget(Context context, String str, int i10, l lVar) throws InstantiationException {
        this(context, (i10 & 2) != 0 ? null : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MRAIDAdWidget(@NotNull Context context, @Nullable String str) throws InstantiationException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.eventId = str;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(layoutParams);
        WebView webView = n.INSTANCE.getWebView(context, str);
        this.webView = webView;
        if (webView != null) {
            webView.setLayoutParams(layoutParams);
        }
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.setTag("VungleWebView");
        }
        addView(this.webView, layoutParams);
        bindListeners();
        prepare();
    }
}
