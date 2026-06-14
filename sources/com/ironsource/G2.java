package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class G2 extends U {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final String f34961s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private final List<NetworkSettings> f34962t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    private final T2 f34963u;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public G2(@Nullable String str, @Nullable List<? extends NetworkSettings> list, @NotNull T2 configs) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        IronSource.a aVar = IronSource.a.BANNER;
        C3631o2 c3631o2D = configs.d();
        Intrinsics.checkNotNullExpressionValue(c3631o2D, "configs.bannerAuctionSettings");
        super(aVar, str, list, c3631o2D, configs.a(), (int) (configs.b() / ((long) 1000)), configs.c(), configs.f(), -1, H2.b(configs), new H0(configs.j()), configs.e(), configs.l(), configs.n(), configs.m(), false, 32768, null);
        this.f34961s = str;
        this.f34962t = list;
        this.f34963u = configs;
    }

    @NotNull
    public final G2 a(@Nullable String str, @Nullable List<? extends NetworkSettings> list, @NotNull T2 configs) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        return new G2(str, list, configs);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G2)) {
            return false;
        }
        G2 g22 = (G2) obj;
        return Intrinsics.areEqual(this.f34961s, g22.f34961s) && Intrinsics.areEqual(this.f34962t, g22.f34962t) && Intrinsics.areEqual(this.f34963u, g22.f34963u);
    }

    public int hashCode() {
        String str = this.f34961s;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<NetworkSettings> list = this.f34962t;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.f34963u.hashCode();
    }

    @Override // com.ironsource.U
    @Nullable
    public List<NetworkSettings> j() {
        return this.f34962t;
    }

    @Override // com.ironsource.U
    @Nullable
    public String o() {
        return this.f34961s;
    }

    @Nullable
    public final String s() {
        return this.f34961s;
    }

    @Nullable
    public final List<NetworkSettings> t() {
        return this.f34962t;
    }

    @NotNull
    public String toString() {
        return "BannerAdManagerData(userId=" + this.f34961s + ", providerList=" + this.f34962t + ", configs=" + this.f34963u + ")";
    }

    @NotNull
    public final T2 u() {
        return this.f34963u;
    }

    @NotNull
    public final T2 v() {
        return this.f34963u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ G2 a(G2 g22, String str, List list, T2 t22, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = g22.f34961s;
        }
        if ((i10 & 2) != 0) {
            list = g22.f34962t;
        }
        if ((i10 & 4) != 0) {
            t22 = g22.f34963u;
        }
        return g22.a(str, list, t22);
    }
}
