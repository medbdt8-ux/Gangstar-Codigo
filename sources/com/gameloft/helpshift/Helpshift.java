package com.gameloft.helpshift;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import com.helpshift.HelpshiftAuthenticationFailureReason;
import java.util.HashMap;
import java.util.Map;
import y3.z;

/* JADX INFO: loaded from: classes5.dex */
public class Helpshift {
    private static String TAG_NAME = "HelpShiftLib";
    private static HashMap<String, Object> s_customIssueFields = new HashMap<>();
    private static String[] s_tags = new String[0];
    private static HashMap<String, Object> s_faqFilters = new HashMap<>();
    private static boolean s_nativeSDKInitialized = false;

    class a implements z {
        a() {
        }

        @Override // y3.z
        public void onEventOccurred(@NonNull String str, Map<String, Object> map) {
            str.hashCode();
            switch (str) {
                case "helpshiftSessionStarted":
                    Helpshift.nativeSupportSessionBegan();
                    break;
                case "receivedUnreadMessageCount":
                    int iIntValue = ((Integer) map.get("count")).intValue();
                    ((Boolean) map.get("fromCache")).booleanValue();
                    Helpshift.nativeUnreadMessagesCountReceived(iIntValue);
                    break;
                case "helpshiftSessionEnded":
                    Helpshift.nativeSupportSessionEnded();
                    break;
            }
        }

        @Override // y3.z
        public void onUserAuthenticationFailure(HelpshiftAuthenticationFailureReason helpshiftAuthenticationFailureReason) {
        }
    }

    public static void CloseHelpshiftSession() {
        com.helpshift.Helpshift.closeSession();
    }

    public static String GetHelpshiftSDKVersion() {
        return com.helpshift.Helpshift.getSDKVersion();
    }

    public static void Initialize(Application application, String str, String str2, String str3, boolean z10, boolean z11, int i10) {
        Initialize(application, str2, str3, z10, z11, -1);
    }

    public static boolean IsNativeSDKInitialized() {
        return s_nativeSDKInitialized;
    }

    public static void RegisterDeviceToken() {
        PushNotificationUtils.RegisterDeviceToken();
    }

    public static boolean RequestUnreadMessagesCount() {
        com.helpshift.Helpshift.requestUnreadMessageCount(true);
        return true;
    }

    public static void ResetDataFields() {
        s_customIssueFields = new HashMap<>();
    }

    public static boolean SetActivity(Object obj) {
        return Utils.SetActivity(obj);
    }

    public static void SetCustomDataField(String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("type", str3);
        map.put("value", str2);
        s_customIssueFields.put(str, map);
    }

    public static void SetFilter(int i10, String[] strArr) {
        String str;
        if (i10 != 0) {
            str = "or";
            if (i10 != 1 && i10 == 2) {
                str = "not";
            }
        } else {
            str = "and";
        }
        HashMap<String, Object> map = new HashMap<>();
        s_faqFilters = map;
        map.put("operator", str);
        s_faqFilters.put("tags", strArr);
    }

    public static void SetLanguage(String str) {
        com.helpshift.Helpshift.setLanguage(str);
    }

    public static void SetTag(String[] strArr) {
        s_tags = strArr;
    }

    public static void SetupCallbacks() {
        com.helpshift.Helpshift.setHelpshiftEventsListener(new a());
    }

    public static void ShowFAQSection(String str) {
        HashMap map = new HashMap();
        map.put("tags", s_tags);
        map.put("withTagsMatching", s_faqFilters);
        map.put("customIssueFields", s_customIssueFields);
        com.helpshift.Helpshift.showFAQSection(Utils.GetActivity(), str, map);
    }

    public static void ShowFAQs() {
        HashMap map = new HashMap();
        map.put("tags", s_tags);
        map.put("withTagsMatching", s_faqFilters);
        map.put("customIssueFields", s_customIssueFields);
        com.helpshift.Helpshift.showFAQs(Utils.GetActivity(), map);
    }

    public static void ShowSingleFAQ(String str) {
        HashMap map = new HashMap();
        map.put("tags", s_tags);
        map.put("withTagsMatching", s_faqFilters);
        map.put("customIssueFields", s_customIssueFields);
        com.helpshift.Helpshift.showSingleFAQ(Utils.GetActivity(), str, map);
    }

    public static native void nativeSupportSessionBegan();

    public static native void nativeSupportSessionEnded();

    public static native void nativeUnreadMessagesCountReceived(int i10);

    public static boolean onMessageReceived(Context context, Object obj) {
        return PushNotificationUtils.onMessageReceived(context, obj);
    }

    public static void Initialize(Application application, String str, String str2) {
        Initialize(application, str, str2, false, true, -1);
    }

    public static void Initialize(Application application, String str, String str2, boolean z10, boolean z11, int i10) {
        try {
            if (s_nativeSDKInitialized) {
                return;
            }
            HashMap map = new HashMap();
            if (z11) {
                map.put("enableInAppNotification", Boolean.TRUE);
            }
            map.put("enableLogging", Boolean.valueOf(z10));
            map.put("screenOrientation", Integer.valueOf(i10));
            com.helpshift.Helpshift.install(application, str2, str, map);
            s_nativeSDKInitialized = true;
        } catch (Throwable unused) {
        }
    }
}
