package io.didomi.sdk;

import androidx.annotation.Keep;
import com.applovin.shadow.okio.Utf8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class DidomiInitializeParameters {
    public final boolean androidTvEnabled;

    @NotNull
    public final String apiKey;

    @Nullable
    public final String countryCode;
    public final boolean disableDidomiRemoteConfig;
    public final boolean isUnderage;

    @Nullable
    public final String languageCode;

    @Nullable
    public final String localConfigurationPath;

    @Nullable
    public final String noticeId;

    @Nullable
    public final String providerId;

    @Nullable
    public final String regionCode;

    @Nullable
    public final String remoteConfigurationUrl;

    @Nullable
    public final String tvNoticeId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DidomiInitializeParameters(@NotNull String apiKey) {
        this(apiKey, null, null, null, false, null, null, null, false, null, null, false, 4094, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
    }

    public static /* synthetic */ void getDisableDidomiRemoteConfig$annotations() {
    }

    @NotNull
    public final String component1() {
        return this.apiKey;
    }

    @Nullable
    public final String component10() {
        return this.countryCode;
    }

    @Nullable
    public final String component11() {
        return this.regionCode;
    }

    public final boolean component12() {
        return this.isUnderage;
    }

    @Nullable
    public final String component2() {
        return this.localConfigurationPath;
    }

    @Nullable
    public final String component3() {
        return this.remoteConfigurationUrl;
    }

    @Nullable
    public final String component4() {
        return this.providerId;
    }

    public final boolean component5() {
        return this.disableDidomiRemoteConfig;
    }

    @Nullable
    public final String component6() {
        return this.languageCode;
    }

    @Nullable
    public final String component7() {
        return this.noticeId;
    }

    @Nullable
    public final String component8() {
        return this.tvNoticeId;
    }

    public final boolean component9() {
        return this.androidTvEnabled;
    }

    @NotNull
    public final DidomiInitializeParameters copy(@NotNull String apiKey, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, @Nullable String str4, @Nullable String str5, @Nullable String str6, boolean z11, @Nullable String str7, @Nullable String str8, boolean z12) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return new DidomiInitializeParameters(apiKey, str, str2, str3, z10, str4, str5, str6, z11, str7, str8, z12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DidomiInitializeParameters)) {
            return false;
        }
        DidomiInitializeParameters didomiInitializeParameters = (DidomiInitializeParameters) obj;
        return Intrinsics.areEqual(this.apiKey, didomiInitializeParameters.apiKey) && Intrinsics.areEqual(this.localConfigurationPath, didomiInitializeParameters.localConfigurationPath) && Intrinsics.areEqual(this.remoteConfigurationUrl, didomiInitializeParameters.remoteConfigurationUrl) && Intrinsics.areEqual(this.providerId, didomiInitializeParameters.providerId) && this.disableDidomiRemoteConfig == didomiInitializeParameters.disableDidomiRemoteConfig && Intrinsics.areEqual(this.languageCode, didomiInitializeParameters.languageCode) && Intrinsics.areEqual(this.noticeId, didomiInitializeParameters.noticeId) && Intrinsics.areEqual(this.tvNoticeId, didomiInitializeParameters.tvNoticeId) && this.androidTvEnabled == didomiInitializeParameters.androidTvEnabled && Intrinsics.areEqual(this.countryCode, didomiInitializeParameters.countryCode) && Intrinsics.areEqual(this.regionCode, didomiInitializeParameters.regionCode) && this.isUnderage == didomiInitializeParameters.isUnderage;
    }

    public int hashCode() {
        int iHashCode = this.apiKey.hashCode() * 31;
        String str = this.localConfigurationPath;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.remoteConfigurationUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.providerId;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.disableDidomiRemoteConfig)) * 31;
        String str4 = this.languageCode;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.noticeId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.tvNoticeId;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.androidTvEnabled)) * 31;
        String str7 = this.countryCode;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.regionCode;
        return ((iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31) + Boolean.hashCode(this.isUnderage);
    }

    @NotNull
    public String toString() {
        return "DidomiInitializeParameters(apiKey=" + this.apiKey + ", localConfigurationPath=" + this.localConfigurationPath + ", remoteConfigurationUrl=" + this.remoteConfigurationUrl + ", providerId=" + this.providerId + ", disableDidomiRemoteConfig=" + this.disableDidomiRemoteConfig + ", languageCode=" + this.languageCode + ", noticeId=" + this.noticeId + ", tvNoticeId=" + this.tvNoticeId + ", androidTvEnabled=" + this.androidTvEnabled + ", countryCode=" + this.countryCode + ", regionCode=" + this.regionCode + ", isUnderage=" + this.isUnderage + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DidomiInitializeParameters(@NotNull String apiKey, @Nullable String str) {
        this(apiKey, str, null, null, false, null, null, null, false, null, null, false, 4092, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DidomiInitializeParameters(@NotNull String apiKey, @Nullable String str, @Nullable String str2) {
        this(apiKey, str, str2, null, false, null, null, null, false, null, null, false, 4088, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DidomiInitializeParameters(@NotNull String apiKey, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(apiKey, str, str2, str3, false, null, null, null, false, null, null, false, 4080, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DidomiInitializeParameters(@NotNull String apiKey, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10) {
        this(apiKey, str, str2, str3, z10, null, null, null, false, null, null, false, 4064, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DidomiInitializeParameters(@NotNull String apiKey, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, @Nullable String str4) {
        this(apiKey, str, str2, str3, z10, str4, null, null, false, null, null, false, 4032, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DidomiInitializeParameters(@NotNull String apiKey, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, @Nullable String str4, @Nullable String str5) {
        this(apiKey, str, str2, str3, z10, str4, str5, null, false, null, null, false, Utf8.MASK_2BYTES, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DidomiInitializeParameters(@NotNull String apiKey, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this(apiKey, str, str2, str3, z10, str4, str5, str6, false, null, null, false, 3840, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DidomiInitializeParameters(@NotNull String apiKey, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, @Nullable String str4, @Nullable String str5, @Nullable String str6, boolean z11) {
        this(apiKey, str, str2, str3, z10, str4, str5, str6, z11, null, null, false, 3584, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DidomiInitializeParameters(@NotNull String apiKey, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, @Nullable String str4, @Nullable String str5, @Nullable String str6, boolean z11, @Nullable String str7) {
        this(apiKey, str, str2, str3, z10, str4, str5, str6, z11, str7, null, false, 3072, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DidomiInitializeParameters(@NotNull String apiKey, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, @Nullable String str4, @Nullable String str5, @Nullable String str6, boolean z11, @Nullable String str7, @Nullable String str8) {
        this(apiKey, str, str2, str3, z10, str4, str5, str6, z11, str7, str8, false, 2048, null);
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
    }

    public DidomiInitializeParameters(@NotNull String apiKey, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, @Nullable String str4, @Nullable String str5, @Nullable String str6, boolean z11, @Nullable String str7, @Nullable String str8, boolean z12) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        this.apiKey = apiKey;
        this.localConfigurationPath = str;
        this.remoteConfigurationUrl = str2;
        this.providerId = str3;
        this.disableDidomiRemoteConfig = z10;
        this.languageCode = str4;
        this.noticeId = str5;
        this.tvNoticeId = str6;
        this.androidTvEnabled = z11;
        this.countryCode = str7;
        this.regionCode = str8;
        this.isUnderage = z12;
    }

    public /* synthetic */ DidomiInitializeParameters(String str, String str2, String str3, String str4, boolean z10, String str5, String str6, String str7, boolean z11, String str8, String str9, boolean z12, int i10, kotlin.jvm.internal.l lVar) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? false : z11, (i10 & 512) != 0 ? null : str8, (i10 & 1024) == 0 ? str9 : null, (i10 & 2048) == 0 ? z12 : false);
    }
}
