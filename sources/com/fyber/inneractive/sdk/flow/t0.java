package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class t0 extends w {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.t f15916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15917j;

    public t0(com.fyber.inneractive.sdk.config.s0 s0Var, com.fyber.inneractive.sdk.config.global.r rVar, com.fyber.inneractive.sdk.response.g gVar, InneractiveAdRequest inneractiveAdRequest) {
        super(s0Var, rVar);
        this.f15917j = false;
        this.f15969b = gVar;
        this.f15968a = inneractiveAdRequest;
    }

    @Override // com.fyber.inneractive.sdk.flow.x
    public final boolean c() {
        com.fyber.inneractive.sdk.config.t0 t0Var;
        com.fyber.inneractive.sdk.config.s0 s0Var = this.f15971d;
        if (s0Var == null || (t0Var = ((com.fyber.inneractive.sdk.config.r0) s0Var).f15372f) == null) {
            IAlog.f("%s : isFullscreenAd() called with unit config: %s or mUnitConfig.getVideo is null", IAlog.a(this), this.f15971d);
            return false;
        }
        UnitDisplayType unitDisplayType = t0Var.f15432j;
        return UnitDisplayType.INTERSTITIAL.equals(unitDisplayType) || UnitDisplayType.REWARDED.equals(unitDisplayType) || UnitDisplayType.VERTICAL.equals(unitDisplayType);
    }

    @Override // com.fyber.inneractive.sdk.flow.x
    public final void destroy() {
        com.fyber.inneractive.sdk.player.n nVar;
        if (this.f15948g != null && c()) {
            com.fyber.inneractive.sdk.web.v0 v0Var = this.f15948g;
            v0Var.f19006y = true;
            v0Var.D = false;
            v0Var.f18983b.f16009h.remove(v0Var);
            v0Var.f18990i = null;
            IAlog.a("destroy internalStoreWebpageController", new Object[0]);
            this.f15948g = null;
        }
        com.fyber.inneractive.sdk.player.t tVar = this.f15916i;
        if (tVar != null) {
            com.fyber.inneractive.sdk.player.b bVar = tVar.f18260a;
            if (bVar != null && (nVar = bVar.f16367b) != null) {
                nVar.f18192i = true;
                IAlog.a("IAMediaPlayerFlowManager: destroy", new Object[0]);
                nVar.a();
                com.fyber.inneractive.sdk.flow.endcard.b bVarA = nVar.f18250t.f15598b.a();
                if (bVarA != null) {
                    bVarA.destroy();
                }
                if (nVar.f18184a != null) {
                    IAlog.a("%s : destroy() : playerController being destroyed", com.fyber.inneractive.sdk.player.f.class.getSimpleName());
                    nVar.f18184a.a();
                    nVar.f18184a = null;
                }
                nVar.f18195l = null;
                com.fyber.inneractive.sdk.flow.endcard.k kVar = nVar.f18250t;
                if (kVar != null) {
                    com.fyber.inneractive.sdk.flow.endcard.m mVar = kVar.f15598b;
                    Iterator it = mVar.f15633a.iterator();
                    while (it.hasNext()) {
                        ((com.fyber.inneractive.sdk.flow.endcard.b) it.next()).destroy();
                    }
                    mVar.f15633a.clear();
                    mVar.f15634b.clear();
                    mVar.f15635c = -1;
                }
                com.fyber.inneractive.sdk.player.ui.remote.g gVar = nVar.f18251u;
                if (gVar != null) {
                    gVar.f18340a.a();
                }
                com.fyber.inneractive.sdk.flow.storepromo.b bVar2 = nVar.f18252v;
                if (bVar2 != null) {
                    bVar2.f15806a.a();
                    bVar2.a();
                    bVar2.f15810e = null;
                    bVar2.f15813h.clear();
                }
            }
            this.f15916i = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.x
    public final boolean e() {
        return this.f15916i != null;
    }

    @Override // com.fyber.inneractive.sdk.flow.x
    public boolean isVideoAd() {
        return true;
    }
}
