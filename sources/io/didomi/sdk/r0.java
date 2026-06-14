package io.didomi.sdk;

import io.didomi.sdk.consent.model.ConsentToken;
import io.didomi.sdk.models.InternalVendor;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final ConsentToken f67438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f67439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final n f67440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final d8 f67441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final List<cb> f67442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final Set<InternalVendor> f67443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final Set<InternalVendor> f67444g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final String f67445h;

    public r0(@NotNull ConsentToken consentToken, @Nullable String str, @NotNull n appConfiguration, @NotNull d8 vendorList, @NotNull List<cb> publisherRestrictions, @NotNull Set<InternalVendor> vendorsWithSpecialPurposesAndNoLI, @NotNull Set<InternalVendor> disclosedVendors, @NotNull String languageCode) {
        Intrinsics.checkNotNullParameter(consentToken, "consentToken");
        Intrinsics.checkNotNullParameter(appConfiguration, "appConfiguration");
        Intrinsics.checkNotNullParameter(vendorList, "vendorList");
        Intrinsics.checkNotNullParameter(publisherRestrictions, "publisherRestrictions");
        Intrinsics.checkNotNullParameter(vendorsWithSpecialPurposesAndNoLI, "vendorsWithSpecialPurposesAndNoLI");
        Intrinsics.checkNotNullParameter(disclosedVendors, "disclosedVendors");
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        this.f67438a = consentToken;
        this.f67439b = str;
        this.f67440c = appConfiguration;
        this.f67441d = vendorList;
        this.f67442e = publisherRestrictions;
        this.f67443f = vendorsWithSpecialPurposesAndNoLI;
        this.f67444g = disclosedVendors;
        this.f67445h = languageCode;
    }

    @NotNull
    public final n a() {
        return this.f67440c;
    }

    @NotNull
    public final ConsentToken b() {
        return this.f67438a;
    }

    @NotNull
    public final Set<InternalVendor> c() {
        return this.f67444g;
    }

    @NotNull
    public final String d() {
        return this.f67445h;
    }

    @NotNull
    public final List<cb> e() {
        return this.f67442e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return Intrinsics.areEqual(this.f67438a, r0Var.f67438a) && Intrinsics.areEqual(this.f67439b, r0Var.f67439b) && Intrinsics.areEqual(this.f67440c, r0Var.f67440c) && Intrinsics.areEqual(this.f67441d, r0Var.f67441d) && Intrinsics.areEqual(this.f67442e, r0Var.f67442e) && Intrinsics.areEqual(this.f67443f, r0Var.f67443f) && Intrinsics.areEqual(this.f67444g, r0Var.f67444g) && Intrinsics.areEqual(this.f67445h, r0Var.f67445h);
    }

    @Nullable
    public final String f() {
        return this.f67439b;
    }

    @NotNull
    public final d8 g() {
        return this.f67441d;
    }

    @NotNull
    public final Set<InternalVendor> h() {
        return this.f67443f;
    }

    public int hashCode() {
        int iHashCode = this.f67438a.hashCode() * 31;
        String str = this.f67439b;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f67440c.hashCode()) * 31) + this.f67441d.hashCode()) * 31) + this.f67442e.hashCode()) * 31) + this.f67443f.hashCode()) * 31) + this.f67444g.hashCode()) * 31) + this.f67445h.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConsentInformationParameters(consentToken=" + this.f67438a + ", tcfCs=" + this.f67439b + ", appConfiguration=" + this.f67440c + ", vendorList=" + this.f67441d + ", publisherRestrictions=" + this.f67442e + ", vendorsWithSpecialPurposesAndNoLI=" + this.f67443f + ", disclosedVendors=" + this.f67444g + ", languageCode=" + this.f67445h + ")";
    }
}
