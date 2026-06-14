package com.google.firebase.sessions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class AndroidApplicationInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f30149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f30150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f30151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f30152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ProcessDetails f30153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f30154f;

    public AndroidApplicationInfo(@NotNull String packageName, @NotNull String versionName, @NotNull String appBuildVersion, @NotNull String deviceManufacturer, @NotNull ProcessDetails currentProcessDetails, @NotNull List<ProcessDetails> appProcessDetails) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(appBuildVersion, "appBuildVersion");
        Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        Intrinsics.checkNotNullParameter(currentProcessDetails, "currentProcessDetails");
        Intrinsics.checkNotNullParameter(appProcessDetails, "appProcessDetails");
        this.f30149a = packageName;
        this.f30150b = versionName;
        this.f30151c = appBuildVersion;
        this.f30152d = deviceManufacturer;
        this.f30153e = currentProcessDetails;
        this.f30154f = appProcessDetails;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AndroidApplicationInfo copy$default(AndroidApplicationInfo androidApplicationInfo, String str, String str2, String str3, String str4, ProcessDetails processDetails, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = androidApplicationInfo.f30149a;
        }
        if ((i10 & 2) != 0) {
            str2 = androidApplicationInfo.f30150b;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = androidApplicationInfo.f30151c;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = androidApplicationInfo.f30152d;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            processDetails = androidApplicationInfo.f30153e;
        }
        ProcessDetails processDetails2 = processDetails;
        if ((i10 & 32) != 0) {
            list = androidApplicationInfo.f30154f;
        }
        return androidApplicationInfo.copy(str, str5, str6, str7, processDetails2, list);
    }

    @NotNull
    public final String component1() {
        return this.f30149a;
    }

    @NotNull
    public final String component2() {
        return this.f30150b;
    }

    @NotNull
    public final String component3() {
        return this.f30151c;
    }

    @NotNull
    public final String component4() {
        return this.f30152d;
    }

    @NotNull
    public final ProcessDetails component5() {
        return this.f30153e;
    }

    @NotNull
    public final List<ProcessDetails> component6() {
        return this.f30154f;
    }

    @NotNull
    public final AndroidApplicationInfo copy(@NotNull String packageName, @NotNull String versionName, @NotNull String appBuildVersion, @NotNull String deviceManufacturer, @NotNull ProcessDetails currentProcessDetails, @NotNull List<ProcessDetails> appProcessDetails) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(appBuildVersion, "appBuildVersion");
        Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        Intrinsics.checkNotNullParameter(currentProcessDetails, "currentProcessDetails");
        Intrinsics.checkNotNullParameter(appProcessDetails, "appProcessDetails");
        return new AndroidApplicationInfo(packageName, versionName, appBuildVersion, deviceManufacturer, currentProcessDetails, appProcessDetails);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AndroidApplicationInfo)) {
            return false;
        }
        AndroidApplicationInfo androidApplicationInfo = (AndroidApplicationInfo) obj;
        return Intrinsics.areEqual(this.f30149a, androidApplicationInfo.f30149a) && Intrinsics.areEqual(this.f30150b, androidApplicationInfo.f30150b) && Intrinsics.areEqual(this.f30151c, androidApplicationInfo.f30151c) && Intrinsics.areEqual(this.f30152d, androidApplicationInfo.f30152d) && Intrinsics.areEqual(this.f30153e, androidApplicationInfo.f30153e) && Intrinsics.areEqual(this.f30154f, androidApplicationInfo.f30154f);
    }

    @NotNull
    public final String getAppBuildVersion() {
        return this.f30151c;
    }

    @NotNull
    public final List<ProcessDetails> getAppProcessDetails() {
        return this.f30154f;
    }

    @NotNull
    public final ProcessDetails getCurrentProcessDetails() {
        return this.f30153e;
    }

    @NotNull
    public final String getDeviceManufacturer() {
        return this.f30152d;
    }

    @NotNull
    public final String getPackageName() {
        return this.f30149a;
    }

    @NotNull
    public final String getVersionName() {
        return this.f30150b;
    }

    public int hashCode() {
        return (((((((((this.f30149a.hashCode() * 31) + this.f30150b.hashCode()) * 31) + this.f30151c.hashCode()) * 31) + this.f30152d.hashCode()) * 31) + this.f30153e.hashCode()) * 31) + this.f30154f.hashCode();
    }

    @NotNull
    public String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f30149a + ", versionName=" + this.f30150b + ", appBuildVersion=" + this.f30151c + ", deviceManufacturer=" + this.f30152d + ", currentProcessDetails=" + this.f30153e + ", appProcessDetails=" + this.f30154f + ')';
    }
}
