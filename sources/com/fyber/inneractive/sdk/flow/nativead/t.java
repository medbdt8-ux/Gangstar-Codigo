package com.fyber.inneractive.sdk.flow.nativead;

import android.net.Uri;
import com.fyber.inneractive.sdk.network.f0;

/* JADX INFO: loaded from: classes5.dex */
public final class t implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.response.nativead.f f15771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f15772b;

    public t(com.fyber.inneractive.sdk.response.nativead.f fVar, s sVar) {
        this.f15771a = fVar;
        this.f15772b = sVar;
    }

    @Override // com.fyber.inneractive.sdk.network.f0
    public final void a(Object obj, Exception exc, boolean z10) {
        Uri uri = (Uri) obj;
        if (exc instanceof com.fyber.inneractive.sdk.network.g) {
            return;
        }
        if (exc != null || uri == null) {
            this.f15772b.a(null, exc, this.f15771a);
            return;
        }
        s sVar = this.f15772b;
        com.fyber.inneractive.sdk.response.nativead.f fVar = this.f15771a;
        sVar.a(new g(fVar.f18687a, uri), null, fVar);
    }
}
