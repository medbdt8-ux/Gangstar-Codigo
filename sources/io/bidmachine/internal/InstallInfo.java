package io.bidmachine.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class InstallInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f57080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f57081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Long f57082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Long f57083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Long f57084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Long f57085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Boolean f57086g;

    public InstallInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ InstallInfo copy$default(InstallInfo installInfo, String str, String str2, Long l10, Long l11, Long l12, Long l13, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = installInfo.f57080a;
        }
        if ((i10 & 2) != 0) {
            str2 = installInfo.f57081b;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            l10 = installInfo.f57082c;
        }
        Long l14 = l10;
        if ((i10 & 8) != 0) {
            l11 = installInfo.f57083d;
        }
        Long l15 = l11;
        if ((i10 & 16) != 0) {
            l12 = installInfo.f57084e;
        }
        Long l16 = l12;
        if ((i10 & 32) != 0) {
            l13 = installInfo.f57085f;
        }
        Long l17 = l13;
        if ((i10 & 64) != 0) {
            bool = installInfo.f57086g;
        }
        return installInfo.copy(str, str3, l14, l15, l16, l17, bool);
    }

    @Nullable
    public final String component1() {
        return this.f57080a;
    }

    @Nullable
    public final String component2() {
        return this.f57081b;
    }

    @Nullable
    public final Long component3() {
        return this.f57082c;
    }

    @Nullable
    public final Long component4() {
        return this.f57083d;
    }

    @Nullable
    public final Long component5() {
        return this.f57084e;
    }

    @Nullable
    public final Long component6() {
        return this.f57085f;
    }

    @Nullable
    public final Boolean component7() {
        return this.f57086g;
    }

    @NotNull
    public final InstallInfo copy(@Nullable String str, @Nullable String str2, @Nullable Long l10, @Nullable Long l11, @Nullable Long l12, @Nullable Long l13, @Nullable Boolean bool) {
        return new InstallInfo(str, str2, l10, l11, l12, l13, bool);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstallInfo)) {
            return false;
        }
        InstallInfo installInfo = (InstallInfo) obj;
        return Intrinsics.areEqual(this.f57080a, installInfo.f57080a) && Intrinsics.areEqual(this.f57081b, installInfo.f57081b) && Intrinsics.areEqual(this.f57082c, installInfo.f57082c) && Intrinsics.areEqual(this.f57083d, installInfo.f57083d) && Intrinsics.areEqual(this.f57084e, installInfo.f57084e) && Intrinsics.areEqual(this.f57085f, installInfo.f57085f) && Intrinsics.areEqual(this.f57086g, installInfo.f57086g);
    }

    @Nullable
    public final Long getInstallBeginSec() {
        return this.f57083d;
    }

    @Nullable
    public final Long getInstallBeginServerSec() {
        return this.f57085f;
    }

    @Nullable
    public final Long getInstallReferrerClickSec() {
        return this.f57082c;
    }

    @Nullable
    public final Long getInstallReferrerClickServerSec() {
        return this.f57084e;
    }

    @Nullable
    public final String getInstallReferrerUrl() {
        return this.f57080a;
    }

    @Nullable
    public final String getInstallVersion() {
        return this.f57081b;
    }

    public int hashCode() {
        String str = this.f57080a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f57081b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l10 = this.f57082c;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.f57083d;
        int iHashCode4 = (iHashCode3 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.f57084e;
        int iHashCode5 = (iHashCode4 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.f57085f;
        int iHashCode6 = (iHashCode5 + (l13 == null ? 0 : l13.hashCode())) * 31;
        Boolean bool = this.f57086g;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final boolean isEmpty() {
        Long l10;
        Long l11;
        Long l12;
        Long l13;
        return this.f57080a == null && this.f57081b == null && ((l10 = this.f57082c) == null || (l10 != null && l10.longValue() == 0)) && (((l11 = this.f57083d) == null || (l11 != null && l11.longValue() == 0)) && (((l12 = this.f57084e) == null || (l12 != null && l12.longValue() == 0)) && (((l13 = this.f57085f) == null || (l13 != null && l13.longValue() == 0)) && this.f57086g == null)));
    }

    public final boolean isFilled() {
        Long l10;
        Long l11;
        Long l12;
        Long l13;
        return (this.f57080a == null || this.f57081b == null || (l10 = this.f57082c) == null || (l10 != null && l10.longValue() == 0) || (l11 = this.f57083d) == null || ((l11 != null && l11.longValue() == 0) || (l12 = this.f57084e) == null || ((l12 != null && l12.longValue() == 0) || (l13 = this.f57085f) == null || ((l13 != null && l13.longValue() == 0) || this.f57086g == null)))) ? false : true;
    }

    @Nullable
    public final Boolean isGooglePlayInstant() {
        return this.f57086g;
    }

    @NotNull
    public String toString() {
        return "InstallInfo(installReferrerUrl=" + this.f57080a + ", installVersion=" + this.f57081b + ", installReferrerClickSec=" + this.f57082c + ", installBeginSec=" + this.f57083d + ", installReferrerClickServerSec=" + this.f57084e + ", installBeginServerSec=" + this.f57085f + ", isGooglePlayInstant=" + this.f57086g + ')';
    }

    public InstallInfo(@Nullable String str, @Nullable String str2, @Nullable Long l10, @Nullable Long l11, @Nullable Long l12, @Nullable Long l13, @Nullable Boolean bool) {
        this.f57080a = str;
        this.f57081b = str2;
        this.f57082c = l10;
        this.f57083d = l11;
        this.f57084e = l12;
        this.f57085f = l13;
        this.f57086g = bool;
    }

    public /* synthetic */ InstallInfo(String str, String str2, Long l10, Long l11, Long l12, Long l13, Boolean bool, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : l10, (i10 & 8) != 0 ? null : l11, (i10 & 16) != 0 ? null : l12, (i10 & 32) != 0 ? null : l13, (i10 & 64) != 0 ? null : bool);
    }
}
