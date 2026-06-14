package io.bidmachine.iab.mraid;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.ironsource.C3411b4;
import e7.q;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.util.DeviceUtilsKt;
import io.bidmachine.util.UiUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"SetJavaScriptEnabled"})
public final class MraidWebView extends WebView {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f56569j = new a(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final o f56570k = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f56571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e7.q f56572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f56573c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u f56574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f56575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f56576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f56577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f56578i;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    private final class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
            MraidWebView.this.f56571a.onTouchEvent(motionEvent);
            int action = motionEvent.getAction();
            if ((action != 0 && action != 1) || view.hasFocus()) {
                return false;
            }
            view.requestFocus();
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MraidWebView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f56571a = new v(context);
        this.f56572b = new e7.q(context, this, new q.a() { // from class: io.bidmachine.iab.mraid.p
            @Override // e7.q.a
            public final void onVisibilityChanged(boolean z10) {
                MraidWebView.g(this.f56705a, z10);
            }
        });
        this.f56573c = new l(context);
        setScrollContainer(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setScrollBarStyle(33554432);
        setFocusableInTouchMode(false);
        setOnTouchListener(new b());
        setWebChromeClient(f56570k);
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        setBackgroundColor(0);
    }

    private final void e() {
        MraidLog.d("MraidWebView", C3411b4.i.f36681t0, new Object[0]);
        try {
            onPause();
        } catch (Throwable th) {
            MraidLog.e("MraidWebView", th);
        }
        this.f56577h = true;
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(MraidWebView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateMraidScreenMetrics$bidmachine_android_sdk_bi_3_5_0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(MraidWebView this$0, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(String str) {
        MraidLog.d("MraidWebView", "evaluate js complete: %s", str);
    }

    private final void i() {
        MraidLog.d("MraidWebView", C3411b4.i.f36683u0, new Object[0]);
        try {
            onResume();
        } catch (Throwable th) {
            MraidLog.e("MraidWebView", th);
        }
        this.f56577h = false;
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(MraidWebView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateMraidScreenMetrics$bidmachine_android_sdk_bi_3_5_0();
    }

    private final void k() {
        boolean z10 = !this.f56577h && this.f56572b.isVisible();
        if (z10 != this.f56576g) {
            this.f56576g = z10;
            u uVar = this.f56574e;
            if (uVar != null) {
                uVar.onViewableChanged(z10);
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.f56575f = false;
        this.f56578i = true;
        try {
            reset();
            removeAllViews();
            this.f56572b.release();
            super.destroy();
        } catch (Throwable th) {
            MraidLog.e("MraidWebView", th);
        }
    }

    public final long getClickTimeMs() {
        return this.f56571a.getClickTimeMs();
    }

    @NotNull
    public final l getMraidScreenMetrics() {
        return this.f56573c;
    }

    @Nullable
    public final u getMraidWebViewListener() {
        return this.f56574e;
    }

    public final void injectJs(@Nullable String str) {
        if (this.f56578i) {
            MraidLog.d("MraidWebView", "can't evaluating js: WebView is destroyed", new Object[0]);
            return;
        }
        if (str == null || str.length() == 0) {
            MraidLog.d("MraidWebView", "can't evaluating js: js is empty", new Object[0]);
            return;
        }
        try {
            MraidLog.d("MraidWebView", "evaluating js: %s", str);
            evaluateJavascript(str, new ValueCallback() { // from class: io.bidmachine.iab.mraid.q
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    MraidWebView.h((String) obj);
                }
            });
        } catch (Throwable th) {
            MraidLog.e("MraidWebView", th.getMessage(), new Object[0]);
            MraidLog.d("MraidWebView", "loading url: %s", str);
            loadUrl("javascript:" + str);
        }
    }

    public final boolean isDestroyed() {
        return this.f56578i;
    }

    public final boolean isLoaded() {
        return this.f56575f;
    }

    public final boolean isPaused() {
        return this.f56577h;
    }

    public final boolean isViewable() {
        return this.f56576g;
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        MraidLog.d("MraidWebView", "onConfigurationChanged: %s", Utils.orientationToString(newConfig.orientation));
        UiUtils.onUiThread(new Runnable() { // from class: io.bidmachine.iab.mraid.s
            @Override // java.lang.Runnable
            public final void run() {
                MraidWebView.f(this.f56707a);
            }
        });
    }

    public final void onPageFinished() {
        this.f56575f = true;
        this.f56572b.start();
        updateMraidScreenMetrics$bidmachine_android_sdk_bi_3_5_0();
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        UiUtils.onUiThread(new Runnable() { // from class: io.bidmachine.iab.mraid.r
            @Override // java.lang.Runnable
            public final void run() {
                MraidWebView.j(this.f56706a);
            }
        });
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        if (i10 == 0) {
            i();
        } else {
            e();
        }
    }

    @Override // android.view.View
    protected boolean overScrollBy(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10) {
        return false;
    }

    public final void reset() {
        stopLoading();
        loadUrl("");
        e();
    }

    public final void resetClicked() {
        this.f56571a.resetClick();
    }

    public final void setMraidWebViewListener(@Nullable u uVar) {
        this.f56574e = uVar;
    }

    public final void updateMraidScreenMetrics$bidmachine_android_sdk_bi_3_5_0() {
        u uVar;
        if (!this.f56575f || this.f56578i) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext()");
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            view = this;
        }
        DisplayMetrics displayMetrics = DeviceUtilsKt.getDisplayMetrics(context);
        boolean screenSize = this.f56573c.setScreenSize(displayMetrics.widthPixels, displayMetrics.heightPixels);
        int[] iArr = new int[2];
        View viewObtainRootView = MraidUtils.obtainRootView(context, view);
        Intrinsics.checkNotNullExpressionValue(viewObtainRootView, "obtainRootView(context, container)");
        viewObtainRootView.getLocationOnScreen(iArr);
        boolean rootViewPosition = this.f56573c.setRootViewPosition(iArr[0], iArr[1], viewObtainRootView.getWidth(), viewObtainRootView.getHeight()) | screenSize;
        view.getLocationOnScreen(iArr);
        boolean defaultAdPosition = rootViewPosition | this.f56573c.setDefaultAdPosition(iArr[0], iArr[1], view.getWidth(), view.getHeight());
        getLocationOnScreen(iArr);
        if ((!defaultAdPosition && !this.f56573c.setCurrentAdPosition(iArr[0], iArr[1], getWidth(), getHeight())) || (uVar = this.f56574e) == null) {
            return;
        }
        uVar.onMraidScreenMetricsChanged(this.f56573c);
    }

    public final boolean wasClicked() {
        return this.f56571a.isClicked();
    }
}
