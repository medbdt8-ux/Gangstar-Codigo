package com.tiktok.util;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.WebSettings;
import androidx.annotation.RequiresApi;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.b;
import com.tiktok.appevents.edp.EDPConfig;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes8.dex */
public class SystemInfoUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static PackageManager f53828a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static PackageInfo f53829b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static Application f53830c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static String f53831d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static b f53832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f53833f;

    static class a implements InstallReferrerStateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InstallReferrerClient f53834a;

        /* JADX INFO: renamed from: com.tiktok.util.SystemInfoUtil$a$a, reason: collision with other inner class name */
        class RunnableC0743a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f53835a;

            RunnableC0743a(int i10) {
                this.f53835a = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (this.f53835a == 0) {
                        try {
                            ReferrerDetails installReferrer = a.this.f53834a.getInstallReferrer();
                            SystemInfoUtil.f53832e = new b(installReferrer.getInstallReferrer(), installReferrer.getInstallBeginTimestampSeconds(), installReferrer.getReferrerClickTimestampSeconds());
                        } catch (Throwable unused) {
                        }
                    }
                    a.this.f53834a.endConnection();
                } catch (Throwable unused2) {
                }
            }
        }

        a(InstallReferrerClient installReferrerClient) {
            this.f53834a = installReferrerClient;
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerServiceDisconnected() {
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerSetupFinished(int i10) {
            try {
                TTHandlerUtil.getInstance().post(new RunnableC0743a(i10));
            } catch (Throwable unused) {
            }
        }
    }

    static {
        try {
            Application applicationContext = TikTokBusinessSdk.getApplicationContext();
            f53830c = applicationContext;
            PackageManager packageManager = applicationContext.getPackageManager();
            f53828a = packageManager;
            f53829b = packageManager.getPackageInfo(TikTokBusinessSdk.getApplicationContext().getPackageName(), 0);
        } catch (Exception unused) {
        }
        f53833f = null;
    }

    public static String getAndroidVersion() {
        return Build.VERSION.SDK_INT + "";
    }

    public static String getAppName() {
        return f53830c.getApplicationInfo().loadLabel(f53828a).toString();
    }

    public static String getAppSessionId() {
        if (TextUtils.isEmpty(f53831d)) {
            initAppSessionId();
        }
        return f53831d;
    }

    public static int getAppVersionCode() {
        if (f53829b == null) {
            return 0;
        }
        return Build.VERSION.SDK_INT >= 28 ? (int) f53829b.getLongVersionCode() : f53829b.versionCode;
    }

    public static String getAppVersionName() {
        PackageInfo packageInfo = f53829b;
        return packageInfo == null ? "" : packageInfo.versionName;
    }

    public static b getInstallReferrer() {
        if (f53832e == null) {
            initInstallReferrer();
        }
        return f53832e;
    }

    public static String getLocalIpAddress() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getLocale() {
        return Locale.getDefault().getLanguage();
    }

    public static String getNetworkClass(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception unused) {
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            if (activeNetworkInfo.getType() == 1) {
                return "WIFI";
            }
            if (activeNetworkInfo.getType() == 0) {
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return "2G";
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return "3G";
                    case 13:
                    case 18:
                    case 19:
                        return "4G";
                    case 20:
                        return "5G";
                    default:
                        return "?";
                }
            }
            return "?";
        }
        return "-";
    }

    public static String getPackageName() {
        return f53829b.packageName;
    }

    public static String getSDKVersion() {
        return "1.5.0";
    }

    public static int[] getScreenWidthAndHeight() {
        try {
            Display defaultDisplay = ((WindowManager) TikTokBusinessSdk.getApplicationContext().getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
        } catch (Throwable unused) {
            return new int[]{0, 0};
        }
    }

    public static String getUserAgent() {
        if (f53833f == null) {
            initUserAgent();
        }
        return f53833f;
    }

    public static void initAppSessionId() {
        try {
            f53831d = UUID.randomUUID().toString();
        } catch (Throwable unused) {
        }
    }

    public static void initInstallReferrer() {
        try {
            if (f53832e != null) {
                return;
            }
            InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(TikTokBusinessSdk.getApplicationContext()).build();
            installReferrerClientBuild.startConnection(new a(installReferrerClientBuild));
        } catch (Throwable unused) {
        }
    }

    @RequiresApi(api = 17)
    public static void initUserAgent() {
        if (f53833f != null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("ua_init", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)), null);
            v5.a aVar = new v5.a(TikTokBusinessSdk.getApplicationContext());
            String str = aVar.get("com.tiktok.user.agent");
            f53833f = str;
            if (TextUtils.isEmpty(str)) {
                String defaultUserAgent = WebSettings.getDefaultUserAgent(TikTokBusinessSdk.getApplicationContext());
                f53833f = defaultUserAgent;
                aVar.set("com.tiktok.user.agent", defaultUserAgent);
            }
            e = null;
        } catch (Exception e10) {
            e = e10;
            f53833f = System.getProperty("http.agent");
        }
        if (f53833f == null) {
            f53833f = "";
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("ua_end", TTUtil.getMetaException(e, Long.valueOf(jCurrentTimeMillis2), 2).put("latency", jCurrentTimeMillis2 - jCurrentTimeMillis), null);
        } catch (Exception unused) {
        }
    }

    public static void updateSensigInfo() {
        try {
            s5.a sensigInfo = TTUtil.getSensigInfo(TikTokBusinessSdk.getApplicationContext());
            if (sensigInfo == null || TextUtils.isEmpty(sensigInfo.getRegexList())) {
                return;
            }
            EDPConfig.f53784l = sensigInfo.getVersion();
            EDPConfig.f53783k = sensigInfo.getRegexList();
        } catch (Throwable unused) {
        }
    }
}
