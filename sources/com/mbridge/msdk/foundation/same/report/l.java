package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.ironsource.D5;
import com.mbridge.msdk.foundation.tools.q0;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f42691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42692b;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, String> f42693a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f42694b;

        public b(String str) {
            this.f42694b = str;
        }

        public l a() {
            return new l(this);
        }
    }

    private void a(Map<String, String> map, JSONObject jSONObject) {
        if (map == null || map.isEmpty() || jSONObject == null) {
            return;
        }
        try {
            for (String str : map.keySet()) {
                jSONObject.put(str, a(map.get(str)));
            }
        } catch (Exception e10) {
            q0.b("SameCommonReporter", e10.getMessage());
        }
    }

    public void b(String str) {
        if (TextUtils.isEmpty(this.f42692b)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", this.f42692b);
            a(this.f42691a, jSONObject);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(jSONObject);
        } catch (Throwable th) {
            q0.b("SameCommonReporter", th.getMessage());
        }
    }

    private l(b bVar) {
        this.f42692b = bVar.f42694b;
        this.f42691a = bVar.f42693a;
    }

    private String a(String str) {
        try {
            return URLEncoder.encode(str, D5.N);
        } catch (Exception unused) {
            return str;
        }
    }
}
