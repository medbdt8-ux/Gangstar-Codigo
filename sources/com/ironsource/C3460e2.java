package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.e2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3460e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final AbstractC3747v0 f36991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Map<String, Object> f36992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final List<String> f36993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final StringBuilder f36994d;

    public C3460e2(@NotNull AbstractC3747v0 adUnitData) {
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        this.f36991a = adUnitData;
        this.f36992b = new HashMap();
        this.f36993c = new ArrayList();
        this.f36994d = new StringBuilder();
    }

    @NotNull
    public final Map<String, Object> a() {
        return this.f36992b;
    }

    @NotNull
    public final List<String> b() {
        return this.f36993c;
    }

    @NotNull
    public final StringBuilder c() {
        return this.f36994d;
    }

    public final boolean d() {
        return (this.f36992b.isEmpty() && this.f36993c.isEmpty()) ? false : true;
    }

    public final void a(@NotNull NetworkSettings providerSettings) {
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        List<String> list = this.f36993c;
        String providerInstanceName = providerSettings.getProviderInstanceName();
        Intrinsics.checkNotNullExpressionValue(providerInstanceName, "providerSettings.providerInstanceName");
        list.add(providerInstanceName);
        StringBuilder sb2 = this.f36994d;
        sb2.append(providerSettings.getInstanceType(this.f36991a.b().a()));
        sb2.append(providerSettings.getProviderInstanceName());
        sb2.append(",");
    }

    public final void a(@NotNull NetworkSettings providerSettings, @NotNull Map<String, ? extends Object> biddingData) {
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        Intrinsics.checkNotNullParameter(biddingData, "biddingData");
        String providerInstanceName = providerSettings.getProviderInstanceName();
        Intrinsics.checkNotNullExpressionValue(providerInstanceName, "providerSettings.providerInstanceName");
        a(providerInstanceName, providerSettings.getInstanceType(this.f36991a.b().a()), biddingData);
    }

    public final void a(@NotNull A3 biddingResponse) {
        Intrinsics.checkNotNullParameter(biddingResponse, "biddingResponse");
        String strC = biddingResponse.c();
        Intrinsics.checkNotNullExpressionValue(strC, "biddingResponse.instanceName");
        int iD = biddingResponse.d();
        Map<String, Object> mapA = biddingResponse.a();
        Intrinsics.checkNotNullExpressionValue(mapA, "biddingResponse.biddingData");
        a(strC, iD, mapA);
    }

    private final void a(String str, int i10, Map<String, ? extends Object> map) {
        this.f36992b.put(str, map);
        StringBuilder sb2 = this.f36994d;
        sb2.append(i10);
        sb2.append(str);
        sb2.append(",");
    }
}
