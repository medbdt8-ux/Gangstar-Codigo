package com.hyprmx.android.sdk.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import com.hyprmx.android.sdk.banner.HyprMXBannerSize;
import com.hyprmx.android.sdk.core.HyprMX;
import com.hyprmx.android.sdk.core.HyprMXErrors;
import com.hyprmx.android.sdk.core.HyprMXIf;
import com.hyprmx.android.sdk.core.HyprMXState;
import com.hyprmx.android.sdk.placement.HyprMXLoadAdListener;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.h1;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public final class HyprMXBannerView extends FrameLayout implements kotlinx.coroutines.s, HyprMXBannerAd {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(HyprMXBannerView.class, "attachedToWindow", "getAttachedToWindow()Z", 0))};
    private final /* synthetic */ kotlinx.coroutines.s $$delegate_0;

    @NotNull
    private final kotlin.f _bannerView$delegate;

    @NotNull
    private final kotlin.f _overlayAdapterListener$delegate;

    @NotNull
    private final kotlin.f _visibilityChangedListener$delegate;

    @Keep
    @Nullable
    private HyprMXBannerSize adSize;

    @NotNull
    private final kotlin.properties.e attachedToWindow$delegate;

    @NotNull
    private HyprMXIf hyprMX;

    @Keep
    @Nullable
    private HyprMXBannerListener listener;

    @Nullable
    private com.hyprmx.android.sdk.om.b omSession;

    @Keep
    @NotNull
    private String placementName;

    @Nullable
    private u presenter;

    @Nullable
    private com.hyprmx.android.sdk.presentation.r presenterFactory;

    @Nullable
    private oc.l result;
    private boolean useCustomSize;

    @NotNull
    private final kotlin.f visibilityTracker$delegate;
    private com.hyprmx.android.sdk.webview.d webView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HyprMXBannerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final boolean getAttachedToWindow() {
        return ((Boolean) this.attachedToWindow$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    @VisibleForTesting
    public static /* synthetic */ void getHyprMX$HyprMX_Mobile_Android_SDK_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getPresenter$HyprMX_Mobile_Android_SDK_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getPresenterFactory$HyprMX_Mobile_Android_SDK_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u0 getVisibilityTracker() {
        return (u0) this.visibilityTracker$delegate.getValue();
    }

    private final g0 get_bannerView() {
        return (g0) this._bannerView$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i0 get_overlayAdapterListener() {
        return (i0) this._overlayAdapterListener$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k0 get_visibilityChangedListener() {
        return (k0) this._visibilityChangedListener$delegate.getValue();
    }

    private final void internalLoadAd(String str, oc.l lVar) {
        int width = getWidth();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        float fB = com.hyprmx.android.sdk.utility.z.b(width, context);
        int height = getHeight();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        float fB2 = com.hyprmx.android.sdk.utility.z.b(height, context2);
        HyprMXLog.d("\n      HyprMXBannerView.loadAd \n          HyprMX = " + HyprMX.INSTANCE.getInitializationState() + "\n          placementName = " + getPlacementName() + "\n          definedSize = " + getAdSize() + "\n          actualWidth = " + fB + "\n          actualHeight = " + fB2 + "\n          useCustomSize = " + this.useCustomSize + "\n      ");
        if (this.hyprMX.getInitializationState() != HyprMXState.INITIALIZATION_COMPLETE) {
            HyprMXLog.e(HyprMXErrors.SDK_NOT_INITIALIZED.toString());
            lVar.invoke(Boolean.FALSE);
            return;
        }
        if (kotlin.text.j.isBlank(getPlacementName())) {
            HyprMXLog.e(HyprMXErrors.PLACEMENT_NAME_NOT_SET.toString());
            lVar.invoke(Boolean.FALSE);
            return;
        }
        HyprMXBannerSize adSize = getAdSize();
        if (adSize == null) {
            if (!this.useCustomSize) {
                HyprMXLog.e(HyprMXErrors.AD_SIZE_NOT_SET.toString());
                lVar.invoke(Boolean.FALSE);
                return;
            }
            adSize = new HyprMXBannerSize.HyprMXAdSizeCustom(kotlin.math.b.roundToInt(fB), kotlin.math.b.roundToInt(fB2));
        }
        this.result = lVar;
        u uVar = this.presenter;
        if (uVar != null) {
            ((d0) uVar).a(adSize, fB, fB2, str);
            return;
        }
        d0 d0Var = null;
        prepareWebView$default(this, false, 1, null);
        com.hyprmx.android.sdk.presentation.r presenterFactory$HyprMX_Mobile_Android_SDK_release = getPresenterFactory$HyprMX_Mobile_Android_SDK_release();
        if (presenterFactory$HyprMX_Mobile_Android_SDK_release != null) {
            g0 g0Var = get_bannerView();
            String placementName = getPlacementName();
            com.hyprmx.android.sdk.presentation.k kVar = (com.hyprmx.android.sdk.presentation.k) presenterFactory$HyprMX_Mobile_Android_SDK_release;
            Intrinsics.checkNotNullParameter(placementName, "placementName");
            com.hyprmx.android.sdk.core.js.a aVar = kVar.f32205a;
            kotlinx.coroutines.s sVar = kVar.f32206b;
            com.hyprmx.android.sdk.presentation.l lVarA = com.hyprmx.android.sdk.presentation.q.a(aVar, placementName);
            d0 d0Var2 = new d0(g0Var, placementName, aVar, sVar, lVarA, new com.hyprmx.android.sdk.mvp.b(lVarA, sVar), new q(lVarA));
            int width2 = getWidth();
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            float fB3 = com.hyprmx.android.sdk.utility.z.b(width2, context3);
            int height2 = getHeight();
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "context");
            d0Var2.f31566b.b(fB3, com.hyprmx.android.sdk.utility.z.b(height2, context4));
            d0Var2.f31566b.b(getAttachedToWindow());
            d0Var2.f31566b.a(getVisibility());
            com.hyprmx.android.sdk.webview.d dVar = this.webView;
            if (dVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                dVar = null;
            }
            dVar.a(d0Var2.f31566b.a(), (String) null);
            d0Var2.a(adSize, fB, fB2, str);
            d0Var = d0Var2;
        }
        this.presenter = d0Var;
    }

    public static /* synthetic */ void internalLoadAd$default(HyprMXBannerView hyprMXBannerView, String str, oc.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        hyprMXBannerView.internalLoadAd(str, lVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void prepareWebView(boolean r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L15
            com.hyprmx.android.sdk.webview.d r5 = r4.webView
            if (r5 != 0) goto Ld
            java.lang.String r5 = "webView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r5 = r0
        Ld:
            int r5 = r4.indexOfChild(r5)
            r1 = -1
            if (r5 == r1) goto L15
            goto L35
        L15:
            com.hyprmx.android.sdk.webview.d r5 = new com.hyprmx.android.sdk.webview.d
            android.content.Context r1 = r4.getContext()
            java.lang.String r2 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            android.content.Context r3 = r4.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            android.webkit.WebView r2 = com.hyprmx.android.sdk.webview.j.a(r3)
            r3 = 14
            r5.<init>(r1, r0, r2, r3)
            r4.webView = r5
            r4.addView(r5)
        L35:
            r4.updateWebViewSize()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.banner.HyprMXBannerView.prepareWebView(boolean):void");
    }

    public static /* synthetic */ void prepareWebView$default(HyprMXBannerView hyprMXBannerView, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        hyprMXBannerView.prepareWebView(z10);
    }

    private final void setAttachedToWindow(boolean z10) {
        this.attachedToWindow$delegate.setValue(this, $$delegatedProperties[0], Boolean.valueOf(z10));
    }

    private final void trackContainerVisibility() {
        setTag(Integer.valueOf(getVisibility()));
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.hyprmx.android.sdk.banner.w0
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                HyprMXBannerView.trackContainerVisibility$lambda$4(this.f31624a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trackContainerVisibility$lambda$4(HyprMXBannerView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int visibility = this$0.getVisibility();
        Object tag = this$0.getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
        if (((Integer) tag).intValue() != visibility) {
            this$0.setTag(Integer.valueOf(this$0.getVisibility()));
            u uVar = this$0.presenter;
            if (uVar != null) {
                ((d0) uVar).f31566b.a(this$0.getVisibility());
            }
        }
    }

    private final void updateWebViewSize() {
        HyprMXBannerSize adSize = getAdSize();
        if (adSize != null) {
            HyprMXLog.d("Updating webview banner with size: " + adSize.getWidth() + ", " + adSize.getHeight());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(com.hyprmx.android.sdk.utility.z.a(adSize.getWidth(), getContext()), com.hyprmx.android.sdk.utility.z.a(adSize.getHeight(), getContext()));
            layoutParams.gravity = 17;
            com.hyprmx.android.sdk.webview.d dVar = this.webView;
            if (dVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                dVar = null;
            }
            dVar.setLayoutParams(layoutParams);
        }
    }

    @VisibleForTesting
    public final void cleanup$HyprMX_Mobile_Android_SDK_release() {
        g0 g0Var = get_bannerView();
        g0Var.getClass();
        HyprMXLog.d("finishOMSession ");
        com.hyprmx.android.sdk.om.b bVar = g0Var.f31582b.omSession;
        if (bVar != null) {
            com.iab.omid.library.jungroup.adsession.l lVar = bVar.f32017b;
            if (lVar != null) {
                lVar.a();
            }
            bVar.f32017b = null;
        }
        g0Var.f31582b.omSession = null;
        g0Var.f31582b.setListener(null);
        u presenter$HyprMX_Mobile_Android_SDK_release = g0Var.f31582b.getPresenter$HyprMX_Mobile_Android_SDK_release();
        if (presenter$HyprMX_Mobile_Android_SDK_release != null) {
            d0 d0Var = (d0) presenter$HyprMX_Mobile_Android_SDK_release;
            d0Var.f31566b.destroy();
            d0Var.f31565a = null;
        }
        u presenter$HyprMX_Mobile_Android_SDK_release2 = g0Var.f31582b.getPresenter$HyprMX_Mobile_Android_SDK_release();
        if (presenter$HyprMX_Mobile_Android_SDK_release2 != null) {
            ((d0) presenter$HyprMX_Mobile_Android_SDK_release2).f31565a = null;
        }
        g0Var.f31582b.setPresenter$HyprMX_Mobile_Android_SDK_release(null);
        t0 t0Var = (t0) g0Var.f31582b.getVisibilityTracker();
        Job job = t0Var.f31620b;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            t0Var.f31620b = null;
        }
        HyprMXBannerView hyprMXBannerView = g0Var.f31582b;
        BuildersKt__Builders_commonKt.launch$default(hyprMXBannerView, null, null, new e0(hyprMXBannerView, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.banner.HyprMXBannerAd
    @Keep
    public void destroy() {
        cleanup$HyprMX_Mobile_Android_SDK_release();
    }

    @Override // com.hyprmx.android.sdk.banner.HyprMXBannerAd
    @Nullable
    public HyprMXBannerSize getAdSize() {
        return this.adSize;
    }

    @Override // kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @NotNull
    public final HyprMXIf getHyprMX$HyprMX_Mobile_Android_SDK_release() {
        return this.hyprMX;
    }

    @Override // com.hyprmx.android.sdk.banner.HyprMXBannerAd
    @Nullable
    public HyprMXBannerListener getListener() {
        return this.listener;
    }

    @Override // com.hyprmx.android.sdk.banner.HyprMXBannerAd
    @NotNull
    public String getPlacementName() {
        return this.placementName;
    }

    @Nullable
    public final u getPresenter$HyprMX_Mobile_Android_SDK_release() {
        return this.presenter;
    }

    @Nullable
    public final com.hyprmx.android.sdk.presentation.r getPresenterFactory$HyprMX_Mobile_Android_SDK_release() {
        com.hyprmx.android.sdk.presentation.r rVar = this.presenterFactory;
        if (rVar != null) {
            return rVar;
        }
        com.hyprmx.android.sdk.core.x xVar = com.hyprmx.android.sdk.core.n0.f31712a.f31662i;
        if (xVar != null) {
            return xVar.f31753a.j();
        }
        return null;
    }

    public final boolean getUseCustomSize$HyprMX_Mobile_Android_SDK_release() {
        return this.useCustomSize;
    }

    @Override // com.hyprmx.android.sdk.banner.HyprMXBannerAd
    @Keep
    @Nullable
    public Object loadAd(@NotNull String str, @NotNull jc.c<? super Boolean> cVar) {
        jc.e eVar = new jc.e(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        loadAd(str, new o0(eVar));
        Object orThrow = eVar.getOrThrow();
        if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return orThrow;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        StringBuilder sb2 = new StringBuilder("onAttachedToWindow ");
        u uVar = this.presenter;
        sb2.append(uVar != null ? ((d0) uVar).f31566b.a() : null);
        HyprMXLog.d(sb2.toString());
        setAttachedToWindow(true);
        trackContainerVisibility();
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        StringBuilder sb2 = new StringBuilder("onDetachedFromWindow ");
        u uVar = this.presenter;
        sb2.append(uVar != null ? ((d0) uVar).f31566b.a() : null);
        HyprMXLog.d(sb2.toString());
        setAttachedToWindow(false);
        t0 t0Var = (t0) getVisibilityTracker();
        Job job = t0Var.f31620b;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            t0Var.f31620b = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (z10) {
            StringBuilder sb2 = new StringBuilder("onLayout (");
            int width = getWidth();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            sb2.append(com.hyprmx.android.sdk.utility.z.b(width, context));
            sb2.append(", ");
            int height = getHeight();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            sb2.append(com.hyprmx.android.sdk.utility.z.b(height, context2));
            sb2.append(") for ");
            u uVar = this.presenter;
            sb2.append(uVar != null ? ((d0) uVar).f31566b.a() : null);
            HyprMXLog.d(sb2.toString());
            u uVar2 = this.presenter;
            if (uVar2 != null) {
                int width2 = getWidth();
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "context");
                float fB = com.hyprmx.android.sdk.utility.z.b(width2, context3);
                int height2 = getHeight();
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "context");
                ((d0) uVar2).f31566b.b(fB, com.hyprmx.android.sdk.utility.z.b(height2, context4));
            }
        }
        super.onLayout(z10, i10, i11, i12, i13);
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NotNull View changedView, int i10) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i10);
        u uVar = this.presenter;
        if (uVar != null) {
            ((d0) uVar).f31566b.a(i10);
        }
    }

    @Override // com.hyprmx.android.sdk.banner.HyprMXBannerAd
    public void setAdSize(@Nullable HyprMXBannerSize hyprMXBannerSize) {
        this.adSize = hyprMXBannerSize;
    }

    public final void setHyprMX$HyprMX_Mobile_Android_SDK_release(@NotNull HyprMXIf hyprMXIf) {
        Intrinsics.checkNotNullParameter(hyprMXIf, "<set-?>");
        this.hyprMX = hyprMXIf;
    }

    @Override // com.hyprmx.android.sdk.banner.HyprMXBannerAd
    public void setListener(@Nullable HyprMXBannerListener hyprMXBannerListener) {
        this.listener = hyprMXBannerListener;
    }

    @Override // com.hyprmx.android.sdk.banner.HyprMXBannerAd
    public void setPlacementName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.placementName = str;
    }

    public final void setPresenter$HyprMX_Mobile_Android_SDK_release(@Nullable u uVar) {
        this.presenter = uVar;
    }

    public final void setPresenterFactory$HyprMX_Mobile_Android_SDK_release(@Nullable com.hyprmx.android.sdk.presentation.r rVar) {
        this.presenterFactory = rVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HyprMXBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.hyprmx.android.sdk.banner.HyprMXBannerAd
    @Keep
    @Nullable
    public Object loadAd(@NotNull jc.c<? super Boolean> cVar) {
        jc.e eVar = new jc.e(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        loadAd(new p0(eVar));
        Object orThrow = eVar.getOrThrow();
        if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return orThrow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HyprMXBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        kotlin.properties.a aVar = kotlin.properties.a.f77955a;
        this.attachedToWindow$delegate = new q0(Boolean.FALSE, this);
        this.hyprMX = HyprMX.INSTANCE;
        this.visibilityTracker$delegate = kotlin.g.lazy(new r0(this));
        this._bannerView$delegate = kotlin.g.lazy(new h0(context, this));
        this._overlayAdapterListener$delegate = kotlin.g.lazy(new j0(this));
        this._visibilityChangedListener$delegate = kotlin.g.lazy(new l0(this));
        this.placementName = "";
        if (attributeSet != null) {
            HyprMXBannerSize hyprMXBannerSizeA = h1.a(context, attributeSet);
            if (hyprMXBannerSizeA != null) {
                if (hyprMXBannerSizeA instanceof HyprMXBannerSize.HyprMXAdSizeCustom) {
                    this.useCustomSize = true;
                } else {
                    setAdSize(hyprMXBannerSizeA);
                }
            }
            String strB = h1.b(context, attributeSet);
            if (strB != null) {
                setPlacementName(strB);
            }
        }
        prepareWebView(true);
    }

    @Override // com.hyprmx.android.sdk.banner.HyprMXBannerAd
    @Keep
    public void loadAd(@NotNull HyprMXLoadAdListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        internalLoadAd$default(this, null, new m0(listener), 1, null);
    }

    public /* synthetic */ HyprMXBannerView(Context context, AttributeSet attributeSet, int i10, int i11, kotlin.jvm.internal.l lVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    @Override // com.hyprmx.android.sdk.banner.HyprMXBannerAd
    @Keep
    public void loadAd(@NotNull String bidResponse, @NotNull HyprMXLoadAdListener listener) {
        Intrinsics.checkNotNullParameter(bidResponse, "bidResponse");
        Intrinsics.checkNotNullParameter(listener, "listener");
        internalLoadAd(bidResponse, new n0(listener));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Keep
    public HyprMXBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull String placementName, @NotNull HyprMXBannerSize adSize) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(adSize, "adSize");
        setPlacementName(placementName);
        setAdSize(adSize);
    }

    public /* synthetic */ HyprMXBannerView(Context context, AttributeSet attributeSet, String str, HyprMXBannerSize hyprMXBannerSize, int i10, kotlin.jvm.internal.l lVar) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, str, hyprMXBannerSize);
    }
}
