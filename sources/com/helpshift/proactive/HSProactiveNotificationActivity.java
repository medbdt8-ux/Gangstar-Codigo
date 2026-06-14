package com.helpshift.proactive;

import a4.e;
import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.NotificationManagerCompat;
import com.helpshift.core.HSContext;
import com.helpshift.log.HSLogger;
import com.helpshift.util.ApplicationUtil;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class HSProactiveNotificationActivity extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        long j10;
        int i10;
        boolean z10;
        HashMap map;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras == null || extras.isEmpty()) {
            Log.e("Helpshift_ProNotAct", "Empty data in handling Proactive notification from Helpshift");
            finish();
            return;
        }
        try {
            string = extras.getString("action");
            string2 = extras.getString("actionConfig");
            string3 = extras.getString("actionValue");
            string4 = extras.getString("notificationId");
            string5 = extras.getString("analyticsId");
            j10 = extras.getLong("deliveryTime");
            i10 = extras.getInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, -1);
            String string6 = extras.getString("encodedNotificationPayload", "");
            z10 = extras.getBoolean("isFallbackNotification", false);
            map = new HashMap();
            map.put("notificationId", string4);
            map.put("analyticsId", string5);
            map.put("deliveryTime", String.valueOf(j10));
            map.put("encodedNotificationPayload", string6);
            if (i10 != -1) {
                map.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, String.valueOf(i10));
            }
            NotificationManagerCompat.from(this).cancel(ApplicationUtil.generateNotificationTag(string4), Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        } catch (Exception e10) {
            HSLogger.e("Helpshift_ProNotAct", "Error handling proactive notification click", e10);
        }
        if (z10) {
            ApplicationUtil.startLauncherActivity(this);
            finish();
            return;
        }
        if (!HSContext.verifyInstall()) {
            Log.e("Helpshift_ProNotAct", "Helpshift not installed! Skipping proactive notification handling.");
            finish();
            return;
        }
        HSContext hSContext = HSContext.getInstance();
        Map<String, Object> commonEventData = ProactiveAnalyticsUtil.getCommonEventData(string4, string5, j10);
        ProactiveAnalyticsUtil.addPriority(i10, commonEventData);
        ProactiveAnalyticsUtil.addActionType(string, commonEventData);
        e analyticsEventDM = hSContext.getAnalyticsEventDM();
        analyticsEventDM.addEventToStorage(System.currentTimeMillis(), "p_po", commonEventData);
        analyticsEventDM.sendAllEvents();
        ProactiveActions proactiveActionsFromValue = ProactiveActions.fromValue(string);
        if (hSContext.isAppInBackground() || proactiveActionsFromValue != ProactiveActions.OPEN_APP) {
            ProactiveActionHandler.handleProactiveAction(this, hSContext.getConfigManager(), string2, map, string, string3);
            finish();
        } else {
            HSLogger.d("Helpshift_ProNotAct", "App is in foreground, skipping proactive push notification");
            finish();
        }
    }
}
