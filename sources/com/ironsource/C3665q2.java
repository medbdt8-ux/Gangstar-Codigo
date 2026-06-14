package com.ironsource;

import com.ironsource.P1;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.q2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3665q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final V0 f38695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final AbstractC3747v0 f38696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final com.ironsource.mediationsdk.e f38697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final C3443d2 f38698d;

    /* JADX INFO: renamed from: com.ironsource.q2$a */
    public static final class a implements P1.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3681r2 f38700b;

        a(InterfaceC3681r2 interfaceC3681r2) {
            this.f38700b = interfaceC3681r2;
        }

        @Override // com.ironsource.P1.d
        public void a(@NotNull P1 auction) {
            Intrinsics.checkNotNullParameter(auction, "auction");
            C3665q2.this.b(auction, this.f38700b);
        }

        @Override // com.ironsource.P1.d
        public void a(@NotNull P1 auction, @NotNull String error) {
            Intrinsics.checkNotNullParameter(auction, "auction");
            Intrinsics.checkNotNullParameter(error, "error");
            C3665q2.this.b(auction, this.f38700b);
        }
    }

    public C3665q2(@NotNull V0 adTools, @NotNull AbstractC3747v0 adUnitData) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        this.f38695a = adTools;
        this.f38696b = adUnitData;
        C3631o2 c3631o2E = adUnitData.e();
        String strD = IronSourceUtils.d();
        Intrinsics.checkNotNullExpressionValue(strD, "getSessionId()");
        com.ironsource.mediationsdk.e eVar = new com.ironsource.mediationsdk.e(new com.ironsource.mediationsdk.f(c3631o2E, strD));
        this.f38697c = eVar;
        this.f38698d = new C3443d2(adTools, eVar);
    }

    @NotNull
    public final C3443d2 b() {
        return this.f38698d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(P1 p12, InterfaceC3681r2 interfaceC3681r2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("auction waterfallString = " + ((Object) p12.d().c())));
        if (!p12.g()) {
            ironLog.verbose(a("auction failed - no candidates"));
            this.f38695a.e().b().a(1005, "No candidates available for auctioning");
            interfaceC3681r2.a(C3815z0.e(this.f38696b.b().a()), "no available ad to load");
        } else {
            this.f38695a.e().b().b(p12.d().c().toString());
            this.f38697c.a(ContextProvider.getInstance().getApplicationContext(), a(p12, this.f38695a.f()), new b(interfaceC3681r2, p12));
        }
    }

    public void a(@NotNull InterfaceC3681r2 completionListener) {
        Intrinsics.checkNotNullParameter(completionListener, "completionListener");
        IronLog.INTERNAL.verbose(a());
        this.f38695a.e().b().a(this.f38696b.b().d());
        a(new P1(this.f38695a, this.f38696b), completionListener);
    }

    /* JADX INFO: renamed from: com.ironsource.q2$b */
    public static final class b implements R1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3681r2 f38701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ P1 f38702b;

        b(InterfaceC3681r2 interfaceC3681r2, P1 p12) {
            this.f38701a = interfaceC3681r2;
            this.f38702b = p12;
        }

        @Override // com.ironsource.R1
        public void a(@NotNull List<C3595m2> newWaterfall, @NotNull String auctionId, @Nullable C3595m2 c3595m2, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, int i10, long j10, int i11, @Nullable String str) {
            Intrinsics.checkNotNullParameter(newWaterfall, "newWaterfall");
            Intrinsics.checkNotNullParameter(auctionId, "auctionId");
            this.f38701a.a(newWaterfall, this.f38702b.c(), auctionId, c3595m2, jSONObject, jSONObject2, i10, j10, i11, str);
        }

        @Override // com.ironsource.R1
        public void a(int i10, @Nullable String str, int i11, @NotNull String auctionFallback, long j10) {
            Intrinsics.checkNotNullParameter(auctionFallback, "auctionFallback");
            this.f38701a.a(i10, str, i11, auctionFallback, j10);
        }
    }

    private final void a(P1 p12, InterfaceC3681r2 interfaceC3681r2) {
        if (!p12.f()) {
            b(p12, interfaceC3681r2);
        } else {
            p12.a(new a(interfaceC3681r2));
        }
    }

    private final com.ironsource.mediationsdk.i a(P1 p12, int i10) {
        com.ironsource.mediationsdk.i iVar = new com.ironsource.mediationsdk.i(this.f38696b.b().a());
        iVar.b(IronSourceUtils.g());
        iVar.a(p12.d().a());
        iVar.a(p12.d().b());
        iVar.a(this.f38695a.h());
        iVar.a(i10);
        iVar.a(this.f38695a.k());
        C3813yf c3813yfG = this.f38696b.b().g();
        iVar.e(c3813yfG != null ? c3813yfG.b() : false);
        iVar.a(this.f38696b.b().d());
        InterfaceC3494g2 interfaceC3494g2I = this.f38695a.i();
        if (interfaceC3494g2I != null) {
            interfaceC3494g2I.a(iVar);
        }
        return iVar;
    }

    private final String a(String str) {
        return C3612n0.a(this.f38695a, str, (String) null, 2, (Object) null);
    }

    private final String a() {
        return C3612n0.a(this.f38695a, (String) null, (String) null, 2, (Object) null);
    }
}
