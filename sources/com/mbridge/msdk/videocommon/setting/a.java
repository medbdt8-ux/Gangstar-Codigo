package com.mbridge.msdk.videocommon.setting;

import android.text.TextUtils;
import com.ironsource.C3695s;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Integer> f47136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, com.mbridge.msdk.videocommon.entity.c> f47137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f47138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f47139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f47140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f47141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f47142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f47143h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f47145j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f47144i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f47146k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f47147l = "";

    public String a() {
        return this.f47145j;
    }

    public void b(String str) {
        this.f47145j = str;
    }

    public void c(String str) {
        this.f47147l = str;
    }

    public void d(String str) {
        this.f47146k = str;
    }

    public void e(long j10) {
        this.f47139d = j10;
    }

    public String f() {
        return this.f47147l;
    }

    public Map<String, com.mbridge.msdk.videocommon.entity.c> g() {
        return this.f47137b;
    }

    public long h() {
        return this.f47139d * 1000;
    }

    public long i() {
        return this.f47142g;
    }

    public String j() {
        return this.f47146k;
    }

    public JSONObject k() {
        JSONObject jSONObject = new JSONObject();
        try {
            Map<String, Integer> map = this.f47136a;
            if (map != null && map.size() > 0) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry<String, Integer> entry : this.f47136a.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue().intValue());
                    }
                    jSONObject.put("caplist", jSONObject2);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            Map<String, com.mbridge.msdk.videocommon.entity.c> map2 = this.f47137b;
            if (map2 != null && map2.size() > 0) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, com.mbridge.msdk.videocommon.entity.c> entry2 : this.f47137b.entrySet()) {
                        JSONObject jSONObject3 = new JSONObject();
                        String key = entry2.getKey();
                        com.mbridge.msdk.videocommon.entity.c value = entry2.getValue();
                        if (value != null) {
                            jSONObject3.put("name", value.c());
                            jSONObject3.put("amount", value.a());
                            jSONObject3.put("id", key);
                        }
                        jSONArray.put(jSONObject3);
                    }
                    jSONObject.put(C3695s.f38891j, jSONArray);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            jSONObject.put("getpf", this.f47138c);
            jSONObject.put("ruct", this.f47139d);
            jSONObject.put(CampaignEx.JSON_KEY_PLCT, this.f47140e);
            jSONObject.put("dlct", this.f47141f);
            jSONObject.put("vcct", this.f47142g);
            jSONObject.put("current_time", this.f47143h);
            jSONObject.put("vtag", this.f47146k);
            jSONObject.put("isDefault", this.f47144i);
            return jSONObject;
        } catch (Exception e12) {
            e12.printStackTrace();
            return jSONObject;
        }
    }

    public void a(long j10) {
        this.f47143h = j10;
    }

    public void b(long j10) {
        this.f47141f = j10;
    }

    public void c(long j10) {
        this.f47138c = j10;
    }

    public long d() {
        return this.f47138c * 1000;
    }

    public long e() {
        return this.f47140e * 1000;
    }

    public void f(long j10) {
        this.f47142g = j10;
    }

    public void a(Map<String, Integer> map) {
        this.f47136a = map;
    }

    public long b() {
        return this.f47143h;
    }

    public long c() {
        return this.f47141f;
    }

    public void d(long j10) {
        this.f47140e = j10;
    }

    public void a(int i10) {
        this.f47144i = i10;
    }

    public void b(Map<String, com.mbridge.msdk.videocommon.entity.c> map) {
        this.f47137b = map;
    }

    public static a a(String str) {
        a aVar;
        a aVar2 = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                aVar = new a();
            } catch (Exception e10) {
                e = e10;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("caplist");
                aVar.b(jSONObject.optString("ab_id", ""));
                aVar.c(jSONObject.optString("rid", ""));
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                    HashMap map = new HashMap();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys != null && itKeys.hasNext()) {
                        String next = itKeys.next();
                        int iOptInt = jSONObjectOptJSONObject.optInt(next, 1000);
                        if (!TextUtils.isEmpty(next)) {
                            if (!TextUtils.isEmpty(next) && iOptInt == 0) {
                                map.put(next, 1000);
                            } else {
                                map.put(next, Integer.valueOf(iOptInt));
                            }
                        }
                    }
                    aVar.a(map);
                }
                aVar.b(com.mbridge.msdk.videocommon.entity.c.a(jSONObject.optJSONArray(C3695s.f38891j)));
                aVar.c(jSONObject.optLong("getpf", 43200L));
                aVar.e(jSONObject.optLong("ruct", 5400L));
                aVar.d(jSONObject.optLong(CampaignEx.JSON_KEY_PLCT, 3600L));
                aVar.b(jSONObject.optLong("dlct", 3600L));
                aVar.f(jSONObject.optLong("vcct", 5L));
                aVar.a(jSONObject.optLong("current_time"));
                aVar.d(jSONObject.optString("vtag", ""));
                return aVar;
            } catch (Exception e11) {
                e = e11;
                aVar2 = aVar;
                e.printStackTrace();
                return aVar2;
            }
        }
        return aVar2;
    }
}
