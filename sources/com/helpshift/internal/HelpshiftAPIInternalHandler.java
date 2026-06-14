package com.helpshift.internal;

import android.content.Context;
import android.content.Intent;
import com.helpshift.activities.HSMainActivity;
import com.helpshift.core.HSContext;
import com.helpshift.internal.HelpshiftAPIInternalHandler;
import com.helpshift.log.HSLogger;
import com.helpshift.util.ActivityUtil;
import com.helpshift.util.Utils;
import java.util.HashMap;
import java.util.Map;
import q4.a;

/* JADX INFO: loaded from: classes7.dex */
public class HelpshiftAPIInternalHandler {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(Map map, Context context, boolean z10) {
        i(map);
        Intent intentCreateIntent = ActivityUtil.createIntent(context, HSMainActivity.class);
        intentCreateIntent.putExtra("SERVICE_MODE", "WEBCHAT_SERVICE_FLAG");
        intentCreateIntent.putExtra("source", "api");
        if (z10) {
            intentCreateIntent.putExtra("source", "proactive");
            intentCreateIntent.setFlags(268435456);
        }
        context.startActivity(intentCreateIntent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(Map map, Context context, String str, boolean z10) {
        i(map);
        Intent intentCreateIntent = ActivityUtil.createIntent(context, HSMainActivity.class);
        intentCreateIntent.putExtra("SERVICE_MODE", "HELP_CENTER_SERVICE_FLAG");
        intentCreateIntent.putExtra("HELPCENTER_MODE", "FAQ_SECTION");
        intentCreateIntent.putExtra("FAQ_SECTION_ID", str);
        intentCreateIntent.putExtra("source", "api");
        if (z10) {
            intentCreateIntent.putExtra("source", "proactive");
            intentCreateIntent.setFlags(268435456);
        }
        context.startActivity(intentCreateIntent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(Map map, Context context, boolean z10) {
        i(map);
        Intent intentCreateIntent = ActivityUtil.createIntent(context, HSMainActivity.class);
        intentCreateIntent.putExtra("SERVICE_MODE", "HELP_CENTER_SERVICE_FLAG");
        intentCreateIntent.putExtra("HELPCENTER_MODE", "APP_MAIN_PAGE");
        intentCreateIntent.putExtra("source", "api");
        if (z10) {
            intentCreateIntent.putExtra("source", "proactive");
            intentCreateIntent.setFlags(268435456);
        }
        context.startActivity(intentCreateIntent);
    }

    public static Map<String, Object> getProactiveLocalConfig(a aVar) {
        if (aVar == null) {
            return new HashMap();
        }
        Map<String, Object> mapA = aVar.a();
        HSLogger.d("HSIntnlAPIHndlr", "Collected local config for proactive: " + mapA);
        return mapA != null ? mapA : new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(Map map, Context context, String str, boolean z10) {
        i(map);
        Intent intentCreateIntent = ActivityUtil.createIntent(context, HSMainActivity.class);
        intentCreateIntent.putExtra("SERVICE_MODE", "HELP_CENTER_SERVICE_FLAG");
        intentCreateIntent.putExtra("HELPCENTER_MODE", "SINGLE_FAQ");
        intentCreateIntent.putExtra("SINGLE_FAQ_PUBLISH_ID", str);
        intentCreateIntent.putExtra("source", "api");
        if (z10) {
            intentCreateIntent.putExtra("source", "proactive");
            intentCreateIntent.setFlags(268435456);
        }
        context.startActivity(intentCreateIntent);
    }

    private static void i(Map map) {
        HSContext hSContext = HSContext.getInstance();
        HashMap map2 = map == null ? new HashMap() : new HashMap(map);
        if (map2.containsKey("customIssueFields") && !map2.containsKey("cifs")) {
            map2.put("cifs", map2.remove("customIssueFields"));
        }
        map2.put("enableLogging", Boolean.valueOf(hSContext.isSDKLoggingEnabled()));
        hSContext.getConfigManager().saveConfig(map2);
    }

    public static void showConversationInternal(final Context context, final Map<String, Object> map, final boolean z10) {
        HSLogger.d("HSIntnlAPIHndlr", "showConversation is called with config: " + map + " \n Is proactive? " + z10);
        HSContext hSContext = HSContext.getInstance();
        hSContext.getUserManager().triggerIdentityAttributeSync();
        hSContext.getHsThreadingService().runOnUIThread(new Runnable() { // from class: j4.c
            @Override // java.lang.Runnable
            public final void run() {
                HelpshiftAPIInternalHandler.e(map, context, z10);
            }
        });
    }

    public static void showFAQSectionInternal(final Context context, final String str, final Map<String, Object> map, final boolean z10) {
        HSLogger.d("HSIntnlAPIHndlr", "showFAQSection is called with sectionId" + str + " & config: " + map + " \n Is proactive? : " + z10);
        if (Utils.isEmpty(str)) {
            HSLogger.e("HSIntnlAPIHndlr", "Invalid FAQ Section ID. Ignoring call to showFAQSection API.");
            return;
        }
        HSContext hSContext = HSContext.getInstance();
        hSContext.getUserManager().triggerIdentityAttributeSync();
        hSContext.getHsThreadingService().runOnUIThread(new Runnable() { // from class: j4.d
            @Override // java.lang.Runnable
            public final void run() {
                HelpshiftAPIInternalHandler.f(map, context, str, z10);
            }
        });
    }

    public static void showFAQsInternal(final Context context, final Map<String, Object> map, final boolean z10) {
        HSLogger.d("HSIntnlAPIHndlr", "showFAQs is called with config: " + map + " \n Is proactive? " + z10);
        HSContext hSContext = HSContext.getInstance();
        hSContext.getUserManager().triggerIdentityAttributeSync();
        hSContext.getHsThreadingService().runOnUIThread(new Runnable() { // from class: j4.b
            @Override // java.lang.Runnable
            public final void run() {
                HelpshiftAPIInternalHandler.g(map, context, z10);
            }
        });
    }

    public static void showSingleFAQInternal(final Context context, final String str, final Map<String, Object> map, final boolean z10) {
        HSLogger.d("HSIntnlAPIHndlr", "showSingleFAQ() is called with publishId" + str + " & config: " + map + " \n Is proactive? : " + z10);
        if (Utils.isEmpty(str)) {
            HSLogger.e("HSIntnlAPIHndlr", "Invalid FAQ ID. Ignoring call to showSingleFAQ API.");
            return;
        }
        HSContext hSContext = HSContext.getInstance();
        hSContext.getUserManager().triggerIdentityAttributeSync();
        hSContext.getHsThreadingService().runOnUIThread(new Runnable() { // from class: j4.a
            @Override // java.lang.Runnable
            public final void run() {
                HelpshiftAPIInternalHandler.h(map, context, str, z10);
            }
        });
    }
}
