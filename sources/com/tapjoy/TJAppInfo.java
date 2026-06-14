package com.tapjoy;

import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import com.tapjoy.sdk.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class TJAppInfo {

    @NotNull
    public static final TJAppInfo INSTANCE = new TJAppInfo();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f52984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f52985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f52986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f52987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f52988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Integer f52989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Integer f52990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Integer f52991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Boolean f52992i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Boolean f52993j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f52994k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f52995l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f52996m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final TJKeyValueStorage f52997n;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0073 -> B:17:0x0074). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00f4 -> B:54:0x00f5). Please report as a decompilation issue!!! */
    static {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJAppInfo.<clinit>():void");
    }

    public static boolean a(PackageManager packageManager, String str, String str2) {
        ActivityInfo activityInfo;
        try {
            activityInfo = packageManager.getActivityInfo(new ComponentName(str, str2), 0);
            Intrinsics.checkNotNullExpressionValue(activityInfo, "getActivityInfo(...)");
        } catch (Exception unused) {
        }
        return activityInfo.getThemeResource() != R.style.TranslucentTheme;
    }

    @Nullable
    public final Boolean getAdUnitThemeChanged() {
        return f52992i;
    }

    @Nullable
    public final String getAppCategory() {
        return f52995l;
    }

    @Nullable
    public final String getAppGroupId() {
        return f52994k;
    }

    @Nullable
    public final String getAppVersion() {
        return f52984a;
    }

    public final long getInstallTime() {
        TJKeyValueStorage tJKeyValueStorage = f52997n;
        long j10 = tJKeyValueStorage != null ? tJKeyValueStorage.getLong("pref_installed", 0L) : 0L;
        if (j10 != 0) {
            return j10;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (tJKeyValueStorage != null) {
            tJKeyValueStorage.setValue("pref_installed", Long.valueOf(jCurrentTimeMillis));
        }
        return jCurrentTimeMillis;
    }

    @Nullable
    public final String getInstaller() {
        return f52985b;
    }

    @Nullable
    public final String getManagedDeviceID() {
        return f52996m;
    }

    @Nullable
    public final Integer getMinSdkVersion() {
        return f52991h;
    }

    @Nullable
    public final String getPkgId() {
        return f52986c;
    }

    @Nullable
    public final Integer getPkgRev() {
        return f52989f;
    }

    @Nullable
    public final String getPkgSign() {
        return f52987d;
    }

    @Nullable
    public final String getPkgVer() {
        return f52988e;
    }

    @Nullable
    public final Integer getTargetSdkVersion() {
        return f52990g;
    }

    @Nullable
    public final Boolean getWebThemeChanged() {
        return f52993j;
    }

    public final void setAppGroupId(@Nullable String str) {
        f52994k = str;
    }

    public final void setManagedDeviceID(@Nullable String str) {
        f52996m = str;
    }
}
