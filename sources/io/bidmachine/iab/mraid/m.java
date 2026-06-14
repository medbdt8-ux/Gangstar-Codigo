package io.bidmachine.iab.mraid;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e7.n;
import i7.a;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.measurer.MraidAdMeasurer;
import io.bidmachine.iab.mraid.b;
import io.bidmachine.iab.utils.Assets;
import io.bidmachine.iab.utils.IabElementStyle;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.rendering.model.PrivacySheetParams;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class m extends i7.a implements a.InterfaceC0782a, e7.d {
    private final a.InterfaceC0782a A;
    private final IabElementStyle B;
    private final IabElementStyle C;
    private final IabElementStyle D;
    private final IabElementStyle E;
    private boolean F;
    private e7.n G;
    private e7.l H;
    private Integer I;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MutableContextWrapper f56663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final io.bidmachine.iab.mraid.b f56664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i7.a f56665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private i7.a f56666l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private e7.j f56667m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private WeakReference f56668n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f56669o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private n f56670p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final MraidAdMeasurer f56671q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final CacheControl f56672r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final float f56673s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final float f56674t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float f56675u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f56676v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f56677w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f56678x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f56679y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final AtomicBoolean f56680z;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MraidPlacementType f56681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CacheControl f56682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f56683c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f56684d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f56685e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String[] f56686f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public n f56687g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public MraidAdMeasurer f56688h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private IabElementStyle f56689i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private IabElementStyle f56690j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private IabElementStyle f56691k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private IabElementStyle f56692l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f56693m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private float f56694n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private float f56695o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f56696p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f56697q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f56698r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f56699s;

        public a() {
            this(MraidPlacementType.INLINE);
        }

        public m build(@NonNull Context context) {
            return new m(context, this, null);
        }

        public a forceUseNativeCloseButton(boolean z10) {
            this.f56697q = z10;
            return this;
        }

        public a setAdMeasurer(@Nullable MraidAdMeasurer mraidAdMeasurer) {
            this.f56688h = mraidAdMeasurer;
            return this;
        }

        public a setAllowedNativeFeatures(@Nullable String[] strArr) {
            this.f56686f = strArr;
            return this;
        }

        public a setBaseUrl(String str) {
            this.f56683c = str;
            return this;
        }

        public a setCacheControl(@NonNull CacheControl cacheControl) {
            this.f56682b = cacheControl;
            return this;
        }

        public a setCloseStyle(IabElementStyle iabElementStyle) {
            this.f56689i = iabElementStyle;
            return this;
        }

        public a setCloseTimeSec(float f10) {
            this.f56694n = f10;
            return this;
        }

        public a setCountDownStyle(IabElementStyle iabElementStyle) {
            this.f56690j = iabElementStyle;
            return this;
        }

        public a setDurationSec(float f10) {
            this.f56695o = f10;
            return this;
        }

        public a setIsTag(boolean z10) {
            this.f56696p = z10;
            return this;
        }

        public a setListener(n nVar) {
            this.f56687g = nVar;
            return this;
        }

        public a setLoadingStyle(IabElementStyle iabElementStyle) {
            this.f56691k = iabElementStyle;
            return this;
        }

        public a setPageFinishedScript(String str) {
            this.f56685e = str;
            return this;
        }

        public a setPlaceholderTimeoutSec(float f10) {
            this.f56693m = f10;
            return this;
        }

        public a setProductLink(String str) {
            this.f56684d = str;
            return this;
        }

        public a setProgressStyle(IabElementStyle iabElementStyle) {
            this.f56692l = iabElementStyle;
            return this;
        }

        public a setR1(boolean z10) {
            this.f56698r = z10;
            return this;
        }

        public a setR2(boolean z10) {
            this.f56699s = z10;
            return this;
        }

        a(MraidPlacementType mraidPlacementType) {
            this.f56686f = null;
            this.f56693m = 3.0f;
            this.f56694n = 0.0f;
            this.f56695o = 0.0f;
            this.f56681a = mraidPlacementType;
            this.f56682b = CacheControl.FullLoad;
            this.f56683c = "https://localhost";
        }
    }

    class b implements n.a {
        b() {
        }

        @Override // e7.n.a
        public void onTimerFinish() {
            if (m.this.H != null) {
                m.this.H.detach();
            }
            if (m.this.f56664j.isOpenNotified() || !m.this.f56679y || m.this.f56675u <= 0.0f) {
                return;
            }
            m.this.X();
        }

        @Override // e7.n.a
        public void onTimerTick(float f10, long j10, long j11) {
            int i10 = (int) (j11 / 1000);
            int i11 = (int) (j10 / 1000);
            if (m.this.H != null) {
                m.this.H.changePercentage(f10, i11, i10);
            }
        }
    }

    class c implements a.InterfaceC0782a {
        c() {
        }

        @Override // i7.a.InterfaceC0782a
        public void onCloseClick() {
            m.this.J(IabError.placeholder("Close button clicked"));
            m.this.d0();
        }

        @Override // i7.a.InterfaceC0782a
        public void onCountDownFinish() {
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MraidViewState mraidViewState = m.this.f56664j.getMraidViewState();
            if (mraidViewState == MraidViewState.RESIZED) {
                m.this.S();
                return;
            }
            if (mraidViewState == MraidViewState.EXPANDED) {
                m.this.P();
            } else if (m.this.a0()) {
                m.this.f56664j.close();
                m.this.d0();
            }
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f56703a;

        static {
            int[] iArr = new int[CacheControl.values().length];
            f56703a = iArr;
            try {
                iArr[CacheControl.FullLoad.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56703a[CacheControl.Stream.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56703a[CacheControl.PartialLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private class f implements b.d {
        private f() {
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public boolean ignoreExpandUrl(io.bidmachine.iab.mraid.b bVar) {
            return false;
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public void onCalendarEventIntention(io.bidmachine.iab.mraid.b bVar, String str) {
            m.this.I(str);
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public void onChangeOrientationIntention(io.bidmachine.iab.mraid.b bVar, MraidOrientationProperties mraidOrientationProperties) {
            m.this.m(mraidOrientationProperties);
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public void onCloseIntention(io.bidmachine.iab.mraid.b bVar) {
            m.this.V();
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public boolean onExpandIntention(io.bidmachine.iab.mraid.b bVar, WebView webView, MraidOrientationProperties mraidOrientationProperties, boolean z10) {
            return m.this.x(webView, mraidOrientationProperties, z10);
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public void onExpanded(io.bidmachine.iab.mraid.b bVar) {
            m.this.f0();
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public void onMraidAdViewExpired(io.bidmachine.iab.mraid.b bVar, IabError iabError) {
            m.this.l(iabError);
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public void onMraidAdViewLoadFailed(io.bidmachine.iab.mraid.b bVar, IabError iabError) {
            m.this.E(iabError);
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public void onMraidAdViewPageLoaded(io.bidmachine.iab.mraid.b bVar, String str, WebView webView, boolean z10) {
            m.this.v(str, webView, z10);
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public void onMraidAdViewShowFailed(io.bidmachine.iab.mraid.b bVar, IabError iabError) {
            m.this.J(iabError);
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public void onMraidAdViewShown(io.bidmachine.iab.mraid.b bVar) {
            m.this.j0();
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public void onMraidLoadedIntention(io.bidmachine.iab.mraid.b bVar) {
            m.this.h0();
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public void onOpenPrivacySheet(io.bidmachine.iab.mraid.b bVar, PrivacySheetParams privacySheetParams) {
            m.this.t(privacySheetParams);
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public void onOpenUrlIntention(io.bidmachine.iab.mraid.b bVar, String str) {
            m.this.M(str);
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public void onPlayVideoIntention(io.bidmachine.iab.mraid.b bVar, String str) {
            m.this.u(str);
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public boolean onResizeIntention(io.bidmachine.iab.mraid.b bVar, WebView webView, k kVar, l lVar) {
            return m.this.y(webView, kVar, lVar);
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public void onStorePictureIntention(io.bidmachine.iab.mraid.b bVar, String str) {
            m.this.R(str);
        }

        @Override // io.bidmachine.iab.mraid.b.d
        public void onSyncCustomCloseIntention(io.bidmachine.iab.mraid.b bVar, boolean z10) {
            if (m.this.f56677w) {
                return;
            }
            if (z10 && !m.this.F) {
                m.this.F = true;
            }
            m.this.w(z10);
        }

        /* synthetic */ f(m mVar, b bVar) {
            this();
        }
    }

    /* synthetic */ m(Context context, a aVar, b bVar) {
        this(context, aVar);
    }

    private void D(Activity activity) {
        this.I = Integer.valueOf(activity.getRequestedOrientation());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(IabError iabError) {
        MraidAdMeasurer mraidAdMeasurer = this.f56671q;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onError(iabError);
        }
        n nVar = this.f56670p;
        if (nVar != null) {
            nVar.onLoadFailed(this, iabError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(String str) {
        if (this.f56670p == null) {
            return;
        }
        setLoadingVisible(true);
        MraidAdMeasurer mraidAdMeasurer = this.f56671q;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onAdClicked();
        }
        this.f56670p.onCalendarEvent(this, str, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(IabError iabError) {
        MraidAdMeasurer mraidAdMeasurer = this.f56671q;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onError(iabError);
        }
        n nVar = this.f56670p;
        if (nVar != null) {
            nVar.onShowFailed(this, iabError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(String str) {
        if (this.f56670p == null) {
            return;
        }
        setLoadingVisible(true);
        MraidAdMeasurer mraidAdMeasurer = this.f56671q;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onAdClicked();
        }
        this.f56670p.onOpenUrl(this, str, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        j(this.f56666l);
        this.f56666l = null;
        Activity activityPeekActivity = peekActivity();
        if (activityPeekActivity != null) {
            i(activityPeekActivity);
        }
        this.f56664j.closeExpanded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(String str) {
        if (this.f56670p == null) {
            return;
        }
        setLoadingVisible(true);
        MraidAdMeasurer mraidAdMeasurer = this.f56671q;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onAdClicked();
        }
        this.f56670p.onStorePicture(this, str, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        j(this.f56665k);
        this.f56665k = null;
        this.f56664j.closeResized();
    }

    private void U(String str) {
        this.f56664j.load(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        IabElementStyle iabElementStyleResolveDefCloseStyle = Assets.resolveDefCloseStyle(getContext(), this.B);
        this.f56664j.handleRedirectScreen(iabElementStyleResolveDefCloseStyle.getHorizontalPosition().intValue(), iabElementStyleResolveDefCloseStyle.getVerticalPosition().intValue());
    }

    private boolean c0() {
        return this.f56664j.isLoaded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        n nVar = this.f56670p;
        if (nVar != null) {
            nVar.onClose(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0() {
        n nVar = this.f56670p;
        if (nVar != null) {
            nVar.onExpand(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0() {
        n nVar;
        if (this.f56680z.getAndSet(true) || (nVar = this.f56670p) == null) {
            return;
        }
        nVar.onLoaded(this);
    }

    private void i(Activity activity) {
        Integer num = this.I;
        if (num != null) {
            activity.setRequestedOrientation(num.intValue());
            this.I = null;
        }
    }

    private void j(View view) {
        if (view == null) {
            return;
        }
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).removeAllViews();
        }
        Utils.removeFromParent(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0() {
        MraidAdMeasurer mraidAdMeasurer = this.f56671q;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onAdShown();
        }
        n nVar = this.f56670p;
        if (nVar != null) {
            nVar.onShown(this);
        }
    }

    private void k(i7.a aVar, boolean z10) {
        setCloseClickListener(this);
        aVar.setCloseStyle(this.B);
        aVar.setCountDownStyle(this.C);
        w(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(IabError iabError) {
        MraidAdMeasurer mraidAdMeasurer = this.f56671q;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onError(iabError);
        }
        n nVar = this.f56670p;
        if (nVar != null) {
            nVar.onExpired(this, iabError);
        }
    }

    private void l0() {
        setCloseClickListener(this.A);
        setCloseVisibility(true, this.f56673s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(MraidOrientationProperties mraidOrientationProperties) {
        if (mraidOrientationProperties == null) {
            return;
        }
        Activity activityPeekActivity = peekActivity();
        MraidLog.d("MraidView", "applyOrientation: %s", mraidOrientationProperties);
        if (activityPeekActivity == null) {
            MraidLog.d("MraidView", "no any interacted activities", new Object[0]);
        } else {
            D(activityPeekActivity);
            activityPeekActivity.setRequestedOrientation(mraidOrientationProperties.obtainTargetActivityOrientation(activityPeekActivity));
        }
    }

    private void n(k kVar, l lVar) {
        MraidLog.d("MraidView", "setResizedViewSizeAndPosition: %s", kVar);
        if (this.f56665k == null) {
            return;
        }
        int iDpToPx = Utils.dpToPx(getContext(), kVar.f56648a);
        int iDpToPx2 = Utils.dpToPx(getContext(), kVar.f56649b);
        int iDpToPx3 = Utils.dpToPx(getContext(), kVar.f56650c);
        int iDpToPx4 = Utils.dpToPx(getContext(), kVar.f56651d);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDpToPx, iDpToPx2);
        Rect defaultAdRectPx = lVar.getDefaultAdRectPx();
        int i10 = defaultAdRectPx.left + iDpToPx3;
        int i11 = defaultAdRectPx.top + iDpToPx4;
        layoutParams.leftMargin = i10;
        layoutParams.topMargin = i11;
        this.f56665k.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(PrivacySheetParams privacySheetParams) {
        n nVar = this.f56670p;
        if (nVar == null) {
            return;
        }
        nVar.onOpenPrivacySheet(this, privacySheetParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(String str) {
        n nVar = this.f56670p;
        if (nVar != null) {
            nVar.onPlayVideo(this, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(String str, WebView webView, boolean z10) {
        setLoadingVisible(false);
        if (a0()) {
            k(this, z10);
        }
        MraidAdMeasurer mraidAdMeasurer = this.f56671q;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onAdViewReady(webView);
        }
        if (this.f56672r != CacheControl.FullLoad || this.f56676v || str.equals("data:text/html,<html></html>")) {
            return;
        }
        h0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(boolean z10) {
        boolean z11 = !z10 || this.f56677w;
        i7.a aVar = this.f56665k;
        if (aVar != null) {
            aVar.setCloseVisibility(z11, this.f56674t);
            return;
        }
        i7.a aVar2 = this.f56666l;
        if (aVar2 != null) {
            aVar2.setCloseVisibility(z11, this.f56674t);
        } else if (a0()) {
            setCloseVisibility(z11, this.F ? 0.0f : this.f56674t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean x(WebView webView, MraidOrientationProperties mraidOrientationProperties, boolean z10) {
        i7.a aVar = this.f56666l;
        if (aVar == null || aVar.getParent() == null) {
            View topmostView = MraidUtils.getTopmostView(peekContext(), this);
            if (!(topmostView instanceof ViewGroup)) {
                MraidLog.e("MraidView", "Can't add expanded view because can't find required parent", new Object[0]);
                return false;
            }
            i7.a aVar2 = new i7.a(getContext());
            this.f56666l = aVar2;
            aVar2.setCloseClickListener(this);
            ((ViewGroup) topmostView).addView(this.f56666l);
        }
        Utils.removeFromParent(webView);
        this.f56666l.addView(webView);
        k(this.f56666l, z10);
        m(mraidOrientationProperties);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean y(WebView webView, k kVar, l lVar) {
        i7.a aVar = this.f56665k;
        if (aVar == null || aVar.getParent() == null) {
            View topmostView = MraidUtils.getTopmostView(peekContext(), this);
            if (!(topmostView instanceof ViewGroup)) {
                MraidLog.e("MraidView", "Can't add resized view because can't find required parent", new Object[0]);
                return false;
            }
            i7.a aVar2 = new i7.a(getContext());
            this.f56665k = aVar2;
            aVar2.setCloseClickListener(this);
            ((ViewGroup) topmostView).addView(this.f56665k);
        }
        Utils.removeFromParent(webView);
        this.f56665k.addView(webView);
        IabElementStyle iabElementStyleResolveDefCloseStyle = Assets.resolveDefCloseStyle(getContext(), this.B);
        iabElementStyleResolveDefCloseStyle.setHorizontalPosition(Integer.valueOf(kVar.f56652e.getGravity() & 7));
        iabElementStyleResolveDefCloseStyle.setVerticalPosition(Integer.valueOf(kVar.f56652e.getGravity() & 112));
        this.f56665k.setCloseStyle(iabElementStyleResolveDefCloseStyle);
        this.f56665k.setCloseVisibility(false, this.f56674t);
        n(kVar, lVar);
        return true;
    }

    void V() {
        if (this.f56664j.isOpenNotified() || !this.f56678x) {
            Utils.onUiThread(new d());
        } else {
            X();
        }
    }

    boolean a0() {
        return this.f56664j.isInterstitial();
    }

    @Override // i7.a
    public boolean canBeClosed() {
        if (getOnScreenTimeMs() > MraidUtils.f56557a || this.f56664j.isReceivedJsError()) {
            return true;
        }
        if (this.f56677w || !this.f56664j.isUseCustomClose()) {
            return super.canBeClosed();
        }
        return false;
    }

    @Override // e7.d
    public void clickHandleCanceled() {
        setLoadingVisible(false);
    }

    @Override // e7.d
    public void clickHandleError() {
        setLoadingVisible(false);
    }

    @Override // e7.d
    public void clickHandled() {
        setLoadingVisible(false);
    }

    public void destroy() {
        this.f56670p = null;
        this.f56668n = null;
        Activity activityPeekActivity = peekActivity();
        if (activityPeekActivity != null) {
            i(activityPeekActivity);
        }
        j(this.f56665k);
        j(this.f56666l);
        this.f56664j.destroy();
        e7.n nVar = this.G;
        if (nVar != null) {
            nVar.detach();
        }
    }

    public void load(@Nullable String str) {
        MraidAdMeasurer mraidAdMeasurer = this.f56671q;
        if (mraidAdMeasurer != null && str != null) {
            str = mraidAdMeasurer.prepareCreativeForMeasure(str);
        }
        int i10 = e.f56703a[this.f56672r.ordinal()];
        if (i10 == 1) {
            U(str);
            return;
        }
        if (i10 == 2) {
            this.f56669o = str;
            h0();
        } else {
            if (i10 != 3) {
                return;
            }
            h0();
            U(str);
        }
    }

    @Override // i7.a.InterfaceC0782a
    public void onCloseClick() {
        V();
    }

    @Override // i7.a.InterfaceC0782a
    public void onCountDownFinish() {
        if (!this.f56664j.isOpenNotified() && this.f56679y && this.f56675u == 0.0f) {
            X();
        }
    }

    @Nullable
    public Activity peekActivity() {
        WeakReference weakReference = this.f56668n;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    @NonNull
    public Context peekContext() {
        Activity activityPeekActivity = peekActivity();
        return activityPeekActivity == null ? getContext() : activityPeekActivity;
    }

    public void setLastInteractedActivity(@Nullable Activity activity) {
        if (activity != null) {
            this.f56668n = new WeakReference(activity);
            this.f56663i.setBaseContext(activity);
        }
    }

    public void setLoadingVisible(boolean z10) {
        if (!z10) {
            e7.j jVar = this.f56667m;
            if (jVar != null) {
                jVar.setVisibility(8);
                return;
            }
            return;
        }
        if (this.f56667m == null) {
            e7.j jVar2 = new e7.j(null);
            this.f56667m = jVar2;
            jVar2.attach(getContext(), this, this.D);
        }
        this.f56667m.setVisibility(0);
        this.f56667m.bringToFront();
    }

    public void show(@Nullable Activity activity) {
        int i10 = e.f56703a[this.f56672r.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                if (a0()) {
                    l0();
                }
                U(this.f56669o);
                this.f56669o = null;
            } else if (i10 == 3) {
                if (c0()) {
                    if (a0()) {
                        k(this, this.f56664j.isUseCustomClose());
                    }
                } else if (a0()) {
                    l0();
                }
            }
        } else if (a0()) {
            k(this, this.f56664j.isUseCustomClose());
        }
        this.f56664j.show();
        setLastInteractedActivity(activity);
        m(this.f56664j.getLastOrientationProperties());
    }

    private m(Context context, a aVar) {
        super(context);
        this.f56680z = new AtomicBoolean(false);
        this.F = false;
        this.f56663i = new MutableContextWrapper(context);
        this.f56670p = aVar.f56687g;
        this.f56672r = aVar.f56682b;
        this.f56673s = aVar.f56693m;
        this.f56674t = aVar.f56694n;
        float f10 = aVar.f56695o;
        this.f56675u = f10;
        this.f56676v = aVar.f56696p;
        this.f56677w = aVar.f56697q;
        this.f56678x = aVar.f56698r;
        this.f56679y = aVar.f56699s;
        MraidAdMeasurer mraidAdMeasurer = aVar.f56688h;
        this.f56671q = mraidAdMeasurer;
        this.B = aVar.f56689i;
        this.C = aVar.f56690j;
        this.D = aVar.f56691k;
        IabElementStyle iabElementStyle = aVar.f56692l;
        this.E = iabElementStyle;
        io.bidmachine.iab.mraid.b bVarBuild = new b.C0826b(context.getApplicationContext(), aVar.f56681a, new f(this, null)).setBaseUrl(aVar.f56683c).setProductLink(aVar.f56684d).setAllowedNativeFeatures(aVar.f56686f).setPageFinishedScript(aVar.f56685e).build();
        this.f56664j = bVarBuild;
        addView(bVarBuild, new FrameLayout.LayoutParams(-1, -1, 17));
        if (f10 > 0.0f) {
            e7.l lVar = new e7.l(null);
            this.H = lVar;
            lVar.attach(context, this, iabElementStyle);
            e7.n nVar = new e7.n(this, new b());
            this.G = nVar;
            nVar.setTime(f10);
        }
        this.A = new c();
        setCloseClickListener(this);
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.registerAdContainer(this);
            mraidAdMeasurer.registerAdView(bVarBuild.getWebView());
        }
    }
}
