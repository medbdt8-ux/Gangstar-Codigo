package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class InstallReferrerUtils {
    public static String getReferrer(Context context) {
        return context != null ? context.getSharedPreferences("rsend_referrer", 0).getString("referrer", "") : "";
    }
}
