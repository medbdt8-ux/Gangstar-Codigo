package com.fyber.inneractive.sdk.ignite;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends t0.a {
    public l(Context context, k kVar, com.fyber.inneractive.sdk.ignite.events.wrappers.a aVar, boolean z10, boolean z11, boolean z12, h hVar) {
        super(kVar, aVar);
        v0.e eVar = new v0.e(context);
        this.f82585a = (z10 && z11) ? new v0.h(new v0.g(eVar, hVar), true, z12, hVar, this) : z10 ? new v0.h(eVar, false, z12, hVar, this) : z11 ? new v0.g(eVar, hVar) : new v0.i(eVar, hVar);
    }
}
