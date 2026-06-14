package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public class TapjoyErrorMessage {
    public static final String API_NOT_AVAILABLE_ERROR = "The interface is no longer operational.";
    public static final String ASSET_ERROR = "asset error";
    public static final String DEVICE_OS_NOT_SUPPORTED = "Device OS version not supported";
    public static final String NETWORK_ERROR = "network error";
    public static final int TJC_ERROR_INTEGRATION = 1;
    public static final int TJC_ERROR_SDK = 2;
    public static final int TJC_ERROR_SERVER = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ErrorType f53186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53187b;

    public enum ErrorType {
        INTERNAL_ERROR,
        SDK_ERROR,
        SERVER_ERROR,
        INTEGRATION_ERROR,
        NETWORK_ERROR;

        ErrorType() {
        }
    }

    public TapjoyErrorMessage(ErrorType errorType, String str) {
        this.f53186a = errorType;
        this.f53187b = str;
    }

    public ErrorType getType() {
        return this.f53186a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Type=" + this.f53186a.toString());
        sb2.append(";Message=" + this.f53187b);
        return sb2.toString();
    }
}
