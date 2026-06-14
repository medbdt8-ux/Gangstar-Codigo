package com.iab.omid.library.odeeoio.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.odeeoio.adsession.DeviceCategory;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static UiModeManager f33793a;

    public static DeviceCategory a() {
        UiModeManager uiModeManager = f33793a;
        if (uiModeManager == null) {
            return DeviceCategory.OTHER;
        }
        int currentModeType = uiModeManager.getCurrentModeType();
        return currentModeType != 1 ? currentModeType != 4 ? DeviceCategory.OTHER : DeviceCategory.CTV : DeviceCategory.MOBILE;
    }

    public static void a(Context context) {
        if (context != null) {
            f33793a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
