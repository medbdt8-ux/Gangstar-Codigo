package com.google.android.gms.internal.ads;

import android.app.UiModeManager;
import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfqn {
    private static UiModeManager zza;

    public static void zza(Context context) {
        if (context != null) {
            zza = (UiModeManager) context.getSystemService("uimode");
        }
    }

    public static zzfpa zzb() {
        UiModeManager uiModeManager = zza;
        if (uiModeManager == null) {
            return zzfpa.OTHER;
        }
        int currentModeType = uiModeManager.getCurrentModeType();
        return currentModeType != 1 ? currentModeType != 4 ? zzfpa.OTHER : zzfpa.CTV : zzfpa.MOBILE;
    }
}
