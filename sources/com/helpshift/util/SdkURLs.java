package com.helpshift.util;

/* JADX INFO: loaded from: classes7.dex */
public class SdkURLs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f31279a = "https://webchat.helpshift.com/latest/android/webChat.js";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f31280b = "https://webchat.helpshift.com/latest/android/android-mapping.json";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f31281c = "https://d2duuy9yo5pldo.cloudfront.net/hc-android-mapping.json";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f31282d = "https://d2duuy9yo5pldo.cloudfront.net/android/helpcenter.js";

    public static void updateHosts(String str, String str2) {
        if (!Utils.isEmpty(str)) {
            f31279a = "https://" + str + "/latest/android/webChat.js";
            f31280b = "https://" + str + "/latest/android/android-mapping.json";
        }
        if (Utils.isEmpty(str2)) {
            return;
        }
        f31282d = "https://" + str2 + "/android/helpcenter.js";
        f31281c = "https://" + str2 + "/hc-android-mapping.json";
    }
}
