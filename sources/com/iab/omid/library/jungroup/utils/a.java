package com.iab.omid.library.jungroup.utils;

import android.app.UiModeManager;
import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static UiModeManager f33404a;

    public static int a() {
        UiModeManager uiModeManager = f33404a;
        if (uiModeManager == null) {
            return 3;
        }
        int currentModeType = uiModeManager.getCurrentModeType();
        if (currentModeType != 1) {
            return currentModeType != 4 ? 3 : 1;
        }
        return 2;
    }

    public static void a(Context context) {
        f33404a = (UiModeManager) context.getSystemService("uimode");
    }
}
