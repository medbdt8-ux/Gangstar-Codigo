package gadsme.support;

import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import gadsme.bind.Support;
import java.io.File;

/* JADX INFO: loaded from: classes8.dex */
public class Native {
    public static String GADSME_SDK_VERSION;

    public static void detectMobileConnection(final Support.Func1<Boolean, Void> func1) {
        Runnable runnable = new Runnable() { // from class: gadsme.support.Native.1
            @Override // java.lang.Runnable
            public void run() {
                Network activeNetwork;
                NetworkCapabilities networkCapabilities;
                ConnectivityManager connectivityManager = (ConnectivityManager) Support.getContext().getSystemService("connectivity");
                if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                    return;
                }
                if (networkCapabilities.hasTransport(1)) {
                    func1.run(Boolean.FALSE);
                }
                if (networkCapabilities.hasTransport(0)) {
                    func1.run(Boolean.TRUE);
                }
            }
        };
        runnable.run();
        detectMobileConnection_scheduleRunnable(runnable, 2.49d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void detectMobileConnection_scheduleRunnable(final Runnable runnable, final double d10) {
        Support.getUIThreadHandler().postDelayed(new Runnable() { // from class: gadsme.support.Native.2
            @Override // java.lang.Runnable
            public void run() {
                runnable.run();
                Native.detectMobileConnection_scheduleRunnable(runnable, d10);
            }
        }, Math.round(d10 * 1000.0d));
    }

    public static void openUrl(String str) {
        try {
            Support.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Throwable unused) {
        }
    }

    public static void requestBundleId(Support.Func1<String, Void> func1) {
        func1.run(Support.getContext().getApplicationContext().getPackageName());
    }

    public static void requestDeviceModel(Support.Func1<String, Void> func1) {
        String strRequestDeviceModel_capitalize;
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (str == null) {
            strRequestDeviceModel_capitalize = str2 != null ? requestDeviceModel_capitalize(str2) : null;
        } else if (str2 == null) {
            strRequestDeviceModel_capitalize = requestDeviceModel_capitalize(str);
        } else if (str2.startsWith(str)) {
            strRequestDeviceModel_capitalize = requestDeviceModel_capitalize(str2);
        } else {
            strRequestDeviceModel_capitalize = requestDeviceModel_capitalize(str) + " " + requestDeviceModel_capitalize(str2);
        }
        func1.run(strRequestDeviceModel_capitalize);
    }

    private static String requestDeviceModel_capitalize(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        for (char c10 : charArray) {
            if (z10 && Character.isLetter(c10)) {
                sb2.append(Character.toUpperCase(c10));
                z10 = false;
            } else {
                if (Character.isWhitespace(c10)) {
                    z10 = true;
                }
                sb2.append(c10);
            }
        }
        return sb2.toString();
    }

    public static void requestGdprConsentString(Support.Func1<String, Void> func1) {
        String string = PreferenceManager.getDefaultSharedPreferences(Support.getContext()).getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, "");
        if (string == null || string.trim().length() <= 0) {
            func1.run(null);
        } else {
            func1.run(string);
        }
    }

    public static void requestOperatingSystem(Support.Func1<String, Void> func1) {
        func1.run("Android " + Build.VERSION.RELEASE);
    }

    public static void requestScreenMetrics(Support.Func3<Integer, Integer, Integer, Void> func3) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) Support.getContext().getSystemService("window");
        if (windowManager != null && windowManager.getDefaultDisplay() != null) {
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        }
        func3.run(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels), Integer.valueOf(displayMetrics.densityDpi));
    }

    public static void requestStorageDirectories(Support.Func2<String, String, Void> func2) {
        File filesDir;
        String absolutePath = null;
        try {
            filesDir = Support.getContext().getFilesDir();
        } catch (Throwable unused) {
        }
        String absolutePath2 = filesDir != null ? filesDir.getAbsolutePath() : null;
        try {
            File cacheDir = Support.getContext().getCacheDir();
            if (cacheDir != null) {
                absolutePath = cacheDir.getAbsolutePath();
            }
        } catch (Throwable unused2) {
        }
        func2.run(absolutePath2, absolutePath);
    }

    public static void setGadsmeSdkVersion(String str) {
        GADSME_SDK_VERSION = str;
    }
}
