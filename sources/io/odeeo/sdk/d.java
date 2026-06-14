package io.odeeo.sdk;

import android.net.ConnectivityManager;
import io.odeeo.sdk.advertisement.AdLoader;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements io.odeeo.internal.z0.b<AdUnit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Executor> f76705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<ConnectivityManager> f76706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.c2.e> f76707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<AdLoader> f76708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.x1.l> f76709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<C4089r> f76710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> f76711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.f2.a> f76712h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.h1.h> f76713i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<b> f76714j;

    public d(io.odeeo.internal.n2.a<Executor> aVar, io.odeeo.internal.n2.a<ConnectivityManager> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.c2.e> aVar3, io.odeeo.internal.n2.a<AdLoader> aVar4, io.odeeo.internal.n2.a<io.odeeo.internal.x1.l> aVar5, io.odeeo.internal.n2.a<C4089r> aVar6, io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> aVar7, io.odeeo.internal.n2.a<io.odeeo.internal.f2.a> aVar8, io.odeeo.internal.n2.a<io.odeeo.internal.h1.h> aVar9, io.odeeo.internal.n2.a<b> aVar10) {
        this.f76705a = aVar;
        this.f76706b = aVar2;
        this.f76707c = aVar3;
        this.f76708d = aVar4;
        this.f76709e = aVar5;
        this.f76710f = aVar6;
        this.f76711g = aVar7;
        this.f76712h = aVar8;
        this.f76713i = aVar9;
        this.f76714j = aVar10;
    }

    public static io.odeeo.internal.z0.b<AdUnit> create(io.odeeo.internal.n2.a<Executor> aVar, io.odeeo.internal.n2.a<ConnectivityManager> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.c2.e> aVar3, io.odeeo.internal.n2.a<AdLoader> aVar4, io.odeeo.internal.n2.a<io.odeeo.internal.x1.l> aVar5, io.odeeo.internal.n2.a<C4089r> aVar6, io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> aVar7, io.odeeo.internal.n2.a<io.odeeo.internal.f2.a> aVar8, io.odeeo.internal.n2.a<io.odeeo.internal.h1.h> aVar9, io.odeeo.internal.n2.a<b> aVar10) {
        return new d(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10);
    }

    public static void injectAdLoader(AdUnit adUnit, AdLoader adLoader) {
        adUnit.adLoader = adLoader;
    }

    public static void injectAdUnitBaseFactory(AdUnit adUnit, b bVar) {
        adUnit.adUnitBaseFactory = bVar;
    }

    public static void injectAvailabilityCallback(AdUnit adUnit, io.odeeo.internal.y1.a aVar) {
        adUnit.availabilityCallback = aVar;
    }

    public static void injectConnectivityManager(AdUnit adUnit, ConnectivityManager connectivityManager) {
        adUnit.connectivityManager = connectivityManager;
    }

    public static void injectEventTrackingManager(AdUnit adUnit, io.odeeo.internal.c2.e eVar) {
        adUnit.eventTrackingManager = eVar;
    }

    public static void injectGenerateBidRequestDataUseCase(AdUnit adUnit, io.odeeo.internal.f2.a aVar) {
        adUnit.generateBidRequestDataUseCase = aVar;
    }

    public static void injectImageController(AdUnit adUnit, io.odeeo.internal.x1.l lVar) {
        adUnit.imageController = lVar;
    }

    public static void injectMainThreadExecutor(AdUnit adUnit, Executor executor) {
        adUnit.mainThreadExecutor = executor;
    }

    public static void injectOdeeoAudioManager(AdUnit adUnit, C4089r c4089r) {
        adUnit.odeeoAudioManager = c4089r;
    }

    public static void injectOdeeoSDKParameters(AdUnit adUnit, io.odeeo.internal.h1.h hVar) {
        adUnit.odeeoSDKParameters = hVar;
    }

    @Override // io.odeeo.internal.z0.b
    public void injectMembers(AdUnit adUnit) {
        injectMainThreadExecutor(adUnit, this.f76705a.get());
        injectConnectivityManager(adUnit, this.f76706b.get());
        injectEventTrackingManager(adUnit, this.f76707c.get());
        injectAdLoader(adUnit, this.f76708d.get());
        injectImageController(adUnit, this.f76709e.get());
        injectOdeeoAudioManager(adUnit, this.f76710f.get());
        injectAvailabilityCallback(adUnit, this.f76711g.get());
        injectGenerateBidRequestDataUseCase(adUnit, this.f76712h.get());
        injectOdeeoSDKParameters(adUnit, this.f76713i.get());
        injectAdUnitBaseFactory(adUnit, this.f76714j.get());
    }
}
