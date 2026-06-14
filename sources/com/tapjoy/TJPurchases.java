package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import com.singular.sdk.internal.Constants;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class TJPurchases {

    @NotNull
    public static final TJPurchases INSTANCE = new TJPurchases();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f53083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f53084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static double f53085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static double f53086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static long f53087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TJKeyValueStorage f53088f;

    static {
        Context context = TapjoyConnectCore.getInstance().getContext();
        if (context != null) {
            TJKeyValueStorage tJKeyValueStorage = new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE);
            f53088f = tJKeyValueStorage;
            SharedPreferences sharedPreferences = context.getSharedPreferences("fiverocks", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            new TJPreferencesMigration(tJKeyValueStorage, sharedPreferences, kotlin.collections.o0.mapOf(TuplesKt.to("ptc", "pref_purchase_currency"), TuplesKt.to(Constants.REVENUE_PRODUCT_CATEGORY_KEY, "pref_purchase_total_count"), TuplesKt.to("ptp", "pref_purchase_total_price"), TuplesKt.to("plp", "pref_purchase_last_price"), TuplesKt.to("lpt", "pref_purchase_last_time")), kotlin.collections.b0.listOf((Object[]) new String[]{"ptp", "plp"})).migrateAllKeysIfExists();
            f53083a = tJKeyValueStorage.getString("pref_purchase_currency", null);
            f53084b = tJKeyValueStorage.getInt("pref_purchase_total_count", 0);
            f53085c = tJKeyValueStorage.getDouble("pref_purchase_total_price", 0.0d);
            f53086d = tJKeyValueStorage.getDouble("pref_purchase_last_price", 0.0d);
            f53087e = tJKeyValueStorage.getLong("pref_purchase_last_time", 0L);
            String str = f53083a;
            if (str != null && str.length() != 0) {
                tJKeyValueStorage.setValue("pref_purchase_currency", f53083a);
            }
            int i10 = f53084b;
            if (i10 > 0) {
                tJKeyValueStorage.setValue("pref_purchase_total_count", Integer.valueOf(i10));
            }
            double d10 = f53085c;
            if (d10 > 0.0d) {
                tJKeyValueStorage.setValue("pref_purchase_total_price", Double.valueOf(d10));
            }
            double d11 = f53086d;
            if (d11 > 0.0d) {
                tJKeyValueStorage.setValue("pref_purchase_last_price", Double.valueOf(d11));
            }
            long j10 = f53087e;
            if (j10 <= 0) {
                return;
            }
            tJKeyValueStorage.setValue("pref_purchase_last_time", Long.valueOf(j10));
        }
    }

    @NotNull
    public final String getPurchaseCurrency() {
        String str = f53083a;
        return str == null ? "" : str;
    }

    @Nullable
    public final Double getPurchaseLastPrice() {
        double d10 = f53086d;
        if (d10 > 0.0d) {
            return Double.valueOf(d10);
        }
        return null;
    }

    @Nullable
    public final Long getPurchaseLastTime() {
        long j10 = f53087e;
        if (j10 > 0) {
            return Long.valueOf(j10);
        }
        return null;
    }

    @Nullable
    public final Integer getPurchaseTotalCount() {
        int i10 = f53084b;
        if (i10 > 0) {
            return Integer.valueOf(i10);
        }
        return null;
    }

    @Nullable
    public final Double getPurchaseTotalPrice() {
        double d10 = f53085c;
        if (d10 > 0.0d) {
            return Double.valueOf(d10);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void trackPurchase(@org.jetbrains.annotations.Nullable java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.Double r19) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJPurchases.trackPurchase(java.lang.String, java.lang.Double):void");
    }
}
