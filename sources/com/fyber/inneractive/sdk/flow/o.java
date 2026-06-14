package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.external.NativeAdUnitController;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public abstract class o implements com.fyber.inneractive.sdk.interfaces.a, com.fyber.inneractive.sdk.interfaces.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.fyber.inneractive.sdk.interfaces.c f15780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f15781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.fyber.inneractive.sdk.config.global.r f15782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.fyber.inneractive.sdk.network.m f15783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15785f = false;

    public o(String str) {
        this.f15784e = str;
    }

    public void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar) {
    }

    public void b(InneractiveAdRequest inneractiveAdRequest) {
    }

    public final com.fyber.inneractive.sdk.response.e c() {
        com.fyber.inneractive.sdk.interfaces.c cVar = this.f15780a;
        if (cVar == null) {
            return null;
        }
        k kVar = (k) cVar;
        x xVar = kVar.f15687c;
        return xVar != null ? xVar.b() : kVar.f15686b;
    }

    public String d() {
        return IAlog.a(this);
    }

    public final void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar, InneractiveInfrastructureError inneractiveInfrastructureError) {
        if (IAlog.f18772a <= 3) {
            Thread.dumpStack();
        }
        IAlog.e("%sgot onAdRequestFailed! with: %s", d(), inneractiveInfrastructureError.getErrorCode());
        if (this.f15781b != null) {
            if (eVar != null && eVar.f18661i != null) {
                inneractiveInfrastructureError.setCause(new Exception(eVar.f18661i + ": " + eVar.f18662j));
            }
            ((e0) this.f15781b).a(inneractiveAdRequest, eVar, inneractiveInfrastructureError);
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.a
    public void a(InneractiveAdRequest inneractiveAdRequest) {
        x xVar;
        com.fyber.inneractive.sdk.response.e eVar;
        s0 s0Var;
        IAlog.e("%sgot onAdLoaded!", d());
        com.fyber.inneractive.sdk.interfaces.c cVar = this.f15780a;
        if (cVar != null) {
            n nVar = this.f15781b;
            if (nVar != null && (xVar = ((k) cVar).f15687c) != null) {
                e0 e0Var = (e0) nVar;
                if (e0Var.f15576a.f15682m.get()) {
                    IAlog.a("%s: onAdLoaded: spot is already destroyed", h0.a(e0Var.f15576a));
                    h0 h0Var = e0Var.f15576a;
                    p pVar = h0Var.f15681l;
                    h0Var.a(xVar);
                } else {
                    h0 h0Var2 = e0Var.f15576a;
                    if (!h0Var2.f15679j && (s0Var = h0Var2.f15675f) != null && s0Var.supportsRefresh()) {
                        if (e0Var.f15576a.f15675f.canRefreshAd()) {
                            h0 h0Var3 = e0Var.f15576a;
                            h0Var3.f15674e = xVar;
                            xVar.f15968a = inneractiveAdRequest;
                            g0 g0Var = h0Var3.f15678i;
                            if (g0Var != null) {
                                g0Var.onAdRefreshed(h0Var3);
                            } else {
                                s0 s0Var2 = h0Var3.f15675f;
                                if (s0Var2 instanceof InneractiveAdViewUnitController) {
                                    ((InneractiveAdViewUnitController) s0Var2).onAdRefreshed(h0Var3);
                                }
                            }
                        } else {
                            IAlog.a("%sad loaded successfully, but the selected unit controller has rejected the refresh!", h0.a(e0Var.f15576a));
                            h0 h0Var4 = e0Var.f15576a;
                            h0Var4.f15678i.onAdRefreshFailed(h0Var4, InneractiveErrorCode.CANCELLED);
                        }
                    } else {
                        h0 h0Var5 = e0Var.f15576a;
                        h0Var5.f15674e = xVar;
                        xVar.f15968a = inneractiveAdRequest;
                        for (s0 s0Var3 : h0Var5.f15676g) {
                            if (s0Var3.supports(h0Var5)) {
                                h0Var5.f15675f = s0Var3;
                                h0 h0Var6 = e0Var.f15576a;
                                InneractiveAdSpot.RequestListener requestListener = h0Var6.f15671b;
                                if (requestListener != null) {
                                    if (requestListener instanceof InneractiveAdSpot.NativeAdRequestListener) {
                                        InneractiveAdSpot.NativeAdRequestListener nativeAdRequestListener = (InneractiveAdSpot.NativeAdRequestListener) requestListener;
                                        s0 s0Var4 = h0Var6.f15675f;
                                        if ((xVar instanceof w0) && (s0Var4 instanceof NativeAdUnitController)) {
                                            w0 w0Var = (w0) xVar;
                                            w0Var.f15965v = (NativeAdUnitController) s0Var4;
                                            nativeAdRequestListener.onInneractiveSuccessfulNativeAdRequest(h0Var6, w0Var);
                                        } else {
                                            IAlog.b("%s: Invalid native response: controller or/and content mismatch", IAlog.a(h0Var6));
                                            nativeAdRequestListener.onInneractiveFailedAdRequest(h0Var6, InneractiveErrorCode.ERROR_CONFIGURATION_MISMATCH);
                                        }
                                    } else {
                                        requestListener.onInneractiveSuccessfulAdRequest(h0Var6);
                                    }
                                }
                                e0Var.f15576a.f15679j = false;
                            }
                        }
                        IAlog.a("%sCannot find appropriate unit controller for unit: %s", h0.a(e0Var.f15576a), e0Var.f15576a.f15674e.f15971d);
                        m mVar = e0Var.f15576a.f15677h;
                        com.fyber.inneractive.sdk.response.e eVarC = mVar != null ? mVar.c() : null;
                        e0Var.a(inneractiveAdRequest, eVarC, new InneractiveInfrastructureError(InneractiveErrorCode.INVALID_INPUT, i.COULD_NOT_SELECT_UNIT_CONTROLLER, new Exception("Cannot find appropriate unit controller for unit: " + e0Var.f15576a.f15674e.f15971d)));
                        h0 h0Var7 = e0Var.f15576a;
                        h0Var7.f15674e = null;
                        h0Var7.f15679j = false;
                    }
                    String str = e0Var.f15576a.f15670a;
                    com.fyber.inneractive.sdk.metrics.d dVar = com.fyber.inneractive.sdk.metrics.d.f16071d;
                    dVar.a(str).e();
                    dVar.a(str).b();
                    h0 h0Var8 = e0Var.f15576a;
                    x xVar2 = h0Var8.f15674e;
                    if (xVar2 != null && (eVar = xVar2.f15969b) != null && eVar.f18668p != null) {
                        x xVar3 = h0Var8.f15674e;
                        com.fyber.inneractive.sdk.response.e eVar2 = xVar3.f15969b;
                        new com.fyber.inneractive.sdk.metrics.c(eVar2, h0Var8.f15672c, h0Var8.f15670a, eVar2.f18668p, xVar3.f15970c.b()).a();
                    }
                }
            } else {
                IAlog.b("%sgot onAdLoaded! but content or listener is null", d());
            }
            this.f15780a = null;
        }
        b(inneractiveAdRequest);
    }

    @Override // com.fyber.inneractive.sdk.interfaces.a
    public final void a(InneractiveInfrastructureError inneractiveInfrastructureError) {
        x xVar;
        IAlog.e("%sgot onFailedLoading! with: %s", d(), inneractiveInfrastructureError);
        com.fyber.inneractive.sdk.interfaces.c cVar = this.f15780a;
        InneractiveAdRequest inneractiveAdRequest = (cVar == null || (xVar = ((k) cVar).f15687c) == null) ? null : xVar.f15968a;
        com.fyber.inneractive.sdk.response.e eVarC = c();
        IAlog.e("%sgot handleFailedLoading! with: %s", d(), inneractiveInfrastructureError);
        n nVar = this.f15781b;
        if (nVar != null) {
            ((e0) nVar).a(inneractiveAdRequest, eVarC, inneractiveInfrastructureError);
        }
        if (inneractiveInfrastructureError.getFyberMarketplaceAdLoadFailureReason() != i.NATIVE_AD_PARSING_ERROR) {
            a(inneractiveAdRequest, eVarC);
        }
    }

    public void a(boolean z10) {
        this.f15785f = true;
        com.fyber.inneractive.sdk.interfaces.c cVar = this.f15780a;
        if (cVar == null || !z10) {
            return;
        }
        cVar.cancel();
        x xVar = ((k) this.f15780a).f15687c;
        if (xVar != null) {
            xVar.destroy();
        }
        this.f15780a = null;
    }
}
