package io.bidmachine.iab.mraid;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.bridge.JsBridgeHandler;
import io.bidmachine.iab.mraid.t;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.PrivacySheetParamsParser;
import io.bidmachine.util.ViewUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class b extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MraidPlacementType f56590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f56591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f56592c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f56593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f56594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f56595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f56596h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f56597i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicBoolean f56598j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicBoolean f56599k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AtomicBoolean f56600l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AtomicBoolean f56601m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final GestureDetector f56602n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final h f56603o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final i f56604p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final x f56605q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final t f56606r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final d f56607s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    t f56608t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private MraidViewState f56609u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Runnable f56610v;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f56611a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f56612b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f56613c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f56614e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ t f56615f;

        /* JADX INFO: renamed from: io.bidmachine.iab.mraid.b$a$a, reason: collision with other inner class name */
        class RunnableC0824a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Point f56617a;

            /* JADX INFO: renamed from: io.bidmachine.iab.mraid.b$a$a$a, reason: collision with other inner class name */
            class RunnableC0825a implements Runnable {
                RunnableC0825a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    b.this.w();
                }
            }

            RunnableC0824a(Point point) {
                this.f56617a = point;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0825a runnableC0825a = new RunnableC0825a();
                a aVar = a.this;
                b bVar = b.this;
                Point point = this.f56617a;
                bVar.r(point.x, point.y, aVar.f56615f, runnableC0825a);
            }
        }

        a(int i10, int i11, int i12, int i13, t tVar) {
            this.f56611a = i10;
            this.f56612b = i11;
            this.f56613c = i12;
            this.f56614e = i13;
            this.f56615f = tVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Point clickPoint = Utils.getClickPoint(this.f56611a, this.f56612b, this.f56613c, this.f56614e);
            b.this.c(clickPoint.x, clickPoint.y, this.f56615f, new RunnableC0824a(clickPoint));
        }
    }

    private static class c extends GestureDetector.SimpleOnGestureListener {
        private c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(@Nullable MotionEvent motionEvent, @NonNull MotionEvent motionEvent2, float f10, float f11) {
            return true;
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    public interface d {
        boolean ignoreExpandUrl(@NonNull b bVar);

        void onCalendarEventIntention(@NonNull b bVar, @NonNull String str);

        void onChangeOrientationIntention(@NonNull b bVar, @NonNull MraidOrientationProperties mraidOrientationProperties);

        void onCloseIntention(@NonNull b bVar);

        boolean onExpandIntention(@NonNull b bVar, @NonNull WebView webView, @Nullable MraidOrientationProperties mraidOrientationProperties, boolean z10);

        void onExpanded(@NonNull b bVar);

        void onMraidAdViewExpired(@NonNull b bVar, @NonNull IabError iabError);

        void onMraidAdViewLoadFailed(@NonNull b bVar, @NonNull IabError iabError);

        void onMraidAdViewPageLoaded(@NonNull b bVar, @NonNull String str, @NonNull WebView webView, boolean z10);

        void onMraidAdViewShowFailed(@NonNull b bVar, @NonNull IabError iabError);

        void onMraidAdViewShown(@NonNull b bVar);

        void onMraidLoadedIntention(@NonNull b bVar);

        void onOpenPrivacySheet(@NonNull b bVar, @NonNull PrivacySheetParams privacySheetParams);

        void onOpenUrlIntention(@NonNull b bVar, @NonNull String str);

        void onPlayVideoIntention(@NonNull b bVar, @NonNull String str);

        boolean onResizeIntention(@NonNull b bVar, @NonNull WebView webView, @NonNull k kVar, @NonNull l lVar);

        void onStorePictureIntention(@NonNull b bVar, @NonNull String str);

        void onSyncCustomCloseIntention(@NonNull b bVar, boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    abstract class e implements t.a {
        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(String str) {
            b.this.f56607s.onCalendarEventIntention(b.this, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(String str) {
            b.this.f56607s.onStorePictureIntention(b.this, str);
        }

        @Override // io.bidmachine.iab.mraid.t.a
        public void onCalendarEvent(@Nullable String str) {
            MraidLog.d("MraidAdView", "Callback - onCalendarEvent: %s", str);
            String strA = b.this.f56605q.a(str);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            b.this.o(strA, new io.bidmachine.util.f() { // from class: io.bidmachine.iab.mraid.d
                @Override // io.bidmachine.util.f
                public final void execute(Object obj) {
                    this.f56632a.c((String) obj);
                }
            });
        }

        @Override // io.bidmachine.iab.mraid.t.a
        public void onClose() {
            MraidLog.d("MraidAdView", "Callback - onClose", new Object[0]);
            b.this.b();
        }

        @Override // io.bidmachine.iab.mraid.t.a
        public void onError(@NonNull IabError iabError) {
            MraidLog.d("MraidAdView", "Callback - onError: %s", iabError);
            b.this.d(iabError);
        }

        @Override // io.bidmachine.iab.mraid.t.a
        public void onExpand(@Nullable String str) {
            MraidLog.d("MraidAdView", "Callback - onExpand: %s", str);
            b.this.n(str);
        }

        @Override // io.bidmachine.iab.mraid.t.a
        public void onLoaded() {
            MraidLog.d("MraidAdView", "Callback - onLoaded", new Object[0]);
            b.this.q();
        }

        @Override // io.bidmachine.iab.mraid.t.a
        public void onOpen(@NonNull String str) {
            MraidLog.d("MraidAdView", "Callback - onOpen: %s", str);
            b.this.y(str);
        }

        @Override // io.bidmachine.iab.mraid.t.a
        public void onOpenPrivacySheet(@NonNull String str) {
            MraidLog.d("MraidAdView", "Callback - onOpenPrivacySheet: %s", str);
            b.this.u(str);
        }

        @Override // io.bidmachine.iab.mraid.t.a
        public void onOrientation(@NonNull MraidOrientationProperties mraidOrientationProperties) {
            MraidLog.d("MraidAdView", "Callback - onOrientation: %s", mraidOrientationProperties);
            if (b.this.isInterstitial() || b.this.f56609u == MraidViewState.EXPANDED) {
                b.this.f56607s.onChangeOrientationIntention(b.this, mraidOrientationProperties);
            }
        }

        @Override // io.bidmachine.iab.mraid.t.a
        public abstract /* synthetic */ void onPageFinished(@NonNull String str);

        @Override // io.bidmachine.iab.mraid.t.a
        public void onPlayVideo(@Nullable String str) {
            MraidLog.d("MraidAdView", "Callback - onPlayVideo: %s", str);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                b.this.f56607s.onPlayVideoIntention(b.this, URLDecoder.decode(str, "UTF-8"));
            } catch (UnsupportedEncodingException e10) {
                MraidLog.e("MraidAdView", e10);
            }
        }

        @Override // io.bidmachine.iab.mraid.t.a
        public void onResize(@NonNull k kVar) {
            MraidLog.d("MraidAdView", "Callback - onResize: %s", kVar);
            b.this.k(kVar);
        }

        @Override // io.bidmachine.iab.mraid.t.a
        public void onStorePicture(@Nullable String str) {
            MraidLog.d("MraidAdView", "Callback - onStorePicture: %s", str);
            String strB = b.this.f56605q.b(str);
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            b.this.o(strB, new io.bidmachine.util.f() { // from class: io.bidmachine.iab.mraid.c
                @Override // io.bidmachine.util.f
                public final void execute(Object obj) {
                    this.f56631a.d((String) obj);
                }
            });
        }

        @Override // io.bidmachine.iab.mraid.t.a
        public abstract /* synthetic */ void onUseCustomClose(boolean z10);

        @Override // io.bidmachine.iab.mraid.t.a
        public abstract /* synthetic */ void onViewableChanged(boolean z10);

        /* synthetic */ e(b bVar, a aVar) {
            this();
        }
    }

    private class f extends e {
        private f() {
            super(b.this, null);
        }

        @Override // io.bidmachine.iab.mraid.b.e, io.bidmachine.iab.mraid.t.a
        public void onPageFinished(@NonNull String str) {
            b.this.C(str);
        }

        @Override // io.bidmachine.iab.mraid.b.e, io.bidmachine.iab.mraid.t.a
        public void onUseCustomClose(boolean z10) {
            d dVar = b.this.f56607s;
            b bVar = b.this;
            dVar.onSyncCustomCloseIntention(bVar, bVar.f56606r.isUseCustomClose());
        }

        @Override // io.bidmachine.iab.mraid.b.e, io.bidmachine.iab.mraid.t.a
        public void onViewableChanged(boolean z10) {
            if (z10) {
                b.this.G();
                b.this.I();
            }
        }

        /* synthetic */ f(b bVar, a aVar) {
            this();
        }
    }

    private class g extends e {
        private g() {
            super(b.this, null);
        }

        @Override // io.bidmachine.iab.mraid.b.e, io.bidmachine.iab.mraid.t.a
        public void onPageFinished(@NonNull String str) {
            b.this.A();
        }

        @Override // io.bidmachine.iab.mraid.b.e, io.bidmachine.iab.mraid.t.a
        public void onUseCustomClose(boolean z10) {
            b bVar = b.this;
            if (bVar.f56608t != null) {
                d dVar = bVar.f56607s;
                b bVar2 = b.this;
                dVar.onSyncCustomCloseIntention(bVar2, bVar2.f56608t.isUseCustomClose());
            }
        }

        @Override // io.bidmachine.iab.mraid.b.e, io.bidmachine.iab.mraid.t.a
        public void onViewableChanged(boolean z10) {
        }

        /* synthetic */ g(b bVar, a aVar) {
            this();
        }
    }

    public b(@NonNull Context context, @Nullable MraidPlacementType mraidPlacementType, @Nullable String str, @Nullable String str2, @Nullable List<String> list, @Nullable String str3, @Nullable Long l10, @NonNull d dVar) {
        this(context, mraidPlacementType, str, str2, list, str3, l10, dVar, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        t tVar = this.f56608t;
        if (tVar == null) {
            return;
        }
        tVar.applySupportedServices(this.f56603o);
        this.f56608t.applyPlacement(this.f56590a);
        t tVar2 = this.f56608t;
        tVar2.applyViewable(tVar2.isViewable());
        this.f56608t.applyState(this.f56609u);
        this.f56608t.i(this.f56592c);
        this.f56608t.notifyReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(String str) {
        if (this.f56609u == MraidViewState.LOADING && this.f56595g.compareAndSet(false, true)) {
            this.f56606r.applySupportedServices(this.f56603o);
            this.f56606r.applyPlacement(this.f56590a);
            t tVar = this.f56606r;
            tVar.applyViewable(tVar.isViewable());
            this.f56606r.i(this.f56592c);
            setViewState(MraidViewState.DEFAULT);
            G();
            this.f56607s.onMraidAdViewPageLoaded(this, str, this.f56606r.getMraidWebView(), this.f56606r.isUseCustomClose());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(String str) {
        this.f56607s.onOpenUrlIntention(this, str);
    }

    private boolean F() {
        return this.f56597i.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        if (this.f56596h.compareAndSet(false, true)) {
            this.f56606r.notifyReady();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        if (this.f56598j.compareAndSet(false, true)) {
            this.f56607s.onMraidAdViewShown(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.f56607s.onCloseIntention(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i10, int i11, t tVar, Runnable runnable) {
        if (isRedirectProcessed()) {
            return;
        }
        l(tVar.getMraidWebView(), i10, i11);
        this.f56610v = runnable;
        postDelayed(runnable, 150L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(IabError iabError) {
        if (!isLoaded()) {
            this.f56607s.onMraidAdViewLoadFailed(this, iabError);
        } else if (F()) {
            this.f56607s.onMraidAdViewShowFailed(this, iabError);
        } else {
            this.f56607s.onMraidAdViewExpired(this, iabError);
        }
    }

    @NonNull
    private t getCurrentMraidWebViewController() {
        t tVar = this.f56608t;
        return tVar != null ? tVar : this.f56606r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(k kVar) {
        MraidViewState mraidViewState = this.f56609u;
        if (mraidViewState == MraidViewState.LOADING || mraidViewState == MraidViewState.HIDDEN || mraidViewState == MraidViewState.EXPANDED || isInterstitial()) {
            MraidLog.d("MraidAdView", "Callback: onResize (invalidate state: %s)", this.f56609u);
        } else if (this.f56607s.onResizeIntention(this, this.f56606r.getMraidWebView(), kVar, this.f56606r.getMraidScreenMetrics())) {
            setViewState(MraidViewState.RESIZED);
        }
    }

    private void l(MraidWebView mraidWebView, int i10, int i11) {
        mraidWebView.dispatchTouchEvent(Utils.obtainMotionEvent(0, i10, i11));
        mraidWebView.dispatchTouchEvent(Utils.obtainMotionEvent(1, i10, i11));
    }

    private void m(t tVar, int i10, int i11, int i12, int i13) {
        if (this.f56600l.compareAndSet(false, true)) {
            this.f56601m.set(false);
            a aVar = new a(i10, i11, i12, i13, tVar);
            Point defaultClickPoint = Utils.getDefaultClickPoint(i10, i11);
            c(defaultClickPoint.x, defaultClickPoint.y, tVar, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(String str) {
        t tVar;
        if (isInterstitial()) {
            return;
        }
        MraidViewState mraidViewState = this.f56609u;
        if (mraidViewState == MraidViewState.DEFAULT || mraidViewState == MraidViewState.RESIZED) {
            if (str == null || this.f56607s.ignoreExpandUrl(this)) {
                tVar = this.f56606r;
            } else {
                try {
                    String strDecode = URLDecoder.decode(str, "UTF-8");
                    if (!io.bidmachine.util.Utils.isHttpUrl(strDecode)) {
                        strDecode = this.f56591b + strDecode;
                    }
                    tVar = new t(getContext(), new g(this, null), this.f56593e);
                    this.f56608t = tVar;
                    tVar.load(strDecode);
                } catch (UnsupportedEncodingException unused) {
                    return;
                }
            }
            if (this.f56607s.onExpandIntention(this, tVar.getMraidWebView(), tVar.getLastOrientationProperties(), tVar.isUseCustomClose())) {
                setViewState(MraidViewState.EXPANDED);
                this.f56607s.onExpanded(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(String str, io.bidmachine.util.f fVar) {
        this.f56599k.set(true);
        this.f56600l.set(false);
        this.f56601m.set(true);
        removeCallbacks(this.f56610v);
        if (this.f56604p.a(str)) {
            fVar.execute(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        this.f56607s.onMraidLoadedIntention(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(int i10, int i11, t tVar, Runnable runnable) {
        if (isRedirectProcessed()) {
            return;
        }
        tVar.applyClick(i10, i11);
        this.f56610v = runnable;
        postDelayed(runnable, 150L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(String str) {
        PrivacySheetParams json = PrivacySheetParamsParser.parseJson(str);
        if (json == null) {
            MraidLog.e("MraidAdView", "Callback - can't parse privacy sheet", new Object[0]);
        } else {
            this.f56607s.onOpenPrivacySheet(this, json);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        if (isRedirectProcessed() || TextUtils.isEmpty(this.f56594f)) {
            return;
        }
        y(this.f56594f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(String str) {
        o(str, new io.bidmachine.util.f() { // from class: io.bidmachine.iab.mraid.a
            @Override // io.bidmachine.util.f
            public final void execute(Object obj) {
                this.f56589a.E((String) obj);
            }
        });
    }

    public void close() {
        setViewState(MraidViewState.HIDDEN);
    }

    public void closeExpanded() {
        t tVar = this.f56608t;
        if (tVar != null) {
            tVar.destroy();
            this.f56608t = null;
        } else {
            MraidWebView mraidWebView = this.f56606r.getMraidWebView();
            if (mraidWebView.getParent() != this) {
                ViewUtils.addSingleViewSafely(this, mraidWebView);
            }
        }
        setViewState(MraidViewState.DEFAULT);
    }

    public void closeResized() {
        ViewUtils.addSingleViewSafely(this, this.f56606r.getMraidWebView());
        setViewState(MraidViewState.DEFAULT);
    }

    public void destroy() {
        this.f56606r.destroy();
        t tVar = this.f56608t;
        if (tVar != null) {
            tVar.destroy();
        }
    }

    @Nullable
    public String getBaseUrl() {
        return this.f56591b;
    }

    @Nullable
    public MraidOrientationProperties getLastOrientationProperties() {
        return this.f56606r.getLastOrientationProperties();
    }

    @NonNull
    public MraidViewState getMraidViewState() {
        return this.f56609u;
    }

    @NonNull
    public WebView getWebView() {
        return this.f56606r.getMraidWebView();
    }

    public void handleRedirect(int i10, int i11, int i12, int i13) {
        m(getCurrentMraidWebViewController(), i10, i11, i12, i13);
    }

    public void handleRedirectScreen(int i10, int i11) {
        Rect screenRectDp = getCurrentMraidWebViewController().getMraidScreenMetrics().getScreenRectDp();
        handleRedirect(screenRectDp.width(), screenRectDp.height(), i10, i11);
    }

    public void handleRedirectView() {
        MraidWebView mraidWebView = getCurrentMraidWebViewController().getMraidWebView();
        handleRedirect(mraidWebView.getMeasuredWidth(), mraidWebView.getMeasuredHeight(), 17, 17);
    }

    public boolean isInterstitial() {
        return this.f56590a == MraidPlacementType.INTERSTITIAL;
    }

    public boolean isLoaded() {
        return this.f56595g.get();
    }

    public boolean isOpenNotified() {
        return this.f56599k.get();
    }

    public boolean isReceivedJsError() {
        return this.f56606r.isReceivedJsError();
    }

    public boolean isRedirectProcessed() {
        return this.f56601m.get();
    }

    public boolean isUseCustomClose() {
        return this.f56606r.isUseCustomClose();
    }

    public void load(@Nullable String str) {
        if (str == null) {
            d(IabError.noRequiredArguments("Html data are null"));
        } else {
            this.f56606r.load(this.f56591b, String.format("<script type='application/javascript'>%s</script>%s%s", MraidUtils.h(), JsBridgeHandler.obtainJs(), MraidUtils.processRawHtml(str)), "text/html", "UTF-8");
            this.f56606r.applyLogLevel(MraidLog.getLoggingLevel());
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f56602n.onTouchEvent(motionEvent)) {
            motionEvent.setAction(3);
        }
        return super.onTouchEvent(motionEvent);
    }

    @VisibleForTesting
    void setViewState(@NonNull MraidViewState mraidViewState) {
        this.f56609u = mraidViewState;
        this.f56606r.applyState(mraidViewState);
        t tVar = this.f56608t;
        if (tVar != null) {
            tVar.applyState(mraidViewState);
        }
    }

    public void show() {
        if (this.f56597i.compareAndSet(false, true) && isLoaded()) {
            G();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.iab.mraid.b$b, reason: collision with other inner class name */
    public static class C0826b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f56620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MraidPlacementType f56621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d f56622c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f56623d = "https://localhost";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List f56624e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f56625f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f56626g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Long f56627h;

        public C0826b(@NonNull Context context, @Nullable MraidPlacementType mraidPlacementType, @NonNull d dVar) {
            this.f56620a = context;
            this.f56621b = mraidPlacementType;
            this.f56622c = dVar;
        }

        public b build() {
            return new b(this.f56620a, this.f56621b, this.f56623d, this.f56626g, this.f56624e, this.f56625f, this.f56627h, this.f56622c);
        }

        public C0826b setAllowedNativeFeatures(@Nullable String[] strArr) {
            this.f56624e = strArr != null ? Arrays.asList(strArr) : null;
            return this;
        }

        public C0826b setBaseUrl(@Nullable String str) {
            this.f56623d = str;
            return this;
        }

        public C0826b setExpandTimeWindowMs(@Nullable Long l10) {
            this.f56627h = l10;
            return this;
        }

        public C0826b setPageFinishedScript(@Nullable String str) {
            this.f56625f = str;
            return this;
        }

        public C0826b setProductLink(@Nullable String str) {
            this.f56626g = str;
            return this;
        }

        public C0826b setAllowedNativeFeatures(@Nullable List<String> list) {
            this.f56624e = list;
            return this;
        }
    }

    b(Context context, MraidPlacementType mraidPlacementType, String str, String str2, List list, String str3, Long l10, d dVar, t tVar) {
        super(context);
        this.f56605q = new x();
        this.f56590a = mraidPlacementType;
        this.f56591b = str;
        this.f56594f = str2;
        this.f56592c = str3;
        long jLongValue = l10 != null ? l10.longValue() : 0L;
        this.f56593e = jLongValue;
        this.f56607s = dVar;
        this.f56595g = new AtomicBoolean(false);
        this.f56596h = new AtomicBoolean(false);
        this.f56597i = new AtomicBoolean(false);
        this.f56598j = new AtomicBoolean(false);
        this.f56599k = new AtomicBoolean(false);
        this.f56600l = new AtomicBoolean(false);
        this.f56601m = new AtomicBoolean(false);
        a aVar = null;
        this.f56602n = new GestureDetector(context, new c(aVar));
        h hVar = new h(context, (List<String>) list);
        this.f56603o = hVar;
        this.f56604p = new i(hVar);
        tVar = tVar == null ? new t(context, new f(this, aVar), jLongValue) : tVar;
        this.f56606r = tVar;
        addView(tVar.getMraidWebView(), new FrameLayout.LayoutParams(-1, -1, 17));
        this.f56609u = MraidViewState.LOADING;
    }
}
