package com.helpshift.user;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinEventTypes;
import com.facebook.AuthenticationTokenClaims;
import com.helpshift.log.HSLogger;
import com.helpshift.network.HSRequest;
import com.helpshift.network.NetworkUtils;
import com.helpshift.network.exception.HSRootApiException;
import com.helpshift.network.exception.NetworkException;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import com.helpshift.util.ValuePair;
import d4.y;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y3.a0;

/* JADX INFO: loaded from: classes7.dex */
public class s implements com.helpshift.network.o {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Set f31258s = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r4.c f31259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r4.b f31260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.helpshift.notification.o f31261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p4.a f31262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p4.h f31263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p4.c f31264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e4.e f31265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.helpshift.network.j f31266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o4.a f31267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final y f31268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.helpshift.notification.s f31269k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final a f31272n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final a4.f f31273o;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f31270l = new HashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AtomicBoolean f31274p = new AtomicBoolean(false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AtomicBoolean f31275q = new AtomicBoolean(false);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AtomicBoolean f31276r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected c f31271m = H();

    public s(r4.c cVar, com.helpshift.notification.o oVar, r4.b bVar, e4.e eVar, com.helpshift.network.j jVar, o4.a aVar, y yVar, a4.f fVar) {
        this.f31259a = cVar;
        this.f31260b = bVar;
        this.f31261c = oVar;
        this.f31265g = eVar;
        this.f31266h = jVar;
        this.f31267i = aVar;
        this.f31268j = yVar;
        this.f31272n = new a(cVar);
        this.f31273o = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void O(com.helpshift.network.h hVar, com.helpshift.network.g gVar, Map map, Map map2, Map map3, boolean z10, boolean z11, a0 a0Var) {
        try {
            HSLogger.d("UsrMngr", "Triggering network call to login identity user: " + map);
            com.helpshift.network.i iVarMakeRequest = gVar.makeRequest(hVar);
            JSONObject jSONObject = new JSONObject(iVarMakeRequest.getResponseString());
            int status = iVarMakeRequest.getStatus();
            if (iVarMakeRequest.isNetworkCallSuccess()) {
                F(jSONObject, map2, map3, z10, z11, a0Var);
                return;
            } else {
                try {
                    z(status, jSONObject, a0Var);
                    return;
                } catch (Exception e10) {
                    e = e10;
                }
            }
        } catch (Exception e11) {
            e = e11;
        }
        HSLogger.e("UsrMngr", "Requesting identity login failed", e);
        a0Var.onLoginFailure("unknownError", null);
    }

    private void B(com.helpshift.network.i iVar, t tVar, Map map) throws JSONException {
        if (!iVar.isNetworkCallSuccess()) {
            HSLogger.e("UsrMngr", "Error syncing identity and attributes in network call. Code " + iVar.getStatus());
            return;
        }
        if (iVar.getStatus() == 206) {
            C(iVar);
        }
        if (JsonUtils.jsonStringToMap((String) map.get("app_attributes")).containsKey("push_token")) {
            setPushTokenSynced(true);
        }
        tVar.updateSyncedAppAttributes((String) map.get("app_attributes"), IdentityAttributesUtil.f31219a);
        tVar.clearUnSyncAttributesAndIdentities();
    }

    private void C(com.helpshift.network.i iVar) {
        JSONObject jSONObjectOptJSONObject = new JSONObject(iVar.getResponseString()).optJSONObject("error");
        k(jSONObjectOptJSONObject, "invalid-identity-tokens", "identityTokenInvalid");
        k(jSONObjectOptJSONObject, "invalid-identities", "identityDataSyncFailed");
        k(jSONObjectOptJSONObject, "invalid-core-attributes", "masterAttributesSyncFailed");
        k(jSONObjectOptJSONObject, "invalid-app-attributes", "appAttributesSyncFailed");
        HSLogger.e("UsrMngr", "Partial updates in syncing identity and attributes, status: " + iVar.getStatus());
    }

    private void D(com.helpshift.network.i iVar, String str) {
        int status = iVar.getStatus();
        boolean z10 = true;
        boolean z11 = false;
        if (status < 200 || status >= 300) {
            if (status == 401 || status >= 500) {
                z11 = true;
                z10 = false;
            } else {
                z10 = false;
            }
        }
        addOrUpdateSdkSyncInfo(str, z10, z11);
        HSLogger.d("UsrMngr", "SDK data sync Network called  with code : " + status);
    }

    private void E(JSONObject jSONObject, a0 a0Var) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("invalid-identities");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("invalid-identity-tokens");
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("missing-fields");
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("invalid-fields");
        if (!JsonUtils.isEmpty(jSONArrayOptJSONArray3) || !JsonUtils.isEmpty(jSONArrayOptJSONArray4)) {
            HSLogger.e("UsrMngr", "Unknown error in network response");
            a0Var.onLoginFailure("networkError", null);
            return;
        }
        if (!JsonUtils.isEmpty(jSONArrayOptJSONArray2)) {
            HSLogger.e("UsrMngr", "Login Network call failed due to invalid identity token");
            a0Var.onLoginFailure("identityTokenInvalid", null);
        } else {
            if (JsonUtils.isEmpty(jSONArrayOptJSONArray)) {
                a0Var.onLoginFailure("networkError", null);
                return;
            }
            List listListFromJsonArrayString = JsonUtils.listFromJsonArrayString(jSONArrayOptJSONArray.toString());
            HashMap map = new HashMap();
            Iterator it = listListFromJsonArrayString.iterator();
            while (it.hasNext()) {
                map.put((String) it.next(), "invalidData");
            }
            HSLogger.e("UsrMngr", "Login Network call failed since identities are invalid");
            a0Var.onLoginFailure("identitiesDataInvalid", map);
        }
    }

    private void F(JSONObject jSONObject, Map map, Map map2, boolean z10, boolean z11, a0 a0Var) throws JSONException {
        map2.put("access_token", jSONObject.optString("access_token", ""));
        map2.put("refresh_token", jSONObject.optString("refresh_token", ""));
        map2.put("refresh_token_expiry", Long.valueOf(jSONObject.optLong("refresh_token_expiry", 0L)));
        map2.put("refresh_token_start_time", Long.valueOf(System.currentTimeMillis() / 1000));
        T(map, map2, z10, z11);
        a0Var.onLoginSuccess();
    }

    private void G(Exception exc) {
        HSRootApiException.a aVar;
        if ((exc instanceof HSRootApiException) && ((aVar = ((HSRootApiException) exc).f31035a) == NetworkException.SESSION_EXPIRED || aVar == NetworkException.IDENTITY_FEATURE_NOT_ENABLED)) {
            logoutUserForNetworkException(aVar);
        }
        HSLogger.e("UsrMngr", "Error syncing identity and attributes", exc);
    }

    private c H() {
        a aVar = new a(this.f31259a);
        try {
            if (Utils.isEmpty(this.f31259a.getActiveUser())) {
                return aVar;
            }
            String string = this.f31259a.getString("active_user_data");
            return (Utils.isNotEmpty(string) && JsonUtils.isValidJsonString(string)) ? y(new JSONObject(string).optInt("user_type", 0)) : aVar;
        } catch (Exception e10) {
            HSLogger.e("UsrMngr", "Error initializing user", e10);
            return aVar;
        }
    }

    private boolean I(Map map) {
        try {
            return ((Boolean) Utils.getOrDefault(map, "full_privacy_enabled", Boolean.FALSE)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void K(WeakReference weakReference) {
        if (weakReference.get() != null) {
            ((t4.c) weakReference.get()).emit(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L(com.helpshift.network.g gVar, com.helpshift.network.h hVar) {
        try {
            gVar.makeRequest(hVar);
        } catch (Exception e10) {
            HSLogger.e("UsrMngr", "Netowrk Error in logging out user", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(com.helpshift.network.g gVar, com.helpshift.network.h hVar, String str) {
        try {
            D(gVar.makeRequest(hVar), str);
        } catch (HSRootApiException e10) {
            HSLogger.e("UsrMngr", "Error in SDK data sync", e10);
        } catch (Exception e11) {
            HSLogger.e("UsrMngr", "Error in SDK data sync", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(String str) {
        this.f31264f.execute("sdkx_register_push_token", t(this.f31271m), true);
        if (shouldPoll()) {
            this.f31261c.registerPushTokenWithBackend(this, str, getActiveUserDataForNetworkCall(), new j(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P() {
        if (this.f31276r.get() || this.f31274p.get()) {
            HSLogger.d("UsrMngr", "Not logging out. User relogined");
        } else {
            HSLogger.d("UsrMngr", "logging out user, since it doesn't re-login");
            logout(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(String str, c cVar) {
        this.f31264f.execute(str, t(cVar), true);
        if (shouldPoll()) {
            String currentPushToken = this.f31259a.getCurrentPushToken();
            if (Utils.isEmpty(currentPushToken)) {
                this.f31262d.startPoller();
            } else {
                V(this, currentPushToken, getActiveUserDataForNetworkCall(), new j(this));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(com.helpshift.network.g gVar, com.helpshift.network.h hVar, t tVar, Map map) {
        try {
            HSLogger.d("UsrMngr", "Triggering network call to sync identities and attributes.");
            B(gVar.makeRequest(hVar), tVar, map);
        } catch (Exception e10) {
            G(e10);
        }
    }

    private void S() {
        if (this.f31271m.isIdentityUser()) {
            try {
                final com.helpshift.network.h requestDataForLogout = NetworkUtils.getRequestDataForLogout(this.f31259a, (t) this.f31271m, this.f31267i);
                final com.helpshift.network.k kVar = new com.helpshift.network.k(this.f31266h, NetworkUtils.getLogoutRoute(this.f31259a));
                this.f31265g.getNetworkService().submit(new Runnable() { // from class: com.helpshift.user.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        s.L(kVar, requestDataForLogout);
                    }
                });
            } catch (Exception e10) {
                HSLogger.e("UsrMngr", "Error in logging out user", e10);
            }
        }
    }

    private void U(final String str) {
        Map<String, String> mapBuildHeaderMap = NetworkUtils.buildHeaderMap(this.f31267i, this.f31259a.getPlatformId());
        Map mapI = i();
        final com.helpshift.network.k kVar = new com.helpshift.network.k(this.f31266h, NetworkUtils.getSdkVersionSyncRoute(this.f31259a));
        final com.helpshift.network.h hVar = new com.helpshift.network.h(mapBuildHeaderMap, mapI);
        this.f31265g.getNetworkService().submit(new Runnable() { // from class: com.helpshift.user.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f31242a.M(kVar, hVar, str);
            }
        });
    }

    private void V(s sVar, String str, Map map, j jVar) {
        if (!this.f31271m.isIdentityUser()) {
            this.f31261c.registerPushTokenWithBackend(sVar, str, map, jVar);
        } else {
            collectAndStoreSDKCollectibleAttributes();
            triggerIdentityAttributeSync();
        }
    }

    private void W(final Map map, final Map map2, final Map map3, final boolean z10, final boolean z11, final a0 a0Var) {
        if (this.f31274p.get()) {
            HSLogger.d("UsrMngr", "Login already in progress");
            a0Var.onLoginFailure("loginInProgress", null);
            return;
        }
        String platformId = this.f31259a.getPlatformId();
        String deviceId = this.f31267i.getDeviceId();
        Map<String, String> mapBuildHeaderMap = NetworkUtils.buildHeaderMap(this.f31267i, platformId);
        HashMap map4 = new HashMap(Utils.getStringMapFromObjectMap(map2));
        map4.put("did", deviceId);
        final com.helpshift.network.h hVar = new com.helpshift.network.h(mapBuildHeaderMap, map4);
        final com.helpshift.network.k kVar = new com.helpshift.network.k(this.f31266h, NetworkUtils.getLoginWithIdentityRoute(this.f31259a));
        this.f31274p = this.f31265g.getNetworkService().submit(new Runnable() { // from class: com.helpshift.user.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f31246a.O(hVar, kVar, map2, map, map3, z10, z11, a0Var);
            }
        });
    }

    private void X(boolean z10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (z10) {
            this.f31259a.saveLoggedOutUser(jSONObject.toString());
            return;
        }
        jSONObject.put("user_type", this.f31271m.d("user_type", -1));
        jSONObject.put("full_privacy_enabled", I(JsonUtils.jsonStringToMap((String) this.f31271m.d("user_login_config", ""))));
        Map<String, String> userLoginInfo = this.f31271m.getUserLoginInfo();
        jSONObject.put("identities_hash_list", Utils.getOrDefault(userLoginInfo, "identities_hash_list", ""));
        jSONObject.put("identitiesSignature", Utils.getOrDefault(userLoginInfo, "identitiesSignature", ""));
        this.f31259a.saveLoggedOutUser(jSONObject.toString());
    }

    private void Y(String str, JSONArray jSONArray) {
        if (jSONArray == null) {
            this.f31268j.sendEvent(str, null);
        } else {
            if (JsonUtils.isEmpty(jSONArray)) {
                return;
            }
            IdentityAttributesUtil.sendUserIdentityAttributeFailureEvent(str, IdentityAttributesUtil.c(jSONArray, "invalidData"), this.f31268j);
        }
    }

    private void Z() {
        for (Map.Entry entry : this.f31270l.entrySet()) {
            if (((WeakReference) entry.getValue()).get() != null) {
                ((s4.a) ((WeakReference) entry.getValue()).get()).onUserDidLogin();
            }
        }
    }

    private void a0() {
        for (Map.Entry entry : this.f31270l.entrySet()) {
            if (((WeakReference) entry.getValue()).get() != null) {
                ((s4.a) ((WeakReference) entry.getValue()).get()).onUserDidLogout();
            }
        }
    }

    private boolean b0(String str, boolean z10, List list) {
        if (Utils.isEmpty(str)) {
            return true;
        }
        return z10 && !InternalIdentityUtils.isIdentifierPresent(list, "uid");
    }

    private boolean c0(String str) {
        String currentPushToken = this.f31259a.getCurrentPushToken();
        return (!Utils.isEmpty(currentPushToken) && currentPushToken.equals(str) && isPushTokenSynced()) ? false : true;
    }

    private void d0(final c cVar, final String str) {
        this.f31265g.getNetworkService().submit(new Runnable() { // from class: com.helpshift.user.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f31255a.Q(str, cVar);
            }
        });
    }

    private void e0(String str) {
        this.f31259a.setSDKDataSyncStatus(str);
    }

    private void f0(List list, Map map, Map map2) {
        if (this.f31274p.get()) {
            HSLogger.d("UsrMngr", "Identity login already in progress. Skipping sync attributes call.");
            return;
        }
        if (this.f31275q.get()) {
            HSLogger.d("UsrMngr", "Identity/attribute sync already in progress. Skipping repeated call.");
            return;
        }
        final t tVar = (t) this.f31271m;
        final Map<? extends String, ? extends String> mapJ = j(list, map, map2);
        if (mapJ.isEmpty()) {
            return;
        }
        String platformId = this.f31259a.getPlatformId();
        String deviceId = this.f31267i.getDeviceId();
        Map<String, String> mapBuildHeaderMap = NetworkUtils.buildHeaderMap(this.f31267i, platformId);
        Map<String, String> activeUserDataForNetworkCall = getActiveUserDataForNetworkCall(new HashMap());
        activeUserDataForNetworkCall.put("did", deviceId);
        activeUserDataForNetworkCall.putAll(mapJ);
        final com.helpshift.network.h hVar = new com.helpshift.network.h(mapBuildHeaderMap, activeUserDataForNetworkCall);
        final com.helpshift.network.m mVar = new com.helpshift.network.m(new com.helpshift.network.l(this.f31266h, NetworkUtils.getSyncIdentitiesRoute(this.f31259a)), this, this.f31266h, true, tVar.getDataForTokenRotation());
        this.f31275q = this.f31265g.getNetworkService().submit(new Runnable() { // from class: com.helpshift.user.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f31233a.R(mVar, hVar, tVar, mapJ);
            }
        });
    }

    private Map i() {
        HashMap map = new HashMap();
        Map<String, String> userLoginInfo = this.f31271m.getUserLoginInfo();
        map.put("uid", (String) Utils.getOrDefault(userLoginInfo, "userId", ""));
        map.put("email", (String) Utils.getOrDefault(userLoginInfo, "userEmail", ""));
        map.put("user_auth_token", (String) Utils.getOrDefault(userLoginInfo, "userAuthToken", ""));
        map.put("did", this.f31267i.getDeviceId());
        map.put("sdk_version", this.f31267i.getSDKVersion());
        map.put("plugin_version", this.f31273o.getCommonAnalyticsMap().get("pv"));
        Utils.removeEmptyKeyValues(map);
        return map;
    }

    private Map j(List list, Map map, Map map2) {
        HashMap map3 = new HashMap();
        try {
            JSONArray jSONArrayJsonArrayFromList = JsonUtils.jsonArrayFromList(list);
            String strMapToJsonString = "";
            String strMapToJsonString2 = Utils.isEmpty(map) ? "" : JsonUtils.mapToJsonString(map);
            if (!Utils.isEmpty(map2)) {
                strMapToJsonString = JsonUtils.mapToJsonString(map2);
            }
            if (!JsonUtils.isEmpty(jSONArrayJsonArrayFromList)) {
                map3.put("identity_tokens", jSONArrayJsonArrayFromList.toString());
            }
            if (Utils.isNotEmpty(strMapToJsonString2)) {
                map3.put("core_attributes", strMapToJsonString2);
            }
            if (Utils.isNotEmpty(strMapToJsonString)) {
                map3.put("app_attributes", strMapToJsonString);
            }
        } catch (Exception e10) {
            HSLogger.e("UsrMngr", "Error in getting unSync data for active user.", e10);
        }
        return map3;
    }

    private void k(JSONObject jSONObject, String str, String str2) {
        if (JsonUtils.isEmpty(jSONObject.optJSONArray(str))) {
            return;
        }
        HSLogger.e("UsrMngr", "Syncing failed because of invalid " + str);
        if (str2.equals("identityTokenInvalid")) {
            Y(str2, null);
        } else {
            Y(str2, jSONObject.optJSONArray(str));
        }
    }

    private void l(c cVar) {
        cVar.a();
        this.f31269k.cancelNotifications();
        f31258s.clear();
    }

    private void m() {
        if (s()) {
            this.f31272n.removeAnonymousUser();
            generateAndSaveAnonymousUserIdIfNeeded();
            this.f31259a.retainAnonUidForIdentityUser("");
        }
    }

    private void n(boolean z10) {
        if (!z10) {
            this.f31261c.deregisterPushTokenForUser(this, getActiveUserDataForNetworkCall(), new j(this));
        } else if (isPushTokenSynced()) {
            S();
        }
    }

    private String o(Map map, boolean z10, int i10) {
        String retainedAnonUidForIdentityUser = this.f31259a.getRetainedAnonUidForIdentityUser();
        return (Utils.isEmpty(retainedAnonUidForIdentityUser) || (!z10 && !isNewUserSameBeforeExpiry(map, i10))) ? p() : retainedAnonUidForIdentityUser;
    }

    private String q() {
        Map<String, String> userLoginInfo = this.f31271m.getUserLoginInfo();
        return Utils.getSHAHash(((String) Utils.getOrDefault(userLoginInfo, "userId", "")) + ((String) Utils.getOrDefault(userLoginInfo, "userEmail", ""))) + this.f31267i.getSDKVersion();
    }

    private Map r(List list, String str) {
        HashMap map = new HashMap();
        if (!Utils.isEmpty(list)) {
            map.put("identities_hash_list", InternalIdentityUtils.getHashForIdentities(list).toString());
            map.put("identitiesSignature", Utils.getSignatureFromJwtToken(str));
        }
        return map;
    }

    private boolean s() {
        return this.f31259a.isClearAnonymousUser();
    }

    private String t(c cVar) {
        StringBuilder sb2 = new StringBuilder();
        TreeMap treeMap = new TreeMap(cVar.getUserLoginInfo());
        if (Utils.isEmpty(treeMap)) {
            return "";
        }
        Iterator it = treeMap.entrySet().iterator();
        while (it.hasNext()) {
            sb2.append((String) ((Map.Entry) it.next()).getValue());
        }
        return sb2.toString();
    }

    private Map u(Map map, Map map2, String str) {
        HashMap map3 = new HashMap(map2);
        if (Utils.isEmpty(str)) {
            str = "";
        }
        map3.put("identity_token", str);
        String str2 = (String) Utils.getOrDefault(map, "anon_uid", "");
        if (Utils.isNotEmpty(str2)) {
            map3.put("anon_uid", str2);
        }
        return map3;
    }

    private JSONObject v() {
        try {
            String sDKDataSyncStatus = this.f31259a.getSDKDataSyncStatus();
            return Utils.isEmpty(sDKDataSyncStatus) ? new JSONObject() : new JSONObject(sDKDataSyncStatus);
        } catch (Exception e10) {
            HSLogger.e("UsrMngr", "Error reading sdk data sync status from storage.", e10);
            return new JSONObject();
        }
    }

    private Map w(Map map, Map map2) {
        HashMap map3 = new HashMap();
        map3.put("full_privacy_enabled", Utils.getOrDefault(map2, "full_privacy_enabled", Boolean.FALSE));
        map3.put("identities_hash_list", Utils.getOrDefault(map, "identities_hash_list", ""));
        map3.put("identitiesSignature", Utils.getOrDefault(map, "identitiesSignature", ""));
        return map3;
    }

    private Map x(Map map, String str) {
        HashMap map2 = new HashMap();
        map2.put("user_type", Integer.valueOf(Utils.isEmpty(str) ? 2 : 1));
        map2.put("user_login_config", new JSONObject(map).toString());
        return map2;
    }

    private c y(int i10) {
        return i10 == 0 ? new i(this.f31259a) : i10 == 1 ? new t(this.f31259a) : i10 == 2 ? new b(this.f31259a) : new a(this.f31259a);
    }

    private void z(int i10, JSONObject jSONObject, a0 a0Var) {
        if (i10 == 400) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (!JsonUtils.isEmpty(jSONObjectOptJSONObject)) {
                E(jSONObjectOptJSONObject, a0Var);
                return;
            } else {
                HSLogger.e("UsrMngr", "Login Network call failed due to invalid data");
                a0Var.onLoginFailure("networkError", null);
                return;
            }
        }
        if (i10 == 403) {
            HSLogger.e("UsrMngr", "Login Network call failed since identity feature is not enabled");
            a0Var.onLoginFailure("identityFeatureNotEnabled", null);
            return;
        }
        HSLogger.e("UsrMngr", "Login Network call failed with code " + i10);
        a0Var.onLoginFailure("networkError", null);
    }

    boolean J() {
        return (System.currentTimeMillis() / 1000) - ((Number) this.f31271m.d("refresh_token_start_time", 0)).longValue() > ((Number) this.f31271m.d("refresh_token_expiry", 0)).longValue() - 172800;
    }

    void T(Map map, Map map2, boolean z10, boolean z11) throws JSONException {
        this.f31262d.stopPoller();
        stopIdentityDataSyncPoller("new_login");
        if (isPushTokenSynced()) {
            n(this.f31271m.isIdentityUser());
        }
        boolean z12 = this.f31271m instanceof b;
        int iIntValue = ((Integer) map2.get("user_type")).intValue();
        this.f31271m = y(iIntValue);
        this.f31259a.shouldAllowUserSessionExpiryAlerts(iIntValue == 1 || iIntValue == 2);
        boolean z13 = this.f31271m instanceof b;
        if (!z12 || !z13) {
            m();
        }
        this.f31259a.retainAnonUidForIdentityUser((String) Utils.getOrDefault(map, "anon_uid", ""));
        if (!z10 || !z11) {
            l(this.f31271m);
        }
        collectAndStoreSDKCollectibleAttributes();
        this.f31259a.setActiveUser(new JSONObject(map).toString());
        for (Map.Entry entry : map2.entrySet()) {
            this.f31271m.i((String) entry.getKey(), entry.getValue());
        }
        startIdentityDataSyncPoller(AppLovinEventTypes.USER_LOGGED_IN);
        Z();
        this.f31276r.set(true);
        d0(this.f31271m, "sdkx_login_with_user");
    }

    public void addOrUpdateSdkSyncInfo(String str, boolean z10, boolean z11) {
        try {
            JSONObject jSONObjectV = v();
            JSONObject jSONObjectOptJSONObject = jSONObjectV.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("synced", z10);
            jSONObjectOptJSONObject.put("shouldRetry", z11);
            jSONObjectV.put(str, jSONObjectOptJSONObject);
            e0(jSONObjectV.toString());
        } catch (Exception e10) {
            HSLogger.e("UsrMngr", "Error in storing SDK sync info", e10);
        }
    }

    public void addUserIdentities(@NonNull String str) {
        if (this.f31274p.get()) {
            HSLogger.d("UsrMngr", "login call already in progress");
        } else {
            d.a(this.f31271m, this.f31267i, str, this.f31268j);
        }
    }

    public void addUserInErrorList(String str) {
        f31258s.add(str);
    }

    public void addUserLifecycleListener(String str, s4.a aVar) {
        this.f31270l.put(str, new WeakReference(aVar));
    }

    public void collectAndStoreSDKCollectibleAttributes() {
        IdentityAttributesUtil.collectAndStoreSDKCollectibleAttributes(this.f31271m, this.f31267i, this.f31259a, this.f31268j);
    }

    public void delayForDataSync(final WeakReference<t4.c> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        if (!this.f31275q.get() && weakReference.get() != null) {
            weakReference.get().emit(Boolean.TRUE);
            return;
        }
        HSLogger.d("UsrMngr", "Scheduling delay to listen for data attribute sync: callback " + weakReference.hashCode());
        Utils.executeWithDelay(new Runnable() { // from class: com.helpshift.user.l
            @Override // java.lang.Runnable
            public final void run() {
                s.K(weakReference);
            }
        }, 300L);
    }

    public void generateAndSaveAnonymousUserIdIfNeeded() {
        if (this.f31272n.userDataExists()) {
            HSLogger.d("UsrMngr", "Existing anon user details found. Not generating new anon user ID");
            return;
        }
        HSLogger.d("UsrMngr", "Existing anon user details not found. Generating new anon user ID");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userId", p());
            this.f31272n.saveAnonUserData(jSONObject);
        } catch (Exception unused) {
            HSLogger.d("UsrMngr", "Error in saving the anonymous local user id");
        }
    }

    public int getActiveRemoteFetchInterval() {
        return ((Integer) this.f31271m.d("active_unread_count_fetch_interval", 60000)).intValue();
    }

    public Map<String, String> getActiveUserDataForNetworkCall() {
        return this.f31271m.c(this.f31260b.getUserDataKeyMapping());
    }

    public c getCurrentUser() {
        return this.f31271m;
    }

    public String getHashForActiveUser() {
        return t(this.f31271m);
    }

    public int getPassiveRemoteFetchInterval() {
        return ((Integer) this.f31271m.d("passive_unread_count_fetch_interval", 300000)).intValue();
    }

    public long getPollerCursor() {
        return Long.valueOf(this.f31271m.d("cursor", 0) + "").longValue();
    }

    public int getPollingBaseInterval() {
        return ((Integer) this.f31271m.d("base_polling_interval", 5000)).intValue();
    }

    public int getPollingMaxInterval() {
        return ((Integer) this.f31271m.d("max_polling_interval", 60000)).intValue();
    }

    public int getPushUnreadNotificationCount() {
        return ((Integer) this.f31271m.d("push_unread_count", 0)).intValue();
    }

    @Override // com.helpshift.network.o
    public HSRequest getRequestBodyForRotatingToken(String str) {
        HashMap map = new HashMap();
        map.put("refresh_token", str);
        map.put("source", "android");
        return NetworkUtils.getRequestBodyForRotatingToken(this.f31259a, this.f31267i, map);
    }

    public Map<String, String> getTokenDataForRotation() {
        return this.f31271m.getDataForTokenRotation();
    }

    public int getUnreadNotificationCount() {
        return ((Integer) this.f31271m.d("unread_count", 0)).intValue();
    }

    public boolean isLoginCallInProgress() {
        return this.f31274p.get();
    }

    public boolean isNewUserSameBeforeExpiry(Map<String, Object> map, int i10) {
        Map<String, Object> mapJsonStringToMap = JsonUtils.jsonStringToMap(this.f31259a.getLastLoggedOutUser());
        if ((this.f31271m instanceof a) && !mapJsonStringToMap.isEmpty() && ((Integer) Utils.getOrDefault(mapJsonStringToMap, "user_type", -1)).intValue() == i10) {
            return d.d(map, mapJsonStringToMap);
        }
        return false;
    }

    public boolean isPushTokenSynced() {
        return ((Boolean) this.f31271m.d("push_token_synced", Boolean.FALSE)).booleanValue();
    }

    public Boolean isRequestUnreadMessageCountAllowed(String str) {
        return Boolean.valueOf(!f31258s.contains(str));
    }

    public boolean isUserDataNeededForNetworkCall() {
        return this.f31271m.e();
    }

    public boolean isUserDataValidForNetworkCall() {
        return this.f31271m.f();
    }

    public void login(Map<String, String> map) {
        HashMap map2 = new HashMap(map);
        if (Utils.isEmpty(map2)) {
            HSLogger.e("UsrMngr", "Empty data for user login");
            return;
        }
        c cVar = this.f31271m;
        if ((cVar instanceof i) && cVar.g(map2)) {
            return;
        }
        HashMap map3 = new HashMap();
        map3.put("user_type", 0);
        T(map, map3, false, false);
    }

    public void loginWithIdentity(@NonNull String str, @NonNull Map<String, Object> map, @Nullable a0 a0Var) {
        h hVar = new h(this.f31265g, a0Var);
        if (!str.isEmpty() && !Utils.isJWTValid(str, this.f31267i)) {
            hVar.onLoginFailure("identityTokenInvalid", null);
            return;
        }
        List arrayList = new ArrayList();
        boolean zI = I(map);
        if (!Utils.isEmpty(str)) {
            JSONObject jsonObjectFromJwt = Utils.getJsonObjectFromJwt(this.f31267i, str);
            if (JsonUtils.isEmpty(jsonObjectFromJwt)) {
                HSLogger.d("UsrMngr", "Empty json object in token");
                hVar.onLoginFailure("identityTokenInvalid", null);
                return;
            }
            if (jsonObjectFromJwt.optLong(AuthenticationTokenClaims.JSON_KEY_IAT, 0L) == 0) {
                HSLogger.d("UsrMngr", "iat is mandatory in token");
                hVar.onLoginFailure("iatIsMandatory", null);
                return;
            }
            arrayList = d.c(jsonObjectFromJwt);
            ValuePair valuePairG = d.g(arrayList, zI);
            if (valuePairG != null) {
                HSLogger.d("UsrMngr", "Validation failed for identities " + ((String) valuePairG.f31284a));
                hVar.onLoginFailure((String) valuePairG.f31284a, (Map) valuePairG.f31285b);
                return;
            }
        }
        ValuePair valuePairK = d.k(map);
        if (valuePairK != null) {
            HSLogger.d("UsrMngr", "Validation failed for login config " + ((String) valuePairK.f31284a));
            hVar.onLoginFailure((String) valuePairK.f31284a, (Map) valuePairK.f31285b);
            return;
        }
        if (!map.containsKey("full_privacy_enabled")) {
            map.put("full_privacy_enabled", Boolean.FALSE);
        }
        Map mapR = r(arrayList, str);
        Map mapX = x(map, str);
        Map mapW = w(mapR, map);
        boolean zJ = J();
        boolean zG = this.f31271m.g(mapW);
        if (this.f31271m.isIdentityUser() && !zJ && zG) {
            hVar.onLoginSuccess();
            return;
        }
        if (b0(str, zI, arrayList)) {
            mapR.put("anon_uid", o(mapW, zG, ((Integer) Utils.getOrDefault(mapX, "user_type", -1)).intValue()));
        }
        W(mapR, u(mapR, map, str), mapX, zJ, zG, hVar);
    }

    public void logout(boolean z10) {
        if (this.f31271m instanceof a) {
            return;
        }
        if (z10) {
            this.f31259a.retainAnonUidForIdentityUser("");
        }
        X(z10);
        this.f31259a.shouldAllowUserSessionExpiryAlerts(!z10);
        stopIdentityDataSyncPoller("logout");
        this.f31262d.stopPoller();
        n(this.f31271m.isIdentityUser());
        l(this.f31271m);
        this.f31271m = this.f31272n;
        a0();
        d0(this.f31271m, "sdkx_login_with_anonymous_user");
    }

    @Override // com.helpshift.network.o
    public void logoutUserForNetworkException(HSRootApiException.a aVar) {
        logout(false);
        this.f31268j.sendEvent(aVar == NetworkException.IDENTITY_FEATURE_NOT_ENABLED ? "identityFeatureNotEnabled" : "userSessionExpired", null);
    }

    public void markAllMessagesAsRead() throws JSONException {
        this.f31271m.i("unread_count", 0);
    }

    public void markAllPushMessagesAsRead() throws JSONException {
        this.f31271m.i("push_unread_count", 0);
    }

    protected String p() {
        return "hsft_anon_" + System.currentTimeMillis() + "-" + UUID.randomUUID().toString().replace("-", "").substring(0, 15);
    }

    public void registerPushToken(final String str) {
        if (Utils.isEmpty(str) || !c0(str)) {
            return;
        }
        boolean z10 = Utils.isNotEmpty(str) && !str.equals(this.f31259a.getCurrentPushToken());
        this.f31261c.savePushToken(str);
        setPushTokenSynced(false);
        Map<String, String> userLoginInfo = this.f31271m.getUserLoginInfo();
        if (!(isUserDataNeededForNetworkCall() && Utils.isEmpty(userLoginInfo)) && z10) {
            if (this.f31271m.isIdentityUser()) {
                collectAndStoreSDKCollectibleAttributes();
                triggerIdentityAttributeSync();
            } else if (shouldPoll()) {
                this.f31265g.getNetworkService().submit(new Runnable() { // from class: com.helpshift.user.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f31240a.N(str);
                    }
                });
            }
        }
    }

    public void removeAnonymousUser() {
        this.f31272n.removeAnonymousUser();
    }

    public void removeUserFromErrorList(String str) {
        f31258s.remove(str);
    }

    public void removeUserLifeCycleListener(String str) {
        this.f31270l.remove(str);
    }

    public boolean retryPushTokenSync() {
        if (isPushTokenSynced() || Utils.isEmpty(this.f31259a.getCurrentPushToken())) {
            return false;
        }
        if (this.f31271m.isIdentityUser()) {
            collectAndStoreSDKCollectibleAttributes();
            triggerIdentityAttributeSync();
            return true;
        }
        if (!shouldPoll()) {
            return false;
        }
        this.f31261c.registerPushTokenWithBackend(this, this.f31259a.getCurrentPushToken(), getActiveUserDataForNetworkCall(), new j(this));
        return true;
    }

    public void saveClearAnonymousUserOnLoginConfig(boolean z10) {
        this.f31259a.setClearAnonymousUser(z10);
    }

    public void scanRefreshTokenExpiry() {
        if ((this.f31271m instanceof a) && this.f31259a.isUserSessionExpiryAlertsAllowed()) {
            this.f31268j.sendEvent("userSessionExpired", null);
        } else if (this.f31271m.isIdentityUser() && J()) {
            this.f31268j.sendEvent("refreshUserCredentials", null);
        }
    }

    public boolean scheduleAttributeDataSyncPoller() {
        if (this.f31271m.isIdentityUser()) {
            triggerIdentityAttributeSync();
            return true;
        }
        HSLogger.d("UsrMngr", "User is not of identity type, not polling for data");
        return false;
    }

    public void sessionExpiryLogoutWhenSDKIsOpen() {
        HSLogger.d("UsrMngr", "session expired when SDK is open " + J());
        this.f31276r.set(false);
        this.f31268j.sendEvent("userSessionExpired", null);
        Utils.executeWithDelay(new Runnable() { // from class: com.helpshift.user.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f31231a.P();
            }
        }, 5000L);
    }

    public void setActiveUnreadCountFetchInterval(int i10) throws JSONException {
        this.f31271m.i("active_unread_count_fetch_interval", Integer.valueOf(i10));
    }

    public void setConversationPoller(p4.a aVar) {
        this.f31262d = aVar;
    }

    public void setFetchNotificationUpdateFunction(p4.c cVar) {
        this.f31264f = cVar;
    }

    public void setIdentityDataSyncPoller(p4.h hVar) {
        this.f31263e = hVar;
        startIdentityDataSyncPoller("user_init");
    }

    public void setNotificationEventsProxy(com.helpshift.notification.s sVar) {
        this.f31269k = sVar;
    }

    public void setPassiveUnreadCountFetchInterval(int i10) throws JSONException {
        this.f31271m.i("passive_unread_count_fetch_interval", Integer.valueOf(i10));
    }

    public void setPollerCursor(long j10) throws JSONException {
        this.f31271m.i("cursor", Long.valueOf(j10));
    }

    public void setPollingBaseInterval(int i10) throws JSONException {
        this.f31271m.i("base_polling_interval", Integer.valueOf(i10));
    }

    public void setPollingMaxInterval(int i10) throws JSONException {
        this.f31271m.i("max_polling_interval", Integer.valueOf(i10));
    }

    public void setPushTokenSynced(boolean z10) throws JSONException {
        this.f31271m.i("push_token_synced", Boolean.valueOf(z10));
    }

    public void setShouldPollFlag(boolean z10) throws JSONException {
        this.f31271m.i("should_poll", Boolean.valueOf(z10));
    }

    public void setShowChatIconInHelpcenter(boolean z10) throws JSONException {
        this.f31271m.i("show_chat_icon_in_helpcenter", Boolean.valueOf(z10));
    }

    public boolean shouldPoll() {
        return ((Boolean) this.f31271m.d("should_poll", Boolean.FALSE)).booleanValue();
    }

    public boolean shouldRetrySdkSync(String str) {
        JSONObject jSONObjectOptJSONObject = v().optJSONObject(str);
        return jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.optBoolean("shouldRetry", true);
    }

    public boolean shouldShowChatIconInHelpcenter() {
        return ((Boolean) this.f31271m.d("show_chat_icon_in_helpcenter", Boolean.FALSE)).booleanValue();
    }

    public synchronized void startIdentityDataSyncPoller(String str) {
        if (!this.f31271m.isIdentityUser()) {
            HSLogger.d("UsrMngr", "User is not of identity type, not starting polling for data: source: " + str);
            return;
        }
        if (this.f31263e != null) {
            HSLogger.d("UsrMngr", "Starting identity data sync poller: " + str);
            this.f31263e.start();
        }
    }

    public synchronized void stopIdentityDataSyncPoller(String str) {
        if (this.f31263e != null) {
            HSLogger.d("UsrMngr", "Stopping identity data sync poller: " + str);
            this.f31263e.stop();
        }
    }

    public void syncSdkDataWithBackend() {
        if (getCurrentUser().isIdentityUser()) {
            return;
        }
        String strQ = q();
        if (shouldRetrySdkSync(strQ)) {
            U(strQ);
        } else {
            HSLogger.d("UsrMngr", "Retry for SDK data sync is false, skipping!");
        }
    }

    public synchronized void triggerIdentityAttributeSync() {
        if (this.f31271m.isIdentityUser()) {
            t tVar = (t) this.f31271m;
            List listN = tVar.n();
            Map mapQ = tVar.q();
            Map mapP = tVar.p();
            if (Utils.isEmpty(listN) && Utils.isEmpty(mapP) && Utils.isEmpty(mapQ)) {
                return;
            }
            f0(listN, mapQ, mapP);
        }
    }

    public void updateAppAttributes(@NonNull Map<String, Object> map) {
        if (this.f31274p.get()) {
            HSLogger.d("UsrMngr", "login call already in progress");
        } else {
            IdentityAttributesUtil.updateAppAttributes(this.f31271m, map, this.f31268j);
        }
    }

    public void updateMasterAttributes(@NonNull Map<String, Object> map) {
        if (this.f31274p.get()) {
            HSLogger.d("UsrMngr", "login call already in progress");
        } else {
            IdentityAttributesUtil.updateMasterAttributes(this.f31271m, map, this.f31268j);
        }
    }

    @Override // com.helpshift.network.o
    public void updateNewTokensInStorage(String str, String str2, long j10) throws JSONException {
        if (this.f31271m.isIdentityUser()) {
            t tVar = (t) this.f31271m;
            tVar.setAccessToken(str);
            tVar.setRefreshToken(str2);
            if (j10 != 0) {
                tVar.setRefreshTokenExpiry(j10);
            }
        }
    }

    public void updatePushUnreadCountBy(int i10) throws JSONException {
        int pushUnreadNotificationCount = getPushUnreadNotificationCount() + i10;
        this.f31271m.i("push_unread_count", Integer.valueOf(pushUnreadNotificationCount));
        HashMap map = new HashMap();
        map.put("count", Integer.valueOf(pushUnreadNotificationCount));
        map.put("fromCache", Boolean.FALSE);
        this.f31268j.sendEvent("receivedUnreadMessageCount", map);
    }

    public void updateUnreadCountBy(int i10) throws JSONException {
        this.f31271m.i("unread_count", Integer.valueOf(getUnreadNotificationCount() + i10));
    }

    public Map<String, String> getActiveUserDataForNetworkCall(Map<String, String> map) {
        return this.f31271m.c(map);
    }
}
