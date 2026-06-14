package io.bidmachine;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.huawei.hms.ads.identifier.AdvertisingIdClient;
import io.bidmachine.core.Logger;
import io.bidmachine.util.SharedPreferenceUtilsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
abstract class AdvertisingDataManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f55385a = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f55386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static b f55387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static AdvertisingData f55388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f55389e;

    public static class AdvertisingData {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        @Nullable
        private final String f55390id;
        private final boolean limitAdTrackingEnabled;

        public AdvertisingData(@Nullable String str, boolean z10) {
            this.f55390id = str;
            this.limitAdTrackingEnabled = z10;
        }

        @Nullable
        public String getId() {
            return this.f55390id;
        }

        public boolean isLimitAdTrackingEnabled() {
            return this.limitAdTrackingEnabled;
        }
    }

    private static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicBoolean f55391a = new AtomicBoolean(true);

        private boolean b() {
            return this.f55391a.get();
        }

        protected abstract AdvertisingData a(Context context);

        protected void c(boolean z10) {
            this.f55391a.set(z10);
        }

        @Nullable
        public AdvertisingData retrieve(@NonNull Context context) {
            if (!b()) {
                return null;
            }
            try {
                return a(context);
            } catch (NoClassDefFoundError e10) {
                c(false);
                Logger.w(e10);
                return null;
            } catch (Throwable th) {
                Logger.w(th);
                return null;
            }
        }
    }

    private static class c extends b {
        private c() {
        }

        @Override // io.bidmachine.AdvertisingDataManager.b
        protected AdvertisingData a(Context context) {
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                if (advertisingIdInfo != null) {
                    return new AdvertisingData(advertisingIdInfo.getId(), advertisingIdInfo.isLimitAdTrackingEnabled());
                }
                return null;
            } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException unused) {
                c(false);
                return null;
            }
        }
    }

    private static class d extends b {
        private d() {
        }

        @Override // io.bidmachine.AdvertisingDataManager.b
        protected AdvertisingData a(Context context) {
            AdvertisingIdClient.Info advertisingIdInfo = com.huawei.hms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(context);
            if (advertisingIdInfo != null) {
                return new AdvertisingData(advertisingIdInfo.getId(), advertisingIdInfo.isLimitAdTrackingEnabled());
            }
            return null;
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        f55386b = arrayList;
        arrayList.add(new c());
        arrayList.add(new d());
    }

    static String a(Context context, boolean z10) {
        if (z10) {
            return "00000000-0000-0000-0000-000000000000";
        }
        AdvertisingData advertisingData = f55388d;
        String id2 = advertisingData != null ? advertisingData.getId() : null;
        return (TextUtils.isEmpty(id2) || "00000000-0000-0000-0000-000000000000".equals(id2)) ? c(context) : id2;
    }

    static boolean b() {
        AdvertisingData advertisingData = f55388d;
        return advertisingData != null && advertisingData.isLimitAdTrackingEnabled();
    }

    private static String c(Context context) {
        if (!TextUtils.isEmpty(f55389e)) {
            return f55389e;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("ad_core_preferences", 0);
        String strOptStringOrNull = SharedPreferenceUtilsKt.optStringOrNull(sharedPreferences, "uuid", null);
        f55389e = strOptStringOrNull;
        if (!TextUtils.isEmpty(strOptStringOrNull)) {
            return f55389e;
        }
        f55389e = f55385a;
        sharedPreferences.edit().putString("uuid", f55389e).apply();
        return f55389e;
    }

    static void d(Context context) {
        b bVar = f55387c;
        if (bVar != null) {
            AdvertisingData advertisingDataRetrieve = bVar.retrieve(context);
            if (advertisingDataRetrieve != null) {
                f55388d = advertisingDataRetrieve;
                return;
            }
            return;
        }
        for (b bVar2 : f55386b) {
            AdvertisingData advertisingDataRetrieve2 = bVar2.retrieve(context);
            if (advertisingDataRetrieve2 != null) {
                f55387c = bVar2;
                f55388d = advertisingDataRetrieve2;
                return;
            }
        }
    }
}
