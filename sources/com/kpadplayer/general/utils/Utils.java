package com.kpadplayer.general.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.autofill.HintConstants;
import androidx.webkit.ProxyConfig;
import com.facebook.internal.AnalyticsEvents;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class Utils {
    private static final String SESSION_ID_KEY = "SESSION_ID_KEY";
    private static final String SESSION_START_KEY = "SESSION_START_KEY";
    private static final String TAG = "Utils";
    private static String cacheBuster;
    private static final AtomicInteger sNextGeneratedId = new AtomicInteger(1);
    private static boolean isWebViewSupportWepPAnimations = false;
    private static String mDefaultUserAgent = "";

    public interface OnGlobalLayoutFinishedListener {
        void onLayoutFinished();
    }

    public static class StaticHandler extends Handler {
        public StaticHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
        }
    }

    protected static boolean checkIfDeviceSupportWebPAnimations(Context context) {
        String[] strArrSplit;
        String[] strArrSplit2;
        String[] strArrSplit3;
        String defaultUserAgentString = getDefaultUserAgentString(context);
        mDefaultUserAgent = defaultUserAgentString;
        if (defaultUserAgentString == null || !defaultUserAgentString.contains("Chrome") || (strArrSplit = defaultUserAgentString.substring(defaultUserAgentString.indexOf("Chrome"), defaultUserAgentString.length()).split(" ")) == null || strArrSplit.length <= 0 || (strArrSplit2 = strArrSplit[0].split("/")) == null || strArrSplit2.length <= 1 || (strArrSplit3 = strArrSplit2[1].split(Pattern.quote("."))) == null || strArrSplit3.length <= 0) {
            return false;
        }
        try {
            return Integer.parseInt(strArrSplit3[0]) >= 32;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean checkManifestPermission(Context context, String str) {
        return !TextUtils.isEmpty(str) && context.checkSelfPermission(str) == 0;
    }

    public static int clearCacheFolder(File file, int i10) {
        int i11 = 0;
        if (file == null || !file.isDirectory()) {
            return 0;
        }
        try {
            File[] fileArrListFiles = file.listFiles();
            int length = fileArrListFiles.length;
            int iClearCacheFolder = 0;
            while (i11 < length) {
                try {
                    File file2 = fileArrListFiles[i11];
                    if (file2.isDirectory()) {
                        iClearCacheFolder += clearCacheFolder(file2, i10);
                    }
                    if (file2.lastModified() < new Date().getTime() - (((long) i10) * SignalManager.TWENTY_FOUR_HOURS_MILLIS) && file2.delete()) {
                        iClearCacheFolder++;
                    }
                    i11++;
                } catch (Exception e10) {
                    e = e10;
                    i11 = iClearCacheFolder;
                    Log.e(TAG, String.format("Failed to clean the cache, error %s", e.getMessage()));
                    return i11;
                }
            }
            return iClearCacheFolder;
        } catch (Exception e11) {
            e = e11;
        }
    }

    public static float convertPixelsToDp(float f10, Context context) {
        return f10 / (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static int dpTOpx(Context context, float f10) {
        return (int) TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics());
    }

    public static String fixUrlLink(String str) {
        if (str == null) {
            return str;
        }
        if (!str.contains(ProxyConfig.MATCH_HTTP) && !str.contains("https")) {
            return str;
        }
        String strTrim = str.trim();
        if (strTrim.contains(" ")) {
            strTrim = strTrim.replace(" ", "%20");
        }
        return strTrim.contains("+") ? strTrim.replace("+", "_") : strTrim;
    }

    public static int generateViewId() {
        AtomicInteger atomicInteger;
        int i10;
        int i11;
        do {
            atomicInteger = sNextGeneratedId;
            i10 = atomicInteger.get();
            i11 = i10 + 1;
            if (i11 > 16777215) {
                i11 = 1;
            }
        } while (!atomicInteger.compareAndSet(i10, i11));
        return i10;
    }

    public static String getAppVersionCode(Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (Exception e10) {
            KPLogger.e(TAG, "Error when trying to get app version code: " + e10.getMessage());
            return null;
        }
    }

    public static String getAppVersionName(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e10) {
            KPLogger.e(TAG, "Error when trying to get app version name: " + e10.getMessage());
            return null;
        }
    }

    public static String getCacheBuster() {
        return new Integer(new Random().nextInt(38975)).toString();
    }

    public static String getCarrierName(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE)).getNetworkOperatorName();
        } catch (Exception e10) {
            KPLogger.e("Utils", e10.getMessage());
            return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
        }
    }

    public static String getDefaultUserAgent() {
        return mDefaultUserAgent;
    }

    private static String getDefaultUserAgentString(Context context) {
        try {
            return WebSettings.getDefaultUserAgent(context);
        } catch (Exception e10) {
            Throwable cause = e10.getCause();
            return (cause == null || !(cause instanceof InvocationTargetException)) ? new WebView(context).getSettings().getUserAgentString() : "UnknownUserAgent";
        }
    }

    public static String getDeviceReferral(Context context) {
        String strLoadStringValue = SharedPreferencesUtils.loadStringValue(context, "PUBLISHER_ID");
        String str = "SDK_";
        if (context != null) {
            str = ("SDK_" + context.getPackageName()) + "_";
            if (strLoadStringValue != null) {
                str = str + strLoadStringValue;
            }
        }
        KPLogger.d(TAG, "Device Referral>> " + str);
        return str;
    }

    public static double getDeviceScreenSizeInInches(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Display defaultDisplay = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i10 = displayMetrics.widthPixels;
        int i11 = displayMetrics.heightPixels;
        try {
            Point point = new Point();
            Display.class.getMethod("getRealSize", Point.class).invoke(defaultDisplay, point);
            i10 = point.x;
            i11 = point.y;
        } catch (Exception unused) {
        }
        windowManager.getDefaultDisplay().getMetrics(new DisplayMetrics());
        return Math.round(Math.sqrt(Math.pow(i10 / r0.xdpi, 2.0d) + Math.pow(i11 / r0.ydpi, 2.0d)) * 10.0d) / 10.0d;
    }

    public static String getDeviceType(Context context) {
        return ScreenUtils.getIsTablet(context) ? "2" : "1";
    }

    public static int getNavigationBarHeight(Context context) {
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier(resources.getConfiguration().orientation == 1 ? "navigation_bar_height" : "navigation_bar_height_landscape", "dimen", "android");
            if (identifier > 0) {
                return resources.getDimensionPixelSize(identifier);
            }
            return 0;
        } catch (Resources.NotFoundException unused) {
            return 0;
        }
    }

    public static String getNetworkType(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo.getType() == 1) {
                return "WIFI";
            }
            if (activeNetworkInfo.getType() != 0) {
                return "";
            }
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
                    return "UG";
            }
        } catch (Exception e10) {
            Log.d("Utils", " " + e10.getMessage());
            return "";
        }
    }

    @SuppressLint({"NewApi"})
    public static Point getScreenSize(Context context) {
        Point point = new Point();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealSize(point);
        return point;
    }

    @SuppressLint({"NewApi"})
    public static Point getScreenSizeTemp(Context context, boolean z10) {
        Point point = new Point();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (z10) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        return point;
    }

    public static String getSessionId(Context context) {
        long jLoadLongValue = SharedPreferencesUtils.loadLongValue(context, SESSION_START_KEY, 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLoadStringValue = SharedPreferencesUtils.loadStringValue(context, SESSION_ID_KEY);
        if (strLoadStringValue != null && jCurrentTimeMillis - jLoadLongValue <= TimeUnit.DAYS.toMillis(30L) && jCurrentTimeMillis >= jLoadLongValue) {
            return strLoadStringValue;
        }
        String string = UUID.randomUUID().toString();
        SharedPreferencesUtils.saveSession(context, SESSION_START_KEY, jCurrentTimeMillis, SESSION_ID_KEY, string);
        return string;
    }

    public static String getWebViewVersion() {
        String[] strArrSplit;
        String[] strArrSplit2;
        String defaultUserAgent = getDefaultUserAgent();
        if (defaultUserAgent == null || !defaultUserAgent.contains("Chrome") || (strArrSplit = defaultUserAgent.substring(defaultUserAgent.indexOf("Chrome"), defaultUserAgent.length()).split(" ")) == null || strArrSplit.length <= 0 || (strArrSplit2 = strArrSplit[0].split("/")) == null || strArrSplit2.length <= 1) {
            return "w";
        }
        return "c_" + strArrSplit2[1];
    }

    public static boolean isTablet(Context context) {
        return ((context.getResources().getConfiguration().screenLayout & 15) == 4) || ((context.getResources().getConfiguration().screenLayout & 15) == 3) || getDeviceScreenSizeInInches(context) >= 7.0d;
    }

    public static boolean isUiThread() {
        return Looper.getMainLooper().isCurrentThread();
    }

    public static boolean isWebViewSupportWebP() {
        return isWebViewSupportWepPAnimations;
    }

    public static void preInitiate(Context context) {
        isWebViewSupportWepPAnimations = checkIfDeviceSupportWebPAnimations(context);
    }

    public static Uri prepareCorrectUri(Object obj) {
        int i10;
        if (obj == null) {
            return Uri.EMPTY;
        }
        if (obj instanceof Uri) {
            return (Uri) obj;
        }
        if (obj instanceof Integer) {
            return Uri.parse("res:///" + obj);
        }
        if (obj instanceof File) {
            return Uri.fromFile((File) obj);
        }
        try {
            i10 = Integer.parseInt((String) obj);
        } catch (NumberFormatException unused) {
            i10 = -1;
        }
        if (i10 != -1) {
            return Uri.parse("res:///" + i10);
        }
        String str = (String) obj;
        if (str.startsWith("http://") || str.startsWith("https://")) {
            return Uri.parse(str);
        }
        if (str.contains("mnt/") || str.contains("storage/")) {
            return Uri.fromFile(new File(str));
        }
        return Uri.parse("asset:///" + obj);
    }

    public static String readStringFromAssets(Context context, String str) {
        try {
            StringBuilder sb2 = new StringBuilder();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(str), "UTF-8"));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return sb2.toString();
                }
                sb2.append(line);
            }
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @SuppressLint({"NewApi"})
    public static void setOnGlobalLayoutFinishListener(final View view, final OnGlobalLayoutFinishedListener onGlobalLayoutFinishedListener) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.kpadplayer.general.utils.Utils.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                OnGlobalLayoutFinishedListener onGlobalLayoutFinishedListener2 = onGlobalLayoutFinishedListener;
                if (onGlobalLayoutFinishedListener2 != null) {
                    onGlobalLayoutFinishedListener2.onLayoutFinished();
                }
            }
        });
    }

    public static int spTOpx(Context context, float f10) {
        return (int) TypedValue.applyDimension(2, f10, context.getResources().getDisplayMetrics());
    }

    public static int dpTOpx(Resources resources, float f10) {
        return (int) TypedValue.applyDimension(1, f10, resources.getDisplayMetrics());
    }

    @SuppressLint({"NewApi"})
    public static int getScreenSize(Context context, boolean z10) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (z10) {
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            return point.x;
        }
        Point point2 = new Point();
        defaultDisplay.getRealSize(point2);
        return point2.y;
    }
}
