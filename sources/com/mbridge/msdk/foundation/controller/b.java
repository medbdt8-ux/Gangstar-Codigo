package com.mbridge.msdk.foundation.controller;

import android.util.Log;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, com.mbridge.msdk.foundation.cache.d> f42160a;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.b$b, reason: collision with other inner class name */
    static class C0493b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static b f42161a = new b();
    }

    public static b a() {
        return C0493b.f42161a;
    }

    public com.mbridge.msdk.foundation.cache.d b(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        Exception e10;
        if (this.f42160a == null) {
            this.f42160a = new HashMap<>();
        }
        if (this.f42160a.containsKey(str)) {
            return this.f42160a.get(str);
        }
        if (jSONArray == null) {
            try {
                jSONArray2 = new JSONArray();
            } catch (Exception e11) {
                jSONArray2 = jSONArray;
                e10 = e11;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("c_cb", 0);
                jSONObject.put("t_disc", 0.95d);
                jSONObject.put("u_disc", 0.95d);
                jSONObject.put("max_ecppv_diff", 0);
                jSONObject.put("max_cache_num", 20);
                jSONObject.put("max_usage_limit", 10);
                jSONObject.put(SDKConstants.PARAM_A2U_TIME_INTERVAL, 7200);
                jSONArray2.put(jSONObject);
            } catch (Exception e12) {
                e10 = e12;
                Log.e("CandidateController", e10.getMessage());
            }
            jSONArray = jSONArray2;
        }
        return a(str, jSONArray);
    }

    private b() {
        this.f42160a = new HashMap<>();
    }

    public com.mbridge.msdk.foundation.cache.d a(String str, JSONArray jSONArray) {
        if (this.f42160a == null) {
            this.f42160a = new HashMap<>();
        }
        if (this.f42160a.containsKey(str)) {
            return this.f42160a.get(str);
        }
        com.mbridge.msdk.foundation.cache.d dVar = new com.mbridge.msdk.foundation.cache.d(str, jSONArray);
        this.f42160a.put(str, dVar);
        return dVar;
    }
}
