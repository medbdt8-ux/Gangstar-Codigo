package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ng {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f38513d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final V0 f38514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final AbstractC3747v0 f38515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Sc f38516c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final ng a(@NotNull V0 adTools, @NotNull AbstractC3747v0 adUnitData) {
            Intrinsics.checkNotNullParameter(adTools, "adTools");
            Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
            return adUnitData.t() ? new C3648p2(adTools, adUnitData) : new Bc(adTools, adUnitData);
        }

        private a() {
        }
    }

    public static final class b implements Sc {
        b() {
        }
    }

    public ng(@NotNull V0 adTools, @NotNull AbstractC3747v0 adUnitData) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        this.f38514a = adTools;
        this.f38515b = adUnitData;
        this.f38516c = new b();
    }

    @NotNull
    public Sc a() {
        return this.f38516c;
    }

    public abstract void a(@NotNull C c10, @NotNull og ogVar);

    @NotNull
    public final pg a(@NotNull List<? extends C3595m2> waterfallItems, @NotNull Map<String, G> adInstancePayloads, @NotNull C3544j2 auctionData, @NotNull C adInstanceFactory) {
        Intrinsics.checkNotNullParameter(waterfallItems, "waterfallItems");
        Intrinsics.checkNotNullParameter(adInstancePayloads, "adInstancePayloads");
        Intrinsics.checkNotNullParameter(auctionData, "auctionData");
        Intrinsics.checkNotNullParameter(adInstanceFactory, "adInstanceFactory");
        IronLog.INTERNAL.verbose(C3612n0.a(this.f38514a, "waterfall.size() = " + waterfallItems.size(), (String) null, 2, (Object) null));
        ArrayList arrayList = new ArrayList();
        int size = waterfallItems.size();
        for (int i10 = 0; i10 < size; i10++) {
            C3595m2 c3595m2 = waterfallItems.get(i10);
            AbstractC3814z abstractC3814zA = a(c3595m2, auctionData, adInstanceFactory, adInstancePayloads.get(c3595m2.c()));
            if (abstractC3814zA != null && abstractC3814zA.g() != null) {
                arrayList.add(abstractC3814zA);
            }
        }
        pg pgVar = new pg(arrayList);
        IronLog.INTERNAL.verbose(C3612n0.a(this.f38514a, "updateWaterfall() - next waterfall is " + pgVar + ".toWaterfallString()", (String) null, 2, (Object) null));
        return pgVar;
    }

    private final AbstractC3814z a(C3595m2 c3595m2, C3544j2 c3544j2, C c10, G g10) {
        AbstractC3747v0 abstractC3747v0 = this.f38515b;
        String strC = c3595m2.c();
        Intrinsics.checkNotNullExpressionValue(strC, "item.instanceName");
        NetworkSettings networkSettingsA = abstractC3747v0.a(strC);
        if (networkSettingsA == null) {
            String strC2 = c3595m2.c();
            Intrinsics.checkNotNullExpressionValue(strC2, "item.instanceName");
            a("Could not find matching provider settings for auction response item", strC2);
            return null;
        }
        if (g10 == null) {
            String strC3 = c3595m2.c();
            Intrinsics.checkNotNullExpressionValue(strC3, "item.instanceName");
            a("Could not find matching adInstancePayload for auction response item", strC3);
            return null;
        }
        com.ironsource.mediationsdk.c.b().b(networkSettingsA, this.f38515b.b().a(), this.f38515b.b().b());
        int iF = this.f38514a.f();
        AbstractC3747v0 abstractC3747v02 = this.f38515b;
        return c10.a(new A(abstractC3747v02, networkSettingsA, c3544j2, new C3408b1(networkSettingsA, abstractC3747v02.b(networkSettingsA), this.f38515b.b().a()), c3595m2, iF), g10);
    }

    private final void a(String str, String str2) {
        String str3 = str + " - item = " + str2;
        IronLog.INTERNAL.error(C3612n0.a(this.f38514a, str3, (String) null, 2, (Object) null));
        this.f38514a.e().h().i(str3);
    }
}
