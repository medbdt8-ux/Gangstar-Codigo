package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ApplicationInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f30155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f30156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f30157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f30158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LogEnvironment f30159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AndroidApplicationInfo f30160f;

    public ApplicationInfo(@NotNull String appId, @NotNull String deviceModel, @NotNull String sessionSdkVersion, @NotNull String osVersion, @NotNull LogEnvironment logEnvironment, @NotNull AndroidApplicationInfo androidAppInfo) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(sessionSdkVersion, "sessionSdkVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(logEnvironment, "logEnvironment");
        Intrinsics.checkNotNullParameter(androidAppInfo, "androidAppInfo");
        this.f30155a = appId;
        this.f30156b = deviceModel;
        this.f30157c = sessionSdkVersion;
        this.f30158d = osVersion;
        this.f30159e = logEnvironment;
        this.f30160f = androidAppInfo;
    }

    public static /* synthetic */ ApplicationInfo copy$default(ApplicationInfo applicationInfo, String str, String str2, String str3, String str4, LogEnvironment logEnvironment, AndroidApplicationInfo androidApplicationInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = applicationInfo.f30155a;
        }
        if ((i10 & 2) != 0) {
            str2 = applicationInfo.f30156b;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = applicationInfo.f30157c;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = applicationInfo.f30158d;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            logEnvironment = applicationInfo.f30159e;
        }
        LogEnvironment logEnvironment2 = logEnvironment;
        if ((i10 & 32) != 0) {
            androidApplicationInfo = applicationInfo.f30160f;
        }
        return applicationInfo.copy(str, str5, str6, str7, logEnvironment2, androidApplicationInfo);
    }

    @NotNull
    public final String component1() {
        return this.f30155a;
    }

    @NotNull
    public final String component2() {
        return this.f30156b;
    }

    @NotNull
    public final String component3() {
        return this.f30157c;
    }

    @NotNull
    public final String component4() {
        return this.f30158d;
    }

    @NotNull
    public final LogEnvironment component5() {
        return this.f30159e;
    }

    @NotNull
    public final AndroidApplicationInfo component6() {
        return this.f30160f;
    }

    @NotNull
    public final ApplicationInfo copy(@NotNull String appId, @NotNull String deviceModel, @NotNull String sessionSdkVersion, @NotNull String osVersion, @NotNull LogEnvironment logEnvironment, @NotNull AndroidApplicationInfo androidAppInfo) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(sessionSdkVersion, "sessionSdkVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(logEnvironment, "logEnvironment");
        Intrinsics.checkNotNullParameter(androidAppInfo, "androidAppInfo");
        return new ApplicationInfo(appId, deviceModel, sessionSdkVersion, osVersion, logEnvironment, androidAppInfo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApplicationInfo)) {
            return false;
        }
        ApplicationInfo applicationInfo = (ApplicationInfo) obj;
        return Intrinsics.areEqual(this.f30155a, applicationInfo.f30155a) && Intrinsics.areEqual(this.f30156b, applicationInfo.f30156b) && Intrinsics.areEqual(this.f30157c, applicationInfo.f30157c) && Intrinsics.areEqual(this.f30158d, applicationInfo.f30158d) && this.f30159e == applicationInfo.f30159e && Intrinsics.areEqual(this.f30160f, applicationInfo.f30160f);
    }

    @NotNull
    public final AndroidApplicationInfo getAndroidAppInfo() {
        return this.f30160f;
    }

    @NotNull
    public final String getAppId() {
        return this.f30155a;
    }

    @NotNull
    public final String getDeviceModel() {
        return this.f30156b;
    }

    @NotNull
    public final LogEnvironment getLogEnvironment() {
        return this.f30159e;
    }

    @NotNull
    public final String getOsVersion() {
        return this.f30158d;
    }

    @NotNull
    public final String getSessionSdkVersion() {
        return this.f30157c;
    }

    public int hashCode() {
        return (((((((((this.f30155a.hashCode() * 31) + this.f30156b.hashCode()) * 31) + this.f30157c.hashCode()) * 31) + this.f30158d.hashCode()) * 31) + this.f30159e.hashCode()) * 31) + this.f30160f.hashCode();
    }

    @NotNull
    public String toString() {
        return "ApplicationInfo(appId=" + this.f30155a + ", deviceModel=" + this.f30156b + ", sessionSdkVersion=" + this.f30157c + ", osVersion=" + this.f30158d + ", logEnvironment=" + this.f30159e + ", androidAppInfo=" + this.f30160f + ')';
    }
}
