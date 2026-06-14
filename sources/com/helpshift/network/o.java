package com.helpshift.network;

import com.helpshift.network.exception.HSRootApiException;

/* JADX INFO: loaded from: classes7.dex */
public interface o {
    HSRequest getRequestBodyForRotatingToken(String str);

    void logoutUserForNetworkException(HSRootApiException.a aVar);

    void updateNewTokensInStorage(String str, String str2, long j10);
}
