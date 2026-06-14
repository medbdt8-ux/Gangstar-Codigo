package com.fyber.inneractive.sdk.player.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.fyber.inneractive.sdk.config.s0;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.t0;
import com.fyber.inneractive.sdk.util.h1;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends s {
    public final t0 A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final o f18297y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public p f18298z;

    /* JADX WARN: Removed duplicated region for block: B:60:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public i(android.content.Context r22, com.fyber.inneractive.sdk.player.ui.a r23, com.fyber.inneractive.sdk.player.n r24, com.fyber.inneractive.sdk.config.global.r r25, java.lang.String r26) {
        /*
            Method dump skipped, instruction units count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.ui.i.<init>(android.content.Context, com.fyber.inneractive.sdk.player.ui.a, com.fyber.inneractive.sdk.player.n, com.fyber.inneractive.sdk.config.global.r, java.lang.String):void");
    }

    @Override // com.fyber.inneractive.sdk.player.ui.e, com.fyber.inneractive.sdk.player.ui.m
    public final boolean a() {
        p pVar = this.f18298z;
        return pVar != null && pVar.a();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void b(boolean z10) {
        this.f18297y.b(z10);
        if (a(this.f18298z)) {
            this.f18298z.b(z10);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void c(boolean z10) {
        this.f18297y.c(z10);
        if (a(this.f18298z)) {
            this.f18298z.c(z10);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void d(boolean z10) {
        this.f18297y.d(z10);
        if (a(this.f18298z)) {
            this.f18298z.d(z10);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void e(boolean z10) {
        if (a(this.f18298z)) {
            this.f18298z.e(z10);
        } else {
            this.f18297y.e(z10);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void f(boolean z10) {
        this.f18297y.f(z10);
        if (a(this.f18298z)) {
            this.f18298z.f(z10);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void g(boolean z10) {
        if (a(this.f18298z)) {
            this.f18298z.g(z10);
        } else {
            this.f18297y.g(z10);
        }
    }

    public InneractiveAdRequest getAdRequest() {
        t0 t0Var = this.A;
        if (t0Var != null) {
            return t0Var.f15968a;
        }
        return null;
    }

    public com.fyber.inneractive.sdk.response.e getAdResponse() {
        t0 t0Var = this.A;
        if (t0Var != null) {
            return t0Var.f15969b;
        }
        return null;
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public View getEndCardView() {
        return this.f18297y.getEndCardView();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public View[] getTrackingFriendlyView() {
        return a(this.f18298z) ? this.f18298z.getTrackingFriendlyView() : this.f18297y.getTrackingFriendlyView();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public View[] getTrackingFriendlyViewObstructionPurposeOther() {
        return a(this.f18298z) ? this.f18298z.getTrackingFriendlyViewObstructionPurposeOther() : this.f18297y.getTrackingFriendlyViewObstructionPurposeOther();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void h() {
        this.f18297y.h();
        if (a(this.f18298z)) {
            this.f18298z.h();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final boolean i() {
        return a(this.f18298z) ? this.f18298z.L.f18324n : this.f18297y.i();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void j() {
        this.f18297y.j();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void k() {
        this.f18297y.k();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final boolean l() {
        return a(this.f18298z) ? this.f18298z.L.f18323m : this.f18297y.l();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void m() {
        this.f18297y.m();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void n() {
        this.f18297y.n();
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void o() {
        this.f18297y.o();
        this.f18352t = this.f18297y.f18352t;
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public void setAppInfoButtonRound(TextView textView) {
        this.f18297y.setAppInfoButtonRound(textView);
    }

    @Override // com.fyber.inneractive.sdk.player.ui.e
    public void setListener(n nVar) {
        super.setListener(nVar);
        this.f18297y.setListener(nVar);
        if (a(this.f18298z)) {
            this.f18298z.setListener(nVar);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public void setMuteButtonState(boolean z10) {
        this.f18297y.setMuteButtonState(z10);
        if (a(this.f18298z)) {
            this.f18298z.setMuteButtonState(z10);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public void setRemainingTime(String str) {
        this.f18297y.setRemainingTime(str);
        if (a(this.f18298z)) {
            this.f18298z.setRemainingTime(str);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public void setSkipText(String str) {
        this.f18297y.setSkipText(str);
        if (a(this.f18298z)) {
            this.f18298z.setSkipText(str);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.e
    public void setUnitConfig(s0 s0Var) {
        super.setUnitConfig(s0Var);
        this.f18297y.setUnitConfig(s0Var);
        if (a(this.f18298z)) {
            this.f18298z.setUnitConfig(s0Var);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void a(com.fyber.inneractive.sdk.flow.endcard.d dVar, b bVar) {
        ViewGroup viewGroup;
        p pVar;
        this.f18297y.a(dVar, bVar);
        if (!a(this.f18298z) || (viewGroup = this.f18349q) == null || viewGroup.getVisibility() != 0 || (pVar = this.f18298z) == null) {
            return;
        }
        pVar.destroy();
        this.f18298z = null;
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void f() {
        o oVar = this.f18297y;
        oVar.p();
        oVar.B = true;
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void g() {
        this.f18297y.g();
        if (a(this.f18298z)) {
            this.f18298z.g();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void a(boolean z10, com.fyber.inneractive.sdk.ignite.m mVar) {
        if (!a(this.f18298z)) {
            this.f18297y.a(z10, mVar);
        } else {
            this.f18298z.a(z10, mVar);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void a(boolean z10, String str) {
        this.f18297y.a(z10, str);
        if (a(this.f18298z)) {
            this.f18298z.a(z10, str);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void a(boolean z10, int i10, int i11) {
        this.f18346n = i10;
        this.f18347o = i11;
        this.f18348p = z10;
        o oVar = this.f18297y;
        oVar.f18346n = i10;
        oVar.f18347o = i11;
        oVar.f18348p = z10;
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void a(com.fyber.inneractive.sdk.flow.endcard.b bVar, b bVar2) {
        this.f18297y.a(bVar, bVar2);
        p pVar = this.f18298z;
        if (pVar != null) {
            pVar.destroy();
            this.f18298z = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void a(boolean z10) {
        if (a(this.f18298z)) {
            this.f18298z.a(z10);
        } else {
            this.f18297y.a(z10);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.s
    public final void a(int i10, int i11) {
        this.f18297y.a(i10, i11);
        if (a(this.f18298z)) {
            this.f18298z.a(i10, i11);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.ui.e
    public final void a(h1 h1Var, int i10, int i11) {
        this.f18297y.a(h1Var, i10, i11);
    }

    public static boolean a(p pVar) {
        return (pVar == null || pVar.L.f18318h || !pVar.a()) ? false : true;
    }
}
