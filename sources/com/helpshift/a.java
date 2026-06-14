package com.helpshift;

import com.helpshift.util.ConfigValues;
import java.util.HashMap;
import java.util.Map;
import r4.c;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    /* JADX WARN: Multi-variable type inference failed */
    static Map a(Map map) {
        if (map == null) {
            map = new HashMap();
        }
        Map<String, Object> defaultConfigMap = ConfigValues.getDefaultConfigMap();
        defaultConfigMap.putAll(map);
        return defaultConfigMap;
    }

    static void b(Map map, c cVar) {
        Object obj = map.get("enableInAppNotification");
        cVar.setEnableInAppNotification(obj instanceof Boolean ? ((Boolean) obj).booleanValue() : true);
    }

    static void c(o4.a aVar, com.helpshift.notification.a aVar2, Map map) {
        String packageName = aVar.getPackageName();
        Object obj = map.get("notificationChannelId");
        if (obj instanceof String) {
            aVar2.setNotificationChannelId((String) obj);
        }
        Object obj2 = map.get("notificationSoundId");
        if (obj2 instanceof Integer) {
            aVar2.setNotificationSoundId(((Integer) obj2).intValue());
        } else if (obj2 instanceof String) {
            aVar2.setNotificationSoundId(aVar.getResourceIdFromName((String) obj2, "raw", packageName));
        }
        Object obj3 = map.get("notificationIcon");
        if (obj3 instanceof Integer) {
            aVar2.setNotificationIcon(((Integer) obj3).intValue());
        } else if (obj3 instanceof String) {
            aVar2.setNotificationIcon(aVar.getResourceIdFromName((String) obj3, "drawable", packageName));
        }
        Object obj4 = map.get("notificationLargeIcon");
        if (obj4 instanceof Integer) {
            aVar2.setNotificationLargeIcon(((Integer) obj4).intValue());
        } else if (obj4 instanceof String) {
            aVar2.setNotificationLargeIcon(aVar.getResourceIdFromName((String) obj4, "drawable", packageName));
        }
    }

    static void d(Map map, c cVar, int i10) {
        Object obj = map.get("screenOrientation");
        if (obj instanceof Integer) {
            i10 = ((Integer) obj).intValue();
        }
        cVar.setRequestedScreenOrientation(i10);
    }
}
