package com.helpshift.network;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f31026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f31027b;

    protected c(j jVar, String str) {
        this.f31027b = jVar;
        this.f31026a = str;
    }

    abstract HSRequest a(h hVar);

    String b() {
        return this.f31026a;
    }

    @Override // com.helpshift.network.g
    public i makeRequest(h hVar) {
        return this.f31027b.makeRequest(a(hVar));
    }
}
