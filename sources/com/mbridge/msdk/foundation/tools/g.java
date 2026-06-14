package com.mbridge.msdk.foundation.tools;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.c;
import com.mbridge.msdk.mbsignalcommon.webEnvCheck.WebEnvCheckEntry;
import com.singular.sdk.internal.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile String f42855a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f42856b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f42857c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f42858d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f42859e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f42860f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f42861g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f42862h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f42863i = false;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f42864a;

        a(Context context) {
            this.f42864a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID) && com.mbridge.msdk.foundation.controller.authoritycontroller.b.i()) {
                try {
                    int i10 = AdvertisingIdClient.f25664a;
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.f42864a);
                    g.a(advertisingIdInfo.getId());
                    g.f42858d = advertisingIdInfo.isLimitAdTrackingEnabled() ? 1 : 0;
                    g.b(this.f42864a, advertisingIdInfo.getId(), g.f42858d);
                } catch (Exception unused) {
                    q0.d("DomainSameDiTool", "GET ADID ERROR TRY TO GET FROM GOOGLE PLAY APP");
                    try {
                        c.b bVarA = new c().a(this.f42864a);
                        g.a(bVarA.a());
                        g.f42858d = bVarA.b() ? 1 : 0;
                        g.b(this.f42864a, bVarA.a(), g.f42858d);
                    } catch (Exception unused2) {
                        q0.d("DomainSameDiTool", "GET ADID FROM GOOGLE PLAY APP ERROR");
                    }
                } catch (Throwable th) {
                    q0.b("DomainSameDiTool", th.getMessage());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, String str, int i10) {
        try {
            if (a1.b(str)) {
                y0.b(context, MBridgeConstans.SP_GA_ID, str);
            }
            y0.b(context, MBridgeConstans.SP_GA_ID_LIMIT, Integer.valueOf(i10));
        } catch (Exception e10) {
            q0.b("DomainSameDiTool", e10.getMessage());
        }
    }

    public static String c() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.l() || !com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.b.i()) {
            return TextUtils.isEmpty(f42856b) ? "" : f42856b;
        }
        if (!TextUtils.isEmpty(f42856b)) {
            return !com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() ? f42858d == 0 ? f42856b : "" : f42856b;
        }
        if (!f42857c) {
            a(com.mbridge.msdk.foundation.controller.c.n().d());
            f42857c = true;
        }
        return "";
    }

    public static String d() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.l() || !com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.b.i()) {
            return TextUtils.isEmpty(f42855a) ? "" : f42855a;
        }
        if (!TextUtils.isEmpty(f42855a)) {
            return !com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() ? f42858d == 0 ? f42855a : "" : f42855a;
        }
        m0.k();
        if (!f42857c) {
            a(com.mbridge.msdk.foundation.controller.c.n().d());
            f42857c = true;
        }
        return TextUtils.isEmpty(f42855a) ? "" : f42855a;
    }

    public static String e() {
        if (TextUtils.isEmpty(f42861g) && !f42860f) {
            b();
        }
        return f42861g;
    }

    public static int a() {
        return f42858d;
    }

    public static void a(int i10) {
        f42858d = i10;
    }

    public static void a(Context context) {
        new Thread(new a(context)).start();
    }

    public static String b() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.l() || !com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (f42860f) {
            return f42859e;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                ContentResolver contentResolver = com.mbridge.msdk.foundation.controller.c.n().d().getContentResolver();
                int i10 = Settings.Secure.getInt(contentResolver, Constants.AMAZON_LIMIT_AD_TRACKING);
                String string = Settings.Secure.getString(contentResolver, Constants.AMAZON_ADVERTISING_ID);
                jSONObject.put("status", i10);
                jSONObject.put("amazonId", string);
                String string2 = jSONObject.toString();
                if (!TextUtils.isEmpty(string2)) {
                    f42861g = string2;
                    f42859e = k0.b(string2);
                }
            } catch (Settings.SettingNotFoundException e10) {
                q0.b("DomainSameDiTool", e10.getMessage());
            }
        } catch (Throwable th) {
            q0.b("DomainSameDiTool", th.getMessage());
        }
        f42860f = true;
        return f42859e;
    }

    public static void a(String str) {
        f42856b = k0.b(str);
        f42855a = str;
    }

    public static void c(Context context) {
        if (context == null) {
            return;
        }
        try {
            WebEnvCheckEntry.class.getMethod("check", Context.class).invoke(WebEnvCheckEntry.class.newInstance(), context);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static boolean b(Context context) {
        try {
        } catch (Exception unused) {
            f42862h = false;
        }
        if (f42863i) {
            return f42862h;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            f42862h = context.getPackageManager().checkPermission(k0.a("DkP3hrKuHoPMH+zwL+fALkK/WQc5x5zH+TcincKNNVfWNVJcVM=="), context.getPackageName()) == 0;
        } else {
            f42862h = true;
        }
        f42863i = true;
        return f42862h;
    }
}
