package com.mbridge.msdk.foundation.tools;

import android.net.ConnectivityManager;

/* JADX INFO: loaded from: classes7.dex */
public class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ConnectivityManager f42873a;

    public static synchronized ConnectivityManager a() {
        try {
        } catch (Exception e10) {
            q0.b("NetManager", e10.getMessage());
        }
        if (f42873a != null || com.mbridge.msdk.foundation.controller.c.n().d() == null) {
        } else {
            f42873a = (ConnectivityManager) com.mbridge.msdk.foundation.controller.c.n().d().getSystemService("connectivity");
        }
        return f42873a;
    }
}
