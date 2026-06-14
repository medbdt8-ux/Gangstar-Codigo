package io.didomi.sdk;

import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ol {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Set<InternalPurpose> f67149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Set<InternalPurpose> f67150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Set<InternalPurpose> f67151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final Set<InternalPurpose> f67152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final Set<InternalVendor> f67153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final Set<InternalVendor> f67154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final Set<InternalVendor> f67155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final Set<InternalVendor> f67156h;

    public ol(@NotNull Set<InternalPurpose> enabledConsentPurposes, @NotNull Set<InternalPurpose> disabledConsentPurposes, @NotNull Set<InternalPurpose> enabledLIPurposes, @NotNull Set<InternalPurpose> disabledLIPurposes, @NotNull Set<InternalVendor> enabledConsentVendors, @NotNull Set<InternalVendor> disabledConsentVendors, @NotNull Set<InternalVendor> enabledLIVendors, @NotNull Set<InternalVendor> disabledLIVendors) {
        Intrinsics.checkNotNullParameter(enabledConsentPurposes, "enabledConsentPurposes");
        Intrinsics.checkNotNullParameter(disabledConsentPurposes, "disabledConsentPurposes");
        Intrinsics.checkNotNullParameter(enabledLIPurposes, "enabledLIPurposes");
        Intrinsics.checkNotNullParameter(disabledLIPurposes, "disabledLIPurposes");
        Intrinsics.checkNotNullParameter(enabledConsentVendors, "enabledConsentVendors");
        Intrinsics.checkNotNullParameter(disabledConsentVendors, "disabledConsentVendors");
        Intrinsics.checkNotNullParameter(enabledLIVendors, "enabledLIVendors");
        Intrinsics.checkNotNullParameter(disabledLIVendors, "disabledLIVendors");
        this.f67149a = enabledConsentPurposes;
        this.f67150b = disabledConsentPurposes;
        this.f67151c = enabledLIPurposes;
        this.f67152d = disabledLIPurposes;
        this.f67153e = enabledConsentVendors;
        this.f67154f = disabledConsentVendors;
        this.f67155g = enabledLIVendors;
        this.f67156h = disabledLIVendors;
    }

    @NotNull
    public final Set<InternalPurpose> a() {
        return this.f67150b;
    }

    @NotNull
    public final Set<InternalVendor> b() {
        return this.f67154f;
    }

    @NotNull
    public final Set<InternalPurpose> c() {
        return this.f67152d;
    }

    @NotNull
    public final Set<InternalVendor> d() {
        return this.f67156h;
    }

    @NotNull
    public final Set<InternalPurpose> e() {
        return this.f67149a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ol)) {
            return false;
        }
        ol olVar = (ol) obj;
        return Intrinsics.areEqual(this.f67149a, olVar.f67149a) && Intrinsics.areEqual(this.f67150b, olVar.f67150b) && Intrinsics.areEqual(this.f67151c, olVar.f67151c) && Intrinsics.areEqual(this.f67152d, olVar.f67152d) && Intrinsics.areEqual(this.f67153e, olVar.f67153e) && Intrinsics.areEqual(this.f67154f, olVar.f67154f) && Intrinsics.areEqual(this.f67155g, olVar.f67155g) && Intrinsics.areEqual(this.f67156h, olVar.f67156h);
    }

    @NotNull
    public final Set<InternalVendor> f() {
        return this.f67153e;
    }

    @NotNull
    public final Set<InternalPurpose> g() {
        return this.f67151c;
    }

    @NotNull
    public final Set<InternalVendor> h() {
        return this.f67155g;
    }

    public int hashCode() {
        return (((((((((((((this.f67149a.hashCode() * 31) + this.f67150b.hashCode()) * 31) + this.f67151c.hashCode()) * 31) + this.f67152d.hashCode()) * 31) + this.f67153e.hashCode()) * 31) + this.f67154f.hashCode()) * 31) + this.f67155g.hashCode()) * 31) + this.f67156h.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserStatusResponse(enabledConsentPurposes=" + this.f67149a + ", disabledConsentPurposes=" + this.f67150b + ", enabledLIPurposes=" + this.f67151c + ", disabledLIPurposes=" + this.f67152d + ", enabledConsentVendors=" + this.f67153e + ", disabledConsentVendors=" + this.f67154f + ", enabledLIVendors=" + this.f67155g + ", disabledLIVendors=" + this.f67156h + ")";
    }
}
