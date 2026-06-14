package com.ironsource;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.environment.StringUtils;
import com.unity3d.mediation.adapters.levelplay.LevelPlayBaseAdapter;
import io.bidmachine.BidMachine;

/* JADX INFO: renamed from: com.ironsource.o9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
class C3638o9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f38578a = "IntegrationHelper";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f38579b = "getNetworkSDKVersion";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f38580c = "getAdapterSDKVersion";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f38581d = "getAdapterVersion";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f38582e = "getVersion";

    /* JADX INFO: renamed from: com.ironsource.o9$a */
    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f38583a;

        a(Context context) {
            this.f38583a = context;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                Log.w(C3638o9.f38578a, "--------------- Google Play Services --------------");
                if (this.f38583a.getPackageManager().getApplicationInfo(this.f38583a.getPackageName(), 128).metaData.containsKey("com.google.android.gms.version")) {
                    Log.i(C3638o9.f38578a, "Google Play Services - VERIFIED");
                    String strB = com.ironsource.mediationsdk.r.m().b(this.f38583a);
                    if (!TextUtils.isEmpty(strB)) {
                        Log.i(C3638o9.f38578a, "GAID is: " + strB + " (use this for test devices)");
                    }
                } else {
                    Log.e(C3638o9.f38578a, "Google Play Services - MISSING");
                }
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                Log.e(C3638o9.f38578a, "Google Play Services - MISSING");
            }
        }
    }

    C3638o9() {
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean a(android.content.Context r6, java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3638o9.a(android.content.Context, java.lang.String):boolean");
    }

    static void b(Context context) {
        Log.i(f38578a, "Verifying Integration:");
        c(context);
        String[] strArr = {"AppLovin", "APS", BidMachine.NAME, "Bigo", "Chartboost", "Fyber", "AdMob", "HyprMX", "InMobi", "IronSource", com.vungle.ads.h.OMSDK_PARTNER_NAME, "Facebook", "Mintegral", "MobileFuse", "Moloco", "MyTarget", "Ogury", "Pangle", "Smaato", "SuperAwesome", N6.H1, "Verve", "Yandex"};
        for (int i10 = 0; i10 < 23; i10++) {
            String str = strArr[i10];
            if (a(context, str)) {
                String lowerCase = StringUtils.toLowerCase(str);
                lowerCase.hashCode();
                switch (lowerCase) {
                    case "vungle":
                        Log.i(f38578a, ">>>> Liftoff Monetization - VERIFIED");
                        break;
                    case "admob":
                        Log.i(f38578a, ">>>> Google (AdMob and Ad Manager) - VERIFIED");
                        break;
                    case "facebook":
                        Log.i(f38578a, ">>>> Meta - VERIFIED");
                        break;
                    default:
                        Log.i(f38578a, ">>>> " + str + " - VERIFIED");
                        break;
                }
            } else {
                String lowerCase2 = StringUtils.toLowerCase(str);
                lowerCase2.hashCode();
                switch (lowerCase2) {
                    case "vungle":
                        Log.i(f38578a, ">>>> Liftoff Monetization - NOT VERIFIED");
                        break;
                    case "admob":
                        Log.i(f38578a, ">>>> Google (AdMob and Ad Manager) - NOT VERIFIED");
                        break;
                    case "facebook":
                        Log.i(f38578a, ">>>> Meta - NOT VERIFIED");
                        break;
                    default:
                        Log.e(f38578a, ">>>> " + str + " - NOT VERIFIED");
                        break;
                }
            }
        }
        a(context);
    }

    private static void c(Context context) {
        Log.i(f38578a, "*** Permissions ***");
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.checkPermission("android.permission.INTERNET", context.getPackageName()) == 0) {
            Log.i(f38578a, "android.permission.INTERNET - VERIFIED");
        } else {
            Log.e(f38578a, "android.permission.INTERNET - MISSING");
        }
        if (packageManager.checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0) {
            Log.i(f38578a, "android.permission.ACCESS_NETWORK_STATE - VERIFIED");
        } else {
            Log.e(f38578a, "android.permission.ACCESS_NETWORK_STATE - MISSING");
        }
    }

    private static void b(Object obj) {
        String str;
        try {
            Class<?> cls = obj.getClass();
            if (obj instanceof LevelPlayBaseAdapter) {
                str = f38579b;
            } else {
                str = f38580c;
            }
            Log.i(f38578a, "SDK Version - " + ((String) cls.getMethod(str, null).invoke(obj, null)));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            Log.w(f38578a, "Unable to get SDK version");
        }
    }

    private static void a(Context context) {
        new a(context).start();
    }

    private static void a(Object obj) {
        try {
            Log.i(f38578a, "Adapter Version - " + ((String) obj.getClass().getMethod(obj instanceof LevelPlayBaseAdapter ? f38581d : "getVersion", null).invoke(obj, null)));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            Log.w(f38578a, "Unable to get adapter version");
        }
    }
}
