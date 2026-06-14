package com.helpshift;

import android.app.PendingIntent;
import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public class HSPluginEventBridge {

    public interface a {
    }

    public static PendingIntent getPendingIntentForNotification(Context context, PendingIntent pendingIntent) {
        return pendingIntent;
    }

    public static void setPluginEventsAPI(a aVar) {
    }

    public static boolean shouldCallFirstForegroundEvent() {
        return false;
    }
}
