package com.iab.omid.library.bytedance2.adsession;

import com.tapjoy.TJDeviceNetworkKt;

/* JADX INFO: loaded from: classes7.dex */
public enum DeviceCategory {
    CTV("ctv"),
    MOBILE(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE),
    OTHER("other");

    private final String deviceCategory;

    DeviceCategory(String str) {
        this.deviceCategory = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.deviceCategory;
    }
}
