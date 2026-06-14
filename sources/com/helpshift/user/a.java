package com.helpshift.user;

import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a extends c {
    public a(r4.c cVar) {
        super(cVar);
    }

    @Override // com.helpshift.user.c
    protected void a() {
    }

    @Override // com.helpshift.user.c
    protected JSONObject b() {
        String string = this.f31220a.getString("anon_user_data");
        if (Utils.isEmpty(string) || !JsonUtils.isValidJsonString(string)) {
            string = com.applovin.impl.sdk.utils.JsonUtils.EMPTY_JSON;
        }
        return new JSONObject(string);
    }

    @Override // com.helpshift.user.c
    protected boolean e() {
        return true;
    }

    @Override // com.helpshift.user.c
    protected boolean f() {
        return Utils.validateUserIdEmailForLogin(getUserLoginInfo().get("userId"), "");
    }

    @Override // com.helpshift.user.c
    protected boolean g(Map map) {
        Map<String, String> mapJsonStringToStringMap = JsonUtils.jsonStringToStringMap(this.f31220a.getAnonymousUserIdMap());
        return Utils.isNotEmpty(mapJsonStringToStringMap) && mapJsonStringToStringMap.equals(map);
    }

    @Override // com.helpshift.user.c
    public Map<String, String> getUserLoginInfo() {
        return JsonUtils.jsonStringToStringMap(this.f31220a.getAnonymousUserIdMap());
    }

    @Override // com.helpshift.user.c
    protected void h(JSONObject jSONObject) {
        this.f31220a.putString("anon_user_data", jSONObject.toString());
    }

    public void removeAnonymousUser() {
        this.f31220a.removeAnonymousUserIdMap();
        this.f31220a.putString("anon_user_data", com.applovin.impl.sdk.utils.JsonUtils.EMPTY_JSON);
        this.f31220a.setFailedAnalyticsEvents(new JSONArray());
    }

    public void saveAnonUserData(JSONObject jSONObject) {
        this.f31220a.storeAnonymousUserIdMap(jSONObject.toString());
    }

    public boolean userDataExists() {
        return Utils.isNotEmpty(getUserLoginInfo());
    }
}
