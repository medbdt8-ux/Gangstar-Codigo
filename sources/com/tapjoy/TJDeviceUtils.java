package com.tapjoy;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.core.hardware.display.DisplayManagerCompat;
import androidx.media3.common.PlaybackException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class TJDeviceUtils {

    @NotNull
    public static final TJDeviceUtils INSTANCE = new TJDeviceUtils();

    public final long getAvailableDiskSpace() {
        return new StatFs(Environment.getDataDirectory().getPath()).getFreeBytes() / ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }

    public final float getDensity(@Nullable Context context) {
        Resources resources;
        DisplayMetrics displayMetrics;
        if (context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return 1.0f;
        }
        return displayMetrics.density;
    }

    @NotNull
    public final String getOrientationString(int i10, int i11) {
        return i10 > i11 ? "landscape" : "portrait";
    }

    public final int getScreenHeight(@Nullable Context context) {
        Display display;
        if (context == null || (display = DisplayManagerCompat.getInstance(context).getDisplay(0)) == null) {
            return 0;
        }
        return context.createDisplayContext(display).getResources().getDisplayMetrics().heightPixels;
    }

    public final int getScreenOrientation(@Nullable Activity activity) {
        PackageManager packageManager;
        PackageInfo packageInfo;
        if (activity == null || (packageManager = activity.getPackageManager()) == null) {
            return -1;
        }
        try {
            packageInfo = packageManager.getPackageInfo(activity.getPackageName(), 1);
        } catch (PackageManager.NameNotFoundException e10) {
            TapjoyLog.d(e10.getMessage());
            packageInfo = null;
        }
        if ((packageInfo != null ? packageInfo.activities : null) == null) {
            return -1;
        }
        ActivityInfo[] activityInfoArr = packageInfo.activities;
        Intrinsics.checkNotNull(activityInfoArr);
        if (activityInfoArr.length == 0) {
            return -1;
        }
        ActivityInfo[] activityInfoArr2 = packageInfo.activities;
        Intrinsics.checkNotNull(activityInfoArr2);
        return activityInfoArr2[0].screenOrientation;
    }

    public final int getScreenRotation(@Nullable Context context, int i10, int i11) {
        if (context != null) {
            Display display = DisplayManagerCompat.getInstance(context).getDisplay(0);
            int rotation = display != null ? display.getRotation() : 0;
            if (((rotation == 0 || rotation == 2) && i11 > i10) || ((rotation == 1 || rotation == 3) && i10 > i11)) {
                if (rotation == 1) {
                    return 270;
                }
                if (rotation == 2) {
                    return 180;
                }
                if (rotation == 3) {
                    return 90;
                }
                TapjoyLog.w("Unknown screen orientation. Defaulting to landscape.");
                return 0;
            }
            if (rotation == 0) {
                return 270;
            }
            if (rotation != 1) {
                if (rotation == 2) {
                    return 90;
                }
                if (rotation == 3) {
                    return 180;
                }
                TapjoyLog.w("Unknown screen orientation. Defaulting to landscape.");
                return 0;
            }
        }
        return 0;
    }

    public final int getScreenWidth(@Nullable Context context) {
        Display display;
        if (context == null || (display = DisplayManagerCompat.getInstance(context).getDisplay(0)) == null) {
            return 0;
        }
        return context.createDisplayContext(display).getResources().getDisplayMetrics().widthPixels;
    }

    public final int getStatusBarHeight(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT <= 34 || context.getApplicationInfo().targetSdkVersion <= 34) {
            return 0;
        }
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowMetrics currentWindowMetrics = ((WindowManager) systemService).getCurrentWindowMetrics();
        Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        Intrinsics.checkNotNullExpressionValue(currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.displayCutout()), "getInsetsIgnoringVisibility(...)");
        return (int) (((int) Math.max(Math.max(r0.left, r0.top), Math.max(r0.right, r0.bottom))) / (context.getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    public final long getTotalDiskSpace() {
        return new StatFs(Environment.getDataDirectory().getPath()).getTotalBytes() / ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }
}
