package com.ironsource;

import com.ironsource.D0;
import com.ironsource.M8;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class V0 extends C3612n0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final C3612n0 f35870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final R0 f35871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private InterfaceC3494g2 f35872i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V0(@NotNull C3612n0 adTools, @NotNull AbstractC3747v0 adUnitData, @NotNull D0.b level) {
        super(adTools, level);
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        Intrinsics.checkNotNullParameter(level, "level");
        this.f35870g = adTools;
        R0 r0A = C3627nf.a(adUnitData, adUnitData.e().c());
        Intrinsics.checkNotNullExpressionValue(r0A, "getAdUnitPerformance(\n  …auctionSavedHistoryLimit)");
        this.f35871h = r0A;
    }

    public final void a(@Nullable InterfaceC3494g2 interfaceC3494g2) {
        this.f35872i = interfaceC3494g2;
    }

    public final void c(@NotNull AbstractRunnableC3403ae task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C3644of.a(C3644of.f38593a, task, 0L, 2, null);
    }

    @NotNull
    public final String e(@NotNull String serverData) {
        Intrinsics.checkNotNullParameter(serverData, "serverData");
        String strC = com.ironsource.mediationsdk.d.b().c(serverData);
        Intrinsics.checkNotNullExpressionValue(strC, "getInstance().getDynamic…romServerData(serverData)");
        return strC;
    }

    @NotNull
    public final R0 h() {
        return this.f35871h;
    }

    @Nullable
    public final InterfaceC3494g2 i() {
        return this.f35872i;
    }

    @Nullable
    public final String j() {
        return com.ironsource.mediationsdk.r.m().l();
    }

    @Nullable
    public final C3417ba k() {
        return C3627nf.a();
    }

    @NotNull
    public final M8.a l() {
        return Ib.f35102s.a().h();
    }

    @Nullable
    public final BaseAdAdapter<?, ?> a(@NotNull A instanceData) {
        Intrinsics.checkNotNullParameter(instanceData, "instanceData");
        return com.ironsource.mediationsdk.c.b().a(instanceData.u(), instanceData.h(), instanceData.i().b().b());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V0(@NotNull V0 adUnitTools, @NotNull D0.b level) {
        super(adUnitTools, level);
        Intrinsics.checkNotNullParameter(adUnitTools, "adUnitTools");
        Intrinsics.checkNotNullParameter(level, "level");
        this.f35870g = adUnitTools.f35870g;
        this.f35871h = adUnitTools.f35871h;
        this.f35872i = adUnitTools.f35872i;
    }

    @Nullable
    public final BaseAdAdapter<?, ?> a(@NotNull NetworkSettings providerSettings, @NotNull IronSource.a adFormat, @NotNull UUID adId) {
        Intrinsics.checkNotNullParameter(providerSettings, "providerSettings");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(adId, "adId");
        return com.ironsource.mediationsdk.c.b().a(providerSettings, adFormat, adId);
    }

    @NotNull
    public final String a(long j10, @NotNull String instanceName) {
        Intrinsics.checkNotNullParameter(instanceName, "instanceName");
        String strA = IronSourceUtils.a(j10, instanceName);
        Intrinsics.checkNotNullExpressionValue(strA, "getTransId(timeStamp, instanceName)");
        return strA;
    }
}
