package io.didomi.sdk;

import android.content.SharedPreferences;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
public final class x6 implements n6.b {
    public static void a(Didomi didomi, io.didomi.sdk.apiEvents.b bVar) {
        didomi.apiEventsRepository = bVar;
    }

    public static void b(Didomi didomi, CoroutineDispatcher coroutineDispatcher) {
        didomi.mainDispatcher = coroutineDispatcher;
    }

    @Override // n6.b
    public abstract /* synthetic */ void injectMembers(Object obj);

    public static void a(Didomi didomi, n0 n0Var) {
        didomi.configurationRepository = n0Var;
    }

    public static void a(Didomi didomi, sc scVar) {
        didomi.purposesTranslationsRepository = scVar;
    }

    public static void a(Didomi didomi, p0 p0Var) {
        didomi.connectivityHelper = p0Var;
    }

    public static void a(Didomi didomi, b1 b1Var) {
        didomi.consentRepository = b1Var;
    }

    public static void a(Didomi didomi, g1 g1Var) {
        didomi.contextHelper = g1Var;
    }

    public static void a(Didomi didomi, i7 i7Var) {
        didomi.gcmRepository = i7Var;
    }

    public static void a(Didomi didomi, z7 z7Var) {
        didomi.httpRequestHelper = z7Var;
    }

    public static void a(Didomi didomi, h9 h9Var) {
        didomi.languagesHelper = h9Var;
    }

    public static void a(Didomi didomi, hd hdVar) {
        didomi.remoteFilesHelper = hdVar;
    }

    public static void a(Didomi didomi, od odVar) {
        didomi.resourcesHelper = odVar;
    }

    public static void a(Didomi didomi, SharedPreferences sharedPreferences) {
        didomi.sharedPreferences = sharedPreferences;
    }

    public static void a(Didomi didomi, me meVar) {
        didomi.syncManager = meVar;
    }

    public static void a(Didomi didomi, u9 u9Var) {
        didomi.multiUserSyncManager = u9Var;
    }

    public static void a(Didomi didomi, h8 h8Var) {
        didomi.iabStorageRepository = h8Var;
    }

    public static void a(Didomi didomi, vk vkVar) {
        didomi.uiStateRepository = vkVar;
    }

    public static void a(Didomi didomi, uk ukVar) {
        didomi.uiProvider = ukVar;
    }

    public static void a(Didomi didomi, al alVar) {
        didomi.userChoicesInfoProvider = alVar;
    }

    public static void a(Didomi didomi, ll llVar) {
        didomi.userStatusRepository = llVar;
    }

    public static void a(Didomi didomi, il ilVar) {
        didomi.userRepository = ilVar;
    }

    public static void a(Didomi didomi, pl plVar) {
        didomi.userStorageRepository = plVar;
    }

    public static void a(Didomi didomi, wl wlVar) {
        didomi.vendorRepository = wlVar;
    }

    public static void a(Didomi didomi, ba baVar) {
        didomi.navigationManager = baVar;
    }

    public static void a(Didomi didomi, r1 r1Var) {
        didomi.dcsRepository = r1Var;
    }

    public static void a(Didomi didomi, rk rkVar) {
        didomi.tokenRepository = rkVar;
    }

    public static void a(Didomi didomi, c9 c9Var) {
        didomi.javaScriptEngine = c9Var;
    }

    public static void a(Didomi didomi, CoroutineDispatcher coroutineDispatcher) {
        didomi.ioDispatcher = coroutineDispatcher;
    }
}
