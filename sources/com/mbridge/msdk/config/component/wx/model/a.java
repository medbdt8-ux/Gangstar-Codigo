package com.mbridge.msdk.config.component.wx.model;

import android.content.Context;
import com.mbridge.msdk.foundation.entity.DomainCampaignEx;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f41212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f41213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f41214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f41215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f41216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f41217f;

    public a(Map<String, Object> map) {
        a(map);
    }

    public void a(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get("app_id");
            if (obj != null) {
                e(String.valueOf(obj));
            }
            Object obj2 = map.get("user_name");
            if (obj2 != null) {
                c(String.valueOf(obj2));
            }
            Object obj3 = map.get("path");
            if (obj3 != null) {
                d(String.valueOf(obj3));
            }
            Object obj4 = map.get(DomainCampaignEx.KEY_BIND_ID);
            if (obj4 != null) {
                a(String.valueOf(obj4));
            }
            Object obj5 = map.get("universal_link");
            if (obj5 != null) {
                b(String.valueOf(obj5));
            }
        }
    }

    public Context b() {
        return this.f41212a;
    }

    public String c() {
        return this.f41214c;
    }

    public String d() {
        return this.f41215d;
    }

    public String e() {
        return this.f41213b;
    }

    public void b(String str) {
        this.f41217f = str;
    }

    public void c(String str) {
        this.f41214c = str;
    }

    public void d(String str) {
        this.f41215d = str;
    }

    public void e(String str) {
        this.f41213b = str;
    }

    public void a(Context context) {
        this.f41212a = context;
    }

    public String a() {
        return this.f41216e;
    }

    public void a(String str) {
        this.f41216e = str;
    }
}
