package com.tapjoy;

import android.app.Activity;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.text.TextUtils;
import com.tapjoy.internal.n1;
import com.tapjoy.internal.o1;
import com.tapjoy.internal.p1;
import com.tapjoy.internal.r1;
import com.tapjoy.internal.t1;
import java.util.Hashtable;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public final class Tapjoy {
    @Deprecated
    public static void actionComplete(String str) {
    }

    public static void addUserTag(String str) {
        p1.f53407a.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TJUser tJUser = TJUser.INSTANCE;
        Set<String> userTags = tJUser.getUserTags();
        if (userTags.add(str)) {
            tJUser.setUserTags(userTags);
        }
    }

    public static void awardCurrency(int i10, TJAwardCurrencyListener tJAwardCurrencyListener) {
        t1 t1Var = p1.f53407a;
        t1Var.getClass();
        if (!r1.a("awardCurrency")) {
            if (tJAwardCurrencyListener != null) {
                tJAwardCurrencyListener.onAwardCurrencyResponseFailure("Tapjoy SDK is not connected");
            }
        } else {
            TJCurrency tJCurrency = t1Var.f53412b;
            if (tJCurrency != null) {
                tJCurrency.awardCurrency(i10, tJAwardCurrencyListener);
            }
        }
    }

    public static void clearUserTags() {
        p1.f53407a.getClass();
        TJUser.INSTANCE.setUserTags(null);
    }

    public static boolean connect(Context context, String str) {
        t1 t1Var = p1.f53407a;
        t1Var.getClass();
        t1Var.f53427e = 0;
        return t1Var.f53428f.a(context, str, null, null);
    }

    public static void endSession() {
        t1 t1Var = p1.f53407a;
        t1Var.getClass();
        if (r1.a("endSession")) {
            com.tapjoy.internal.c.a();
            TJSession tJSession = t1Var.f53413c;
            if (tJSession != null) {
                tJSession.setSemiAutoSessionTrackingStarted(false);
                t1Var.f53413c.endSession();
            }
        }
    }

    public static void getCurrencyBalance(TJGetCurrencyBalanceListener tJGetCurrencyBalanceListener) {
        t1 t1Var = p1.f53407a;
        t1Var.getClass();
        if (!r1.a("getCurrencyBalance")) {
            if (tJGetCurrencyBalanceListener != null) {
                tJGetCurrencyBalanceListener.onGetCurrencyBalanceResponseFailure("Tapjoy SDK is not connected");
            }
        } else {
            TJCurrency tJCurrency = t1Var.f53412b;
            if (tJCurrency != null) {
                tJCurrency.getCurrencyBalance(tJGetCurrencyBalanceListener);
            }
        }
    }

    public static String getCustomParameter() {
        p1.f53407a.getClass();
        return TapjoyConnectCore.getInstance().getCustomParameter();
    }

    public static TJLogLevel getLoggingLevel() {
        p1.f53407a.getClass();
        return TapjoyLog.getLoggingLevel();
    }

    public static int getMaxLevel() {
        p1.f53407a.getClass();
        return TJUser.INSTANCE.getUserMaxLevel();
    }

    public static boolean getOptOutAdvertisingID(Context context) {
        p1.f53407a.getClass();
        return TJTracking.INSTANCE.getOptOutAdvertisingID(context);
    }

    public static TJPlacement getPlacement(String str, TJPlacementListener tJPlacementListener) {
        TJPlacement tJPlacement;
        p1.f53407a.getClass();
        synchronized (TJPlacementManager.f53068a) {
            tJPlacement = new TJPlacement(TJPlacementManager.a(str, false), tJPlacementListener);
        }
        return tJPlacement;
    }

    public static TJPrivacyPolicy getPrivacyPolicy() {
        p1.f53407a.getClass();
        return TJPrivacyPolicy.getInstance();
    }

    @Deprecated
    public static String getSupportURL() {
        return "";
    }

    public static String getUserID() {
        p1.f53407a.getClass();
        return TJUser.INSTANCE.getUserID();
    }

    public static int getUserLevel() {
        p1.f53407a.getClass();
        return TJUser.INSTANCE.getUserLevel();
    }

    public static TJSegment getUserSegment() {
        p1.f53407a.getClass();
        return TJUser.INSTANCE.getUserSegment();
    }

    public static Set<String> getUserTags() {
        p1.f53407a.getClass();
        return TJUser.INSTANCE.getUserTags();
    }

    public static String getVersion() {
        p1.f53407a.getClass();
        return "14.5.0";
    }

    public static boolean isConnected() {
        p1.f53407a.getClass();
        return TapjoyConnectCore.getInstance().isConnected();
    }

    public static void loadSharedLibrary() {
        try {
            System.loadLibrary("tapjoy");
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public static void onActivityStart(Activity activity) {
        TapjoyUtil.runOnMainThread(new n1(activity));
    }

    public static void onActivityStop(Activity activity) {
        TapjoyUtil.runOnMainThread(new o1(activity));
    }

    public static void optOutAdvertisingID(Context context, boolean z10) {
        p1.f53407a.getClass();
        TJTracking.INSTANCE.optOutAdvertisingID(context, z10);
    }

    public static void removeUserTag(String str) {
        p1.f53407a.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TJUser tJUser = TJUser.INSTANCE;
        Set<String> userTags = tJUser.getUserTags();
        if (userTags.remove(str)) {
            tJUser.setUserTags(userTags);
        }
    }

    @Deprecated
    public static void setActivity(Activity activity) {
    }

    public static void setCustomParameter(String str) {
        p1.f53407a.getClass();
        TapjoyConnectCore.getInstance().setCustomParameter(str);
    }

    @Deprecated
    public static void setDebugEnabled(boolean z10) {
        p1.f53407a.getClass();
        TapjoyLog.setDebugEnabled(z10);
    }

    public static void setEarnedCurrencyListener(TJEarnedCurrencyListener tJEarnedCurrencyListener) {
        t1 t1Var = p1.f53407a;
        if (t1Var.f53412b == null || !r1.a("setEarnedCurrencyListener")) {
            return;
        }
        t1Var.f53412b.setEarnedCurrencyListener(tJEarnedCurrencyListener);
    }

    @Deprecated
    public static void setGLSurfaceView(GLSurfaceView gLSurfaceView) {
    }

    public static void setLoggingLevel(TJLogLevel tJLogLevel) {
        p1.f53407a.getClass();
        if (TapjoyAppSettings.INSTANCE.getLoggingLevel() == null) {
            TapjoyLog.setLoggingLevel(tJLogLevel, false);
        } else {
            TapjoyLog.w("Server-side logging enabled. Cannot override.");
        }
    }

    public static void setMaxLevel(int i10) {
        p1.f53407a.getClass();
        TJUser.INSTANCE.setUserMaxLevel(i10);
    }

    public static void setUserID(String str, TJSetUserIDListener tJSetUserIDListener) {
        p1.f53407a.b(str, tJSetUserIDListener);
    }

    public static void setUserLevel(int i10) {
        p1.f53407a.getClass();
        TJUser.INSTANCE.setUserLevel(i10);
    }

    public static void setUserSegment(TJSegment tJSegment) {
        p1.f53407a.getClass();
        TJUser.INSTANCE.setUserSegment(tJSegment);
    }

    public static void setUserTags(Set<String> set) {
        p1.f53407a.getClass();
        TJUser.INSTANCE.setUserTags(set);
    }

    public static void spendCurrency(int i10, TJSpendCurrencyListener tJSpendCurrencyListener) {
        t1 t1Var = p1.f53407a;
        t1Var.getClass();
        if (!r1.a("spendCurrency")) {
            if (tJSpendCurrencyListener != null) {
                tJSpendCurrencyListener.onSpendCurrencyResponseFailure("Tapjoy SDK is not connected");
            }
        } else {
            TJCurrency tJCurrency = t1Var.f53412b;
            if (tJCurrency != null) {
                tJCurrency.spendCurrency(i10, tJSpendCurrencyListener);
            }
        }
    }

    public static void startSession() {
        t1 t1Var = p1.f53407a;
        t1Var.getClass();
        if (r1.a("startSession")) {
            com.tapjoy.internal.c.a();
            TJSession tJSession = t1Var.f53413c;
            if (tJSession != null) {
                tJSession.initSession();
            }
        }
    }

    @Deprecated
    public static void trackPurchase(String str, String str2, String str3, String str4) {
    }

    @Deprecated
    public static String getSupportURL(String str) {
        return "";
    }

    public static void trackPurchase(String str, double d10) {
        p1.f53407a.getClass();
        TJPurchases.INSTANCE.trackPurchase(str, Double.valueOf(d10));
    }

    public static boolean connect(Context context, String str, Hashtable<String, ?> hashtable) {
        t1 t1Var = p1.f53407a;
        t1Var.f53427e = 0;
        return t1Var.f53428f.a(context, str, hashtable, null);
    }

    @Deprecated
    public static void trackPurchase(String str, String str2, double d10, String str3) {
        p1.f53407a.getClass();
        TJPurchases.INSTANCE.trackPurchase(str2, Double.valueOf(d10));
    }

    public static synchronized boolean connect(Context context, String str, Hashtable<String, ?> hashtable, TJConnectListener tJConnectListener) {
        t1 t1Var;
        t1Var = p1.f53407a;
        t1Var.f53427e = 0;
        return t1Var.f53428f.a(context, str, hashtable, tJConnectListener);
    }
}
