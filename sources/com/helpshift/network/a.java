package com.helpshift.network;

import com.helpshift.network.exception.HSRootApiException;
import com.helpshift.network.exception.NetworkException;
import com.helpshift.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f31025a;

    public a(g gVar) {
        this.f31025a = gVar;
    }

    @Override // com.helpshift.network.g
    public i makeRequest(h hVar) {
        i iVarMakeRequest = this.f31025a.makeRequest(hVar);
        if (iVarMakeRequest.getStatus() == 401 && !Utils.isEmpty(iVarMakeRequest.getResponseString())) {
            if ("missing user auth token".equalsIgnoreCase(iVarMakeRequest.getResponseString())) {
                NetworkException networkException = NetworkException.AUTH_TOKEN_NOT_PROVIDED;
                networkException.serverStatusCode = 441;
                throw HSRootApiException.wrap(null, networkException);
            }
            if ("invalid user auth token".equalsIgnoreCase(iVarMakeRequest.getResponseString())) {
                NetworkException networkException2 = NetworkException.INVALID_AUTH_TOKEN;
                networkException2.serverStatusCode = 443;
                throw HSRootApiException.wrap(null, networkException2);
            }
        }
        return iVarMakeRequest;
    }
}
