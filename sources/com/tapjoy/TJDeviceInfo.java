package com.tapjoy;

import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.BatteryManager;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class TJDeviceInfo {

    @NotNull
    public static final TJDeviceInfo INSTANCE = new TJDeviceInfo();

    @Nullable
    public final Float getBatteryLevel(@Nullable Context context) {
        Object systemService = context != null ? context.getSystemService("batterymanager") : null;
        if ((systemService instanceof BatteryManager ? (BatteryManager) systemService : null) == null) {
            return null;
        }
        return Float.valueOf(r3.getIntProperty(4) / 100.0f);
    }

    @Nullable
    public final Float getBrightness(@Nullable Context context) {
        if (context != null) {
            try {
                if (context.getContentResolver() != null) {
                    return Float.valueOf(new BigDecimal(Settings.System.getInt(r5, "screen_brightness") / 255.0f).setScale(2, RoundingMode.HALF_UP).floatValue());
                }
            } catch (Settings.SettingNotFoundException e10) {
                TapjoyLog.d(e10.getMessage());
            }
        }
        return null;
    }

    @Nullable
    public final Integer getDeviceScreenLayoutSize(@Nullable Context context) {
        Resources resources;
        Configuration configuration;
        if (context != null && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
            try {
                return Integer.valueOf(configuration.screenLayout & 15);
            } catch (Exception e10) {
                TapjoyLog.d("Error getting screen density/dimensions/layout: " + e10);
            }
        }
        return null;
    }

    @Nullable
    public final Integer getScreenDPI(@Nullable Context context) {
        Resources resources;
        DisplayMetrics displayMetrics;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                if (context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
                    return null;
                }
                return Integer.valueOf(displayMetrics.densityDpi);
            }
            Object systemService = context != null ? context.getSystemService("window") : null;
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            if (windowManager == null) {
                return null;
            }
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            Display defaultDisplay = windowManager.getDefaultDisplay();
            if (defaultDisplay != null) {
                defaultDisplay.getMetrics(displayMetrics2);
            }
            return Integer.valueOf(displayMetrics2.densityDpi);
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            TapjoyLog.d(message);
            return null;
        }
    }

    @Nullable
    public final Integer getScreenHeight(@Nullable Context context) {
        Object systemService;
        Resources resources;
        DisplayMetrics displayMetrics;
        if (context != null) {
            try {
                systemService = context.getSystemService("window");
            } catch (Exception e10) {
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                TapjoyLog.d(message);
                return null;
            }
        } else {
            systemService = null;
        }
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
            Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
            int i10 = currentWindowMetrics.getWindowInsets().getInsets(WindowInsets.Type.statusBars()).top;
            Resources resources2 = context.getResources();
            if (resources2 == null || (displayMetrics = resources2.getDisplayMetrics()) == null) {
                return null;
            }
            return Integer.valueOf(displayMetrics.heightPixels - i10);
        }
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics2);
        }
        int dimensionPixelSize = 0;
        try {
            Resources resources3 = context.getResources();
            int identifier = resources3 != null ? resources3.getIdentifier("status_bar_height", "dimen", "android") : 0;
            if (identifier > 0 && (resources = context.getResources()) != null) {
                dimensionPixelSize = resources.getDimensionPixelSize(identifier);
            }
        } catch (Exception unused) {
        }
        int i11 = displayMetrics2.heightPixels - dimensionPixelSize;
        displayMetrics2.heightPixels = i11;
        return Integer.valueOf(i11);
    }

    @Nullable
    public final Integer getScreenWidth(@Nullable Context context) {
        Resources resources;
        DisplayMetrics displayMetrics;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                if (context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
                    return null;
                }
                return Integer.valueOf(displayMetrics.widthPixels);
            }
            Object systemService = context != null ? context.getSystemService("window") : null;
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            if (windowManager == null) {
                return null;
            }
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            Display defaultDisplay = windowManager.getDefaultDisplay();
            if (defaultDisplay != null) {
                defaultDisplay.getMetrics(displayMetrics2);
            }
            return Integer.valueOf(displayMetrics2.widthPixels);
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            TapjoyLog.d(message);
            return null;
        }
    }

    @NotNull
    public final String getTheme(@Nullable Context context) {
        Object systemService = context != null ? context.getSystemService("uimode") : null;
        UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
        Integer numValueOf = uiModeManager != null ? Integer.valueOf(uiModeManager.getNightMode()) : null;
        return (numValueOf != null && numValueOf.intValue() == 2) ? TapjoyConstants.TJC_THEME_DARK : TapjoyConstants.TJC_THEME_LIGHT;
    }

    @Nullable
    public final Float getVolume(@Nullable Context context) {
        Object systemService;
        if (context != null) {
            try {
                systemService = context.getSystemService("audio");
            } catch (Exception unused) {
                TapjoyLog.d("Unable to fetch volume");
                return null;
            }
        } else {
            systemService = null;
        }
        if ((systemService instanceof AudioManager ? (AudioManager) systemService : null) == null) {
            return null;
        }
        return Float.valueOf(new BigDecimal(r4.getStreamVolume(3) / r4.getStreamMaxVolume(3)).setScale(2, RoundingMode.HALF_UP).floatValue());
    }
}
