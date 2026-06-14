package com.hyprmx.android.sdk.banner;

import android.webkit.WebView;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f31596a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(o oVar, jc.c cVar) {
        super(2, cVar);
        this.f31596a = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new k(this.f31596a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        g0 g0Var;
        com.hyprmx.android.sdk.om.a aVarO;
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        p pVar = (p) this.f31596a.f31607b.get();
        if (pVar != null && (g0Var = ((d0) pVar).f31565a) != null) {
            HyprMXLog.d("startOMSession ");
            HyprMXBannerView hyprMXBannerView = g0Var.f31582b;
            com.hyprmx.android.sdk.core.x xVar = com.hyprmx.android.sdk.core.n0.f31712a.f31662i;
            hyprMXBannerView.omSession = (xVar == null || (aVarO = xVar.f31753a.o()) == null) ? null : new com.hyprmx.android.sdk.om.b(aVarO.f32013a);
            com.hyprmx.android.sdk.om.b bVar = g0Var.f31582b.omSession;
            if (bVar != null) {
                com.hyprmx.android.sdk.webview.d dVar = g0Var.f31582b.webView;
                if (dVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webView");
                    dVar = null;
                }
                WebView webView = dVar.getWebView();
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter("", "contentUrl");
                Intrinsics.checkNotNullParameter("", "customReferenceData");
                com.iab.omid.library.jungroup.adsession.k kVar = bVar.f32016a;
                com.iab.omid.library.jungroup.utils.i.a("Partner is null", kVar);
                com.iab.omid.library.jungroup.utils.i.a("WebView is null", webView);
                com.iab.omid.library.jungroup.adsession.d dVar2 = new com.iab.omid.library.jungroup.adsession.d(kVar, webView, "", "");
                com.iab.omid.library.jungroup.adsession.c cVarA = com.iab.omid.library.jungroup.adsession.c.a(com.iab.omid.library.jungroup.adsession.f.HTML_DISPLAY, com.iab.omid.library.jungroup.adsession.i.ONE_PIXEL, com.iab.omid.library.jungroup.adsession.j.NATIVE, com.iab.omid.library.jungroup.adsession.j.NONE);
                if (!com.iab.omid.library.jungroup.a.f33306a.f33354a) {
                    throw new IllegalStateException("Method called before OM SDK activation");
                }
                com.iab.omid.library.jungroup.adsession.l lVar = new com.iab.omid.library.jungroup.adsession.l(cVarA, dVar2);
                bVar.f32017b = lVar;
                lVar.a(webView);
                com.iab.omid.library.jungroup.adsession.l lVar2 = bVar.f32017b;
                if (lVar2 != null) {
                    lVar2.b();
                }
                com.iab.omid.library.jungroup.adsession.l lVar3 = bVar.f32017b;
                com.iab.omid.library.jungroup.utils.i.a("AdSession is null", lVar3);
                com.iab.omid.library.jungroup.publisher.b bVar2 = lVar3.f33347e;
                if (bVar2.f33395c != null) {
                    throw new IllegalStateException("AdEvents already exists for AdSession");
                }
                boolean z10 = lVar3.f33349g;
                if (z10) {
                    throw new IllegalStateException("AdSession is finished");
                }
                com.iab.omid.library.jungroup.adsession.a aVar = new com.iab.omid.library.jungroup.adsession.a(lVar3);
                bVar2.f33395c = aVar;
                bVar.f32018c = aVar;
                if (z10) {
                    throw new IllegalStateException("AdSession is finished");
                }
                if (!lVar3.c()) {
                    throw new IllegalStateException("Impression event is not expected from the Native AdSession");
                }
                if (!lVar3.f33348f || lVar3.f33349g) {
                    try {
                        lVar3.b();
                    } catch (Exception unused) {
                    }
                }
                com.iab.omid.library.jungroup.adsession.l lVar4 = aVar.f33307a;
                if (lVar4.f33348f && !lVar4.f33349g) {
                    if (lVar4.f33351i) {
                        throw new IllegalStateException("Impression event can only be sent once");
                    }
                    com.iab.omid.library.jungroup.publisher.b bVar3 = lVar4.f33347e;
                    com.iab.omid.library.jungroup.internal.i.f33382a.a(bVar3.c(), "publishImpressionEvent", bVar3.f33393a);
                    lVar4.f33351i = true;
                }
                com.iab.omid.library.jungroup.adsession.a aVar2 = bVar.f32018c;
                if (aVar2 != null) {
                    com.iab.omid.library.jungroup.adsession.l lVar5 = aVar2.f33307a;
                    if (!lVar5.f33348f) {
                        throw new IllegalStateException("AdSession is not started");
                    }
                    if (lVar5.f33349g) {
                        throw new IllegalStateException("AdSession is finished");
                    }
                    if (!lVar5.c()) {
                        throw new IllegalStateException("Impression event is not expected from the Native AdSession");
                    }
                    com.iab.omid.library.jungroup.adsession.l lVar6 = aVar2.f33307a;
                    if (lVar6.f33352j) {
                        throw new IllegalStateException("Loaded event can only be sent once");
                    }
                    com.iab.omid.library.jungroup.publisher.b bVar4 = lVar6.f33347e;
                    com.iab.omid.library.jungroup.internal.i.f33382a.a(bVar4.c(), "publishLoadedEvent", null, bVar4.f33393a);
                    lVar6.f33352j = true;
                }
            }
        }
        return kotlin.m.f77947a;
    }
}
