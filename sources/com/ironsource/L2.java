package com.ironsource;

import com.ironsource.AbstractC3747v0;
import com.ironsource.N0;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class L2 extends AbstractC3747v0 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public static final a f35237z = new a(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    private final I2 f35238t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f35239u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    private final C3730u0 f35240v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    private final T2 f35241w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    private final String f35242x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    private final String f35243y;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final L2 a(@NotNull I2 adProperties, @Nullable Xa xa2, boolean z10) {
            List<C3759vc> listEmptyList;
            Ee eeD;
            Intrinsics.checkNotNullParameter(adProperties, "adProperties");
            AbstractC3747v0.a aVar = AbstractC3747v0.f39619r;
            S3 s3C = (xa2 == null || (eeD = xa2.d()) == null) ? null : eeD.c();
            T2 t2C = s3C != null ? s3C.c() : null;
            if (t2C == null) {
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
            return new L2(adProperties, z10, new C3730u0(strF, arrayList, c3603maB), t2C);
        }

        private a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public L2(@NotNull I2 adProperties, boolean z10, @NotNull C3730u0 adUnitCommonData, @NotNull T2 configs) {
        Intrinsics.checkNotNullParameter(adProperties, "adProperties");
        Intrinsics.checkNotNullParameter(adUnitCommonData, "adUnitCommonData");
        Intrinsics.checkNotNullParameter(configs, "configs");
        String strF = adUnitCommonData.f();
        List<NetworkSettings> listD = adUnitCommonData.d();
        C3603ma c3603maE = adUnitCommonData.e();
        C3631o2 c3631o2D = configs.d();
        Intrinsics.checkNotNullExpressionValue(c3631o2D, "configs.bannerAuctionSettings");
        super(adProperties, z10, strF, listD, c3603maE, c3631o2D, configs.a(), (int) (configs.b() / ((long) 1000)), configs.c(), configs.f(), -1, new N0(N0.a.MANUAL_WITH_AUTOMATIC_RELOAD, configs.d().j(), configs.d().b(), 1000 * ((long) configs.h())), configs.e(), configs.l(), configs.n(), configs.m(), false, 65536, null);
        this.f35238t = adProperties;
        this.f35239u = z10;
        this.f35240v = adUnitCommonData;
        this.f35241w = configs;
        this.f35242x = "BN";
        this.f35243y = Ya.f36172d;
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public I2 b() {
        return this.f35238t;
    }

    @NotNull
    public final C3730u0 B() {
        return this.f35240v;
    }

    @NotNull
    public final T2 C() {
        return this.f35241w;
    }

    @NotNull
    public final L2 a(@NotNull I2 adProperties, boolean z10, @NotNull C3730u0 adUnitCommonData, @NotNull T2 configs) {
        Intrinsics.checkNotNullParameter(adProperties, "adProperties");
        Intrinsics.checkNotNullParameter(adUnitCommonData, "adUnitCommonData");
        Intrinsics.checkNotNullParameter(configs, "configs");
        return new L2(adProperties, z10, adUnitCommonData, configs);
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public String c() {
        return this.f35242x;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L2)) {
            return false;
        }
        L2 l22 = (L2) obj;
        return Intrinsics.areEqual(this.f35238t, l22.f35238t) && this.f35239u == l22.f35239u && Intrinsics.areEqual(this.f35240v, l22.f35240v) && Intrinsics.areEqual(this.f35241w, l22.f35241w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = this.f35238t.hashCode() * 31;
        boolean z10 = this.f35239u;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        return ((((iHashCode + r12) * 31) + this.f35240v.hashCode()) * 31) + this.f35241w.hashCode();
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public String j() {
        return this.f35243y;
    }

    @NotNull
    public String toString() {
        return "BannerAdUnitData(adProperties=" + this.f35238t + ", isPublisherLoad=" + this.f35239u + ", adUnitCommonData=" + this.f35240v + ", configs=" + this.f35241w + ")";
    }

    @Override // com.ironsource.AbstractC3747v0
    public boolean u() {
        return this.f35239u;
    }

    @NotNull
    public final I2 w() {
        return this.f35238t;
    }

    public final boolean x() {
        return this.f35239u;
    }

    @NotNull
    public final C3730u0 y() {
        return this.f35240v;
    }

    @NotNull
    public final T2 z() {
        return this.f35241w;
    }

    public static /* synthetic */ L2 a(L2 l22, I2 i22, boolean z10, C3730u0 c3730u0, T2 t22, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i22 = l22.f35238t;
        }
        if ((i10 & 2) != 0) {
            z10 = l22.f35239u;
        }
        if ((i10 & 4) != 0) {
            c3730u0 = l22.f35240v;
        }
        if ((i10 & 8) != 0) {
            t22 = l22.f35241w;
        }
        return l22.a(i22, z10, c3730u0, t22);
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public JSONObject b(@NotNull NetworkSettings providerSettings) {
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        JSONObject bannerSettings = providerSettings.getBannerSettings();
        Intrinsics.checkNotNullExpressionValue(bannerSettings, "providerSettings.bannerSettings");
        return bannerSettings;
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public AdData a(@NotNull NetworkSettings providerSettings) {
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        AdData adDataCreateAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(b(providerSettings), b().a(), r(), new com.ironsource.mediationsdk.q(ContextProvider.getInstance().getApplicationContext(), new C3559k0().b(b().h())));
        Intrinsics.checkNotNullExpressionValue(adDataCreateAdDataForNetworkAdapter, "createAdDataForNetworkAd…ze(adProperties.adSize)))");
        return adDataCreateAdDataForNetworkAdapter;
    }
}
