package io.odeeo.sdk.advertisement.data;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Application {

    @SerializedName("adapter_version")
    @Nullable
    private final String adapterVersion;

    @SerializedName("app_version")
    @NotNull
    private final String appVersion;

    @SerializedName("engine_name")
    @NotNull
    private final String engineName;

    @SerializedName("mediation_platform")
    @Nullable
    private final String mediationName;

    @SerializedName("mediation_version")
    @Nullable
    private final String mediationVersion;

    @SerializedName("om_sdk_version")
    @NotNull
    private final String omSdkVersion;

    @SerializedName("sdk_version")
    @NotNull
    private final String sdkVersion;

    public Application(@NotNull String sdkVersion, @NotNull String engineName, @NotNull String appVersion, @NotNull String omSdkVersion, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(engineName, "engineName");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(omSdkVersion, "omSdkVersion");
        this.sdkVersion = sdkVersion;
        this.engineName = engineName;
        this.appVersion = appVersion;
        this.omSdkVersion = omSdkVersion;
        this.mediationName = str;
        this.mediationVersion = str2;
        this.adapterVersion = str3;
    }

    public static /* synthetic */ Application copy$default(Application application, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = application.sdkVersion;
        }
        if ((i10 & 2) != 0) {
            str2 = application.engineName;
        }
        String str8 = str2;
        if ((i10 & 4) != 0) {
            str3 = application.appVersion;
        }
        String str9 = str3;
        if ((i10 & 8) != 0) {
            str4 = application.omSdkVersion;
        }
        String str10 = str4;
        if ((i10 & 16) != 0) {
            str5 = application.mediationName;
        }
        String str11 = str5;
        if ((i10 & 32) != 0) {
            str6 = application.mediationVersion;
        }
        String str12 = str6;
        if ((i10 & 64) != 0) {
            str7 = application.adapterVersion;
        }
        return application.copy(str, str8, str9, str10, str11, str12, str7);
    }

    @NotNull
    public final String component1() {
        return this.sdkVersion;
    }

    @NotNull
    public final String component2() {
        return this.engineName;
    }

    @NotNull
    public final String component3() {
        return this.appVersion;
    }

    @NotNull
    public final String component4() {
        return this.omSdkVersion;
    }

    @Nullable
    public final String component5() {
        return this.mediationName;
    }

    @Nullable
    public final String component6() {
        return this.mediationVersion;
    }

    @Nullable
    public final String component7() {
        return this.adapterVersion;
    }

    @NotNull
    public final Application copy(@NotNull String sdkVersion, @NotNull String engineName, @NotNull String appVersion, @NotNull String omSdkVersion, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(engineName, "engineName");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(omSdkVersion, "omSdkVersion");
        return new Application(sdkVersion, engineName, appVersion, omSdkVersion, str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Application)) {
            return false;
        }
        Application application = (Application) obj;
        return Intrinsics.areEqual(this.sdkVersion, application.sdkVersion) && Intrinsics.areEqual(this.engineName, application.engineName) && Intrinsics.areEqual(this.appVersion, application.appVersion) && Intrinsics.areEqual(this.omSdkVersion, application.omSdkVersion) && Intrinsics.areEqual(this.mediationName, application.mediationName) && Intrinsics.areEqual(this.mediationVersion, application.mediationVersion) && Intrinsics.areEqual(this.adapterVersion, application.adapterVersion);
    }

    @Nullable
    public final String getAdapterVersion() {
        return this.adapterVersion;
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    public final String getEngineName() {
        return this.engineName;
    }

    @Nullable
    public final String getMediationName() {
        return this.mediationName;
    }

    @Nullable
    public final String getMediationVersion() {
        return this.mediationVersion;
    }

    @NotNull
    public final String getOmSdkVersion() {
        return this.omSdkVersion;
    }

    @NotNull
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public int hashCode() {
        int iHashCode = ((((((this.sdkVersion.hashCode() * 31) + this.engineName.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.omSdkVersion.hashCode()) * 31;
        String str = this.mediationName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mediationVersion;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.adapterVersion;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Application(sdkVersion=" + this.sdkVersion + ", engineName=" + this.engineName + ", appVersion=" + this.appVersion + ", omSdkVersion=" + this.omSdkVersion + ", mediationName=" + ((Object) this.mediationName) + ", mediationVersion=" + ((Object) this.mediationVersion) + ", adapterVersion=" + ((Object) this.adapterVersion) + ')';
    }

    public /* synthetic */ Application(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, l lVar) {
        this(str, str2, str3, str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7);
    }
}
