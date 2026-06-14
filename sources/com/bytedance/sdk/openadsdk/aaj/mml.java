package com.bytedance.sdk.openadsdk.aaj;

import com.ironsource.X3;
import com.tapjoy.TJDeviceNetworkKt;

/* JADX INFO: loaded from: classes4.dex */
public enum mml {
    TYPE_2G("2g"),
    TYPE_3G(X3.f36031a),
    TYPE_4G("4g"),
    TYPE_5G("5g"),
    TYPE_WIFI("wifi"),
    TYPE_MOBILE(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE),
    TYPE_UNKNOWN("unknown");

    private String jpc;

    mml(String str) {
        this.jpc = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.jpc;
    }
}
