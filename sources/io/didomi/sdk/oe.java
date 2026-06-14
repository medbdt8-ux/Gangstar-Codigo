package io.didomi.sdk;

import io.didomi.sdk.consent.model.ConsentChoices;
import io.didomi.sdk.user.model.UserAuth;
import io.didomi.sdk.user.model.UserAuthParams;
import java.util.Arrays;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class oe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Date f67062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Date f67063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Date f67064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final Boolean f67065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final String f67066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final String f67067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final String f67068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final String f67069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final UserAuth f67070i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private final UserAuthParams[] f67071j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final String f67072k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final String f67073l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final ConsentChoices f67074m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final ConsentChoices f67075n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final ConsentChoices f67076o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final ConsentChoices f67077p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f67078q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final UserAuthParams f67079r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final String f67080s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private final String f67081t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    private final Integer f67082u;

    public oe(@NotNull Date created, @Nullable Date date, @Nullable Date date2, @Nullable Boolean bool, @NotNull String agent, @NotNull String deviceId, @NotNull String sdkVersion, @NotNull String sourceType, @Nullable UserAuth userAuth, @Nullable UserAuthParams[] userAuthParamsArr, @NotNull String apiKey, @NotNull String domain, @NotNull ConsentChoices consentPurposes, @NotNull ConsentChoices liPurposes, @NotNull ConsentChoices consentVendors, @NotNull ConsentChoices liVendors, boolean z10, @Nullable UserAuthParams userAuthParams, @Nullable String str, @Nullable String str2, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(created, "created");
        Intrinsics.checkNotNullParameter(agent, "agent");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(consentPurposes, "consentPurposes");
        Intrinsics.checkNotNullParameter(liPurposes, "liPurposes");
        Intrinsics.checkNotNullParameter(consentVendors, "consentVendors");
        Intrinsics.checkNotNullParameter(liVendors, "liVendors");
        this.f67062a = created;
        this.f67063b = date;
        this.f67064c = date2;
        this.f67065d = bool;
        this.f67066e = agent;
        this.f67067f = deviceId;
        this.f67068g = sdkVersion;
        this.f67069h = sourceType;
        this.f67070i = userAuth;
        this.f67071j = userAuthParamsArr;
        this.f67072k = apiKey;
        this.f67073l = domain;
        this.f67074m = consentPurposes;
        this.f67075n = liPurposes;
        this.f67076o = consentVendors;
        this.f67077p = liVendors;
        this.f67078q = z10;
        this.f67079r = userAuthParams;
        this.f67080s = str;
        this.f67081t = str2;
        this.f67082u = num;
    }

    @NotNull
    public final oe a(@NotNull Date created, @Nullable Date date, @Nullable Date date2, @Nullable Boolean bool, @NotNull String agent, @NotNull String deviceId, @NotNull String sdkVersion, @NotNull String sourceType, @Nullable UserAuth userAuth, @Nullable UserAuthParams[] userAuthParamsArr, @NotNull String apiKey, @NotNull String domain, @NotNull ConsentChoices consentPurposes, @NotNull ConsentChoices liPurposes, @NotNull ConsentChoices consentVendors, @NotNull ConsentChoices liVendors, boolean z10, @Nullable UserAuthParams userAuthParams, @Nullable String str, @Nullable String str2, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(created, "created");
        Intrinsics.checkNotNullParameter(agent, "agent");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(consentPurposes, "consentPurposes");
        Intrinsics.checkNotNullParameter(liPurposes, "liPurposes");
        Intrinsics.checkNotNullParameter(consentVendors, "consentVendors");
        Intrinsics.checkNotNullParameter(liVendors, "liVendors");
        return new oe(created, date, date2, bool, agent, deviceId, sdkVersion, sourceType, userAuth, userAuthParamsArr, apiKey, domain, consentPurposes, liPurposes, consentVendors, liVendors, z10, userAuthParams, str, str2, num);
    }

    @NotNull
    public final String b() {
        return this.f67072k;
    }

    @Nullable
    public final Boolean c() {
        return this.f67065d;
    }

    @NotNull
    public final ConsentChoices d() {
        return this.f67074m;
    }

    @NotNull
    public final ConsentChoices e() {
        return this.f67076o;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(oe.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.didomi.sdk.user.sync.model.SyncParams");
        oe oeVar = (oe) obj;
        if (!Intrinsics.areEqual(this.f67065d, oeVar.f67065d) || this.f67078q != oeVar.f67078q || !Intrinsics.areEqual(this.f67082u, oeVar.f67082u) || !Intrinsics.areEqual(this.f67062a, oeVar.f67062a) || !Intrinsics.areEqual(this.f67063b, oeVar.f67063b) || !Intrinsics.areEqual(this.f67064c, oeVar.f67064c) || !Intrinsics.areEqual(this.f67066e, oeVar.f67066e) || !Intrinsics.areEqual(this.f67067f, oeVar.f67067f) || !Intrinsics.areEqual(this.f67068g, oeVar.f67068g) || !Intrinsics.areEqual(this.f67069h, oeVar.f67069h) || !Intrinsics.areEqual(this.f67070i, oeVar.f67070i)) {
            return false;
        }
        UserAuthParams[] userAuthParamsArr = this.f67071j;
        if (userAuthParamsArr != null) {
            UserAuthParams[] userAuthParamsArr2 = oeVar.f67071j;
            if (userAuthParamsArr2 == null || !Arrays.equals(userAuthParamsArr, userAuthParamsArr2)) {
                return false;
            }
        } else if (oeVar.f67071j != null) {
            return false;
        }
        return Intrinsics.areEqual(this.f67072k, oeVar.f67072k) && Intrinsics.areEqual(this.f67073l, oeVar.f67073l) && Intrinsics.areEqual(this.f67074m, oeVar.f67074m) && Intrinsics.areEqual(this.f67075n, oeVar.f67075n) && Intrinsics.areEqual(this.f67076o, oeVar.f67076o) && Intrinsics.areEqual(this.f67077p, oeVar.f67077p) && Intrinsics.areEqual(this.f67079r, oeVar.f67079r) && Intrinsics.areEqual(this.f67080s, oeVar.f67080s) && Intrinsics.areEqual(this.f67081t, oeVar.f67081t);
    }

    @NotNull
    public final Date f() {
        return this.f67062a;
    }

    public final boolean g() {
        return this.f67078q;
    }

    @Nullable
    public final UserAuthParams h() {
        return this.f67079r;
    }

    public int hashCode() {
        Boolean bool = this.f67065d;
        int iHashCode = (((bool != null ? bool.hashCode() : 0) * 31) + Boolean.hashCode(this.f67078q)) * 31;
        Integer num = this.f67082u;
        int iIntValue = (((iHashCode + (num != null ? num.intValue() : 0)) * 31) + this.f67062a.hashCode()) * 31;
        Date date = this.f67063b;
        int iHashCode2 = (iIntValue + (date != null ? date.hashCode() : 0)) * 31;
        Date date2 = this.f67064c;
        int iHashCode3 = (((((((((iHashCode2 + (date2 != null ? date2.hashCode() : 0)) * 31) + this.f67066e.hashCode()) * 31) + this.f67067f.hashCode()) * 31) + this.f67068g.hashCode()) * 31) + this.f67069h.hashCode()) * 31;
        UserAuth userAuth = this.f67070i;
        int iHashCode4 = (iHashCode3 + (userAuth != null ? userAuth.hashCode() : 0)) * 31;
        UserAuthParams[] userAuthParamsArr = this.f67071j;
        int iHashCode5 = (((((((((((((iHashCode4 + (userAuthParamsArr != null ? Arrays.hashCode(userAuthParamsArr) : 0)) * 31) + this.f67072k.hashCode()) * 31) + this.f67073l.hashCode()) * 31) + this.f67074m.hashCode()) * 31) + this.f67075n.hashCode()) * 31) + this.f67076o.hashCode()) * 31) + this.f67077p.hashCode()) * 31;
        UserAuthParams userAuthParams = this.f67079r;
        int iHashCode6 = (iHashCode5 + (userAuthParams != null ? userAuthParams.hashCode() : 0)) * 31;
        String str = this.f67080s;
        int iHashCode7 = (iHashCode6 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f67081t;
        return iHashCode7 + (str2 != null ? str2.hashCode() : 0);
    }

    @Nullable
    public final String i() {
        return this.f67080s;
    }

    @NotNull
    public final String j() {
        return this.f67067f;
    }

    @NotNull
    public final String k() {
        return this.f67073l;
    }

    @Nullable
    public final Date l() {
        return this.f67064c;
    }

    @NotNull
    public final ConsentChoices m() {
        return this.f67075n;
    }

    @NotNull
    public final ConsentChoices n() {
        return this.f67077p;
    }

    @NotNull
    public final String o() {
        return this.f67068g;
    }

    @NotNull
    public final String p() {
        return this.f67069h;
    }

    @Nullable
    public final UserAuthParams[] q() {
        return this.f67071j;
    }

    @Nullable
    public final String r() {
        return this.f67081t;
    }

    @Nullable
    public final Integer s() {
        return this.f67082u;
    }

    @Nullable
    public final Date t() {
        return this.f67063b;
    }

    @NotNull
    public String toString() {
        return "SyncParams(created=" + this.f67062a + ", updated=" + this.f67063b + ", lastSyncDate=" + this.f67064c + ", billable=" + this.f67065d + ", agent=" + this.f67066e + ", deviceId=" + this.f67067f + ", sdkVersion=" + this.f67068g + ", sourceType=" + this.f67069h + ", userAuth=" + this.f67070i + ", synchronizedUserAuths=" + Arrays.toString(this.f67071j) + ", apiKey=" + this.f67072k + ", domain=" + this.f67073l + ", consentPurposes=" + this.f67074m + ", liPurposes=" + this.f67075n + ", consentVendors=" + this.f67076o + ", liVendors=" + this.f67077p + ", dcsSignatureRequired=" + this.f67078q + ", dcsUserAuth=" + this.f67079r + ", dcsValue=" + this.f67080s + ", tcfcs=" + this.f67081t + ", tcfv=" + this.f67082u + ")";
    }

    @Nullable
    public final UserAuth u() {
        return this.f67070i;
    }

    @NotNull
    public final String a() {
        return this.f67066e;
    }
}
