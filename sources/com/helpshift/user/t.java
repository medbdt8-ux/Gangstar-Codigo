package com.helpshift.user;

import com.helpshift.log.HSLogger;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class t extends c {
    public t(r4.c cVar) {
        super(cVar);
    }

    private Map m() {
        return JsonUtils.jsonStringToStringMap((String) d("app_attributes", com.applovin.impl.sdk.utils.JsonUtils.EMPTY_JSON));
    }

    private List r(Object obj, Object obj2) {
        try {
            if ((obj instanceof List) && (obj2 instanceof List)) {
                List list = (List) obj2;
                list.addAll((List) obj);
                return new ArrayList(new LinkedHashSet(list));
            }
        } catch (Exception e10) {
            HSLogger.e("UserWithId", "Unsynced attribute type changed in merge", e10);
        }
        return new ArrayList();
    }

    private Map s(Object obj, Object obj2) {
        try {
            if ((obj instanceof Map) && (obj2 instanceof Map)) {
                Map map = (Map) obj2;
                map.putAll((Map) obj);
                return map;
            }
        } catch (Exception e10) {
            HSLogger.e("UserWithId", "Unsynced attribute type changed in merge", e10);
        }
        return new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036 A[PHI: r2
      0x0036: PHI (r2v3 java.lang.Object) = (r2v5 java.lang.Object), (r2v6 java.lang.Object) binds: [B:15:0x0044, B:10:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void t(java.util.Map r5, java.util.Map r6) {
        /*
            r4 = this;
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L8:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            boolean r2 = r6.containsKey(r1)
            if (r2 == 0) goto L47
            java.lang.Object r2 = r6.get(r1)
            boolean r3 = r0 instanceof java.util.List
            if (r3 == 0) goto L38
            java.util.List r2 = r4.r(r0, r2)
            boolean r3 = com.helpshift.util.Utils.isNotEmpty(r2)
            if (r3 == 0) goto L47
        L36:
            r0 = r2
            goto L47
        L38:
            boolean r3 = r0 instanceof java.util.Map
            if (r3 == 0) goto L47
            java.util.Map r2 = r4.s(r0, r2)
            boolean r3 = com.helpshift.util.Utils.isNotEmpty(r2)
            if (r3 == 0) goto L47
            goto L36
        L47:
            r6.put(r1, r0)
            goto L8
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.helpshift.user.t.t(java.util.Map, java.util.Map):void");
    }

    @Override // com.helpshift.user.c
    protected void a() {
        this.f31220a.removeActiveUser();
        this.f31220a.putString("active_user_data", com.applovin.impl.sdk.utils.JsonUtils.EMPTY_JSON);
        this.f31220a.setFailedAnalyticsEvents(new JSONArray());
        clearUnSyncAttributesAndIdentities();
    }

    @Override // com.helpshift.user.c
    protected JSONObject b() {
        String string = this.f31220a.getString("active_user_data");
        if (Utils.isEmpty(string) || !JsonUtils.isValidJsonString(string)) {
            string = com.applovin.impl.sdk.utils.JsonUtils.EMPTY_JSON;
        }
        return new JSONObject(string);
    }

    @Override // com.helpshift.user.c
    protected Map c(Map map) {
        return new HashMap();
    }

    public void clearUnSyncAttributesAndIdentities() {
        clearUnsyncIdentities();
        clearUnyncMasterAttributes();
        clearUnsyncAppAttributes();
    }

    public void clearUnsyncAppAttributes() {
        this.f31220a.putString("unsync_app_attributes", "");
    }

    public void clearUnsyncIdentities() {
        this.f31220a.putString("unsync_identities", "");
    }

    public void clearUnyncMasterAttributes() {
        this.f31220a.putString("unsync_master_attributes", "");
    }

    @Override // com.helpshift.user.c
    protected boolean e() {
        return false;
    }

    @Override // com.helpshift.user.c
    boolean f() {
        return true;
    }

    @Override // com.helpshift.user.c
    protected boolean g(Map map) {
        Map<String, Object> mapJsonStringToMap = JsonUtils.jsonStringToMap(this.f31220a.getActiveUser());
        Boolean bool = (Boolean) Utils.getOrDefault(JsonUtils.jsonStringToMap((String) d("user_login_config", "")), "full_privacy_enabled", Boolean.FALSE);
        bool.booleanValue();
        mapJsonStringToMap.put("full_privacy_enabled", bool);
        return d.d(map, mapJsonStringToMap);
    }

    public String getAccessToken() {
        return (String) d("access_token", "");
    }

    @Override // com.helpshift.user.c
    public Map<String, String> getDataForTokenRotation() {
        HashMap map = new HashMap();
        map.put("access_token", getAccessToken());
        map.put("refresh_token", getRefreshToken());
        return map;
    }

    public String getRefreshToken() {
        return (String) d("refresh_token", "");
    }

    public String getSignature() {
        return getUserLoginInfo().get("identitiesSignature");
    }

    @Override // com.helpshift.user.c
    public Map<String, String> getUserLoginInfo() {
        return JsonUtils.jsonStringToStringMap(this.f31220a.getActiveUser());
    }

    @Override // com.helpshift.user.c
    protected void h(JSONObject jSONObject) {
        this.f31220a.putString("active_user_data", jSONObject.toString());
    }

    @Override // com.helpshift.user.c
    public boolean isIdentityUser() {
        return true;
    }

    protected void j(String str) {
        List listN = n();
        if (listN.contains(str)) {
            return;
        }
        listN.add(str);
        this.f31220a.putString("unsync_identities", new JSONArray((Collection) listN).toString());
    }

    protected void k(Map map) {
        Map mapP = p();
        t(map, mapP);
        this.f31220a.putString("unsync_app_attributes", JsonUtils.mapToJsonString(new HashMap(mapP)));
    }

    protected void l(Map map) {
        Map mapQ = q();
        t(map, mapQ);
        this.f31220a.putString("unsync_master_attributes", JsonUtils.mapToJsonString(new HashMap(mapQ)));
    }

    protected List n() {
        return JsonUtils.listFromJsonArrayString(o());
    }

    protected String o() {
        return this.f31220a.getString("unsync_identities");
    }

    protected Map p() {
        return JsonUtils.jsonStringToMap(this.f31220a.getString("unsync_app_attributes"));
    }

    protected Map q() {
        return JsonUtils.jsonStringToMap(this.f31220a.getString("unsync_master_attributes"));
    }

    public void setAccessToken(String str) throws JSONException {
        i("access_token", str);
    }

    public void setRefreshToken(String str) throws JSONException {
        i("refresh_token", str);
    }

    public void setRefreshTokenExpiry(long j10) throws JSONException {
        if (j10 != 0) {
            i("refresh_token_expiry", Long.valueOf(j10));
        }
    }

    protected void u(Map map, List list) {
        HashMap map2 = new HashMap();
        map2.putAll(m());
        map2.putAll(p());
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object obj = map.get(str);
            if (map2.containsKey(str) && list.contains(str) && map2.get(str).equals(obj)) {
                it.remove();
            }
        }
    }

    public void updateSyncedAppAttributes(String str, List<String> list) throws JSONException {
        Map<String, Object> mapJsonStringToMap = JsonUtils.jsonStringToMap((String) d("app_attributes", ""));
        Map<String, Object> mapJsonStringToMap2 = JsonUtils.jsonStringToMap(str);
        HashMap map = new HashMap();
        for (String str2 : list) {
            if (mapJsonStringToMap2.containsKey(str2)) {
                map.put(str2, mapJsonStringToMap2.get(str2));
            }
        }
        t(map, mapJsonStringToMap);
        i("app_attributes", JsonUtils.mapToJsonString(mapJsonStringToMap));
    }
}
