package com.ironsource;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.mediation.LevelPlay;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class Ge {
    private static final String A = "mcc";
    private static final String B = "mnc";
    private static final String C = "icc";
    private static final String D = "mCar";
    private static final String E = "tz";
    private static final String F = "tzOff";
    private static final String G = "rvManual";
    private static final String H = "ts";
    private static final String I = "android";
    private static final String J = "impression";
    private static final String K = "placementId";
    private static final String L = "=";
    private static final String M = "&";
    static String N = "";
    static String O = "";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f35000a = "https://i-sdk.mediation.unity3d.com/sdk/v";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f35001b = "?request=";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f35002c = "platform";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f35003d = "applicationKey";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f35004e = "applicationUserId";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f35005f = "sdkVersion";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f35006g = "pluginType";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f35007h = "pluginVersion";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f35008i = "plugin_fw_v";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f35009j = "advId";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f35010k = "auid";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f35011l = "isDemandOnly";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f35012m = "serr";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f35013n = "appVer";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f35014o = "osVer";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f35015p = "devModel";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f35016q = "devMake";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f35017r = "connType";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f35018s = "rawConnType";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f35019t = "mt";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f35020u = "fs";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f35021v = "coppa";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f35022w = "dff";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f35023x = "browserUserAgent";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f35024y = "deviceLang";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f35025z = "bundleId";

    public static String a() {
        return N;
    }

    public static String b() {
        return O;
    }

    public static void c(String str) {
        O = str;
    }

    public static String a(Context context, String str, String str2, String str3, String str4, boolean z10, List<Pair<String, String>> list, boolean z11) throws UnsupportedEncodingException {
        String str5;
        List<String> list2;
        InterfaceC3805y7 interfaceC3805y7I = Ib.U().i();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("platform", "android"));
        arrayList.add(new Pair("applicationKey", str));
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(new Pair("applicationUserId", str2));
        }
        arrayList.add(new Pair("sdkVersion", LevelPlay.getSdkVersion()));
        if (z10) {
            arrayList.add(new Pair(G, "1"));
        }
        if (!IronSourceUtils.g()) {
            arrayList.add(new Pair(f35012m, "0"));
        }
        if (!TextUtils.isEmpty(ConfigFile.getConfigFile().getPluginType())) {
            arrayList.add(new Pair(f35006g, ConfigFile.getConfigFile().getPluginType()));
        }
        if (!TextUtils.isEmpty(ConfigFile.getConfigFile().getPluginVersion())) {
            arrayList.add(new Pair(f35007h, ConfigFile.getConfigFile().getPluginVersion()));
        }
        if (!TextUtils.isEmpty(ConfigFile.getConfigFile().getPluginFrameworkVersion())) {
            arrayList.add(new Pair(f35008i, ConfigFile.getConfigFile().getPluginFrameworkVersion()));
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(new Pair(f35009j, str3));
        }
        if (!TextUtils.isEmpty(str4)) {
            arrayList.add(new Pair("mt", str4));
        }
        String strB = B1.b(context, context.getPackageName());
        if (!TextUtils.isEmpty(strB)) {
            arrayList.add(new Pair(f35013n, strB));
        }
        arrayList.add(new Pair(f35014o, Build.VERSION.SDK_INT + ""));
        arrayList.add(new Pair(f35016q, Build.MANUFACTURER));
        arrayList.add(new Pair(f35015p, Build.MODEL));
        arrayList.add(new Pair("fs", (IronSourceUtils.c(context) ? 1 : 0) + ""));
        ConcurrentHashMap<String, List<String>> concurrentHashMapC = C3603ma.b().c();
        if (concurrentHashMapC.containsKey(com.ironsource.mediationsdk.metadata.a.f38140b)) {
            arrayList.add(new Pair(f35021v, concurrentHashMapC.get(com.ironsource.mediationsdk.metadata.a.f38140b).get(0)));
        }
        if (concurrentHashMapC.containsKey(com.ironsource.mediationsdk.metadata.a.f38144f)) {
            String str6 = concurrentHashMapC.get(com.ironsource.mediationsdk.metadata.a.f38144f).get(0);
            if (!TextUtils.isEmpty(str6) && str6.equalsIgnoreCase(com.ironsource.mediationsdk.metadata.a.f38148j)) {
                arrayList.add(new Pair("ts", "1"));
            }
        }
        if (concurrentHashMapC.containsKey(com.ironsource.mediationsdk.metadata.a.f38142d)) {
            String str7 = concurrentHashMapC.get(com.ironsource.mediationsdk.metadata.a.f38142d).get(0);
            if (!TextUtils.isEmpty(str7) && str7.equalsIgnoreCase("true")) {
                arrayList.add(new Pair(f35022w, "1"));
            }
        }
        if (concurrentHashMapC.containsKey(com.ironsource.mediationsdk.metadata.a.f38143e) && (list2 = concurrentHashMapC.get(com.ironsource.mediationsdk.metadata.a.f38143e)) != null) {
            arrayList.add(new Pair(com.ironsource.mediationsdk.metadata.a.f38143e, list2.get(0)));
        }
        String strA = IronSourceUtils.a(context);
        if (!TextUtils.isEmpty(strA)) {
            arrayList.add(new Pair(f35017r, strA));
        }
        String strD = Y3.d(context);
        if (!TextUtils.isEmpty(strD)) {
            arrayList.add(new Pair(f35018s, strD));
        }
        if (list != null) {
            arrayList.addAll(list);
        }
        String strS = interfaceC3805y7I.s();
        if (strS.length() != 0) {
            arrayList.add(new Pair(f35023x, strS));
        }
        try {
            str5 = interfaceC3805y7I.c(context) + "-" + interfaceC3805y7I.A(context);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            str5 = null;
        }
        if (str5 != null && str5.length() != 0) {
            arrayList.add(new Pair(f35024y, str5));
        }
        arrayList.add(new Pair("bundleId", context.getPackageName()));
        arrayList.add(new Pair("mcc", "" + X3.b(context)));
        arrayList.add(new Pair("mnc", "" + X3.c(context)));
        String strG = interfaceC3805y7I.G(context);
        if (!TextUtils.isEmpty(strG)) {
            arrayList.add(new Pair("icc", strG));
        }
        String strU = interfaceC3805y7I.u(context);
        if (!TextUtils.isEmpty(strU)) {
            arrayList.add(new Pair(D, strU));
        }
        String strD2 = interfaceC3805y7I.d();
        if (!TextUtils.isEmpty(strD2)) {
            arrayList.add(new Pair("tz", strD2));
        }
        arrayList.add(new Pair(F, "" + interfaceC3805y7I.m()));
        String strD3 = interfaceC3805y7I.d(context);
        if (!TextUtils.isEmpty(strD3)) {
            arrayList.add(new Pair("auid", strD3));
        }
        if (z11) {
            arrayList.add(new Pair("isDemandOnly", "1"));
        }
        arrayList.add(new Pair(N6.f35407j0, String.valueOf(C3542j0.a())));
        String strA2 = a(arrayList);
        N = strA2;
        return a(LevelPlay.getSdkVersion()) + URLEncoder.encode(K9.e(C3598m5.b().c(), strA2), "UTF-8");
    }

    private static void b(String str) {
        f35000a = str;
    }

    public static String a(String str, boolean z10, int i10) throws UnsupportedEncodingException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("impression", Boolean.toString(z10)));
        arrayList.add(new Pair("placementId", Integer.toString(i10)));
        return str + "&" + a(arrayList);
    }

    private static String a(List<Pair<String, String>> list) throws UnsupportedEncodingException {
        String str = "";
        for (Pair<String, String> pair : list) {
            if (str.length() > 0) {
                str = str + "&";
            }
            str = str + ((String) pair.first) + "=" + URLEncoder.encode((String) pair.second, "UTF-8");
        }
        return str;
    }

    private static String a(String str) {
        return f35000a + str + f35001b;
    }
}
