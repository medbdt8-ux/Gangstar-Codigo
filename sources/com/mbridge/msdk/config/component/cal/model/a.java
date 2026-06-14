package com.mbridge.msdk.config.component.cal.model;

import com.ironsource.C3695s;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f40525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f40526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Object> f40527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f40528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f40529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f40530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f40531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f40532h;

    public a(Map<String, Object> map) {
        a(map);
    }

    public void a(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get("action");
            if (obj != null) {
                this.f40525a = String.valueOf(obj);
            }
            Object obj2 = map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
            if (obj2 != null) {
                this.f40526b = String.valueOf(obj2);
            }
            Object obj3 = map.get(C3695s.f38891j);
            if (obj3 instanceof Map) {
                this.f40527c = (Map) obj3;
            }
            Object obj4 = map.get("code");
            if (obj4 != null) {
                this.f40528d = String.valueOf(obj4);
            }
            Object obj5 = map.get("reason");
            if (obj5 != null) {
                this.f40529e = String.valueOf(obj5);
            }
            Object obj6 = map.get("isReady");
            if (obj6 instanceof String) {
                this.f40530f = Integer.parseInt(String.valueOf(obj6));
            }
            if (obj6 instanceof Integer) {
                this.f40530f = ((Integer) obj6).intValue();
            }
            Object obj7 = map.get("buyer_id");
            if (obj7 instanceof String) {
                this.f40531g = String.valueOf(obj7);
            }
            String strValueOf = String.valueOf(map.get("init_status"));
            if (strValueOf.equalsIgnoreCase("null")) {
                a(1);
            } else {
                a(Integer.parseInt(strValueOf));
            }
        }
    }

    public String b() {
        return this.f40525a;
    }

    public String c() {
        return this.f40529e;
    }

    public int d() {
        return this.f40532h;
    }

    public int e() {
        return this.f40530f;
    }

    public Map<String, Object> f() {
        return this.f40527c;
    }

    public String g() {
        return this.f40526b;
    }

    public String a() {
        return this.f40531g;
    }

    public void a(int i10) {
        this.f40532h = i10;
    }
}
