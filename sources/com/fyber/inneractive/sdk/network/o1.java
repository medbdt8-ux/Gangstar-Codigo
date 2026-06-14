package com.fyber.inneractive.sdk.network;

import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
public final class o1 extends l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Response f16287g;

    public o1(l lVar, Response response) {
        this.f16287g = response;
        this.f16264d = lVar.f16264d;
        this.f16263c = lVar.f16263c;
        this.f16265e = lVar.f16265e;
        this.f16261a = lVar.f16261a;
    }

    @Override // com.fyber.inneractive.sdk.network.l
    public final void a() {
        super.a();
        Response response = this.f16287g;
        if (response != null) {
            response.close();
        }
    }
}
