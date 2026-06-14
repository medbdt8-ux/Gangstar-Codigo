package com.fyber.inneractive.sdk.player.controller;

import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f16426a;

    public d0(f0 f0Var) {
        this.f16426a = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f16426a.f16441b.dismiss();
        v vVar = this.f16426a.f16440a;
        vVar.f16474b.d(vVar.f16473a);
    }
}
