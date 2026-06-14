package com.gameloft.android.ANMP.GloftGGHM.PushNotification;

import android.content.Context;
import java.util.Calendar;

/* JADX INFO: loaded from: classes5.dex */
public class DontDisturbPolicy {
    static boolean isDontDisturbEnable(Context context) {
        return Prefs.isDontDisturbEnable(context);
    }

    public static boolean isDontDisturbeTime(Context context) {
        if (!Prefs.isDontDisturbEnable(context)) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        int i10 = (calendar.get(11) * 60) + calendar.get(12);
        return i10 <= 480 || i10 >= 1380;
    }

    static void setDontDisturbEnable(Context context, boolean z10) {
        Prefs.setDontDisturbEnable(context, z10);
    }
}
