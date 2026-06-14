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
public final class C9 extends AbstractC3747v0 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public static final a f34493z = new a(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    private final C3475f0 f34494t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f34495u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    private final C3730u0 f34496v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    private final E9 f34497w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    private final String f34498x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    private final String f34499y;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final C9 a(@NotNull C3475f0 adProperties, @Nullable Xa xa2, boolean z10) {
            List<C3759vc> listEmptyList;
            Ee eeD;
            Intrinsics.checkNotNullParameter(adProperties, "adProperties");
            AbstractC3747v0.a aVar = AbstractC3747v0.f39619r;
            S3 s3C = (xa2 == null || (eeD = xa2.d()) == null) ? null : eeD.c();
            E9 e9D = s3C != null ? s3C.d() : null;
            if (e9D == null) {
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
            return new C9(adProperties, z10, new C3730u0(strF, arrayList, c3603maB), e9D);
        }

        private a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C9(@NotNull C3475f0 adProperties, boolean z10, @NotNull C3730u0 adUnitCommonData, @NotNull E9 configs) {
        Intrinsics.checkNotNullParameter(adProperties, "adProperties");
        Intrinsics.checkNotNullParameter(adUnitCommonData, "adUnitCommonData");
        Intrinsics.checkNotNullParameter(configs, "configs");
        String strF = adUnitCommonData.f();
        List<NetworkSettings> listD = adUnitCommonData.d();
        C3603ma c3603maE = adUnitCommonData.e();
        C3631o2 c3631o2G = configs.g();
        Intrinsics.checkNotNullExpressionValue(c3631o2G, "configs.interstitialAuctionSettings");
        super(adProperties, z10, strF, listD, c3603maE, c3631o2G, configs.c(), configs.d(), configs.f(), configs.b(), -1, new N0(N0.a.MANUAL, configs.g().j(), configs.g().b(), -1L), configs.h(), configs.k(), configs.m(), configs.l(), false, 65536, null);
        this.f34494t = adProperties;
        this.f34495u = z10;
        this.f34496v = adUnitCommonData;
        this.f34497w = configs;
        this.f34498x = IronSourceConstants.INTERSTITIAL_EVENT_TYPE;
        this.f34499y = Ya.f36171c;
    }

    @NotNull
    public final C3730u0 A() {
        return this.f34496v;
    }

    @NotNull
    public final E9 B() {
        return this.f34497w;
    }

    @NotNull
    public final C9 a(@NotNull C3475f0 adProperties, boolean z10, @NotNull C3730u0 adUnitCommonData, @NotNull E9 configs) {
        Intrinsics.checkNotNullParameter(adProperties, "adProperties");
        Intrinsics.checkNotNullParameter(adUnitCommonData, "adUnitCommonData");
        Intrinsics.checkNotNullParameter(configs, "configs");
        return new C9(adProperties, z10, adUnitCommonData, configs);
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public C3475f0 b() {
        return this.f34494t;
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public String c() {
        return this.f34498x;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9)) {
            return false;
        }
        C9 c92 = (C9) obj;
        return Intrinsics.areEqual(this.f34494t, c92.f34494t) && this.f34495u == c92.f34495u && Intrinsics.areEqual(this.f34496v, c92.f34496v) && Intrinsics.areEqual(this.f34497w, c92.f34497w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = this.f34494t.hashCode() * 31;
        boolean z10 = this.f34495u;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        return ((((iHashCode + r12) * 31) + this.f34496v.hashCode()) * 31) + this.f34497w.hashCode();
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public String j() {
        return this.f34499y;
    }

    @NotNull
    public String toString() {
        return "InterstitialAdUnitData(adProperties=" + this.f34494t + ", isPublisherLoad=" + this.f34495u + ", adUnitCommonData=" + this.f34496v + ", configs=" + this.f34497w + ")";
    }

    @Override // com.ironsource.AbstractC3747v0
    public boolean u() {
        return this.f34495u;
    }

    @NotNull
    public final C3475f0 w() {
        return this.f34494t;
    }

    public final boolean x() {
        return this.f34495u;
    }

    @NotNull
    public final C3730u0 y() {
        return this.f34496v;
    }

    @NotNull
    public final E9 z() {
        return this.f34497w;
    }

    public static /* synthetic */ C9 a(C9 c92, C3475f0 c3475f0, boolean z10, C3730u0 c3730u0, E9 e92, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c3475f0 = c92.f34494t;
        }
        if ((i10 & 2) != 0) {
            z10 = c92.f34495u;
        }
        if ((i10 & 4) != 0) {
            c3730u0 = c92.f34496v;
        }
        if ((i10 & 8) != 0) {
            e92 = c92.f34497w;
        }
        return c92.a(c3475f0, z10, c3730u0, e92);
    }

    @Override // com.ironsource.AbstractC3747v0
    @NotNull
    public JSONObject b(@NotNull NetworkSettings providerSettings) {
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        JSONObject interstitialSettings = providerSettings.getInterstitialSettings();
        Intrinsics.checkNotNullExpressionValue(interstitialSettings, "providerSettings.interstitialSettings");
        return interstitialSettings;
    }
}
