package com.ironsource;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class K6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f35217b = "userId";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f35218c = "appKey";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static K6 f35219d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JSONObject f35220a = new JSONObject();

    private K6() {
    }

    public static synchronized K6 a() {
        try {
            if (f35219d == null) {
                f35219d = new K6();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f35219d;
    }

    public synchronized JSONObject b() throws JSONException {
        if (Ib.U().g().e()) {
            return new JSONObject(this.f35220a.toString());
        }
        return this.f35220a;
    }

    public synchronized void a(Map<String, Object> map) {
        if (map != null) {
            for (String str : map.keySet()) {
                a(str, map.get(str));
            }
        }
    }

    public synchronized void a(String str, Object obj) {
        try {
            this.f35220a.put(str, obj);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
        }
    }

    public synchronized String a(String str) {
        return this.f35220a.optString(str);
    }
}
