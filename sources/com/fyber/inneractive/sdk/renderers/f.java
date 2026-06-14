package com.fyber.inneractive.sdk.renderers;

import android.content.Context;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.flow.t0;
import com.fyber.inneractive.sdk.flow.u0;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends d0 {
    public f(com.fyber.inneractive.sdk.player.t tVar) {
        super(tVar);
    }

    @Override // com.fyber.inneractive.sdk.renderers.d0
    public final com.fyber.inneractive.sdk.player.ui.m a(Context context, com.fyber.inneractive.sdk.config.global.r rVar) {
        if (this.f18592b == null) {
            this.f18592b = new com.fyber.inneractive.sdk.player.ui.i(context, new com.fyber.inneractive.sdk.player.ui.f(), this.f18593c, rVar, a());
        }
        return this.f18592b;
    }

    @Override // com.fyber.inneractive.sdk.renderers.d0
    public final void b() {
        this.f18593c.getClass();
    }

    @Override // com.fyber.inneractive.sdk.renderers.d0
    public final com.fyber.inneractive.sdk.player.controller.b a(InneractiveAdSpot inneractiveAdSpot, t0 t0Var) {
        if (this.f18591a == null) {
            Object selectedUnitController = inneractiveAdSpot.getSelectedUnitController();
            this.f18591a = new com.fyber.inneractive.sdk.player.controller.g(this.f18593c, this.f18592b, inneractiveAdSpot.getAdContent().f15971d, t0Var.f15970c, selectedUnitController instanceof u0 ? ((u0) selectedUnitController).isOverlayOutside() : false, IAConfigManager.O.f15240k || t0Var.f15973f, a());
        }
        return this.f18591a;
    }

    @Override // com.fyber.inneractive.sdk.renderers.d0
    public final void a(com.fyber.inneractive.sdk.player.e eVar) {
        this.f18593c.getClass();
        eVar.a();
    }
}
