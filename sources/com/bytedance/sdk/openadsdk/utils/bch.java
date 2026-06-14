package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.ironsource.X3;
import com.tapjoy.TJDeviceNetworkKt;

/* JADX INFO: loaded from: classes4.dex */
public class bch {
    public static String qdl(Context context) {
        int iQdl = com.bytedance.sdk.component.utils.bqt.qdl(context, 0L);
        return iQdl != 2 ? iQdl != 3 ? iQdl != 4 ? iQdl != 5 ? iQdl != 6 ? TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE : "5g" : "4g" : "wifi" : X3.f36031a : "2g";
    }
}
