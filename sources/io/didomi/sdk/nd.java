package io.didomi.sdk;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class nd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Set<String> f66905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Set<String> f66906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Set<String> f66907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final Set<String> f66908d;

    public nd() {
        this(null, null, null, null, 15, null);
    }

    @NotNull
    public final Set<String> a() {
        return this.f66905a;
    }

    @NotNull
    public final Set<String> b() {
        return this.f66907c;
    }

    @NotNull
    public final Set<String> c() {
        return this.f66906b;
    }

    @NotNull
    public final Set<String> d() {
        return this.f66908d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd)) {
            return false;
        }
        nd ndVar = (nd) obj;
        return Intrinsics.areEqual(this.f66905a, ndVar.f66905a) && Intrinsics.areEqual(this.f66906b, ndVar.f66906b) && Intrinsics.areEqual(this.f66907c, ndVar.f66907c) && Intrinsics.areEqual(this.f66908d, ndVar.f66908d);
    }

    public int hashCode() {
        return (((((this.f66905a.hashCode() * 31) + this.f66906b.hashCode()) * 31) + this.f66907c.hashCode()) * 31) + this.f66908d.hashCode();
    }

    @NotNull
    public String toString() {
        return "RequiredIds(consentPurposes=" + this.f66905a + ", legIntPurposes=" + this.f66906b + ", consentVendors=" + this.f66907c + ", legIntVendors=" + this.f66908d + ")";
    }

    public nd(@NotNull Set<String> consentPurposes, @NotNull Set<String> legIntPurposes, @NotNull Set<String> consentVendors, @NotNull Set<String> legIntVendors) {
        Intrinsics.checkNotNullParameter(consentPurposes, "consentPurposes");
        Intrinsics.checkNotNullParameter(legIntPurposes, "legIntPurposes");
        Intrinsics.checkNotNullParameter(consentVendors, "consentVendors");
        Intrinsics.checkNotNullParameter(legIntVendors, "legIntVendors");
        this.f66905a = consentPurposes;
        this.f66906b = legIntPurposes;
        this.f66907c = consentVendors;
        this.f66908d = legIntVendors;
    }

    public /* synthetic */ nd(Set set, Set set2, Set set3, Set set4, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? kotlin.collections.s0.emptySet() : set, (i10 & 2) != 0 ? kotlin.collections.s0.emptySet() : set2, (i10 & 4) != 0 ? kotlin.collections.s0.emptySet() : set3, (i10 & 8) != 0 ? kotlin.collections.s0.emptySet() : set4);
    }
}
