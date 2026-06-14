package io.didomi.sdk;

import io.didomi.iabtcf.decoder.v2.RestrictionType;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class cb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f65428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f65429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f65430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final RestrictionType f65431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private Set<String> f65432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private Set<Integer> f65433f;

    public cb(@NotNull String purposeId, int i10, boolean z10, @NotNull RestrictionType restrictionType, @Nullable Set<String> set, @Nullable Set<Integer> set2) {
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        Intrinsics.checkNotNullParameter(restrictionType, "restrictionType");
        this.f65428a = purposeId;
        this.f65429b = i10;
        this.f65430c = z10;
        this.f65431d = restrictionType;
        this.f65432e = set;
        this.f65433f = set2;
    }

    public final int a() {
        return this.f65429b;
    }

    @NotNull
    public final String b() {
        return this.f65428a;
    }

    @NotNull
    public final RestrictionType c() {
        return this.f65431d;
    }

    public final boolean d() {
        return this.f65430c;
    }

    @Nullable
    public final Set<Integer> e() {
        return this.f65433f;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cb)) {
            return false;
        }
        cb cbVar = (cb) obj;
        return Intrinsics.areEqual(this.f65428a, cbVar.f65428a) && this.f65429b == cbVar.f65429b && this.f65430c == cbVar.f65430c && this.f65431d == cbVar.f65431d && Intrinsics.areEqual(this.f65432e, cbVar.f65432e) && Intrinsics.areEqual(this.f65433f, cbVar.f65433f);
    }

    @Nullable
    public final Set<String> f() {
        return this.f65432e;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f65428a.hashCode() * 31) + Integer.hashCode(this.f65429b)) * 31) + Boolean.hashCode(this.f65430c)) * 31) + this.f65431d.hashCode()) * 31;
        Set<String> set = this.f65432e;
        int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
        Set<Integer> set2 = this.f65433f;
        return iHashCode2 + (set2 != null ? set2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PublisherRestriction(purposeId=" + this.f65428a + ", purposeIabId=" + this.f65429b + ", specialFeature=" + this.f65430c + ", restrictionType=" + this.f65431d + ", vendorIds=" + this.f65432e + ", tcStringVendorIds=" + this.f65433f + ")";
    }

    public final void a(@Nullable Set<Integer> set) {
        this.f65433f = set;
    }

    public final void b(@Nullable Set<String> set) {
        this.f65432e = set;
    }

    public /* synthetic */ cb(String str, int i10, boolean z10, RestrictionType restrictionType, Set set, Set set2, int i11, kotlin.jvm.internal.l lVar) {
        this(str, i10, z10, restrictionType, (i11 & 16) != 0 ? null : set, (i11 & 32) != 0 ? null : set2);
    }
}
