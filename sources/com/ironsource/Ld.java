package com.ironsource;

import com.ironsource.AbstractC3747v0;
import com.ironsource.N0;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class Ld extends AbstractC3747v0 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public static final a f35300z = new a(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    private final C3475f0 f35301t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f35302u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    private final C3730u0 f35303v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    private final Rd f35304w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    private final String f35305x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    private final String f35306y;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final Ld a(@NotNull C3475f0 adProperties, @Nullable Xa xa2, boolean z10) {
            List<C3759vc> listEmptyList;
            Ee eeD;
            Intrinsics.checkNotNullParameter(adProperties, "adProperties");
            AbstractC3747v0.a aVar = AbstractC3747v0.f39619r;
            S3 s3C = (xa2 == null || (eeD = xa2.d()) == null) ? null : eeD.c();
            Rd rdF = s3C != null ? s3C.f() : null;
            if (rdF == null) {
                throw new IllegalStateException("Error getting " + adProperties.a() + " configurations");
            }
            if (xa2 == null || (listEmptyList = xa2.d(adProperties.e(), adProperties.c())) == null) {
                listEmptyList = kotlin.collections.b0.emptyList();
            }
            String strF = IronSourceUtils.f();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listEmptyList, 10));
            Iterator<T> it = listEmptyList.iterator();
            while (it.hasNext()) {
                arrayList.add(((C3759vc) it.next()).f());
            }
            C3603ma c3603maB = C3603ma.b();
            Intrinsics.checkNotNullExpressionValue(c3603maB, "getInstance()");
            return new Ld(adProperties, z10, new C3730u0(strF, arrayList, c3603maB), rdF);
        }

        private a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Ld(@NotNull C3475f0 adProperties, boolean z10, @NotNull C3730u0 adUnitCommonData, @NotNull Rd configs) {
        Intrinsics.checkNotNullParameter(adProperties, "adProperties");
        Intrinsics.checkNotNullParameter(adUnitCommonData, "adUnitCommonData");
        Intrinsics.checkNotNullParameter(configs, "configs");
        String strF = adUnitCommonData.f();
        List<NetworkSettings> listD = adUnitCommonData.d();
        C3603ma c3603maE = adUnitCommonData.e();
        C3631o2 c3631o2K = configs.k();
        Intrinsics.checkNotNullExpressionValue(c3631o2K, "configs.rewardedVideoAuctionSettings");
        super(adProperties, z10, strF, listD, c3603maE, c3631o2K, configs.g(), configs.h(), configs.j(), configs.b(), configs.c(), new N0(N0.a.MANUAL, configs.k().j(), configs.k().b(), -1L), configs.l(), configs.f(), configs.o(), configs.n(), false, 65536, null);
        this.f35301t = adProperties;
        this.f35302u = z10;
        this.f35303v = adUnitCommonData;
        this.f35304w = configs;
        this.f35305x = IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE;
        this.f35306y = Ya.f36170b;
    }

    @NotNull
    public final C3730u0 A() {
        return this.f35303v;
    }

    @NotNull
    public final Rd B() {
        return this.f35304w;
    }

    @NotNull
    public final Ld a(@NotNull C3475f0 adProperties, boolean z10, @NotNull C3730u0 adUnitCommonData, @NotNull Rd configs) {
        Intrinsics.checkNotNullParameter(adProperties, "adProperties");
        Intrinsics.checkNotNullParameter(adUnitCommonData, "adUnitCommonData");
        Intrinsics.checkNotNullParameter(configs, "configs");
        return new Ld(adProperties, z10, adUnitCommonData, configs);
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public C3475f0 b() {
        return this.f35301t;
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public String c() {
        return this.f35305x;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ld)) {
            return false;
        }
        Ld ld2 = (Ld) obj;
        return Intrinsics.areEqual(this.f35301t, ld2.f35301t) && this.f35302u == ld2.f35302u && Intrinsics.areEqual(this.f35303v, ld2.f35303v) && Intrinsics.areEqual(this.f35304w, ld2.f35304w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = this.f35301t.hashCode() * 31;
        boolean z10 = this.f35302u;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        return ((((iHashCode + r12) * 31) + this.f35303v.hashCode()) * 31) + this.f35304w.hashCode();
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public String j() {
        return this.f35306y;
    }

    @NotNull
    public String toString() {
        return "RewardedAdUnitData(adProperties=" + this.f35301t + ", isPublisherLoad=" + this.f35302u + ", adUnitCommonData=" + this.f35303v + ", configs=" + this.f35304w + ")";
    }

    @Override // com.ironsource.AbstractC3747v0
    public boolean u() {
        return this.f35302u;
    }

    @NotNull
    public final C3475f0 w() {
        return this.f35301t;
    }

    public final boolean x() {
        return this.f35302u;
    }

    @NotNull
    public final C3730u0 y() {
        return this.f35303v;
    }

    @NotNull
    public final Rd z() {
        return this.f35304w;
    }

    public static /* synthetic */ Ld a(Ld ld2, C3475f0 c3475f0, boolean z10, C3730u0 c3730u0, Rd rd2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c3475f0 = ld2.f35301t;
        }
        if ((i10 & 2) != 0) {
            z10 = ld2.f35302u;
        }
        if ((i10 & 4) != 0) {
            c3730u0 = ld2.f35303v;
        }
        if ((i10 & 8) != 0) {
            rd2 = ld2.f35304w;
        }
        return ld2.a(c3475f0, z10, c3730u0, rd2);
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public JSONObject b(@NotNull NetworkSettings providerSettings) {
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        JSONObject rewardedVideoSettings = providerSettings.getRewardedVideoSettings();
        Intrinsics.checkNotNullExpressionValue(rewardedVideoSettings, "providerSettings.rewardedVideoSettings");
        return rewardedVideoSettings;
    }
}
