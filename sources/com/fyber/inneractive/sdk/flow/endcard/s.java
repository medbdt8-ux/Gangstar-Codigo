package com.fyber.inneractive.sdk.flow.endcard;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.q0;

/* JADX INFO: loaded from: classes5.dex */
public final class s implements com.fyber.inneractive.sdk.web.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f15646a;

    public s(u uVar) {
        this.f15646a = uVar;
    }

    @Override // com.fyber.inneractive.sdk.web.g
    public final void a(com.fyber.inneractive.sdk.web.i iVar) {
        IAlog.a("%s End-Card loaded", this.f15646a.f15577a);
        this.f15646a.f15654h.set(false);
        u uVar = this.f15646a;
        uVar.getClass();
        boolean z10 = iVar != null;
        uVar.f15652f = z10;
        com.fyber.inneractive.sdk.web.m mVar = z10 ? iVar.f18903b : null;
        String str = IAConfigManager.O.H.f15160e;
        if (!uVar.f() || mVar == null || TextUtils.isEmpty(str)) {
            uVar.f15578b.m();
        } else {
            q0.a(mVar, str, uVar);
        }
    }

    @Override // com.fyber.inneractive.sdk.web.g
    public final void a(com.fyber.inneractive.sdk.web.i iVar, InneractiveInfrastructureError inneractiveInfrastructureError) {
        IAlog.f("%s End-Card failed to load!", this.f15646a.f15577a);
        this.f15646a.f15654h.set(false);
        u uVar = this.f15646a;
        uVar.f15652f = false;
        uVar.f15578b.a(inneractiveInfrastructureError);
    }
}
