package com.ironsource;

import com.ironsource.C3646p0;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final AbstractC3747v0 f34111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final NetworkSettings f34112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final C3544j2 f34113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final C3408b1 f34114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final C3595m2 f34115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f34116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final H f34117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final IronSource.a f34118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final JSONObject f34119i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final String f34120j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f34121k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final String f34122l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private final C3595m2 f34123m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final String f34124n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final String f34125o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f34126p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private final AdData f34127q;

    public A(@NotNull AbstractC3747v0 adUnitData, @NotNull NetworkSettings providerSettings, @NotNull C3544j2 auctionData, @NotNull C3408b1 adapterConfig, @NotNull C3595m2 auctionResponseItem, int i10) {
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        Intrinsics.checkNotNullParameter(auctionData, "auctionData");
        Intrinsics.checkNotNullParameter(adapterConfig, "adapterConfig");
        Intrinsics.checkNotNullParameter(auctionResponseItem, "auctionResponseItem");
        this.f34111a = adUnitData;
        this.f34112b = providerSettings;
        this.f34113c = auctionData;
        this.f34114d = adapterConfig;
        this.f34115e = auctionResponseItem;
        this.f34116f = i10;
        this.f34117g = new H(C3646p0.a.DidntAttemptToLoad);
        IronSource.a aVarA = adUnitData.b().a();
        this.f34118h = aVarA;
        this.f34119i = auctionData.h();
        this.f34120j = auctionData.g();
        this.f34121k = auctionData.i();
        this.f34122l = auctionData.f();
        this.f34123m = auctionData.j();
        String strF = adapterConfig.f();
        Intrinsics.checkNotNullExpressionValue(strF, "adapterConfig.providerName");
        this.f34124n = strF;
        kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
        String str = String.format("%s %s", Arrays.copyOf(new Object[]{strF, Integer.valueOf(hashCode())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        this.f34125o = str;
        this.f34126p = adapterConfig.d();
        String strK = auctionResponseItem.k();
        Map<String, Object> mapA = C3536ia.a(auctionResponseItem.a());
        Intrinsics.checkNotNullExpressionValue(mapA, "jsonObjectToMap(auctionResponseItem.adData)");
        mapA.put("adUnit", aVarA);
        HashMap map = new HashMap();
        Map<String, Object> mapA2 = C3536ia.a(adapterConfig.c());
        Intrinsics.checkNotNullExpressionValue(mapA2, "jsonObjectToMap(adapterConfig.adUnitSettings)");
        map.putAll(mapA2);
        mapA.put("userId", adUnitData.r());
        mapA.put("adUnitId", adUnitData.b().c());
        mapA.put("isMultipleAdUnits", Boolean.TRUE);
        this.f34127q = new AdData(strK, map, mapA);
    }

    @NotNull
    public final AbstractC3747v0 a() {
        return this.f34111a;
    }

    @NotNull
    public final NetworkSettings b() {
        return this.f34112b;
    }

    @NotNull
    public final C3544j2 c() {
        return this.f34113c;
    }

    @NotNull
    public final C3408b1 d() {
        return this.f34114d;
    }

    @NotNull
    public final C3595m2 e() {
        return this.f34115e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a10 = (A) obj;
        return Intrinsics.areEqual(this.f34111a, a10.f34111a) && Intrinsics.areEqual(this.f34112b, a10.f34112b) && Intrinsics.areEqual(this.f34113c, a10.f34113c) && Intrinsics.areEqual(this.f34114d, a10.f34114d) && Intrinsics.areEqual(this.f34115e, a10.f34115e) && this.f34116f == a10.f34116f;
    }

    public final int f() {
        return this.f34116f;
    }

    @NotNull
    public final AdData g() {
        return this.f34127q;
    }

    @NotNull
    public final IronSource.a h() {
        return this.f34118h;
    }

    public int hashCode() {
        return (((((((((this.f34111a.hashCode() * 31) + this.f34112b.hashCode()) * 31) + this.f34113c.hashCode()) * 31) + this.f34114d.hashCode()) * 31) + this.f34115e.hashCode()) * 31) + Integer.hashCode(this.f34116f);
    }

    @NotNull
    public final AbstractC3747v0 i() {
        return this.f34111a;
    }

    @NotNull
    public final C3408b1 j() {
        return this.f34114d;
    }

    @NotNull
    public final C3544j2 k() {
        return this.f34113c;
    }

    @NotNull
    public final String l() {
        return this.f34122l;
    }

    @NotNull
    public final String m() {
        return this.f34120j;
    }

    @NotNull
    public final C3595m2 n() {
        return this.f34115e;
    }

    public final int o() {
        return this.f34121k;
    }

    @Nullable
    public final C3595m2 p() {
        return this.f34123m;
    }

    @Nullable
    public final JSONObject q() {
        return this.f34119i;
    }

    @NotNull
    public final String r() {
        return this.f34124n;
    }

    public final int s() {
        return this.f34126p;
    }

    @NotNull
    public final H t() {
        return this.f34117g;
    }

    @NotNull
    public String toString() {
        return "AdInstanceData(adUnitData=" + this.f34111a + ", providerSettings=" + this.f34112b + ", auctionData=" + this.f34113c + ", adapterConfig=" + this.f34114d + ", auctionResponseItem=" + this.f34115e + ", sessionDepth=" + this.f34116f + ")";
    }

    @NotNull
    public final NetworkSettings u() {
        return this.f34112b;
    }

    public final int v() {
        return this.f34116f;
    }

    @NotNull
    public final String w() {
        return this.f34125o;
    }

    @NotNull
    public final A a(@NotNull AbstractC3747v0 adUnitData, @NotNull NetworkSettings providerSettings, @NotNull C3544j2 auctionData, @NotNull C3408b1 adapterConfig, @NotNull C3595m2 auctionResponseItem, int i10) {
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        Intrinsics.checkNotNullParameter(auctionData, "auctionData");
        Intrinsics.checkNotNullParameter(adapterConfig, "adapterConfig");
        Intrinsics.checkNotNullParameter(auctionResponseItem, "auctionResponseItem");
        return new A(adUnitData, providerSettings, auctionData, adapterConfig, auctionResponseItem, i10);
    }

    public static /* synthetic */ A a(A a10, AbstractC3747v0 abstractC3747v0, NetworkSettings networkSettings, C3544j2 c3544j2, C3408b1 c3408b1, C3595m2 c3595m2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            abstractC3747v0 = a10.f34111a;
        }
        if ((i11 & 2) != 0) {
            networkSettings = a10.f34112b;
        }
        NetworkSettings networkSettings2 = networkSettings;
        if ((i11 & 4) != 0) {
            c3544j2 = a10.f34113c;
        }
        C3544j2 c3544j22 = c3544j2;
        if ((i11 & 8) != 0) {
            c3408b1 = a10.f34114d;
        }
        C3408b1 c3408b12 = c3408b1;
        if ((i11 & 16) != 0) {
            c3595m2 = a10.f34115e;
        }
        C3595m2 c3595m22 = c3595m2;
        if ((i11 & 32) != 0) {
            i10 = a10.f34116f;
        }
        return a10.a(abstractC3747v0, networkSettings2, c3544j22, c3408b12, c3595m22, i10);
    }

    public final void a(@NotNull C3646p0.a performance) {
        Intrinsics.checkNotNullParameter(performance, "performance");
        this.f34117g.b(performance);
    }
}
