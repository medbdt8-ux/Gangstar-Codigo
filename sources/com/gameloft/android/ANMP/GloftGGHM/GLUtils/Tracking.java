package com.gameloft.android.ANMP.GloftGGHM.GLUtils;

import android.os.Build;
import androidx.media3.common.C;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.InstallReferrerUtils;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes5.dex */
public class Tracking {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f19248a = "GGHM";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f19249b = "9.7.0f";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f19250c = "2.1";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f19251d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f19252e = "https://201205igp.gameloft.com/redir/hdloading.php?game=#GAME#&country=#COUNTRY#&lg=#LANG#&ver=#IGP_VERSION#&device=#DEVICE#&f=#FIRMWARE#&hdidfv=#HDIDFV#&g_ver=#VERSION#&google_adid=#GOOGLE_ADID#&google_optout=#GOOGLE_OPTOUT#";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static String f19253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static String f19254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static String f19255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static String f19256i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static String f19257j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ReentrantLock f19258k = new ReentrantLock();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f19260b;

        a(String str, int i10) {
            this.f19259a = str;
            this.f19260b = i10;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:33:0x016c A[Catch: Exception -> 0x0299, TRY_ENTER, TryCatch #0 {Exception -> 0x0299, blocks: (B:3:0x000d, B:5:0x0038, B:10:0x007a, B:12:0x0088, B:13:0x00a4, B:15:0x00b2, B:16:0x00ce, B:20:0x00d7, B:21:0x00e9, B:22:0x00f9, B:23:0x0109, B:24:0x011b, B:26:0x0123, B:28:0x012e, B:29:0x0143, B:30:0x0154, B:33:0x016c, B:34:0x017a, B:36:0x0180, B:38:0x018b, B:40:0x0193, B:43:0x019f, B:45:0x01a5, B:47:0x01af, B:48:0x01c0, B:49:0x01d4, B:52:0x01da, B:54:0x01e0, B:56:0x01e8, B:59:0x01ee, B:61:0x01f4, B:63:0x01fe, B:65:0x0206, B:67:0x0247, B:69:0x024f, B:74:0x0258, B:75:0x0262, B:76:0x027d, B:80:0x0285, B:6:0x004a, B:8:0x0057, B:9:0x0069), top: B:85:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0180 A[Catch: Exception -> 0x0299, TryCatch #0 {Exception -> 0x0299, blocks: (B:3:0x000d, B:5:0x0038, B:10:0x007a, B:12:0x0088, B:13:0x00a4, B:15:0x00b2, B:16:0x00ce, B:20:0x00d7, B:21:0x00e9, B:22:0x00f9, B:23:0x0109, B:24:0x011b, B:26:0x0123, B:28:0x012e, B:29:0x0143, B:30:0x0154, B:33:0x016c, B:34:0x017a, B:36:0x0180, B:38:0x018b, B:40:0x0193, B:43:0x019f, B:45:0x01a5, B:47:0x01af, B:48:0x01c0, B:49:0x01d4, B:52:0x01da, B:54:0x01e0, B:56:0x01e8, B:59:0x01ee, B:61:0x01f4, B:63:0x01fe, B:65:0x0206, B:67:0x0247, B:69:0x024f, B:74:0x0258, B:75:0x0262, B:76:0x027d, B:80:0x0285, B:6:0x004a, B:8:0x0057, B:9:0x0069), top: B:85:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:69:0x024f A[Catch: Exception -> 0x0299, TryCatch #0 {Exception -> 0x0299, blocks: (B:3:0x000d, B:5:0x0038, B:10:0x007a, B:12:0x0088, B:13:0x00a4, B:15:0x00b2, B:16:0x00ce, B:20:0x00d7, B:21:0x00e9, B:22:0x00f9, B:23:0x0109, B:24:0x011b, B:26:0x0123, B:28:0x012e, B:29:0x0143, B:30:0x0154, B:33:0x016c, B:34:0x017a, B:36:0x0180, B:38:0x018b, B:40:0x0193, B:43:0x019f, B:45:0x01a5, B:47:0x01af, B:48:0x01c0, B:49:0x01d4, B:52:0x01da, B:54:0x01e0, B:56:0x01e8, B:59:0x01ee, B:61:0x01f4, B:63:0x01fe, B:65:0x0206, B:67:0x0247, B:69:0x024f, B:74:0x0258, B:75:0x0262, B:76:0x027d, B:80:0x0285, B:6:0x004a, B:8:0x0057, B:9:0x0069), top: B:85:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x0281 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0283 A[ADDED_TO_REGION] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 692
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.gameloft.android.ANMP.GloftGGHM.GLUtils.Tracking.a.run():void");
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String strBuildURL;
            String referrer;
            Tracking.f19258k.lock();
            try {
                strBuildURL = Tracking.buildURL(Tracking.f19252e);
                referrer = InstallReferrerUtils.getReferrer(SUtils.getApplicationContext());
                if (referrer == null || referrer.compareTo("") == 0) {
                    try {
                        Thread.sleep(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                    } catch (Exception unused) {
                    }
                    referrer = InstallReferrerUtils.getReferrer(SUtils.getApplicationContext());
                }
            } catch (Exception unused2) {
            }
            if (referrer == null || referrer.compareTo("") == 0) {
                Tracking.f19258k.unlock();
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strBuildURL);
            sb2.append("&enc=1");
            if (SUtils.getPreferenceBoolean("trc_SentIR", false, Tracking.f19248a)) {
                Tracking.f19258k.unlock();
            } else {
                SUtils.setPreference("trc_SentIR", Boolean.TRUE, Tracking.f19248a);
                Tracking.f19258k.unlock();
            }
        }
    }

    public static void SendInstallReferrer() {
        new Thread(new b()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String buildURL(String str) {
        Locale locale = Locale.getDefault();
        f19254g = locale.getLanguage();
        String strRetrieveDeviceCountry = Device.retrieveDeviceCountry();
        f19255h = strRetrieveDeviceCountry;
        if (strRetrieveDeviceCountry == "") {
            f19255h = locale.getCountry();
        }
        int googleAdIdStatus = Device.getGoogleAdIdStatus();
        if (googleAdIdStatus != 0) {
            googleAdIdStatus = 1;
        }
        return str.replace("#GAME#", f19248a).replace("#COUNTRY#", f19255h).replace("#LANG#", f19254g).replace("#VERSION#", f19249b).replace("#DEVICE#", f19256i).replace("#FIRMWARE#", f19257j).replace("#HDIDFV#", f19253f).replace("#IGP_VERSION#", f19250c).replace("#GOOGLE_ADID#", "").replace("#GOOGLE_OPTOUT#", Integer.toString(googleAdIdStatus)).replace(" ", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void clearFlags() {
        f19251d = 0;
    }

    public static void init() {
        f19253f = Device.getHDIDFV();
        f19256i = Build.MANUFACTURER + "_" + Build.MODEL;
        f19257j = Build.VERSION.RELEASE;
        Device.initGoogleAdId();
    }

    public static void onLaunchGame() {
        onLaunchGame(2, "");
    }

    public static void setFlag(int i10) {
        f19251d = i10 | f19251d;
    }

    public static boolean testFlags(int i10) {
        return (f19251d & i10) == i10;
    }

    public static void onLaunchGame(int i10) {
        onLaunchGame(i10, "");
    }

    public static void onLaunchGame(int i10, String str) {
        try {
            new Thread(new a(str, i10)).start();
        } catch (Exception unused) {
        }
    }
}
