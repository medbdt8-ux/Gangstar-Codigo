package com.helpshift.notification;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    void cancelNotifications();

    void handlePush(Map<String, String> map, boolean z10);

    void setAnalyticsEventDM(a4.e eVar);

    void setConfigManager(f4.a aVar);

    void setNotificationChannelId(String str);

    void setNotificationIcon(int i10);

    void setNotificationLargeIcon(int i10);

    void setNotificationReceivedCallback(t tVar);

    void setNotificationSoundId(int i10);

    void setResourceCacheManager(r rVar);

    void setShouldPauseInAppNotification(boolean z10);

    void showDebugLogNotification();

    void showIssueMessageNotification(String str, boolean z10);

    void showProactiveInAppNotificationIfPresent(boolean z10);
}
