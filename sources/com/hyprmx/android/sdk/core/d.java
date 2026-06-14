package com.hyprmx.android.sdk.core;

import android.content.Context;
import android.os.PowerManager;
import com.hyprmx.android.sdk.powersavemode.DefaultPowerSaveModeListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.s f31670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.hyprmx.android.sdk.network.f f31671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.hyprmx.android.sdk.core.js.a f31672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.hyprmx.android.sdk.analytics.a f31673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.hyprmx.android.sdk.powersavemode.d f31674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.hyprmx.android.sdk.initialization.f f31675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.hyprmx.android.sdk.preferences.f f31676i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.hyprmx.android.sdk.consent.c f31677j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e1 f31678k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.hyprmx.android.sdk.analytics.c f31679l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.hyprmx.android.sdk.placement.c f31680m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.hyprmx.android.sdk.analytics.e f31681n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.hyprmx.android.sdk.utility.k0 f31682o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.hyprmx.android.sdk.initialization.u f31683p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.hyprmx.android.sdk.om.a f31684q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.hyprmx.android.sdk.utility.b1 f31685r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final com.hyprmx.android.sdk.bidding.a f31686s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final com.hyprmx.android.sdk.presentation.r f31687t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final com.hyprmx.android.sdk.webview.z f31688u;

    public /* synthetic */ d(Context context, String str) {
        kotlinx.coroutines.s sVarPlus = CoroutineScopeKt.plus(CoroutineScopeKt.MainScope(), new CoroutineName("HyprMXController"));
        com.hyprmx.android.sdk.network.f fVar = new com.hyprmx.android.sdk.network.f(context);
        com.hyprmx.android.sdk.utility.e eVarA = com.hyprmx.android.sdk.utility.s.a(context);
        com.hyprmx.android.sdk.core.js.c cVarA = com.hyprmx.android.sdk.core.js.b.a();
        com.hyprmx.android.sdk.analytics.a aVar = new com.hyprmx.android.sdk.analytics.a(cVarA);
        Object systemService = context.getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        DefaultPowerSaveModeListener defaultPowerSaveModeListenerA = com.hyprmx.android.sdk.powersavemode.e.a(context, (PowerManager) systemService, sVarPlus);
        com.hyprmx.android.sdk.initialization.d dVar = new com.hyprmx.android.sdk.initialization.d(cVarA, aVar, context, sVarPlus);
        com.hyprmx.android.sdk.preferences.e eVar = new com.hyprmx.android.sdk.preferences.e(context, cVarA, sVarPlus);
        com.hyprmx.android.sdk.consent.a aVar2 = new com.hyprmx.android.sdk.consent.a(cVarA, sVarPlus);
        d1 d1Var = new d1(context);
        com.hyprmx.android.sdk.preferences.b bVar = new com.hyprmx.android.sdk.preferences.b(context, cVarA);
        com.hyprmx.android.sdk.analytics.b bVarA = com.hyprmx.android.sdk.analytics.d.a(cVarA, aVar, fVar);
        com.hyprmx.android.sdk.placement.h hVar = new com.hyprmx.android.sdk.placement.h(cVarA);
        com.hyprmx.android.sdk.analytics.j jVar = new com.hyprmx.android.sdk.analytics.j(context, cVarA, defaultPowerSaveModeListenerA, eVarA, sVarPlus);
        com.hyprmx.android.sdk.audio.e eVar2 = new com.hyprmx.android.sdk.audio.e(cVarA);
        com.hyprmx.android.sdk.audio.l lVar = new com.hyprmx.android.sdk.audio.l(context, eVar2, cVarA);
        com.hyprmx.android.sdk.utility.k0 k0Var = new com.hyprmx.android.sdk.utility.k0(context, fVar);
        com.hyprmx.android.sdk.preload.d dVar2 = new com.hyprmx.android.sdk.preload.d(cVarA, k0Var, context, sVarPlus);
        this(context, str, sVarPlus, fVar, eVarA, cVarA, aVar, defaultPowerSaveModeListenerA, dVar, eVar, aVar2, d1Var, bVar, bVarA, hVar, jVar, eVar2, lVar, k0Var, dVar2, new com.hyprmx.android.sdk.initialization.u(fVar, d1Var, aVar), null, new com.hyprmx.android.sdk.utility.b1(context, fVar), new com.hyprmx.android.sdk.utility.d(cVarA), new com.hyprmx.android.sdk.utility.x(cVarA, sVarPlus), new com.hyprmx.android.sdk.network.i(fVar, cVarA, sVarPlus), com.hyprmx.android.sdk.bidding.b.a(cVarA), new com.hyprmx.android.sdk.presentation.k(cVarA, sVarPlus), new com.hyprmx.android.sdk.webview.z(context, dVar2), new com.hyprmx.android.sdk.audio.h(cVarA, sVarPlus));
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.utility.b1 A() {
        return this.f31685r;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.webview.z B() {
        return this.f31688u;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.activity.c a(com.hyprmx.android.sdk.presentation.j activityResultListener, com.hyprmx.android.sdk.api.data.s uiComponents) {
        Intrinsics.checkNotNullParameter(activityResultListener, "activityResultListener");
        Intrinsics.checkNotNullParameter(uiComponents, "uiComponents");
        return new com.hyprmx.android.sdk.activity.c(activityResultListener, uiComponents, this.f31670c);
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.network.f c() {
        return this.f31671d;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final e1 d() {
        return this.f31678k;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.analytics.a e() {
        return this.f31673f;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.analytics.c f() {
        return this.f31679l;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final String g() {
        return this.f31669b;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.consent.c h() {
        return this.f31677j;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.powersavemode.d i() {
        return this.f31674g;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.presentation.r j() {
        return this.f31687t;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.initialization.f l() {
        return this.f31675h;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.analytics.e m() {
        return this.f31681n;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final kotlinx.coroutines.s n() {
        return this.f31670c;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.om.a o() {
        return this.f31684q;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final Context q() {
        return this.f31668a;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.core.js.a r() {
        return this.f31672e;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.preferences.f u() {
        return this.f31676i;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.placement.c x() {
        return this.f31680m;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.bidding.a y() {
        return this.f31686s;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.initialization.u z() {
        return this.f31683p;
    }

    public d(Context applicationContext, String distributorId, kotlinx.coroutines.s scope, com.hyprmx.android.sdk.network.f networkController, com.hyprmx.android.sdk.utility.r connectionInfo, com.hyprmx.android.sdk.core.js.a jsEngine, com.hyprmx.android.sdk.analytics.a errorCaptureController, com.hyprmx.android.sdk.powersavemode.d powerSaveModeListener, com.hyprmx.android.sdk.initialization.f initializationController, com.hyprmx.android.sdk.preferences.f preferenceController, com.hyprmx.android.sdk.consent.c consentController, e1 storageHelper, com.hyprmx.android.sdk.preferences.b localStorageController, com.hyprmx.android.sdk.analytics.c eventController, com.hyprmx.android.sdk.placement.c placementController, com.hyprmx.android.sdk.analytics.e parameterController, com.hyprmx.android.sdk.audio.d audioManagerShared, com.hyprmx.android.sdk.audio.l audioManager, com.hyprmx.android.sdk.utility.k0 imageCacheManager, com.hyprmx.android.sdk.preload.e preloadController, com.hyprmx.android.sdk.initialization.u updateController, com.hyprmx.android.sdk.om.a aVar, com.hyprmx.android.sdk.utility.b1 storePictureManager, com.hyprmx.android.sdk.utility.a consoleLog, com.hyprmx.android.sdk.utility.y timerController, com.hyprmx.android.sdk.network.n jsNetworkController, com.hyprmx.android.sdk.bidding.a biddingController, com.hyprmx.android.sdk.presentation.r presenterFactory, com.hyprmx.android.sdk.webview.z webViewFactory, com.hyprmx.android.sdk.audio.a audioEventPublisher) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(distributorId, "distributorId");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(networkController, "networkController");
        Intrinsics.checkNotNullParameter(connectionInfo, "connectionInfo");
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(errorCaptureController, "errorCaptureController");
        Intrinsics.checkNotNullParameter(powerSaveModeListener, "powerSaveModeListener");
        Intrinsics.checkNotNullParameter(initializationController, "initializationController");
        Intrinsics.checkNotNullParameter(preferenceController, "preferenceController");
        Intrinsics.checkNotNullParameter(consentController, "consentController");
        Intrinsics.checkNotNullParameter(storageHelper, "storageHelper");
        Intrinsics.checkNotNullParameter(localStorageController, "localStorageController");
        Intrinsics.checkNotNullParameter(eventController, "eventController");
        Intrinsics.checkNotNullParameter(placementController, "placementController");
        Intrinsics.checkNotNullParameter(parameterController, "parameterController");
        Intrinsics.checkNotNullParameter(audioManagerShared, "audioManagerShared");
        Intrinsics.checkNotNullParameter(audioManager, "audioManager");
        Intrinsics.checkNotNullParameter(imageCacheManager, "imageCacheManager");
        Intrinsics.checkNotNullParameter(preloadController, "preloadController");
        Intrinsics.checkNotNullParameter(updateController, "updateController");
        Intrinsics.checkNotNullParameter(storePictureManager, "storePictureManager");
        Intrinsics.checkNotNullParameter(consoleLog, "consoleLog");
        Intrinsics.checkNotNullParameter(timerController, "timerController");
        Intrinsics.checkNotNullParameter(jsNetworkController, "jsNetworkController");
        Intrinsics.checkNotNullParameter(biddingController, "biddingController");
        Intrinsics.checkNotNullParameter(presenterFactory, "presenterFactory");
        Intrinsics.checkNotNullParameter(webViewFactory, "webViewFactory");
        Intrinsics.checkNotNullParameter(audioEventPublisher, "audioEventPublisher");
        this.f31668a = applicationContext;
        this.f31669b = distributorId;
        this.f31670c = scope;
        this.f31671d = networkController;
        this.f31672e = jsEngine;
        this.f31673f = errorCaptureController;
        this.f31674g = powerSaveModeListener;
        this.f31675h = initializationController;
        this.f31676i = preferenceController;
        this.f31677j = consentController;
        this.f31678k = storageHelper;
        this.f31679l = eventController;
        this.f31680m = placementController;
        this.f31681n = parameterController;
        this.f31682o = imageCacheManager;
        this.f31683p = updateController;
        this.f31684q = aVar;
        this.f31685r = storePictureManager;
        this.f31686s = biddingController;
        this.f31687t = presenterFactory;
        this.f31688u = webViewFactory;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.activity.d a(com.hyprmx.android.sdk.presentation.j activityResultListener, com.hyprmx.android.sdk.utility.k0 imageCacheManager, com.hyprmx.android.sdk.api.data.s uiComponents, List requiredInformation) {
        Intrinsics.checkNotNullParameter(activityResultListener, "activityResultListener");
        Intrinsics.checkNotNullParameter(imageCacheManager, "imageCacheManager");
        Intrinsics.checkNotNullParameter(uiComponents, "uiComponents");
        Intrinsics.checkNotNullParameter(requiredInformation, "requiredInformation");
        return new com.hyprmx.android.sdk.activity.d(activityResultListener, imageCacheManager, uiComponents, requiredInformation, this.f31670c);
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.activity.b a(b applicationModule, com.hyprmx.android.sdk.api.data.a ad2, com.hyprmx.android.sdk.presentation.a activityResultListener, com.hyprmx.android.sdk.presentation.l eventPublisher, com.hyprmx.android.sdk.fullscreen.j0 fullScreenSharedConnector) {
        Intrinsics.checkNotNullParameter(applicationModule, "applicationModule");
        Intrinsics.checkNotNullParameter(ad2, "ad");
        Intrinsics.checkNotNullParameter(activityResultListener, "activityResultListener");
        Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
        Intrinsics.checkNotNullParameter(fullScreenSharedConnector, "fullScreenSharedConnector");
        return new com.hyprmx.android.sdk.activity.b(new h(applicationModule, ad2, activityResultListener, new com.hyprmx.android.sdk.utility.f(), com.hyprmx.android.sdk.network.m.a(applicationModule.q()), new com.hyprmx.android.sdk.tracking.a(), eventPublisher, fullScreenSharedConnector));
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final com.hyprmx.android.sdk.utility.k0 a() {
        return this.f31682o;
    }

    @Override // com.hyprmx.android.sdk.core.b
    public final void a(com.hyprmx.android.sdk.om.a aVar) {
        this.f31684q = aVar;
    }
}
