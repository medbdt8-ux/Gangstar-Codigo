package com.fyber.inneractive.sdk.network;

/* JADX INFO: loaded from: classes5.dex */
public final class r implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f16298a;

    public r(s sVar) {
        this.f16298a = sVar;
    }

    @Override // com.fyber.inneractive.sdk.network.p0
    public final void a(String str) {
        str.hashCode();
        switch (str) {
            case "sdkInitNetworkRequest":
                com.fyber.inneractive.sdk.metrics.d.f16071d.a(this.f16298a.f16279d).f();
                break;
            case "sdkGotServerResponse":
                com.fyber.inneractive.sdk.metrics.d.f16071d.a(this.f16298a.f16279d).g();
                break;
            case "sdkParsedResponse":
                com.fyber.inneractive.sdk.metrics.d.f16071d.a(this.f16298a.f16279d).d();
                break;
        }
    }
}
