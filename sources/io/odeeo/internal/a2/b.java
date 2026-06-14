package io.odeeo.internal.a2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.BatteryManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.annotation.RequiresApi;
import androidx.autofill.HintConstants;
import androidx.media3.exoplayer.upstream.CmcdHeadersFactory;
import com.singular.sdk.internal.Constants;
import io.odeeo.internal.k2.r;
import java.util.List;
import java.util.Locale;
import kotlin.collections.b0;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public static final a f70301t = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.j2.a f70302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f70303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f70304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f70305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f70306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public String f70307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public String f70308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public String f70309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f70310i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final AudioManager f70311j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f70312k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final String f70313l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final String f70314m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final String f70315n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final String f70316o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final String f70317p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public String f70318q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final Context f70319r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final ConnectivityManager f70320s;

    public static final class a {
        public a() {
        }

        public final String a(Context context) {
            try {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception unused) {
                io.odeeo.internal.w1.b.f76269a.d("Failed to retrieve PackageInfo#versionName.");
                return null;
            }
        }

        public /* synthetic */ a(l lVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.a2.b$b, reason: collision with other inner class name */
    public enum EnumC0943b {
        UNKNOWN(0),
        ETHERNET(1),
        WIFI(2),
        MOBILE(3),
        GG(4),
        GGG(5),
        GGGG(6),
        GGGGG(7);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f70330a;

        EnumC0943b(int i10) {
            this.f70330a = i10;
        }

        public final int getId() {
            return this.f70330a;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            String string = Integer.toString(this.f70330a);
            Intrinsics.checkNotNullExpressionValue(string, "toString(id)");
            return string;
        }
    }

    public b(@NotNull Context context, @NotNull io.odeeo.internal.j2.a personalInfo) {
        ApplicationInfo applicationInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(personalInfo, "personalInfo");
        this.f70302a = personalInfo;
        this.f70310i = 3;
        Object systemService = context.getSystemService("audio");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.media.AudioManager");
        }
        this.f70311j = (AudioManager) systemService;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.f70319r = applicationContext;
        Object systemService2 = applicationContext.getSystemService("connectivity");
        if (systemService2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
        }
        this.f70320s = (ConnectivityManager) systemService2;
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        this.f70312k = MANUFACTURER;
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        this.f70313l = MODEL;
        String PRODUCT = Build.PRODUCT;
        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
        this.f70314m = PRODUCT;
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        this.f70315n = RELEASE;
        this.f70316o = f70301t.a(applicationContext);
        PackageManager packageManager = applicationContext.getPackageManager();
        String packageName = applicationContext.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "mContext.packageName");
        this.f70317p = packageName;
        try {
            applicationInfo = packageManager.getApplicationInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        if (applicationInfo != null) {
            this.f70318q = packageManager.getApplicationLabel(applicationInfo).toString();
        }
        Object systemService3 = this.f70319r.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
        TelephonyManager telephonyManager = systemService3 instanceof TelephonyManager ? (TelephonyManager) systemService3 : null;
        if (telephonyManager != null) {
            this.f70303b = telephonyManager.getNetworkOperator();
            this.f70304c = telephonyManager.getNetworkOperator();
            if (telephonyManager.getPhoneType() == 2 && telephonyManager.getSimState() == 5) {
                this.f70303b = telephonyManager.getSimOperator();
                this.f70305d = telephonyManager.getSimOperator();
            }
            if (this.f70302a.canCollectPersonalInformation$odeeoSdk_release()) {
                this.f70306e = telephonyManager.getNetworkCountryIso();
                this.f70307f = telephonyManager.getSimCountryIso();
            } else {
                this.f70306e = "";
                this.f70307f = "";
            }
            try {
                this.f70308g = telephonyManager.getNetworkOperatorName();
                if (telephonyManager.getSimState() == 5) {
                    this.f70309h = telephonyManager.getSimOperatorName();
                }
            } catch (SecurityException unused2) {
                this.f70308g = null;
                this.f70309h = null;
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    @NotNull
    public final EnumC0943b getActiveNetworkType() {
        if (!r.f72921a.isPermissionGranted(this.f70319r, "android.permission.ACCESS_NETWORK_STATE")) {
            return EnumC0943b.UNKNOWN;
        }
        NetworkInfo activeNetworkInfo = this.f70320s.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return EnumC0943b.UNKNOWN;
        }
        Network[] allNetworks = this.f70320s.getAllNetworks();
        Intrinsics.checkNotNullExpressionValue(allNetworks, "mConnectivityManager.allNetworks");
        int length = allNetworks.length;
        int i10 = 0;
        while (i10 < length) {
            Network network = allNetworks[i10];
            i10++;
            NetworkCapabilities networkCapabilities = this.f70320s.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasTransport(3)) {
                return EnumC0943b.ETHERNET;
            }
        }
        NetworkInfo networkInfo = this.f70320s.getNetworkInfo(1);
        if (networkInfo != null && networkInfo.isConnected()) {
            return EnumC0943b.WIFI;
        }
        NetworkInfo networkInfo2 = this.f70320s.getNetworkInfo(0);
        if (networkInfo2 == null || !networkInfo2.isConnected()) {
            return EnumC0943b.UNKNOWN;
        }
        int subtype = networkInfo2.getSubtype();
        if (subtype == 20) {
            return EnumC0943b.GGGGG;
        }
        switch (subtype) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return EnumC0943b.GG;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
                return EnumC0943b.GGG;
            case 13:
            case 15:
                return EnumC0943b.GGGG;
            default:
                return EnumC0943b.MOBILE;
        }
    }

    @Nullable
    public final String getAppName() {
        return this.f70318q;
    }

    @NotNull
    public final String getAppPackageName() {
        return this.f70317p;
    }

    @Nullable
    public final String getAppVersion() {
        return this.f70316o;
    }

    @NotNull
    public final String getCurrentLanguage() {
        String languageTag = getDeviceLocale().toLanguageTag();
        Intrinsics.checkNotNullExpressionValue(languageTag, "{\n                device…nguageTag()\n            }");
        return languageTag;
    }

    public final int getCurrentVolume() {
        return this.f70311j.getStreamVolume(this.f70310i);
    }

    public final float getDensity() {
        return this.f70319r.getResources().getDisplayMetrics().density;
    }

    public final int getDeviceBatteryLevel() {
        Object systemService = this.f70319r.getSystemService("batterymanager");
        if (systemService != null) {
            return ((BatteryManager) systemService).getIntProperty(4);
        }
        throw new NullPointerException("null cannot be cast to non-null type android.os.BatteryManager");
    }

    @NotNull
    public final String getDeviceBatteryState() {
        Intent intentRegisterReceiver = this.f70319r.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        Intrinsics.checkNotNull(intentRegisterReceiver);
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 4 ? "notcharging" : intExtra == 5 ? "charged" : intExtra == 2 ? "charging" : "unknown";
    }

    @RequiresApi(api = 23)
    @NotNull
    public final List<String> getDeviceInputInfo() {
        AudioDeviceInfo[] devices = this.f70311j.getDevices(1);
        String[] strArr = new String[devices.length];
        int length = devices.length;
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = String.valueOf(devices[i10].getType());
        }
        return b0.sorted(b0.distinct(n.filterNotNull(strArr)));
    }

    @NotNull
    public final String[] getDeviceInputLanguages() {
        return (String[]) n.sortedArray(io.odeeo.internal.k2.f.getDeviceInputLanguages(this.f70319r));
    }

    @NotNull
    public final Locale getDeviceLocale() {
        Locale locale = this.f70319r.getResources().getConfiguration().getLocales().get(0);
        Intrinsics.checkNotNullExpressionValue(locale, "{\n            mContext.r…tion.locales[0]\n        }");
        return locale;
    }

    @NotNull
    public final String getDeviceManufacturer() {
        return this.f70312k;
    }

    @NotNull
    public final String getDeviceModel() {
        return this.f70313l;
    }

    @NotNull
    public final String getDeviceOsVersion() {
        return this.f70315n;
    }

    @RequiresApi(api = 23)
    @NotNull
    public final List<String> getDeviceOutputInfo() {
        AudioDeviceInfo[] devices = this.f70311j.getDevices(2);
        String[] strArr = new String[devices.length];
        int length = devices.length;
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = String.valueOf(devices[i10].getType());
        }
        return b0.sorted(b0.distinct(n.filterNotNull(strArr)));
    }

    @NotNull
    public final String getDeviceProduct() {
        return this.f70314m;
    }

    public final float getDeviceVolumeLevel() {
        return io.odeeo.internal.k2.b.getDeviceVolumePercent(this.f70311j, this.f70310i);
    }

    @NotNull
    public final String getDeviceVolumeLevelStr() {
        return io.odeeo.internal.k2.b.getDeviceVolumeStr(this.f70311j, this.f70310i);
    }

    @Nullable
    public final String getIsoCountryCode() {
        return this.f70302a.canCollectPersonalInformation$odeeoSdk_release() ? this.f70306e : "";
    }

    public final int getMaxVolume() {
        return this.f70311j.getStreamMaxVolume(this.f70310i);
    }

    @Nullable
    public final String getNetworkOperator() {
        return this.f70304c;
    }

    @Nullable
    public final String getNetworkOperatorForUrl() {
        return this.f70303b;
    }

    @Nullable
    public final String getNetworkOperatorName() {
        return this.f70308g;
    }

    @NotNull
    public final String getOrientationString() {
        int i10 = this.f70319r.getResources().getConfiguration().orientation;
        return i10 != 1 ? i10 != 2 ? Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY : CmcdHeadersFactory.STREAM_TYPE_LIVE : "p";
    }

    @NotNull
    public final io.odeeo.internal.j2.a getPersonalInfo() {
        return this.f70302a;
    }

    @Nullable
    public final String getSimIsoCountryCode() {
        return this.f70302a.canCollectPersonalInformation$odeeoSdk_release() ? this.f70307f : "";
    }

    @Nullable
    public final String getSimOperator() {
        return this.f70305d;
    }

    @Nullable
    public final String getSimOperatorName() {
        return this.f70309h;
    }

    public final void repopulateCountryData() {
        io.odeeo.internal.w1.b.f76269a.d("repopulateCountryData");
        Object systemService = this.f70319r.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
        if ((systemService instanceof TelephonyManager) && this.f70302a.canCollectPersonalInformation$odeeoSdk_release()) {
            TelephonyManager telephonyManager = (TelephonyManager) systemService;
            this.f70306e = telephonyManager.getNetworkCountryIso();
            this.f70307f = telephonyManager.getSimCountryIso();
        }
    }

    public final void setAppName(@Nullable String str) {
        this.f70318q = str;
    }

    public final void setNetworkOperator(@Nullable String str) {
        this.f70304c = str;
    }

    public final void setNetworkOperatorForUrl(@Nullable String str) {
        this.f70303b = str;
    }

    public final void setNetworkOperatorName(@Nullable String str) {
        this.f70308g = str;
    }

    public final void setSimOperator(@Nullable String str) {
        this.f70305d = str;
    }

    public final void setSimOperatorName(@Nullable String str) {
        this.f70309h = str;
    }
}
