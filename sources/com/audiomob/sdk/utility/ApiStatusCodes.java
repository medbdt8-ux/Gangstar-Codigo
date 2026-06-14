package com.audiomob.sdk.utility;

import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ApiStatusCodes {

    @NotNull
    public static final ApiStatusCodes INSTANCE = new ApiStatusCodes();
    private static int INVALID_REQUEST_BODY = 400;
    private static int AD_NOT_FOUND = 404;
    private static int OK_CODE = 200;
    private static int SUCCESS_CODE = 201;
    private static int NO_AD_AVAILABLE = 204;
    private static int INCORRECT_API = 401;
    private static int FREQUENCY_CAP_REACHED = CommonGatewayClient.CODE_TOO_MANY_REQUESTS;

    private ApiStatusCodes() {
    }

    public final int getAD_NOT_FOUND() {
        return AD_NOT_FOUND;
    }

    public final int getFREQUENCY_CAP_REACHED() {
        return FREQUENCY_CAP_REACHED;
    }

    public final int getINCORRECT_API() {
        return INCORRECT_API;
    }

    public final int getINVALID_REQUEST_BODY() {
        return INVALID_REQUEST_BODY;
    }

    public final int getNO_AD_AVAILABLE() {
        return NO_AD_AVAILABLE;
    }

    public final int getOK_CODE() {
        return OK_CODE;
    }

    public final int getSUCCESS_CODE() {
        return SUCCESS_CODE;
    }

    public final void setAD_NOT_FOUND(int i10) {
        AD_NOT_FOUND = i10;
    }

    public final void setFREQUENCY_CAP_REACHED(int i10) {
        FREQUENCY_CAP_REACHED = i10;
    }

    public final void setINCORRECT_API(int i10) {
        INCORRECT_API = i10;
    }

    public final void setINVALID_REQUEST_BODY(int i10) {
        INVALID_REQUEST_BODY = i10;
    }

    public final void setNO_AD_AVAILABLE(int i10) {
        NO_AD_AVAILABLE = i10;
    }

    public final void setOK_CODE(int i10) {
        OK_CODE = i10;
    }

    public final void setSUCCESS_CODE(int i10) {
        SUCCESS_CODE = i10;
    }
}
