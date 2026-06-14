package com.tapjoy;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class TJDeviceNetwork {

    @NotNull
    public static final TJDeviceNetwork INSTANCE = new TJDeviceNetwork();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f53024a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f53025b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f53026c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f53027d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f53028e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f53029f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f53030g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f53031h = "";

    static {
        Context context = TapjoyConnectCore.getInstance().getContext();
        if (context != null) {
            c(context);
            f53029f = b(context);
            f53030g = a(context);
        }
    }

    public static String a(Context context) {
        String subtypeName;
        String str = "";
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && (subtypeName = activeNetworkInfo.getSubtypeName()) != null) {
                    str = subtypeName;
                }
                TapjoyLog.d("connection_sub_type: " + str);
            }
            return str;
        } catch (Exception e10) {
            TapjoyLog.d("getConnectionSubType error: " + e10);
            return str;
        }
    }

    public static String b(Context context) {
        Network activeNetwork;
        String str = "";
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                str = (networkCapabilities == null || !networkCapabilities.hasTransport(1)) ? TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE : "wifi";
                TapjoyLog.d("connectivity: " + (networkCapabilities != null ? networkCapabilities.toString() : null));
                TapjoyLog.d("connection_type: " + str);
            }
            return str;
        } catch (Exception e10) {
            TapjoyLog.d("getConnectionType error: " + e10);
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(android.content.Context r4) {
        /*
            java.lang.String r0 = "substring(...)"
            java.lang.String r1 = "phone"
            java.lang.Object r4 = r4.getSystemService(r1)
            android.telephony.TelephonyManager r4 = (android.telephony.TelephonyManager) r4
            if (r4 == 0) goto L93
            java.lang.String r1 = r4.getNetworkOperatorName()     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            java.lang.String r2 = "getNetworkOperatorName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            com.tapjoy.TJDeviceNetwork.f53024a = r1     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            java.lang.String r1 = r4.getSimOperatorName()     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            java.lang.String r2 = "getSimOperatorName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            com.tapjoy.TJDeviceNetwork.f53025b = r1     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            java.lang.String r1 = r4.getNetworkCountryIso()     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            java.lang.String r2 = "getNetworkCountryIso(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            com.tapjoy.TJDeviceNetwork.f53026c = r1     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            java.lang.String r1 = r4.getNetworkOperator()     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            if (r1 == 0) goto L58
            int r2 = r1.length()     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            r3 = 5
            if (r2 == r3) goto L44
            int r2 = r1.length()     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            r3 = 6
            if (r2 != r3) goto L58
            goto L44
        L42:
            r4 = move-exception
            goto L75
        L44:
            r2 = 0
            r3 = 3
            java.lang.String r2 = r1.substring(r2, r3)     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            com.tapjoy.TJDeviceNetwork.f53027d = r2     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            java.lang.String r1 = r1.substring(r3)     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            com.tapjoy.TJDeviceNetwork.f53028e = r1     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
        L58:
            java.lang.String r4 = r4.getSimCountryIso()     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            if (r4 == 0) goto L70
            java.util.Locale r0 = java.util.Locale.US     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            java.lang.String r1 = "US"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            java.lang.String r4 = r4.toUpperCase(r0)     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            if (r4 != 0) goto L72
        L70:
            java.lang.String r4 = ""
        L72:
            com.tapjoy.TJDeviceNetwork.f53031h = r4     // Catch: java.lang.Exception -> L42 java.lang.SecurityException -> L8e
            return
        L75:
            java.lang.String r4 = r4.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Error getting carrier info: "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            com.tapjoy.TapjoyLog.d(r4)
            goto L93
        L8e:
            java.lang.String r4 = "Error accessing network operator info"
            com.tapjoy.TapjoyLog.d(r4)
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJDeviceNetwork.c(android.content.Context):void");
    }

    @NotNull
    public final String getCarrierCountryCode() {
        return f53026c;
    }

    @NotNull
    public final String getCarrierName() {
        return f53024a;
    }

    @NotNull
    public final String getCarrierNameSim() {
        return f53025b;
    }

    @NotNull
    public final String getConnectionSubType() {
        return f53030g;
    }

    @NotNull
    public final String getConnectionType() {
        return f53029f;
    }

    @NotNull
    public final String getDeviceCountrySIM() {
        return f53031h;
    }

    @NotNull
    public final String getMobileCountryCode() {
        return f53027d;
    }

    @NotNull
    public final String getMobileNetworkCode() {
        return f53028e;
    }

    public final void setCarrierCountryCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f53026c = str;
    }

    public final void setCarrierName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f53024a = str;
    }

    public final void setCarrierNameSim(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f53025b = str;
    }

    public final void setConnectionSubType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f53030g = str;
    }

    public final void setConnectionType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f53029f = str;
    }

    public final void setDeviceCountrySIM(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f53031h = str;
    }

    public final void setMobileCountryCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f53027d = str;
    }

    public final void setMobileNetworkCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f53028e = str;
    }
}
