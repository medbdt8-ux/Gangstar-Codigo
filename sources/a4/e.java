package a4;

import com.helpshift.log.HSLogger;
import com.helpshift.network.NetworkUtils;
import com.helpshift.network.exception.HSRootApiException;
import com.helpshift.network.exception.NetworkException;
import com.helpshift.network.h;
import com.helpshift.network.j;
import com.helpshift.network.k;
import com.helpshift.network.m;
import com.helpshift.user.s;
import com.helpshift.user.t;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.singular.sdk.internal.Constants;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o4.a f3308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r4.c f3309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f3310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e4.e f3311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j f3312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s f3313f;

    public e(o4.a aVar, s sVar, r4.c cVar, f fVar, e4.e eVar, j jVar) {
        this.f3308a = aVar;
        this.f3313f = sVar;
        this.f3309b = cVar;
        this.f3310c = fVar;
        this.f3311d = eVar;
        this.f3312e = jVar;
    }

    private Map e() {
        HashMap map = new HashMap();
        String deviceId = this.f3308a.getDeviceId();
        HashMap map2 = new HashMap();
        map2.put("userId", "uid");
        map2.put("userEmail", "email");
        Map<String, String> activeUserDataForNetworkCall = this.f3313f.getActiveUserDataForNetworkCall(map2);
        Utils.removeEmptyKeyValues(activeUserDataForNetworkCall);
        map.putAll(activeUserDataForNetworkCall);
        String strG = g(activeUserDataForNetworkCall.get("uid"));
        map.put("did", deviceId);
        if (!Utils.isEmpty(strG)) {
            deviceId = strG;
        }
        map.put("id", deviceId);
        map.put("timestamp", String.valueOf(System.currentTimeMillis()));
        map.putAll(this.f3310c.getCommonAnalyticsMap());
        map.put("platform-id", this.f3309b.getPlatformId());
        return map;
    }

    private synchronized JSONArray f() {
        JSONArray jSONArray;
        jSONArray = new JSONArray();
        String storedEvents = this.f3309b.getStoredEvents();
        if (JsonUtils.isValidJsonString(storedEvents)) {
            jSONArray = new JSONArray(storedEvents);
            this.f3309b.clearStoredEvents();
        }
        return jSONArray;
    }

    private String g(String str) {
        String string = this.f3309b.getString("legacy_event_ids");
        return (Utils.isEmpty(string) || !JsonUtils.isValidJsonString(string)) ? "" : new JSONObject(string).getString(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(JSONArray jSONArray) {
        try {
            int iL = l(jSONArray, true);
            if (iL < 200 || iL >= 300) {
                return;
            }
            this.f3309b.setFailedAnalyticsEvents(new JSONArray());
        } catch (HSRootApiException e10) {
            HSLogger.e("analyticsMngr", "Error trying to sync failed events", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(JSONArray jSONArray) {
        try {
            l(jSONArray, false);
        } catch (HSRootApiException e10) {
            HSLogger.e("analyticsMngr", "Failed to send in-app event", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(JSONArray jSONArray) {
        try {
            l(jSONArray, false);
        } catch (HSRootApiException e10) {
            HSLogger.e("analyticsMngr", "Failed to send quit event", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(JSONArray jSONArray, long j10) {
        try {
            int iL = l(jSONArray, false);
            if (iL < 200 || iL >= 300) {
                return;
            }
            this.f3309b.setLastAppLaunchEventSyncTime(j10);
        } catch (HSRootApiException e10) {
            HSLogger.e("analyticsMngr", "Failed to send the app launch events", e10);
        }
    }

    private int l(JSONArray jSONArray, boolean z10) {
        if (JsonUtils.isEmpty(jSONArray)) {
            return 200;
        }
        try {
            HSLogger.d("analyticsMngr", z10 ? "Syncing failed analytics events" : "Syncing analytics events");
            Map mapE = e();
            mapE.put(Constants.RequestBody.EXTRA_ATTRIBUTES_KEY, jSONArray.toString());
            h hVar = new h(NetworkUtils.buildHeaderMap(this.f3308a, this.f3309b.getPlatformId()), mapE);
            k kVar = new k(this.f3312e, NetworkUtils.getAnalyticsAPIRoute(this.f3309b));
            boolean z11 = this.f3313f.getCurrentUser() instanceof t;
            s sVar = this.f3313f;
            int status = new m(kVar, sVar, this.f3312e, z11, sVar.getTokenDataForRotation()).makeRequest(hVar).getStatus();
            if ((status < 200 || status >= 300) && !z10) {
                n(jSONArray);
            }
            return status;
        } catch (HSRootApiException e10) {
            HSLogger.e("analyticsMngr", "Failed to send the events", e10);
            HSRootApiException.a aVar = e10.f31035a;
            if (aVar == NetworkException.SESSION_EXPIRED || aVar == NetworkException.IDENTITY_FEATURE_NOT_ENABLED) {
                this.f3313f.logoutUserForNetworkException(aVar);
            }
            if (!z10) {
                n(jSONArray);
            }
            throw e10;
        }
    }

    private void m(final long j10) {
        final JSONArray jSONArrayF = f();
        if (JsonUtils.isEmpty(jSONArrayF)) {
            return;
        }
        this.f3311d.getNetworkService().submit(new Runnable() { // from class: a4.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f3299a.k(jSONArrayF, j10);
            }
        });
    }

    private void n(JSONArray jSONArray) {
        if (JsonUtils.isEmpty(jSONArray)) {
            return;
        }
        JSONArray failedAnalyticsEvents = this.f3309b.getFailedAnalyticsEvents();
        if (failedAnalyticsEvents.length() > 1000) {
            JSONArray jSONArray2 = new JSONArray();
            for (int length = jSONArray.length(); length < 1000; length++) {
                jSONArray2.put(failedAnalyticsEvents.get(length));
            }
            failedAnalyticsEvents = jSONArray2;
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            failedAnalyticsEvents.put(jSONArray.get(i10));
        }
        this.f3309b.setFailedAnalyticsEvents(failedAnalyticsEvents);
    }

    public void addEventToStorage(long j10, String str, Map<String, Object> map) throws JSONException {
        JSONArray jSONArrayF = f();
        if (jSONArrayF.length() >= 1000) {
            this.f3309b.storeEvents(jSONArrayF.toString());
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ts", j10);
        jSONObject.put("t", str);
        if (Utils.isNotEmpty(map)) {
            jSONObject.put("d", new JSONObject(JsonUtils.mapToJsonString(map)));
        }
        jSONArrayF.put(jSONObject);
        this.f3309b.storeEvents(jSONArrayF.toString());
    }

    public synchronized void sendAllEvents() {
        m(System.currentTimeMillis());
    }

    public synchronized void sendAppLaunchEvent(long j10) {
        long lastSuccessfulAppLaunchEventSyncTime = this.f3309b.getLastSuccessfulAppLaunchEventSyncTime();
        addEventToStorage(j10, "a", null);
        if (j10 > SignalManager.TWENTY_FOUR_HOURS_MILLIS + lastSuccessfulAppLaunchEventSyncTime && !Utils.isToday(lastSuccessfulAppLaunchEventSyncTime)) {
            m(j10);
        }
    }

    public void sendFailedEvents() {
        final JSONArray failedAnalyticsEvents = this.f3309b.getFailedAnalyticsEvents();
        if (JsonUtils.isEmpty(failedAnalyticsEvents)) {
            return;
        }
        this.f3311d.getNetworkService().submit(new Runnable() { // from class: a4.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f3306a.h(failedAnalyticsEvents);
            }
        });
    }

    public void sendInAppEventToServer(JSONObject jSONObject) {
        final JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject);
        this.f3311d.getNetworkService().submit(new Runnable() { // from class: a4.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f3302a.i(jSONArray);
            }
        });
    }

    public void sendQuitEvent() throws JSONException {
        final JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ts", System.currentTimeMillis());
        jSONObject.put("t", CampaignEx.JSON_KEY_AD_Q);
        jSONArray.put(jSONObject);
        this.f3311d.getNetworkService().submit(new Runnable() { // from class: a4.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f3304a.j(jSONArray);
            }
        });
    }
}
