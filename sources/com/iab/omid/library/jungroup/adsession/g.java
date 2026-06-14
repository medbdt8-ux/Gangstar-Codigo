package com.iab.omid.library.jungroup.adsession;

import com.tapjoy.TJDeviceNetworkKt;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class g {
    public static /* synthetic */ String a(int i10) {
        if (i10 == 1) {
            return "ctv";
        }
        if (i10 == 2) {
            return TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE;
        }
        if (i10 == 3) {
            return "other";
        }
        throw null;
    }
}
