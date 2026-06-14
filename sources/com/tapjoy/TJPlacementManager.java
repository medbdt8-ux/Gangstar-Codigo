package com.tapjoy;

import android.content.Context;
import android.text.TextUtils;
import com.tapjoy.internal.i2;

/* JADX INFO: loaded from: classes8.dex */
public class TJPlacementManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i2 f53068a = new i2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f53069b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f53070c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f53071d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f53072e = 3;

    public static TJCorePlacement a(String str, boolean z10) {
        TJCorePlacement tJCorePlacementA;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z10 ? "!SYSTEM!" : "");
        sb2.append(!TextUtils.isEmpty(str) ? str : "");
        String string = sb2.toString();
        TapjoyLog.d("TJCorePlacement key=" + string);
        i2 i2Var = f53068a;
        synchronized (i2Var) {
            try {
                tJCorePlacementA = a(string);
                if (tJCorePlacementA == null) {
                    tJCorePlacementA = new TJCorePlacement(str, string, z10);
                    i2Var.put(string, tJCorePlacementA);
                    TapjoyLog.d("Created TJCorePlacement with GUID: " + tJCorePlacementA.f53005e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return tJCorePlacementA;
    }

    public static boolean canCachePlacement() {
        return getCachedPlacementCount() < getCachedPlacementLimit();
    }

    public static boolean canPreRenderPlacement() {
        return getPreRenderedPlacementCount() < getPreRenderedPlacementLimit();
    }

    public static TJPlacement createPlacement(Context context, String str, boolean z10, TJPlacementListener tJPlacementListener) {
        TJCorePlacement tJCorePlacementA = a(str, z10);
        tJCorePlacementA.setContext(context);
        return new TJPlacement(tJCorePlacementA, tJPlacementListener);
    }

    public static void decrementPlacementCacheCount() {
        int i10 = f53069b - 1;
        f53069b = i10;
        if (i10 < 0) {
            f53069b = 0;
        }
        printPlacementCacheInformation();
    }

    public static void decrementPlacementPreRenderCount() {
        int i10 = f53070c - 1;
        f53070c = i10;
        if (i10 < 0) {
            f53070c = 0;
        }
    }

    public static void dismissContentShowing() {
        TJAdUnitActivity tJAdUnitActivity = TJAdUnitActivity.f52970i;
        if (tJAdUnitActivity != null) {
            tJAdUnitActivity.a(true);
        }
    }

    public static int getCachedPlacementCount() {
        return f53069b;
    }

    public static int getCachedPlacementLimit() {
        return f53071d;
    }

    public static int getPreRenderedPlacementCount() {
        return f53070c;
    }

    public static int getPreRenderedPlacementLimit() {
        return f53072e;
    }

    public static void incrementPlacementCacheCount() {
        int i10 = f53069b + 1;
        f53069b = i10;
        int i11 = f53071d;
        if (i10 > i11) {
            f53069b = i11;
        }
        printPlacementCacheInformation();
    }

    public static void incrementPlacementPreRenderCount() {
        int i10 = f53070c + 1;
        f53070c = i10;
        int i11 = f53072e;
        if (i10 > i11) {
            f53070c = i11;
        }
    }

    public static void printPlacementCacheInformation() {
        TapjoyLog.i("Space available in placement cache: " + f53069b + " out of " + f53071d);
    }

    public static void printPlacementPreRenderInformation() {
        TapjoyLog.i("Space available for placement pre-render: " + f53070c + " out of " + f53072e);
    }

    public static void setCachedPlacementLimit(int i10) {
        f53071d = i10;
    }

    public static void setPreRenderedPlacementLimit(int i10) {
        f53072e = i10;
    }

    public static TJCorePlacement a(String str) {
        TJCorePlacement tJCorePlacement;
        i2 i2Var = f53068a;
        synchronized (i2Var) {
            tJCorePlacement = (TJCorePlacement) i2Var.get(str);
        }
        return tJCorePlacement;
    }
}
