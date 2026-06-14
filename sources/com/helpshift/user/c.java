package com.helpshift.user;

import com.helpshift.util.Utils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final r4.c f31220a;

    protected c(r4.c cVar) {
        this.f31220a = cVar;
    }

    protected abstract void a();

    protected abstract JSONObject b();

    protected Map c(Map map) {
        if (Utils.isEmpty(map)) {
            return null;
        }
        Map<String, String> userLoginInfo = getUserLoginInfo();
        if (Utils.isEmpty(userLoginInfo)) {
            return new HashMap();
        }
        HashMap map2 = new HashMap();
        for (String str : userLoginInfo.keySet()) {
            String str2 = (String) map.get(str);
            if (Utils.isNotEmpty(str2)) {
                map2.put(str2, userLoginInfo.get(str));
            }
        }
        return map2;
    }

    protected Object d(String str, Object obj) {
        Object objOpt;
        try {
            objOpt = b().opt(str);
        } catch (Exception unused) {
            objOpt = obj;
        }
        return objOpt == null ? obj : objOpt;
    }

    abstract boolean e();

    abstract boolean f();

    protected abstract boolean g(Map map);

    protected Map getDataForTokenRotation() {
        return new HashMap();
    }

    public abstract Map<String, String> getUserLoginInfo();

    protected abstract void h(JSONObject jSONObject);

    protected void i(String str, Object obj) throws JSONException {
        JSONObject jSONObjectB = b();
        jSONObjectB.put(str, obj);
        h(jSONObjectB);
    }

    public boolean isIdentityUser() {
        return false;
    }
}
