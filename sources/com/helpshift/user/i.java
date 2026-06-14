package com.helpshift.user;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.helpshift.util.Utils;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class i extends c {
    public i(r4.c cVar) {
        super(cVar);
    }

    @Override // com.helpshift.user.c
    protected void a() {
        this.f31220a.removeActiveUser();
        this.f31220a.putString("active_user_data", JsonUtils.EMPTY_JSON);
        this.f31220a.setFailedAnalyticsEvents(new JSONArray());
    }

    @Override // com.helpshift.user.c
    protected JSONObject b() {
        String string = this.f31220a.getString("active_user_data");
        if (Utils.isEmpty(string) || !com.helpshift.util.JsonUtils.isValidJsonString(string)) {
            string = JsonUtils.EMPTY_JSON;
        }
        return new JSONObject(string);
    }

    @Override // com.helpshift.user.c
    protected boolean e() {
        return true;
    }

    @Override // com.helpshift.user.c
    protected boolean f() {
        Map<String, String> userLoginInfo = getUserLoginInfo();
        return Utils.validateUserIdEmailForLogin(userLoginInfo.get("userId"), userLoginInfo.get("userEmail"));
    }

    @Override // com.helpshift.user.c
    protected boolean g(Map map) {
        Map<String, String> userLoginInfo = getUserLoginInfo();
        return Utils.isNotEmpty(userLoginInfo) && userLoginInfo.equals(map);
    }

    @Override // com.helpshift.user.c
    public Map<String, String> getUserLoginInfo() {
        return com.helpshift.util.JsonUtils.jsonStringToStringMap(this.f31220a.getActiveUser());
    }

    @Override // com.helpshift.user.c
    protected void h(JSONObject jSONObject) {
        this.f31220a.putString("active_user_data", jSONObject.toString());
    }
}
