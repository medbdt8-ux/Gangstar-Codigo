package com.helpshift.network;

import com.helpshift.network.HSRequest;

/* JADX INFO: loaded from: classes7.dex */
public class k extends c {
    public k(j jVar, String str) {
        super(jVar, str);
    }

    @Override // com.helpshift.network.c
    HSRequest a(h hVar) {
        return new HSRequest(HSRequest.Method.POST, b(), hVar.f31051a, NetworkUtils.getBodyForPostMethod(NetworkUtils.cleanDataForNetworkBody(hVar.f31052b)), 5000);
    }
}
