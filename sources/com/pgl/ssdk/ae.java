package com.pgl.ssdk;

import android.content.Context;
import android.content.res.Configuration;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes8.dex */
public class ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f52806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f52807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f52808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f52809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f52810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f52811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f52812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f52813h;

    public static int a(Context context) {
        try {
            Configuration configuration = context.getResources().getConfiguration();
            if (configuration != null) {
                return configuration.touchscreen;
            }
        } catch (Throwable unused) {
        }
        return 666666;
    }

    private static void b(Context context) {
        if (context == null) {
            return;
        }
        try {
            new DisplayMetrics();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            f52811f = (int) displayMetrics.density;
            f52810e = displayMetrics.densityDpi;
        } catch (Throwable unused) {
        }
    }

    private static void c(Context context) {
        try {
            new DisplayMetrics();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            f52812g = (int) displayMetrics.xdpi;
            f52813h = (int) displayMetrics.ydpi;
        } catch (Throwable unused) {
        }
    }

    private static void d(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            f52806a = displayMetrics.widthPixels;
            f52807b = displayMetrics.heightPixels;
            Display.Mode mode = defaultDisplay.getMode();
            f52808c = mode.getPhysicalWidth();
            f52809d = mode.getPhysicalHeight();
        } catch (Throwable unused) {
        }
    }

    public static String e(Context context) {
        int i10 = -1;
        if (context != null) {
            try {
                i10 = Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
            } catch (Throwable unused) {
            }
        }
        return String.valueOf(i10);
    }

    public static String f(Context context) {
        try {
            d(context);
            b(context);
            c(context);
        } catch (Throwable unused) {
        }
        return f52810e + "[<!>]" + f52806a + "," + f52807b + "[<!>]" + f52808c + "x" + f52809d + "[<!>]";
    }
}
