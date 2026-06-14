package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Md extends U {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final String f35340s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private final List<NetworkSettings> f35341t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    private final Rd f35342u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f35343v;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public Md(@Nullable String str, @Nullable List<? extends NetworkSettings> list, @NotNull Rd configs, boolean z10) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        IronSource.a aVar = IronSource.a.REWARDED_VIDEO;
        C3631o2 c3631o2K = configs.k();
        Intrinsics.checkNotNullExpressionValue(c3631o2K, "configs.rewardedVideoAuctionSettings");
        super(aVar, str, list, c3631o2K, configs.g(), configs.h(), configs.j(), configs.b(), configs.c(), Nd.b(configs, z10), new H0(-1L), configs.l(), configs.f(), configs.o(), configs.n(), false, 32768, null);
        this.f35340s = str;
        this.f35341t = list;
        this.f35342u = configs;
        this.f35343v = z10;
    }

    @NotNull
    public final Md a(@Nullable String str, @Nullable List<? extends NetworkSettings> list, @NotNull Rd configs, boolean z10) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        return new Md(str, list, configs, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Md)) {
            return false;
        }
        Md md2 = (Md) obj;
        return Intrinsics.areEqual(this.f35340s, md2.f35340s) && Intrinsics.areEqual(this.f35341t, md2.f35341t) && Intrinsics.areEqual(this.f35342u, md2.f35342u) && this.f35343v == md2.f35343v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public int hashCode() {
        String str = this.f35340s;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<NetworkSettings> list = this.f35341t;
        int iHashCode2 = (((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.f35342u.hashCode()) * 31;
        boolean z10 = this.f35343v;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        return iHashCode2 + r12;
    }

    @Override // com.ironsource.U
    @Nullable
    public List<NetworkSettings> j() {
        return this.f35341t;
    }

    @Override // com.ironsource.U
    @Nullable
    public String o() {
        return this.f35340s;
    }

    @Nullable
    public final String s() {
        return this.f35340s;
    }

    @Nullable
    public final List<NetworkSettings> t() {
        return this.f35341t;
    }

    @NotNull
    public String toString() {
        return "RewardedVideoAdDataManager(userId=" + this.f35340s + ", providerList=" + this.f35341t + ", configs=" + this.f35342u + ", isManual=" + this.f35343v + ")";
    }

    @NotNull
    public final Rd u() {
        return this.f35342u;
    }

    public final boolean v() {
        return this.f35343v;
    }

    @NotNull
    public final Rd w() {
        return this.f35342u;
    }

    public final boolean x() {
        return this.f35343v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Md a(Md md2, String str, List list, Rd rd2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = md2.f35340s;
        }
        if ((i10 & 2) != 0) {
            list = md2.f35341t;
        }
        if ((i10 & 4) != 0) {
            rd2 = md2.f35342u;
        }
        if ((i10 & 8) != 0) {
            z10 = md2.f35343v;
        }
        return md2.a(str, list, rd2, z10);
    }
}
