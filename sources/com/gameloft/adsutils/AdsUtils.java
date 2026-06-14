package com.gameloft.adsutils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.ironsource.C3411b4;
import com.ironsource.sdk.controller.f;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class AdsUtils {
    private static Activity s_activity = null;
    private static String s_advertisingId = "";
    private static int s_advertisingIdStatus = -1;
    private static ViewGroup s_viewGroup;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AdsUtils.RefreshAdIdSync();
        }
    }

    public static String GenerateUUID() {
        return UUID.randomUUID().toString();
    }

    public static Activity GetActivity() {
        return s_activity;
    }

    public static Context GetApplicationContext() {
        try {
            return s_activity.getApplicationContext();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String GetCachePath() {
        try {
            return GetApplicationContext().getCacheDir().getAbsolutePath();
        } catch (Exception unused) {
            return "";
        }
    }

    public static int GetConnectivityType() {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) GetApplicationContext().getSystemService("connectivity");
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return 0;
        }
        if (networkCapabilities.hasTransport(3)) {
            return 9;
        }
        if (networkCapabilities.hasTransport(1)) {
            return 11;
        }
        if (networkCapabilities.hasTransport(0)) {
            return 7;
        }
        return networkCapabilities.hasTransport(2) ? 8 : 1;
    }

    public static Context GetContext() {
        try {
            return s_viewGroup.getContext();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String GetDeviceAdvertisingId() {
        return s_advertisingId;
    }

    public static int GetDeviceAdvertisingIdStatus() {
        return s_advertisingIdStatus;
    }

    public static String GetDeviceCountryCode() {
        String country;
        try {
            country = GetApplicationContext().getResources().getConfiguration().locale.getCountry();
        } catch (Exception unused) {
            country = "";
        }
        try {
            if (TextUtils.isEmpty(country)) {
                country = Locale.getDefault().getCountry();
            }
            return TextUtils.isEmpty(country) ? "" : country;
        } catch (Exception unused2) {
            return "";
        }
    }

    public static String GetDeviceLanguage() {
        String language;
        try {
            try {
                language = GetApplicationContext().getResources().getConfiguration().locale.getLanguage();
            } catch (Exception unused) {
                language = "";
            }
            if (TextUtils.isEmpty(language)) {
                try {
                    language = Locale.getDefault().getLanguage();
                } catch (Exception unused2) {
                }
            }
            try {
                if (Locale.getDefault().toString().equals("pt_BR")) {
                    language = "br";
                }
            } catch (Exception unused3) {
            }
            return TextUtils.isEmpty(language) ? "" : language;
        } catch (Exception unused4) {
            return "";
        }
    }

    public static String GetDeviceModel() {
        return Build.MODEL;
    }

    public static String GetDeviceOSVersion() {
        return Build.VERSION.RELEASE;
    }

    static DisplayMetrics GetDisplayMetrics() {
        Display defaultDisplay = ((WindowManager) GetContext().getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static String GetSavePath() {
        try {
            return GetApplicationContext().getFilesDir().getAbsolutePath();
        } catch (Exception unused) {
            return "";
        }
    }

    public static float GetScreenHeight() {
        ((WindowManager) GetContext().getSystemService("window")).getDefaultDisplay().getRealSize(new Point());
        return r1.y;
    }

    public static float GetScreenHeightInInch() {
        return GetScreenHeight() / GetDisplayMetrics().ydpi;
    }

    public static float GetScreenWidth() {
        ((WindowManager) GetContext().getSystemService("window")).getDefaultDisplay().getRealSize(new Point());
        return r1.x;
    }

    public static float GetScreenWidthInInch() {
        return GetScreenWidth() / GetDisplayMetrics().xdpi;
    }

    public static int GetSoundVolume() {
        try {
            AudioManager audioManager = (AudioManager) s_activity.getSystemService("audio");
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            if (streamMaxVolume != 0) {
                return (audioManager.getStreamVolume(3) * 100) / streamMaxVolume;
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String GetStoragePath() {
        try {
            return GetApplicationContext().getExternalFilesDir(null).getAbsolutePath();
        } catch (Exception unused) {
            return "";
        }
    }

    public static float GetUsedApplicationMemory() {
        try {
            ((ActivityManager) GetActivity().getSystemService("activity")).getMemoryInfo(new ActivityManager.MemoryInfo());
            return r0.totalMem - r0.availMem;
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    public static void Initialize(Activity activity, ViewGroup viewGroup) {
        s_activity = activity;
        s_viewGroup = viewGroup;
        SetClassLoader();
        RefreshAdId();
    }

    public static void LaunchDeviceBrowser(String str) {
        try {
            GetContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception unused) {
        }
    }

    private static native void NativeSetClassLoader(Object obj);

    public static void PauseUserMusic() {
        try {
            Intent intent = new Intent("com.android.music.musicservicecommand");
            intent.putExtra(f.b.f39144g, CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
            GetActivity().sendBroadcast(intent);
        } catch (Exception unused) {
        }
    }

    public static void PostOnMainThreadDelayed(Runnable runnable, long j10) {
        ViewGroup viewGroup = s_viewGroup;
        if (viewGroup != null) {
            viewGroup.postDelayed(runnable, j10);
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(runnable, j10);
        }
    }

    private static void RefreshAdId() {
        s_advertisingIdStatus = 3;
        new Thread(new a()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void RefreshAdIdSync() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return;
        }
        s_advertisingIdStatus = 3;
        try {
            int i10 = AdvertisingIdClient.f25664a;
            Object objInvoke = AdvertisingIdClient.class.getMethod("getAdvertisingIdInfo", Context.class).invoke(null, GetContext());
            Class<?> cls = objInvoke.getClass();
            if (((Boolean) cls.getMethod(C3411b4.j.M, null).invoke(objInvoke, null)).booleanValue()) {
                s_advertisingId = "";
                s_advertisingIdStatus = 1;
            } else {
                s_advertisingId = cls.getMethod("getId", null).invoke(objInvoke, null).toString();
                s_advertisingIdStatus = 0;
            }
        } catch (Exception unused) {
            s_advertisingId = "";
            s_advertisingIdStatus = 2;
        }
    }

    public static void RunOnMainThread(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
            return;
        }
        com.gameloft.adsutils.a aVar = new com.gameloft.adsutils.a(runnable);
        new Handler(Looper.getMainLooper()).post(aVar);
        aVar.Wait();
    }

    public static void RunOnMainThreadAsync(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    private static void SetClassLoader() {
        try {
            NativeSetClassLoader(s_activity.getClassLoader());
        } catch (Exception | UnsatisfiedLinkError e10) {
            e10.printStackTrace();
        }
    }
}
