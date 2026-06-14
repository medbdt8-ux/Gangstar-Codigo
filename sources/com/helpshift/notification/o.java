package com.helpshift.notification;

import com.helpshift.log.HSLogger;
import com.helpshift.network.exception.HSRootApiException;
import com.helpshift.network.exception.NetworkException;
import com.helpshift.util.Utils;
import d4.y;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r4.c f31116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e4.e f31117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.helpshift.network.j f31118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r4.b f31119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y f31120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o4.a f31121f;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31122a;

        static {
            int[] iArr = new int[NetworkException.values().length];
            f31122a = iArr;
            try {
                iArr[NetworkException.SESSION_EXPIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31122a[NetworkException.IDENTITY_FEATURE_NOT_ENABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31122a[NetworkException.INVALID_AUTH_TOKEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31122a[NetworkException.AUTH_TOKEN_NOT_PROVIDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public o(o4.a aVar, r4.c cVar, e4.e eVar, y yVar, com.helpshift.network.j jVar, r4.b bVar) {
        this.f31121f = aVar;
        this.f31116a = cVar;
        this.f31117b = eVar;
        this.f31120e = yVar;
        this.f31118c = jVar;
        this.f31119d = bVar;
    }

    private void b(HSRootApiException hSRootApiException, com.helpshift.user.s sVar) {
        int i10 = a.f31122a[((NetworkException) hSRootApiException.f31035a).ordinal()];
        if (i10 == 1 || i10 == 2) {
            sVar.logoutUserForNetworkException(hSRootApiException.f31035a);
        } else if (i10 == 3) {
            this.f31120e.sendAuthFailureEvent("invalid user auth token");
        } else {
            if (i10 != 4) {
                return;
            }
            this.f31120e.sendAuthFailureEvent("missing user auth token");
        }
    }

    private void c(com.helpshift.network.i iVar, boolean z10, t4.h hVar) {
        if (z10) {
            return;
        }
        int status = iVar.getStatus();
        hVar.update(Boolean.valueOf(status >= 200 && status <= 300));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(com.helpshift.network.g gVar, com.helpshift.network.h hVar, boolean z10, t4.h hVar2, com.helpshift.user.s sVar) {
        try {
            c(gVar.makeRequest(hVar), z10, hVar2);
        } catch (HSRootApiException e10) {
            if (z10) {
                HSLogger.e("pshTknManagr", "Network error for deregister push token request", e10);
                return;
            }
            hVar2.update(Boolean.FALSE);
            b(e10, sVar);
            HSLogger.e("pshTknManagr", "HSRootApiException in syncing push token", e10);
        }
    }

    private void e(final com.helpshift.network.g gVar, final com.helpshift.network.h hVar, final boolean z10, final t4.h hVar2, final com.helpshift.user.s sVar) {
        this.f31117b.getNetworkService().submit(new Runnable() { // from class: com.helpshift.notification.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f31110a.d(gVar, hVar, z10, hVar2, sVar);
            }
        });
    }

    private void f(com.helpshift.user.s sVar, String str, Map map, boolean z10, t4.h hVar) {
        if (!this.f31121f.isOnline() || Utils.isEmpty(str) || (sVar.isUserDataNeededForNetworkCall() && Utils.isEmpty(map))) {
            HSLogger.e("pshTknManagr", "Error in syncing push token, preconditions failed.");
            return;
        }
        Map<String, String> networkHeaders = this.f31119d.getNetworkHeaders();
        String pushTokenSyncRoute = this.f31119d.getPushTokenSyncRoute();
        String platformId = this.f31116a.getPlatformId();
        String deviceId = this.f31121f.getDeviceId();
        if (Utils.isEmpty(networkHeaders) || Utils.isEmpty(pushTokenSyncRoute) || Utils.isEmpty(platformId) || Utils.isEmpty(deviceId)) {
            HSLogger.e("pshTknManagr", "Error in reading network header and route data");
            return;
        }
        try {
            map.put("token", str);
            map.put("did", deviceId);
            map.put("platform-id", platformId);
            e(new com.helpshift.network.m(new com.helpshift.network.a(new com.helpshift.network.k(this.f31118c, pushTokenSyncRoute)), sVar, this.f31118c, sVar.getCurrentUser() instanceof com.helpshift.user.t, sVar.getTokenDataForRotation()), new com.helpshift.network.h(networkHeaders, map), z10, hVar, sVar);
        } catch (Exception e10) {
            HSLogger.e("pshTknManagr", "Error in syncing push token", e10);
        }
    }

    public void deregisterPushTokenForUser(com.helpshift.user.s sVar, Map<String, String> map, t4.h hVar) {
        f(sVar, "unreg", map, true, hVar);
    }

    public void registerPushTokenWithBackend(com.helpshift.user.s sVar, String str, Map<String, String> map, t4.h hVar) {
        f(sVar, str, map, false, hVar);
    }

    public void savePushToken(String str) {
        this.f31116a.setCurrentPushToken(str);
    }
}
