package com.fyber.inneractive.sdk.player.ui;

import com.fyber.inneractive.sdk.player.controller.z;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f18300b;

    public j(l lVar, int i10) {
        this.f18300b = lVar;
        this.f18299a = i10;
    }

    @Override // com.fyber.inneractive.sdk.util.u1
    public final void a() {
        if (this.f18300b.f18295h) {
            IAlog.a("Autoclick is aborted - app in background", new Object[0]);
        } else {
            IAlog.a("Autoclick is triggered", new Object[0]);
            ((z) this.f18300b.f18294g).a(this.f18299a, l.I);
        }
        this.f18300b.p();
    }
}
