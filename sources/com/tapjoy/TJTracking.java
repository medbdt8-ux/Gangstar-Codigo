package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.tapjoy.TJTracking;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class TJTracking {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f53130a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f53131b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f53132c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f53133d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f53134e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f53135f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f53136g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f53137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f53138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f53139j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f53140k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f53141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static long f53142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f53143n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f53144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f53145p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static AdvertisingIdClient.Info f53146q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static SharedPreferences f53147r;

    @NotNull
    public static final TJTracking INSTANCE = new TJTracking();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final kotlin.f f53148s = kotlin.g.lazy(new oc.a() { // from class: q5.z
        @Override // oc.a
        public final Object invoke() {
            return TJTracking.a();
        }
    });

    public static final ExecutorService a() {
        return Executors.newSingleThreadExecutor();
    }

    public static String b() {
        SharedPreferences sharedPreferences = f53147r;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(TapjoyConstants.PREF_INSTALL_ID, "");
            String str = string != null ? string : "";
            f53133d = str;
            if (str.length() == 0) {
                try {
                    UUID uuidRandomUUID = UUID.randomUUID();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(uuidRandomUUID);
                    sb2.append(jCurrentTimeMillis);
                    String strSHA256 = TapjoyUtil.SHA256(sb2.toString());
                    Intrinsics.checkNotNullExpressionValue(strSHA256, "SHA256(...)");
                    f53133d = strSHA256;
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(TapjoyConstants.PREF_INSTALL_ID, f53133d);
                    editorEdit.apply();
                } catch (Exception e10) {
                    TapjoyLog.d("Error generating install id: " + e10.getMessage());
                }
            }
        }
        return f53133d;
    }

    public static String c() {
        SharedPreferences sharedPreferences = f53147r;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(TapjoyConstants.PREF_TEST_ID, "");
            String str = string != null ? string : "";
            f53135f = str;
            if (str.length() == 0) {
                try {
                    String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    f53135f = string2;
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(TapjoyConstants.PREF_TEST_ID, f53135f);
                    editorEdit.apply();
                } catch (Exception e10) {
                    TapjoyLog.d("Error generating test id: " + e10.getMessage());
                }
            }
        }
        return f53135f;
    }

    public final void fetchAdvertisingID(@Nullable Context context) {
        if (f53137h || context == null) {
            return;
        }
        try {
            a(context, !isLegacyIdFallbackAllowed());
            f53137h = true;
        } catch (Exception e10) {
            TapjoyLog.e("Error fetching advertising id: " + e10.getMessage());
        }
    }

    public final boolean getAdIdCheckDisabled() {
        return f53144o;
    }

    public final boolean getAdTrackingEnableIfPresent() {
        if (isAdvertisingIdPresent()) {
            return f53138i;
        }
        return false;
    }

    @NotNull
    public final String getAdvertisingID() {
        return f53132c;
    }

    @NotNull
    public final String getAdvertisingIdIfAllowed() {
        return (isAdvertisingIdPresent() && isAdvertisingIdAllowed()) ? f53132c : "";
    }

    @NotNull
    public final String getAndroidID() {
        return f53134e;
    }

    @Nullable
    public final String getAndroidIDIfAllowed() {
        if ((!isLegacyIdFallbackAllowed() || isAdvertisingIdPresent()) && isGooglePlayServiceIntegrated()) {
            return null;
        }
        return f53134e;
    }

    @NotNull
    public final String getAppSetID() {
        return f53136g;
    }

    @Nullable
    public final Long getDeviceGpsVersion() {
        long j10 = f53142m;
        if (j10 != 0) {
            return Long.valueOf(j10);
        }
        return null;
    }

    @NotNull
    public final String getInstallID() {
        return f53133d;
    }

    public final boolean getLegacyIdFallbackAllowed() {
        return f53145p;
    }

    @Nullable
    public final String getLevelPlayAuid() {
        return f53131b;
    }

    public final boolean getOptOutAdvertisingID(@Nullable Context context) {
        if (context == null) {
            return false;
        }
        f53147r = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
        return !isAdvertisingIdAllowed();
    }

    @Nullable
    public final Integer getPackagedGpsVersion() {
        int i10 = f53143n;
        if (i10 != 0) {
            return Integer.valueOf(i10);
        }
        return null;
    }

    @NotNull
    public final String getTestID() {
        return f53135f;
    }

    @Nullable
    public final String getUnityAdsIdfi() {
        return f53130a;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init() {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJTracking.init():void");
    }

    public final boolean isAdvertisingIdAllowed() {
        SharedPreferences sharedPreferences = f53147r;
        if (sharedPreferences == null || !sharedPreferences.contains(TapjoyConstants.PREF_OPTOUT_ADVERTISING_ID)) {
            return true;
        }
        return !(f53147r != null ? r0.getBoolean(TapjoyConstants.PREF_OPTOUT_ADVERTISING_ID, false) : false);
    }

    public final boolean isAdvertisingIdPresent() {
        return f53132c.length() > 0;
    }

    public final boolean isAndroidIdPresent() {
        return f53134e.length() > 0;
    }

    public final boolean isGooglePlayServiceIntegrated() {
        String connectFlagValue = TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK);
        return ((f53140k || f53141l) && connectFlagValue != null && Intrinsics.areEqual(connectFlagValue, "true")) ? false : true;
    }

    public final boolean isGpsAvailable() {
        return f53140k;
    }

    public final boolean isGpsManifestConfigured() {
        return f53141l;
    }

    public final boolean isLegacyIdFallbackAllowed() {
        return TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK) != null && Intrinsics.areEqual(TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK), "true");
    }

    public final void optOutAdvertisingID(@Nullable final Context context, boolean z10) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit = (context == null || (sharedPreferences = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0)) == null) ? null : sharedPreferences.edit();
        if (editorEdit != null) {
            editorEdit.putBoolean(TapjoyConstants.PREF_OPTOUT_ADVERTISING_ID, z10);
        }
        if (editorEdit != null) {
            editorEdit.apply();
        }
        if (Tapjoy.isConnected()) {
            if (z10) {
                f53132c = "";
            } else if (f53132c.length() == 0 || Intrinsics.areEqual(f53132c, "00000000-0000-0000-0000-000000000000")) {
                f53137h = false;
                ((ExecutorService) f53148s.getValue()).submit(new Runnable() { // from class: q5.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        TJTracking.a(context);
                    }
                });
            }
        }
    }

    public final void setAppSetID(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        f53136g = id2;
    }

    public static final void a(Context context) {
        if (context != null) {
            INSTANCE.fetchAdvertisingID(context);
        }
    }

    public final void a(Context context, boolean z10) {
        boolean z11;
        String id2;
        long longVersionCode;
        TapjoyLog.d("Looking for Google Play Services...");
        if (f53140k && f53141l) {
            TapjoyLog.d("Packaged Google Play Services found, fetching advertisingID...");
            TapjoyLog.d("Packaged Google Play Services version: " + f53143n);
            if (isAdvertisingIdAllowed()) {
                try {
                    f53146q = AdvertisingIdClient.getAdvertisingIdInfo(context);
                    z11 = true;
                } catch (Error | Exception unused) {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            f53139j = z11;
            try {
                TapjoyLog.d("Device's Google Play Services version: " + f53142m);
            } catch (Exception unused2) {
                TapjoyLog.d("Error getting device's Google Play Services version");
            }
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    longVersionCode = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).getLongVersionCode();
                } else {
                    longVersionCode = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
                }
                f53142m = longVersionCode;
                TapjoyLog.d("Device's Google Play Services version: " + longVersionCode);
            } catch (Exception unused3) {
                TapjoyLog.d("Error getting device's Google Play Services version");
            }
            String str = "";
            if (f53139j) {
                AdvertisingIdClient.Info info = f53146q;
                if (info != null && (id2 = info.getId()) != null) {
                    str = id2;
                }
                f53132c = str;
                f53138i = !(f53146q != null ? r8.isLimitAdTrackingEnabled() : true);
                TapjoyLog.d("Found advertising ID: " + f53132c);
                TapjoyLog.d("Is ad tracking enabled: " + f53138i);
                return;
            }
            TapjoyLog.d("Error getting advertisingID from Google Play Services");
            if (z10) {
                f53138i = false;
                if (isAdvertisingIdAllowed()) {
                    f53132c = "00000000-0000-0000-0000-000000000000";
                    f53139j = true;
                    return;
                } else {
                    f53132c = "";
                    f53139j = false;
                    return;
                }
            }
            return;
        }
        TapjoyLog.i("Google Play Services not found");
    }
}
