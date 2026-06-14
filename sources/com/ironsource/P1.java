package com.ironsource;

import com.ironsource.C3818z3;
import com.ironsource.P1;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class P1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final V0 f35547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final AbstractC3747v0 f35548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Map<String, G> f35549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final C3460e2 f35550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final List<CallableC3767w3> f35551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f35552f;

    public static final class a extends AbstractRunnableC3403ae {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3818z3 f35553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ P1 f35554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C3818z3.b f35555d;

        a(C3818z3 c3818z3, P1 p12, C3818z3.b bVar) {
            this.f35553b = c3818z3;
            this.f35554c = p12;
            this.f35555d = bVar;
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            this.f35553b.a(this.f35554c.e(), this.f35555d, this.f35554c.f35548b.f(), TimeUnit.MILLISECONDS);
        }
    }

    public static final class c implements C3818z3.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f35558b;

        c(d dVar) {
            this.f35558b = dVar;
        }

        @Override // com.ironsource.C3818z3.b
        public void a(@NotNull final List<? extends A3> biddingDataList, final long j10, @NotNull final List<String> reachedTimeout) {
            Intrinsics.checkNotNullParameter(biddingDataList, "biddingDataList");
            Intrinsics.checkNotNullParameter(reachedTimeout, "reachedTimeout");
            V0 v02 = P1.this.f35547a;
            final P1 p12 = P1.this;
            final d dVar = this.f35558b;
            v02.a(new Runnable() { // from class: com.ironsource.pi
                @Override // java.lang.Runnable
                public final void run() {
                    P1.c.a(p12, j10, biddingDataList, reachedTimeout, dVar);
                }
            });
        }

        @Override // com.ironsource.C3818z3.b
        public void onFailure(@NotNull final String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            V0 v02 = P1.this.f35547a;
            final P1 p12 = P1.this;
            final d dVar = this.f35558b;
            v02.a(new Runnable() { // from class: com.ironsource.qi
                @Override // java.lang.Runnable
                public final void run() {
                    P1.c.a(p12, error, dVar);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(P1 this$0, long j10, List biddingDataList, List reachedTimeout, d biddingDataListener) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(biddingDataList, "$biddingDataList");
            Intrinsics.checkNotNullParameter(reachedTimeout, "$reachedTimeout");
            Intrinsics.checkNotNullParameter(biddingDataListener, "$biddingDataListener");
            this$0.a(j10, biddingDataList, reachedTimeout, biddingDataListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(P1 this$0, String error, d biddingDataListener) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(error, "$error");
            Intrinsics.checkNotNullParameter(biddingDataListener, "$biddingDataListener");
            this$0.f35547a.e().g().a(error);
            biddingDataListener.a(this$0, error);
        }
    }

    public interface d {
        void a(@NotNull P1 p12);

        void a(@NotNull P1 p12, @NotNull String str);
    }

    public P1(@NotNull V0 adTools, @NotNull AbstractC3747v0 adUnitData) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
        this.f35547a = adTools;
        this.f35548b = adUnitData;
        this.f35549c = a();
        this.f35550d = new C3460e2(adUnitData);
        this.f35551e = new ArrayList();
        this.f35552f = adUnitData.e().q();
        b bVarB = b();
        C3813yf c3813yfG = adUnitData.b().g();
        for (NetworkSettings networkSettings : adUnitData.m()) {
            if (c3813yfG == null || c3813yfG.a(networkSettings, this.f35548b.b().a())) {
                AdData adDataA = this.f35548b.a(networkSettings);
                if (networkSettings.isBidder(this.f35548b.b().a())) {
                    Object objB = this.f35552f ? b(networkSettings.getProviderName()) : a(networkSettings);
                    if (objB instanceof InterfaceC3801y3) {
                        this.f35551e.add(new CallableC3767w3(networkSettings.getInstanceType(this.f35548b.b().a()), networkSettings.getProviderInstanceName(), adDataA, (InterfaceC3801y3) objB, bVarB, networkSettings));
                    } else {
                        this.f35547a.e().h().g(objB == null ? "prepareAuctionCandidates - could not load network adapter " + networkSettings.getProviderName() : "network adapter " + networkSettings.getProviderName() + " does not implementing BiddingDataInterface");
                    }
                } else {
                    this.f35550d.a(networkSettings);
                }
            }
        }
    }

    @NotNull
    public final Map<String, G> c() {
        return this.f35549c;
    }

    @NotNull
    public final C3460e2 d() {
        return this.f35550d;
    }

    @NotNull
    public final List<CallableC3767w3> e() {
        return this.f35551e;
    }

    public final boolean f() {
        return !this.f35551e.isEmpty();
    }

    public final boolean g() {
        return this.f35550d.d();
    }

    public final boolean h() {
        return this.f35552f;
    }

    private final b b() {
        return new b();
    }

    private final C3818z3.b b(d dVar) {
        return new c(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseAdAdapter<?, ?> b(String str) {
        G g10 = this.f35549c.get(str);
        if (g10 != null) {
            return g10.b();
        }
        return null;
    }

    public static final class b implements InterfaceC3784x3 {
        b() {
        }

        @Override // com.ironsource.InterfaceC3784x3
        public void a(@Nullable NetworkSettings networkSettings) {
            AdapterBaseInterface adapterBaseInterfaceA;
            if (P1.this.h()) {
                adapterBaseInterfaceA = null;
                BaseAdAdapter baseAdAdapterB = P1.this.b(networkSettings != null ? networkSettings.getProviderName() : null);
                if (baseAdAdapterB != null) {
                    adapterBaseInterfaceA = baseAdAdapterB.getNetworkAdapter();
                }
            } else {
                adapterBaseInterfaceA = P1.this.a(networkSettings);
            }
            if (adapterBaseInterfaceA != null) {
                P1.this.f35547a.e().g().a(P1.this.a(networkSettings, adapterBaseInterfaceA));
            }
        }

        @Override // com.ironsource.InterfaceC3784x3
        public void a(@Nullable String str) {
            P1.this.f35547a.e().h().g(str);
        }
    }

    private final Map<String, G> a() {
        List<NetworkSettings> listM = this.f35548b.m();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.m.coerceAtLeast(kotlin.collections.o0.mapCapacity(kotlin.collections.b0.collectionSizeOrDefault(listM, 10)), 16));
        Iterator<T> it = listM.iterator();
        while (it.hasNext()) {
            G g10 = new G(this.f35547a, this.f35548b, (NetworkSettings) it.next());
            Pair pair = TuplesKt.to(g10.c(), g10);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public final void a(@NotNull d biddingDataListener) {
        Intrinsics.checkNotNullParameter(biddingDataListener, "biddingDataListener");
        C3818z3 c3818z3 = new C3818z3();
        C3818z3.b bVarB = b(biddingDataListener);
        this.f35547a.e().g().a();
        this.f35547a.c((AbstractRunnableC3403ae) new a(c3818z3, this, bVarB));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j10, List<? extends A3> list, List<String> list2, d dVar) {
        this.f35547a.e().g().a(j10);
        for (A3 a32 : list) {
            String strC = a32.c();
            Intrinsics.checkNotNullExpressionValue(strC, "biddingResponse.instanceName");
            Map<String, Object> mapA = a(strC);
            if (a32.a() != null) {
                this.f35550d.a(a32);
                this.f35547a.e().g().a(mapA, a32.e());
            } else {
                this.f35547a.e().g().a(mapA, a32.e(), a32.b());
            }
        }
        Iterator<String> it = list2.iterator();
        while (it.hasNext()) {
            this.f35547a.e().g().b(a(it.next()), j10);
        }
        dVar.a(this);
    }

    private final Map<String, Object> a(String str) {
        AdapterBaseInterface adapterBaseInterfaceA;
        NetworkSettings networkSettingsA = this.f35548b.a(str);
        if (this.f35552f) {
            BaseAdAdapter<?, ?> baseAdAdapterB = b(str);
            adapterBaseInterfaceA = baseAdAdapterB != null ? baseAdAdapterB.getNetworkAdapter() : null;
        } else {
            adapterBaseInterfaceA = a(networkSettingsA);
        }
        return a(networkSettingsA, adapterBaseInterfaceA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        String providerDefaultInstance;
        HashMap map = new HashMap();
        if (networkSettings != null) {
            try {
                providerDefaultInstance = networkSettings.getProviderDefaultInstance();
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.INTERNAL, "getProviderEventData " + (networkSettings != null ? networkSettings.getProviderDefaultInstance() : null), e10);
            }
        } else {
            providerDefaultInstance = null;
        }
        map.put(IronSourceConstants.EVENTS_PROVIDER, providerDefaultInstance);
        map.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, adapterBaseInterface != null ? adapterBaseInterface.getAdapterVersion() : null);
        map.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, adapterBaseInterface != null ? adapterBaseInterface.getNetworkSDKVersion() : null);
        map.put("spId", networkSettings != null ? networkSettings.getSubProviderId() : null);
        map.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        map.put("instanceType", networkSettings != null ? Integer.valueOf(networkSettings.getInstanceType(this.f35548b.b().a())) : null);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdapterBaseInterface a(NetworkSettings networkSettings) {
        return com.ironsource.mediationsdk.c.b().b(networkSettings, this.f35548b.b().a(), this.f35548b.b().b());
    }
}
