package com.helpshift.util;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.LocaleList;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.google.android.gms.ads.internal.util.a;
import com.google.android.gms.ads.internal.util.b;
import com.helpshift.AndroidOSUtil;
import com.helpshift.activities.HSMainActivity;
import com.helpshift.log.HSLogger;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class ApplicationUtil {
    public static void cancelNotification(Context context) {
        cancelNotification(context, HSMainActivity.class.getName());
    }

    public static String generateNotificationTag(String str) {
        return "hsft_notification_tag_" + str;
    }

    public static String getLanguage(Context context) {
        String languageTag;
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                LocaleList applicationLocales = b.a(context.getSystemService(a.a())).getApplicationLocales();
                languageTag = isLocalListNotEmpty(applicationLocales) ? applicationLocales.get(0).toLanguageTag() : Locale.getDefault().toLanguageTag();
            } else {
                languageTag = Locale.getDefault().toLanguageTag();
            }
            return languageTag;
        } catch (Exception e10) {
            HSLogger.e("AppUtil", "Error getting app language", e10);
            return "unknown";
        }
    }

    public static Intent getLaunchIntent(Context context, String str) {
        try {
            return context.getPackageManager().getLaunchIntentForPackage(str);
        } catch (Exception e10) {
            HSLogger.e("AppUtil", "Error getting launch activity for package : " + str, e10);
            return null;
        }
    }

    public static int getLogoResourceValue(Context context) {
        int i10 = context.getApplicationInfo().logo;
        return i10 == 0 ? context.getApplicationInfo().icon : i10;
    }

    @Nullable
    public static NotificationManager getNotificationManager(Context context) {
        try {
            return (NotificationManager) context.getSystemService("notification");
        } catch (Exception e10) {
            HSLogger.e("AppUtil", "Unable to get notification manager from System service", e10);
            return null;
        }
    }

    public static int getResourceIdFromName(Context context, String str, String str2, String str3) {
        return context.getResources().getIdentifier(str, str2, str3);
    }

    public static int getTargetSDKVersion(Context context) {
        try {
            return context.getApplicationInfo().targetSdkVersion;
        } catch (Exception e10) {
            HSLogger.d("AppUtil", "Target SDK version not found", e10);
            return 0;
        }
    }

    public static boolean isApplicationInDebugMode(@NonNull Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    @RequiresApi(api = 24)
    public static boolean isLocalListNotEmpty(LocaleList localeList) {
        return (localeList == null || localeList.isEmpty()) ? false : true;
    }

    public static boolean isNotificationAllowed(Context context) {
        try {
            return NotificationManagerCompat.from(context).areNotificationsEnabled();
        } catch (Exception e10) {
            HSLogger.e("AppUtil", "Error checking notification permission", e10);
            return true;
        }
    }

    public static boolean isPermissionGranted(Context context, String str) {
        try {
            return ContextCompat.checkSelfPermission(context, str) == 0;
        } catch (Exception e10) {
            HSLogger.d("AppUtil", "Error checking for permission : " + str, e10);
            return false;
        }
    }

    public static boolean isWebViewAvailable(Context context) {
        if (AndroidOSUtil.currentOSAPILevel() < 26) {
            return true;
        }
        try {
            new WebView(context).destroy();
            return true;
        } catch (Exception e10) {
            HSLogger.e("AppUtil", "Webview not available on device:" + e10.getMessage(), e10);
            return false;
        }
    }

    public static void showNotification(Context context, Notification notification, String str) {
        if (notification == null) {
            HSLogger.d("AppUtil", "notification is null, not showing.");
            return;
        }
        NotificationManager notificationManager = getNotificationManager(context);
        if (notificationManager == null) {
            HSLogger.d("AppUtil", "NotificationManager is null, not showing.");
            return;
        }
        try {
            boolean zIsNotificationAllowed = isNotificationAllowed(context);
            HSLogger.d("AppUtil", "areNotificationAllowed : " + zIsNotificationAllowed);
            if (zIsNotificationAllowed) {
                String strGenerateNotificationTag = generateNotificationTag(str);
                HSLogger.d("AppUtil", "Showing notification : Tag : " + strGenerateNotificationTag);
                notificationManager.notify(strGenerateNotificationTag, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, notification);
            }
        } catch (Exception e10) {
            HSLogger.e("AppUtil", "Error showing notification", e10);
        }
    }

    public static void startLauncherActivity(Context context) {
        Intent launchIntent = getLaunchIntent(context, context.getPackageName());
        if (launchIntent != null) {
            context.startActivity(launchIntent);
        }
    }

    public static void cancelNotification(Context context, String str) {
        HSLogger.d("AppUtil", "Cancelling notification");
        String strGenerateNotificationTag = generateNotificationTag(str);
        NotificationManager notificationManager = getNotificationManager(context);
        if (notificationManager != null) {
            notificationManager.cancel(strGenerateNotificationTag, Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        }
    }
}
