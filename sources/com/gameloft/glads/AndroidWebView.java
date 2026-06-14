package com.gameloft.glads;

import android.graphics.BitmapFactory;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.media3.common.C;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.vungle.ads.internal.model.AdPayload;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class AndroidWebView implements View.OnTouchListener {
    long parent;
    WebView webView = null;
    int orientation = 0;
    boolean isPresentingFullScreen = false;
    boolean isReleased = false;
    HashMap buttons = new HashMap();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f20335b;

        a(String str, String str2) {
            this.f20334a = str;
            this.f20335b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebView webView = AndroidWebView.this.webView;
            if (webView == null) {
                return;
            }
            webView.loadDataWithBaseURL(this.f20334a, this.f20335b, "text/html", "UTF-8", null);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20337a;

        b(String str) {
            this.f20337a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebView webView = AndroidWebView.this.webView;
            if (webView == null) {
                return;
            }
            webView.loadUrl(this.f20337a);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20339a;

        c(String str) {
            this.f20339a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebView webView = AndroidWebView.this.webView;
            if (webView == null) {
                return;
            }
            webView.loadUrl("javascript:" + this.f20339a);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AndroidWebView.this.CloseFullScreen();
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f20343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f20344c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f20345e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f20346f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f20347g;

        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AndroidWebView.NativeButtonClicked(AndroidWebView.this.parent, view.getId());
            }
        }

        e(int i10, byte[] bArr, int i11, int i12, int i13, int i14) {
            this.f20342a = i10;
            this.f20343b = bArr;
            this.f20344c = i11;
            this.f20345e = i12;
            this.f20346f = i13;
            this.f20347g = i14;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AndroidWebView.this.webView == null) {
                return;
            }
            ImageButton imageButton = new ImageButton(Utils.GetContext());
            imageButton.setId(this.f20342a);
            imageButton.setOnClickListener(new a());
            imageButton.setBackgroundColor(0);
            imageButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageButton.setPadding(0, 0, 0, 0);
            byte[] bArr = this.f20343b;
            imageButton.setImageBitmap(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            AndroidWebView.this.buttons.put(Integer.valueOf(this.f20342a), imageButton);
            AndroidWebView.this.webView.addView(imageButton, new AbsoluteLayout.LayoutParams(this.f20344c, this.f20345e, this.f20346f, this.f20347g));
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20350a;

        f(int i10) {
            this.f20350a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageButton imageButton;
            AndroidWebView androidWebView = AndroidWebView.this;
            if (androidWebView.webView == null || (imageButton = (ImageButton) androidWebView.buttons.get(Integer.valueOf(this.f20350a))) == null) {
                return;
            }
            AndroidWebView.this.webView.removeView(imageButton);
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f20353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f20354c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f20355e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f20356f;

        g(int i10, int i11, int i12, int i13, int i14) {
            this.f20352a = i10;
            this.f20353b = i11;
            this.f20354c = i12;
            this.f20355e = i13;
            this.f20356f = i14;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageButton imageButton = (ImageButton) AndroidWebView.this.buttons.get(Integer.valueOf(this.f20352a));
            if (imageButton != null) {
                imageButton.setLayoutParams(new AbsoluteLayout.LayoutParams(this.f20353b, this.f20354c, this.f20355e, this.f20356f));
            }
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20358a;

        h(String str) {
            this.f20358a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebView webView = AndroidWebView.this.webView;
            if (webView == null) {
                return;
            }
            webView.getSettings().setUserAgentString(this.f20358a);
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WebView webView = AndroidWebView.this.webView;
            if (webView == null) {
                return;
            }
            webView.clearCache(true);
            AndroidWebView.this.webView.clearHistory();
            CookieManager.getInstance().removeAllCookies(null);
            CookieManager.getInstance().flush();
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20361a;

        j(int i10) {
            this.f20361a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebView webView = AndroidWebView.this.webView;
            if (webView == null) {
                return;
            }
            webView.setInitialScale(this.f20361a);
        }
    }

    class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f20363a;

        k(boolean z10) {
            this.f20363a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebView webView = AndroidWebView.this.webView;
            if (webView == null) {
                return;
            }
            webView.getSettings().setUseWideViewPort(this.f20363a);
        }
    }

    class l implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AndroidWebView f20365a;

        l(AndroidWebView androidWebView) {
            this.f20365a = androidWebView;
        }

        @Override // java.lang.Runnable
        public void run() {
            AndroidWebView.this.webView = new WebView(Utils.GetContext());
            AndroidWebView.this.webView.setScrollContainer(false);
            AndroidWebView.this.webView.setVerticalScrollBarEnabled(false);
            AndroidWebView.this.webView.setHorizontalScrollBarEnabled(false);
            AndroidWebView.this.webView.setScrollBarStyle(33554432);
            AndroidWebView.this.webView.getSettings().setJavaScriptEnabled(true);
            AndroidWebView.this.webView.setWebViewClient(new com.gameloft.glads.b(this.f20365a));
            AndroidWebView.this.webView.setWebChromeClient(new com.gameloft.glads.a(this.f20365a));
            AndroidWebView.this.webView.setVisibility(8);
            AndroidWebView.this.webView.setBackgroundColor(0);
            AndroidWebView.this.webView.getSettings().setCacheMode(2);
            AndroidWebView.this.webView.getSettings().setSupportZoom(false);
            AndroidWebView.this.webView.getSettings().setDefaultTextEncodingName("UTF-8");
            AndroidWebView.this.webView.getSettings().setSupportMultipleWindows(true);
            AndroidWebView.this.webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
            AndroidWebView.this.webView.getSettings().setAllowUniversalAccessFromFileURLs(true);
            AndroidWebView.this.webView.getSettings().setAllowFileAccessFromFileURLs(true);
            AndroidWebView.this.webView.getSettings().setMixedContentMode(0);
            AndroidWebView.this.webView.getSettings().setLoadWithOverviewMode(true);
            AndroidWebView.this.webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
            AndroidWebView.this.webView.setOnTouchListener(this.f20365a);
            AndroidWebView androidWebView = AndroidWebView.this;
            androidWebView.webView.setLayoutParams(androidWebView.GetLayoutParams());
            Utils.GetParentView().addView(AndroidWebView.this.webView);
        }
    }

    class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20367a;

        m(int i10) {
            this.f20367a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            AndroidWebView androidWebView = AndroidWebView.this;
            WebView webView = androidWebView.webView;
            if (webView == null) {
                return;
            }
            androidWebView.isPresentingFullScreen = true;
            webView.setLayoutParams(androidWebView.GetLayoutParams());
            AndroidWebView.this.webView.bringToFront();
            AndroidWebView.this.SetOrientation(this.f20367a);
            AndroidWebView.this.webView.setVisibility(0);
        }
    }

    class n implements Runnable {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ WebView f20370a;

            a(WebView webView) {
                this.f20370a = webView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f20370a.loadUrl(AndroidWebViewClient.BLANK_PAGE);
            }
        }

        n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AndroidWebView.this.CloseFullScreen();
            WebView webView = AndroidWebView.this.webView;
            if (webView == null) {
                return;
            }
            webView.setWebViewClient(new WebViewClient());
            AndroidWebView.this.webView.setWebChromeClient(new WebChromeClient());
            Utils.GetParentView().removeView(AndroidWebView.this.webView);
            Utils.GetParentView().postDelayed(new a(AndroidWebView.this.webView), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            AndroidWebView.this.webView = null;
        }
    }

    class o implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f20373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f20374c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f20375e;

        o(int i10, int i11, int i12, int i13) {
            this.f20372a = i10;
            this.f20373b = i11;
            this.f20374c = i12;
            this.f20375e = i13;
        }

        @Override // java.lang.Runnable
        public void run() {
            AndroidWebView androidWebView = AndroidWebView.this;
            WebView webView = androidWebView.webView;
            if (webView == null) {
                return;
            }
            webView.setLayoutParams(androidWebView.GetLayoutParams(this.f20372a, this.f20373b, this.f20374c, this.f20375e));
        }
    }

    class p implements Runnable {
        p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WebView webView = AndroidWebView.this.webView;
            if (webView == null) {
                return;
            }
            webView.bringToFront();
        }
    }

    class q implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f20378a;

        q(boolean z10) {
            this.f20378a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebView webView = AndroidWebView.this.webView;
            if (webView == null) {
                return;
            }
            webView.setVisibility(this.f20378a ? 0 : 8);
        }
    }

    class r implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20380a;

        r(String str) {
            this.f20380a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebView webView = AndroidWebView.this.webView;
            if (webView == null) {
                return;
            }
            webView.loadUrl(AdPayload.FILE_SCHEME + this.f20380a);
        }
    }

    public AndroidWebView(long j10) {
        this.parent = j10;
        StartWebView();
    }

    public static native void NativeButtonClicked(long j10, int i10);

    public static native void NativeOnCreateWindow(long j10, long j11, String str);

    public static native void NativeOnFailedLoad(long j10, String str);

    public static native void NativeOnFinishLoad(long j10);

    public static native void NativeOnJavaScriptEvaluated(long j10, String str, int i10);

    public static native void NativeOnTouch(long j10);

    public static native void NativeOnWebViewCrashed(long j10);

    public static native boolean NativeShouldOpenURL(long j10, String str);

    void AddButton(byte[] bArr, int i10, int i11, int i12, int i13, int i14) {
        Utils.RunOnMainThread(new e(i14, bArr, i12, i13, i10, i11));
    }

    public void BringToFront() {
        Utils.RunOnMainThread(new p());
    }

    void ClearCacheAndCookies() {
        Utils.RunOnMainThread(new i());
    }

    synchronized void CloseFullScreen() {
        if (this.isPresentingFullScreen) {
            this.isPresentingFullScreen = false;
            Utils.RestoreOrientation();
        }
    }

    public void DismissFullScreen() {
        Utils.RunOnMainThread(new d());
    }

    public ViewGroup.LayoutParams GetLayoutParams() {
        ViewGroup viewGroupGetParentView = Utils.GetParentView();
        if (viewGroupGetParentView instanceof RelativeLayout) {
            return new RelativeLayout.LayoutParams(-1, -1);
        }
        if (viewGroupGetParentView instanceof FrameLayout) {
            return new FrameLayout.LayoutParams(-1, -1);
        }
        if (viewGroupGetParentView instanceof AbsoluteLayout) {
            return new AbsoluteLayout.LayoutParams(viewGroupGetParentView.getWidth(), viewGroupGetParentView.getHeight(), 0, 0);
        }
        return null;
    }

    public WebView GetWebView() {
        return this.webView;
    }

    public boolean IsParentViewHardwareAccelerated() {
        return Utils.GetParentView().isHardwareAccelerated();
    }

    public void LoadHTMLFile(String str) {
        Utils.RunOnMainThread(new r(str));
    }

    public void LoadHTMLString(String str, String str2) {
        Utils.RunOnMainThread(new a(str2, str));
    }

    public void LoadURL(String str) {
        Utils.RunOnMainThread(new b(str));
    }

    public void OnCreateWindow(long j10, String str) {
        if (this.webView == null) {
            return;
        }
        NativeOnCreateWindow(this.parent, j10, str);
    }

    public void OnFailedLoad(String str) {
        if (this.webView == null) {
            return;
        }
        NativeOnFailedLoad(this.parent, str);
    }

    public void OnFinishLoad() {
        if (this.webView == null) {
            return;
        }
        NativeOnFinishLoad(this.parent);
    }

    public void OnWebViewCrashed() {
        if (this.webView == null) {
            return;
        }
        Utils.GetParentView().removeView(this.webView);
        this.webView.destroy();
        this.webView = null;
        NativeOnWebViewCrashed(this.parent);
    }

    public void PresentFullScreen(int i10) {
        Utils.RunOnMainThread(new m(i10));
    }

    public void Release() {
        Utils.RunOnMainThread(new n());
    }

    void RemoveButton(int i10) {
        Utils.RunOnMainThread(new f(i10));
    }

    public void RunJavaScript(String str) {
        Utils.RunOnMainThreadAsync(new c(str));
    }

    public void SetBounds(int i10, int i11, int i12, int i13) {
        Utils.RunOnMainThread(new o(i10, i11, i12, i13));
    }

    void SetButtonBounds(int i10, int i11, int i12, int i13, int i14) {
        Utils.RunOnMainThread(new g(i10, i13, i14, i11, i12));
    }

    public void SetInitialScale(int i10) {
        Utils.RunOnMainThread(new j(i10));
    }

    public void SetOrientation(int i10) {
        this.orientation = i10;
        Utils.SetOrientation(i10);
    }

    public void SetUseWideViewPort(boolean z10) {
        Utils.RunOnMainThread(new k(z10));
    }

    void SetUserAgent(String str) {
        Utils.RunOnMainThread(new h(str));
    }

    public void SetVisible(boolean z10) {
        Utils.RunOnMainThread(new q(z10));
    }

    public boolean ShouldOpenURL(String str) {
        if (this.webView == null) {
            return false;
        }
        return NativeShouldOpenURL(this.parent, str);
    }

    public void StartWebView() {
        Utils.RunOnMainThread(new l(this));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.webView == null) {
            return false;
        }
        NativeOnTouch(this.parent);
        return false;
    }

    public ViewGroup.LayoutParams GetLayoutParams(int i10, int i11, int i12, int i13) {
        ViewGroup viewGroupGetParentView = Utils.GetParentView();
        if (viewGroupGetParentView instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i12, i13);
            layoutParams.addRule(9);
            layoutParams.addRule(10);
            layoutParams.setMargins(i10, i11, 0, 0);
            return layoutParams;
        }
        if (viewGroupGetParentView instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i12, i13);
            layoutParams2.setMargins(i10, i11, 0, 0);
            return layoutParams2;
        }
        if (viewGroupGetParentView instanceof AbsoluteLayout) {
            return new AbsoluteLayout.LayoutParams(i12, i13, i10, i11);
        }
        return null;
    }
}
