package com.helpshift.proactive;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.helpshift.internal.HelpshiftAPIInternalHandler;
import com.helpshift.util.ApplicationUtil;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class ProactiveActionHandler {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31182a;

        static {
            int[] iArr = new int[ProactiveActions.values().length];
            f31182a = iArr;
            try {
                iArr[ProactiveActions.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31182a[ProactiveActions.CHAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31182a[ProactiveActions.FAQS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31182a[ProactiveActions.FAQ_SECTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31182a[ProactiveActions.SINGLE_FAQ.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31182a[ProactiveActions.DEEPLINK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f31182a[ProactiveActions.OPEN_APP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private static Map a(f4.a aVar, Map map, Map map2) {
        Map<String, Object> proactiveLocalConfig = HelpshiftAPIInternalHandler.getProactiveLocalConfig(null);
        if (!Utils.isEmpty(proactiveLocalConfig) && aVar != null) {
            proactiveLocalConfig.put("source", "api");
            aVar.saveLocalProactiveConfig(proactiveLocalConfig);
        }
        map.put("proactiveNotificationAnalyticsData", map2);
        return map;
    }

    public static void handleDeepLink(Context context, f4.a aVar, String str, Map<String, Object> map, Map<String, String> map2) {
        Map mapA = a(aVar, map, map2);
        if (Utils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.putExtra("config", new HashMap(mapA));
        context.startActivity(intent);
    }

    public static void handleProactiveAction(Context context, f4.a aVar, String str, Map<String, String> map, String str2, String str3) {
        Map<String, Object> mapJsonStringToMap = JsonUtils.jsonStringToMap(str);
        switch (a.f31182a[ProactiveActions.fromValue(str2).ordinal()]) {
            case 1:
            case 2:
                handleShowConversation(context, aVar, mapJsonStringToMap, map);
                break;
            case 3:
                handleShowFAQ(context, aVar, mapJsonStringToMap, map);
                break;
            case 4:
                if (!Utils.isEmpty(str3)) {
                    handleShowFAQSection(context, aVar, str3, mapJsonStringToMap, map);
                } else {
                    handleShowFAQ(context, aVar, mapJsonStringToMap, map);
                }
                break;
            case 5:
                if (!Utils.isEmpty(str3)) {
                    handleShowSingleFAQ(context, aVar, str3, mapJsonStringToMap, map);
                } else {
                    handleShowFAQ(context, aVar, mapJsonStringToMap, map);
                }
                break;
            case 6:
                handleDeepLink(context, aVar, str3, mapJsonStringToMap, map);
                break;
            case 7:
                ApplicationUtil.startLauncherActivity(context);
                break;
        }
    }

    public static void handleShowConversation(Context context, f4.a aVar, Map<String, Object> map, Map<String, String> map2) {
        HelpshiftAPIInternalHandler.showConversationInternal(context, a(aVar, map, map2), true);
    }

    public static void handleShowFAQ(Context context, f4.a aVar, Map<String, Object> map, Map<String, String> map2) {
        HelpshiftAPIInternalHandler.showFAQsInternal(context, a(aVar, map, map2), true);
    }

    public static void handleShowFAQSection(Context context, f4.a aVar, String str, Map<String, Object> map, Map<String, String> map2) {
        HelpshiftAPIInternalHandler.showFAQSectionInternal(context, str, a(aVar, map, map2), true);
    }

    public static void handleShowSingleFAQ(Context context, f4.a aVar, String str, Map<String, Object> map, Map<String, String> map2) {
        HelpshiftAPIInternalHandler.showSingleFAQInternal(context, str, a(aVar, map, map2), true);
    }
}
