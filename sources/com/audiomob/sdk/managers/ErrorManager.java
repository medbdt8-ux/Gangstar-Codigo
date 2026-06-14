package com.audiomob.sdk.managers;

import com.audiomob.sdk.utility.ApiStatusCodes;

/* JADX INFO: loaded from: classes3.dex */
public final class ErrorManager {
    public final void handleAdErrors(int i10) {
        ApiStatusCodes apiStatusCodes = ApiStatusCodes.INSTANCE;
        if (i10 == apiStatusCodes.getFREQUENCY_CAP_REACHED() || i10 == apiStatusCodes.getNO_AD_AVAILABLE() || i10 == apiStatusCodes.getINCORRECT_API() || i10 == apiStatusCodes.getINVALID_REQUEST_BODY()) {
            return;
        }
        apiStatusCodes.getAD_NOT_FOUND();
    }
}
