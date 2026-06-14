package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.u4;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f9416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f9417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f9418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f9419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map f9420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f9421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map f9422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private u4.a f9423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f9424i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f9425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f9426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f9427l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f9428m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f9429n;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f9430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f9431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f9432c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f9433d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f9434e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map f9435f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Map f9436g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private u4.a f9437h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f9438i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f9439j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f9440k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f9441l;

        public b a(String str) {
            this.f9433d = str;
            return this;
        }

        public b b(String str) {
            this.f9430a = str;
            return this;
        }

        public b c(String str) {
            this.f9431b = str;
            return this;
        }

        public b d(String str) {
            this.f9432c = str;
            return this;
        }

        public b a(Map map) {
            this.f9435f = map;
            return this;
        }

        public b b(Map map) {
            this.f9434e = map;
            return this;
        }

        public b c(Map map) {
            this.f9436g = map;
            return this;
        }

        public b d(boolean z10) {
            this.f9440k = z10;
            return this;
        }

        public b a(u4.a aVar) {
            this.f9437h = aVar;
            return this;
        }

        public b b(boolean z10) {
            this.f9441l = z10;
            return this;
        }

        public b c(boolean z10) {
            this.f9439j = z10;
            return this;
        }

        public b a(boolean z10) {
            this.f9438i = z10;
            return this;
        }

        public d a() {
            return new d(this);
        }
    }

    public static b b() {
        return new b();
    }

    void a() {
        Map map = CollectionUtils.map(this.f9420e);
        map.put("postback_ts", String.valueOf(System.currentTimeMillis()));
        this.f9420e = map;
    }

    int c() {
        return this.f9429n;
    }

    String d() {
        return this.f9419d;
    }

    String e() {
        return this.f9428m;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f9416a.equals(((d) obj).f9416a);
    }

    u4.a f() {
        return this.f9423h;
    }

    Map g() {
        return this.f9421f;
    }

    String h() {
        return this.f9417b;
    }

    public int hashCode() {
        return this.f9416a.hashCode();
    }

    Map i() {
        return this.f9420e;
    }

    Map j() {
        return this.f9422g;
    }

    String k() {
        return this.f9418c;
    }

    void l() {
        this.f9429n++;
    }

    public boolean m() {
        return this.f9426k;
    }

    boolean n() {
        return this.f9424i;
    }

    boolean o() {
        return this.f9425j;
    }

    boolean p() {
        return this.f9427l;
    }

    JSONObject q() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uniqueId", this.f9416a);
        jSONObject.put("communicatorRequestId", this.f9428m);
        jSONObject.put("httpMethod", this.f9417b);
        jSONObject.put("targetUrl", this.f9418c);
        jSONObject.put("backupUrl", this.f9419d);
        jSONObject.put("encodingType", this.f9423h);
        jSONObject.put("isEncodingEnabled", this.f9424i);
        jSONObject.put("gzipBodyEncoding", this.f9425j);
        jSONObject.put("isAllowedPreInitEvent", this.f9426k);
        jSONObject.put("attemptNumber", this.f9429n);
        if (this.f9420e != null) {
            jSONObject.put(DynamicLink.Builder.KEY_DYNAMIC_LINK_PARAMETERS, new JSONObject(this.f9420e));
        }
        if (this.f9421f != null) {
            jSONObject.put("httpHeaders", new JSONObject(this.f9421f));
        }
        if (this.f9422g != null) {
            jSONObject.put("requestBody", new JSONObject(this.f9422g));
        }
        return jSONObject;
    }

    public String toString() {
        return "PostbackRequest{uniqueId='" + this.f9416a + "', communicatorRequestId='" + this.f9428m + "', httpMethod='" + this.f9417b + "', targetUrl='" + this.f9418c + "', backupUrl='" + this.f9419d + "', attemptNumber=" + this.f9429n + ", isEncodingEnabled=" + this.f9424i + ", isGzipBodyEncoding=" + this.f9425j + ", isAllowedPreInitEvent=" + this.f9426k + ", shouldFireInWebView=" + this.f9427l + '}';
    }

    d(JSONObject jSONObject, k kVar) throws JSONException {
        String string = JsonUtils.getString(jSONObject, "uniqueId", UUID.randomUUID().toString());
        String string2 = JsonUtils.getString(jSONObject, "communicatorRequestId", "");
        String string3 = JsonUtils.getString(jSONObject, "httpMethod", "");
        String string4 = jSONObject.getString("targetUrl");
        String string5 = JsonUtils.getString(jSONObject, "backupUrl", "");
        int i10 = jSONObject.getInt("attemptNumber");
        Map mapSynchronizedMap = JsonUtils.valueExists(jSONObject, DynamicLink.Builder.KEY_DYNAMIC_LINK_PARAMETERS) ? Collections.synchronizedMap(JsonUtils.toStringMap(jSONObject.getJSONObject(DynamicLink.Builder.KEY_DYNAMIC_LINK_PARAMETERS))) : new HashMap();
        Map mapSynchronizedMap2 = JsonUtils.valueExists(jSONObject, "httpHeaders") ? Collections.synchronizedMap(JsonUtils.toStringMap(jSONObject.getJSONObject("httpHeaders"))) : new HashMap();
        Map mapSynchronizedMap3 = JsonUtils.valueExists(jSONObject, "requestBody") ? Collections.synchronizedMap(JsonUtils.toStringObjectMap(jSONObject.getJSONObject("requestBody"))) : new HashMap();
        this.f9416a = string;
        this.f9417b = string3;
        this.f9428m = string2;
        this.f9418c = string4;
        this.f9419d = string5;
        this.f9420e = mapSynchronizedMap;
        this.f9421f = mapSynchronizedMap2;
        this.f9422g = mapSynchronizedMap3;
        this.f9423h = u4.a.a(jSONObject.optInt("encodingType", u4.a.DEFAULT.b()));
        this.f9424i = jSONObject.optBoolean("isEncodingEnabled", false);
        this.f9425j = jSONObject.optBoolean("gzipBodyEncoding", false);
        this.f9426k = jSONObject.optBoolean("isAllowedPreInitEvent", false);
        this.f9427l = jSONObject.optBoolean("shouldFireInWebView", false);
        this.f9429n = i10;
    }

    private d(b bVar) {
        this.f9416a = UUID.randomUUID().toString();
        this.f9417b = bVar.f9431b;
        this.f9418c = bVar.f9432c;
        this.f9419d = bVar.f9433d;
        this.f9420e = bVar.f9434e;
        this.f9421f = bVar.f9435f;
        this.f9422g = bVar.f9436g;
        this.f9423h = bVar.f9437h;
        this.f9424i = bVar.f9438i;
        this.f9425j = bVar.f9439j;
        this.f9426k = bVar.f9440k;
        this.f9427l = bVar.f9441l;
        this.f9428m = bVar.f9430a;
        this.f9429n = 0;
    }
}
