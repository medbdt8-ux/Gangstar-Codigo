package com.hyprmx.android.sdk.utility;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import androidx.core.content.ContextCompat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32237a;

    public e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f32237a = context;
    }

    public final String a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) ContextCompat.getSystemService(this.f32237a, ConnectivityManager.class);
        String subtypeName = null;
        NetworkCapabilities networkCapabilities = connectivityManager != null ? connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()) : null;
        if (networkCapabilities != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16)) {
            if (networkCapabilities.hasTransport(1)) {
                subtypeName = "WIFI";
            } else if (networkCapabilities.hasTransport(0)) {
                TelephonyManager telephonyManager = (TelephonyManager) ContextCompat.getSystemService(this.f32237a, TelephonyManager.class);
                if (telephonyManager == null || !telephonyManager.isNetworkRoaming()) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        subtypeName = activeNetworkInfo.getSubtypeName();
                    }
                } else {
                    subtypeName = "roaming";
                }
            } else if (networkCapabilities.hasTransport(2)) {
                subtypeName = "Bluetooth";
            } else if (networkCapabilities.hasTransport(3)) {
                subtypeName = "Ethernet";
            } else if (networkCapabilities.hasTransport(4)) {
                subtypeName = "VPN";
            } else if (networkCapabilities.hasTransport(5)) {
                subtypeName = "Wifi Aware";
            } else if (networkCapabilities.hasTransport(6)) {
                subtypeName = "Lowpan";
            }
        }
        if (subtypeName == null) {
            subtypeName = "Undetermined";
        }
        HyprMXLog.d("Connection Type:".concat(subtypeName));
        return subtypeName;
    }
}
