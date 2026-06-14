package com.mbridge.msdk.config.component.info.provider;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.C3411b4;
import com.ironsource.N6;
import com.ironsource.sdk.controller.f;
import com.mbridge.msdk.config.component.info.provider.subprovider.b;
import com.mbridge.msdk.config.component.info.provider.subprovider.c;
import com.mbridge.msdk.config.component.info.provider.subprovider.d;
import com.mbridge.msdk.config.component.info.provider.subprovider.e;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.MBConfiguration;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<String, Object> f40733j = new HashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map<String, Object> f40734k = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f40735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.config.component.info.provider.subprovider.a f40738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e f40739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f40740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f40741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f40742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.info.provider.listener.a f40743i = new com.mbridge.msdk.config.component.info.provider.listener.a() { // from class: l5.a
        @Override // com.mbridge.msdk.config.component.info.provider.listener.a
        public final void a(Map map) {
            com.mbridge.msdk.config.component.info.provider.a.a(map);
        }
    };

    public a(int i10, int i11, int i12) {
        this.f40735a = i10;
        this.f40736b = i11;
        this.f40737c = i12;
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Map map) {
        if (map != null) {
            if (map.containsKey(f.b.f39140c)) {
                f40734k.put(N6.V0, map.get(f.b.f39140c));
            }
            if (map.containsKey("adIdB64")) {
                f40734k.put("gaid2", map.get("adIdB64"));
            }
            if (map.containsKey("adIdLimit")) {
                f40734k.put("adid_litmit", map.get("adIdLimit"));
            }
            if (map.containsKey("amazonIdInfo")) {
                Map<String, Object> map2 = f40734k;
                map2.put("az_aid_info", map.get("amazonIdInfoB64"));
                map2.put("az_aid_info_origin", map.get("amazonIdInfo"));
            }
        }
    }

    public void c() {
        Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
        if (this.f40735a == 1) {
            this.f40738d = new com.mbridge.msdk.config.component.info.provider.subprovider.a(contextD, this.f40743i);
        }
        if (this.f40736b == 1) {
            this.f40739e = new e(contextD);
        }
        this.f40740f = new c();
        this.f40741g = new d();
        this.f40742h = new b(contextD);
    }

    public Map<String, Object> b() {
        HashMap map = new HashMap();
        try {
            Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
            if (this.f40736b == 1) {
                map.put("c1", this.f40740f.e(contextD));
                map.put("language", this.f40740f.a(contextD));
                map.put("orientation", Integer.valueOf(this.f40740f.j(contextD)));
                map.put(C3411b4.j.f36727q0, this.f40740f.k(contextD));
                map.put("play_service_enable", Integer.valueOf(this.f40740f.m()));
                map.put("withGP", Integer.valueOf(this.f40740f.l()));
                map.put("networkType", Integer.valueOf(this.f40742h.c()));
                map.put("network_str", this.f40742h.d());
                map.put("vpn", Integer.valueOf(this.f40742h.e()));
            }
            if (this.f40737c == 1) {
                map.put("isLPM", Integer.valueOf(this.f40741g.d(contextD)));
                map.put("mobilePowerValue", Integer.valueOf(this.f40741g.d(contextD)));
                Map<String, Object> mapA = this.f40741g.a(contextD);
                map.put("mobileIsCharging", mapA.get("charging"));
                map.put("mobilePowerValue", mapA.get(C3411b4.j.Y));
                map.put(N6.f35404i0, this.f40741g.b(contextD));
            }
        } catch (Throwable th) {
            q0.b("DeviceInfoProvider", th.getMessage(), th);
        }
        return map;
    }

    public Map<String, Object> a() {
        Map<String, Object> mapA;
        String str = "";
        Map<String, Object> map = f40733j;
        if (!map.isEmpty()) {
            Map<String, Object> map2 = f40734k;
            if (!map2.isEmpty()) {
                map.putAll(map2);
            }
            return map;
        }
        try {
            Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
            map.put(C3411b4.j.f36726q, MBConfiguration.SDK_VERSION);
            map.put(N6.H, "1");
            map.put("package_name", contextD.getPackageName());
            map.put("app_version_name", this.f40740f.d(contextD));
            map.put("app_version_code", Integer.valueOf(this.f40740f.c(contextD)));
            map.put("version_flag", "1");
            map.put("dyview_type", "1");
            map.put("pkg_source", this.f40740f.a(contextD, contextD.getPackageName()));
            map.put("http_req", "2");
            map.put("unknown_source", Integer.valueOf(this.f40740f.i()));
            if (this.f40736b == 1) {
                map.put("osVersion", this.f40740f.g());
                map.put("model", this.f40740f.f());
                map.put("brand", this.f40740f.a());
                map.put("manufacturer", this.f40740f.d());
                map.put(TJAdUnitConstants.String.USER_AGENT, this.f40739e.c());
                map.put("cpuType", this.f40740f.h());
                map.put("screenSize", this.f40740f.h(contextD) + "x" + this.f40740f.f(contextD));
                map.put("hm", "");
                Map<String, Object> mapE = this.f40740f.e();
                if (mapE != null && !mapE.isEmpty()) {
                    map.put("deviceMemoryTotal", mapE.get("totalMem"));
                    map.put("memory_free", mapE.get(N6.f35445w));
                }
                map.put("hasWXOpenSDK", Integer.valueOf(this.f40740f.n()));
                map.put("hasWX", Integer.valueOf(this.f40740f.n(contextD)));
                map.put("wxApiVersion", Integer.valueOf(this.f40740f.j()));
                map.put("weChatSupportApi", Integer.valueOf(this.f40740f.a(com.mbridge.msdk.foundation.controller.c.n().h())));
                map.put("u3", Long.valueOf(this.f40740f.b()));
                map.put("simu", Integer.valueOf(this.f40740f.k()));
                Map<String, String> mapI = this.f40740f.i(contextD);
                if (mapI != null && !mapI.isEmpty()) {
                    String str2 = mapI.get("mnc");
                    String str3 = mapI.get("mcc");
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "";
                    }
                    map.put("mnc", str2);
                    if (!TextUtils.isEmpty(str3)) {
                        str = str3;
                    }
                    map.put("mcc", str);
                }
                map.put("harmony_info", this.f40740f.c());
                map.put("is_pad", Boolean.valueOf(this.f40740f.m(contextD)));
                map.put("time_format", this.f40740f.l(contextD));
                map.put("app_target_sdk_version", Integer.valueOf(this.f40740f.b(contextD)));
            }
            if (this.f40737c == 1) {
                map.put("font", Float.valueOf(this.f40741g.c(contextD)));
                map.put("timeZone", this.f40741g.b());
                Map<String, Object> mapA2 = this.f40741g.a();
                if (mapA2 != null && !mapA2.isEmpty()) {
                    map.put("mobileCapacity", mapA2.get("totalSpace"));
                    map.put("remainder", mapA2.get("freeExternalSize"));
                }
            }
            if (this.f40735a == 1 && (mapA = this.f40738d.a()) != null && !mapA.isEmpty()) {
                map.put(N6.V0, mapA.get(f.b.f39140c));
                map.put("gaid2", mapA.get("adIdB64"));
                map.put("adid_litmit", mapA.get("adIdLimit"));
                map.put("az_aid_info", mapA.get("amazonIdInfoB64"));
                map.put("az_aid_info_origin", mapA.get("amazonIdInfo"));
            }
        } catch (Throwable th) {
            q0.b("DeviceInfoProvider", th.getMessage(), th);
        }
        return f40733j;
    }

    public String a(String str) {
        Map<String, Object> map = f40733j;
        if (!map.isEmpty()) {
            Map<String, Object> map2 = f40734k;
            if (!map2.isEmpty()) {
                map.putAll(map2);
            }
        }
        if (map.containsKey(str)) {
            return String.valueOf(map.get(str));
        }
        Map<String, Object> map3 = f40734k;
        if (map3.containsKey(str)) {
            return String.valueOf(map3.get(str));
        }
        Map<String, Object> mapB = b();
        if (mapB.containsKey(str)) {
            return String.valueOf(mapB.get(str));
        }
        return "";
    }
}
