package p4;

import com.helpshift.log.HSLogger;
import com.helpshift.network.exception.HSRootApiException;
import com.helpshift.network.exception.NetworkException;
import com.helpshift.network.i;
import com.helpshift.network.j;
import com.helpshift.network.m;
import com.helpshift.user.s;
import com.helpshift.user.t;
import com.helpshift.util.Utils;
import d4.y;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o4.a f81547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r4.c f81548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r4.b f81549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f81550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.helpshift.notification.a f81551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j f81552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final y f81553g;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81554a;

        static {
            int[] iArr = new int[NetworkException.values().length];
            f81554a = iArr;
            try {
                iArr[NetworkException.SESSION_EXPIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f81554a[NetworkException.IDENTITY_FEATURE_NOT_ENABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f81554a[NetworkException.INVALID_AUTH_TOKEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f81554a[NetworkException.AUTH_TOKEN_NOT_PROVIDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public c(o4.a aVar, r4.c cVar, r4.b bVar, s sVar, com.helpshift.notification.a aVar2, j jVar, y yVar) {
        this.f81547a = aVar;
        this.f81548b = cVar;
        this.f81549c = bVar;
        this.f81550d = sVar;
        this.f81551e = aVar2;
        this.f81552f = jVar;
        this.f81553g = yVar;
    }

    private com.helpshift.network.g a(j jVar, String str, s sVar) {
        return new m(new com.helpshift.network.a(new com.helpshift.network.b(jVar, str)), sVar, jVar, sVar.getCurrentUser() instanceof t, sVar.getTokenDataForRotation());
    }

    private void b(Exception exc, s sVar) {
        if (exc instanceof HSRootApiException) {
            c((HSRootApiException) exc, sVar);
        } else {
            HSLogger.e("ftchNotif", "Error in poller request", exc);
        }
    }

    private void c(HSRootApiException hSRootApiException, s sVar) {
        int i10 = a.f81554a[((NetworkException) hSRootApiException.f31035a).ordinal()];
        if (i10 == 1 || i10 == 2) {
            sVar.logoutUserForNetworkException(hSRootApiException.f31035a);
            return;
        }
        if (i10 == 3) {
            this.f81553g.sendAuthFailureEvent("invalid user auth token");
        } else if (i10 != 4) {
            HSLogger.e("ftchNotif", "HSRootApiException in poller request", hSRootApiException);
        } else {
            this.f81553g.sendAuthFailureEvent("missing user auth token");
        }
    }

    private int d(i iVar, s sVar, com.helpshift.notification.a aVar, r4.b bVar, String str, boolean z10) throws JSONException {
        int status = iVar.getStatus();
        if (iVar.isNetworkCallSuccess()) {
            JSONObject jSONObject = new JSONObject(iVar.getResponseString());
            int iOptInt = jSONObject.optInt("uc", 0);
            g(jSONObject, sVar);
            if (iOptInt > 0) {
                int unreadNotificationCount = sVar.getUnreadNotificationCount() + iOptInt;
                sVar.updateUnreadCountBy(iOptInt);
                if (!sVar.isPushTokenSynced()) {
                    aVar.showIssueMessageNotification(bVar.getNotificationStringForCount(unreadNotificationCount), false);
                }
                if (z10) {
                    HashMap map = new HashMap();
                    map.put("count", Integer.valueOf(sVar.getUnreadNotificationCount()));
                    map.put("fromCache", Boolean.FALSE);
                    this.f81553g.sendEvent("receivedUnreadMessageCount", map);
                }
            }
            sVar.setPollerCursor(jSONObject.optLong("c", 0L));
            sVar.removeUserFromErrorList(str);
        } else if (status == 404) {
            sVar.addUserInErrorList(str);
        }
        return status;
    }

    private boolean e(Map map, String str, Map map2) {
        if (Utils.isEmpty(map) || Utils.isEmpty(str)) {
            HSLogger.d("ftchNotif", "Skipping notification count fetch. Invalid params for network call.");
            return false;
        }
        Utils.removeEmptyKeyValues(map2);
        if (this.f81550d.isUserDataNeededForNetworkCall() && Utils.isEmpty(map2)) {
            HSLogger.d("ftchNotif", "Skipping notification count fetch. Empty body params for network call.");
            return false;
        }
        if (this.f81550d.isUserDataValidForNetworkCall()) {
            return true;
        }
        HSLogger.e("ftchNotif", "UserId/Email not valid, skipping fetch notification api call.");
        return false;
    }

    private void f(Map map, s sVar, o4.a aVar, r4.c cVar, String str) {
        long pollerCursor = sVar.getPollerCursor();
        if (pollerCursor != 0) {
            map.put("cursor", String.valueOf(pollerCursor));
        }
        map.put("did", aVar.getDeviceId());
        map.put("platform-id", cVar.getPlatformId());
        map.put("origin", str);
    }

    private void g(JSONObject jSONObject, s sVar) throws JSONException {
        int iOptInt = jSONObject.optInt("bpi", 5000);
        int iOptInt2 = jSONObject.optInt("mpi", 60000);
        int iOptInt3 = jSONObject.optInt("afi", 60000);
        int iOptInt4 = jSONObject.optInt("iafi", 300000);
        boolean zOptBoolean = jSONObject.optBoolean("cp", false);
        sVar.setPollingBaseInterval(iOptInt);
        sVar.setPollingMaxInterval(iOptInt2);
        sVar.setShouldPollFlag(zOptBoolean);
        sVar.setActiveUnreadCountFetchInterval(iOptInt3);
        sVar.setPassiveUnreadCountFetchInterval(iOptInt4);
    }

    public synchronized int execute(String str, String str2, boolean z10) {
        HSLogger.d("ftchNotif", "Fetching notification count from network.");
        Map<String, String> networkHeaders = this.f81549c.getNetworkHeaders();
        String pollingRoute = this.f81549c.getPollingRoute();
        Map<String, String> activeUserDataForNetworkCall = this.f81550d.getActiveUserDataForNetworkCall();
        if (!e(networkHeaders, pollingRoute, activeUserDataForNetworkCall)) {
            return -1;
        }
        f(activeUserDataForNetworkCall, this.f81550d, this.f81547a, this.f81548b, str);
        try {
            return d(a(this.f81552f, pollingRoute, this.f81550d).makeRequest(new com.helpshift.network.h(networkHeaders, activeUserDataForNetworkCall)), this.f81550d, this.f81551e, this.f81549c, str2, z10);
        } catch (Exception e10) {
            b(e10, this.f81550d);
            return -1;
        }
    }
}
