package com.helpshift.util;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class ConfigValues {
    public static Map<String, Object> getDefaultConfigMap() {
        HashMap map = new HashMap();
        Boolean bool = Boolean.FALSE;
        map.put("enableLogging", bool);
        map.put("notificationChannelId", "");
        map.put("notificationSoundId", 0);
        map.put("notificationIcon", 0);
        map.put("notificationLargeIcon", 0);
        map.put("manualLifecycleTracking", bool);
        map.put("enableInAppNotification", Boolean.TRUE);
        return map;
    }
}
