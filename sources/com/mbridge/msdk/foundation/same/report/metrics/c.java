package com.mbridge.msdk.foundation.same.report.metrics;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class c implements Serializable, Cloneable {
    private int A;
    private int B;
    private CampaignEx C;
    private CopyOnWriteArrayList<CampaignEx> D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f42720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Map<String, String>> f42721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Map<String, String>> f42722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, Map<String, String>> f42723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, Long> f42724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.foundation.error.b f42725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f42726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f42727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f42728i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f42729j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f42730k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f42731l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f42732m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f42733n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f42734o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f42735p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f42736q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f42737r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f42738s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f42739t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f42740u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f42741v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f42742w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f42743x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f42744y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f42745z;

    public c() {
        this.f42720a = false;
        this.f42721b = new HashMap();
        this.f42722c = new HashMap();
        this.f42723d = new HashMap();
        this.f42724e = new HashMap();
        this.f42726g = "";
        this.f42727h = new CopyOnWriteArrayList<>();
        this.f42738s = -1;
        this.f42740u = false;
        this.f42742w = false;
        this.D = new CopyOnWriteArrayList<>();
    }

    public int A() {
        return this.B;
    }

    public String B() {
        Map<String, String> map;
        if (!TextUtils.isEmpty(this.f42728i)) {
            return this.f42728i;
        }
        try {
            if (TextUtils.isEmpty(this.f42728i)) {
                String str = this.f42726g + this.f42737r;
                Map<String, Map<String, String>> map2 = this.f42721b;
                if (map2 != null && map2.containsKey(str) && (map = this.f42721b.get(str)) != null && map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID)) {
                    this.f42728i = map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
                }
            }
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                e10.printStackTrace();
            }
        }
        return this.f42728i;
    }

    public String C() {
        return this.f42733n;
    }

    public boolean D() {
        return this.f42740u;
    }

    public boolean E() {
        return this.f42742w;
    }

    public boolean F() {
        return this.f42741v;
    }

    public boolean G() {
        return this.f42720a;
    }

    public void a(boolean z10) {
        this.f42740u = z10;
    }

    public void b(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    if (!this.D.isEmpty()) {
                        this.D.clear();
                    }
                    this.D.addAll(list);
                }
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    e10.printStackTrace();
                }
            }
        }
    }

    public Map<String, String> c(String str) {
        com.mbridge.msdk.foundation.error.b bVarU;
        com.mbridge.msdk.foundation.error.b bVarU2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        e eVar = new e();
        try {
            this.f42737r = str;
            eVar.a("ts", Long.valueOf(System.currentTimeMillis()));
            if (!TextUtils.isEmpty(B())) {
                eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, B());
            }
            if (this.f42729j != 0) {
                eVar.a("adtp", Integer.valueOf(g()));
            }
            if (!TextUtils.isEmpty(s())) {
                eVar.a(CampaignEx.JSON_KEY_HB, s());
            }
            if (!TextUtils.isEmpty(l())) {
                eVar.a("bid_tk", l());
            }
            if (!TextUtils.isEmpty(str)) {
                eVar.a("key", str);
            }
            if (Arrays.asList(b.f42705a).contains(str)) {
                eVar.a("from_cache", D() ? "1" : "2");
            }
            if ("2000047".contains(str) && (bVarU2 = u()) != null) {
                eVar.a("type", Integer.valueOf(bVarU2.h()));
                eVar.a("reason", bVarU2.l());
                if (!TextUtils.isEmpty(bVarU2.m())) {
                    eVar.a("reason_d", bVarU2.m());
                    eVar.a("type_d", Integer.valueOf(bVarU2.n()));
                }
            }
            if ("2000048".contains(str) && (bVarU = u()) != null && !TextUtils.isEmpty(bVarU.m())) {
                eVar.a("type", Integer.valueOf(bVarU.n()));
                eVar.a("reason", bVarU.m());
            }
            if (this.f42729j == 296) {
                eVar.a("auto_load", j());
                eVar.a("auto_refresh", Integer.valueOf(i()));
                eVar.a("auto_refresh_interval", Integer.valueOf(k()));
                eVar.a("content_type", Integer.valueOf(p()));
                eVar.a("temp_display_type", Integer.valueOf(A()));
            }
            a(eVar);
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                e10.printStackTrace();
            }
        }
        return eVar.a();
    }

    @NonNull
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void d(String str) {
        if (this.f42724e == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f42724e.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public void e(int i10) {
        this.f42738s = i10;
    }

    public void f(String str) {
        this.f42736q = str;
    }

    public int g() {
        return this.f42729j;
    }

    public void h(String str) {
        this.f42735p = str;
    }

    public void i(String str) {
        this.f42726g = str;
    }

    public void j(String str) {
        this.f42737r = str;
    }

    public void k(String str) {
        this.f42731l = str;
    }

    public String l() {
        return this.f42730k;
    }

    public List<CampaignEx> m() {
        return this.f42727h;
    }

    public CampaignEx n() {
        return this.C;
    }

    public List<CampaignEx> o() {
        return this.D;
    }

    public int p() {
        return this.A;
    }

    public int q() {
        return this.f42738s;
    }

    public int r() {
        return this.f42739t;
    }

    public String s() {
        return this.f42735p;
    }

    public String t() {
        return this.f42726g;
    }

    public com.mbridge.msdk.foundation.error.b u() {
        return this.f42725f;
    }

    public Map<String, Map<String, String>> v() {
        return this.f42723d;
    }

    public Map<String, Map<String, String>> w() {
        return this.f42721b;
    }

    public String x() {
        return this.f42731l;
    }

    public String y() {
        return this.f42734o;
    }

    public String z() {
        return this.f42732m;
    }

    public void a(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.isEmpty()) {
                    return;
                }
                if (!this.f42727h.isEmpty()) {
                    this.f42727h.clear();
                }
                this.f42727h.addAll(list);
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    e10.printStackTrace();
                }
            }
        }
    }

    public void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String str2 = this.f42726g + str;
            Map<String, Map<String, String>> map = this.f42721b;
            if (map == null || !map.containsKey(str2)) {
                return;
            }
            this.f42721b.remove(str2);
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                e10.printStackTrace();
            }
        }
    }

    public void f(int i10) {
        this.f42739t = i10;
    }

    public void g(String str) {
        this.f42730k = str;
    }

    public int i() {
        return this.f42744y;
    }

    public String j() {
        return this.f42736q;
    }

    public int k() {
        return this.f42745z;
    }

    public void l(String str) {
        this.f42734o = str;
    }

    public void m(String str) {
        this.f42732m = str;
    }

    public void n(String str) {
        this.f42728i = str;
    }

    public void o(String str) {
        this.f42733n = str;
    }

    public void d(boolean z10) {
        this.f42743x = z10;
    }

    public void g(int i10) {
        this.B = i10;
    }

    public void d(int i10) {
        this.A = i10;
    }

    public void b(String str, e eVar) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || eVar == null) {
            return;
        }
        try {
            String str2 = this.f42726g + str;
            Map<String, Map<String, String>> map2 = this.f42722c;
            if (map2 != null) {
                if (map2.containsKey(str2) && (map = this.f42722c.get(str2)) != null) {
                    map.putAll(eVar.a());
                } else {
                    this.f42722c.put(str2, eVar.a());
                }
            }
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                e10.printStackTrace();
            }
        }
    }

    public void a(CampaignEx campaignEx) {
        this.C = campaignEx;
        if (campaignEx == null) {
            return;
        }
        try {
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.D;
            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                int i10 = 0;
                while (true) {
                    if (i10 >= this.D.size()) {
                        break;
                    }
                    if (this.D.get(i10) != null && this.D.get(i10).getId().equals(campaignEx.getId())) {
                        this.D.set(i10, campaignEx);
                        break;
                    }
                    i10++;
                }
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.f42727h;
            if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < this.f42727h.size(); i11++) {
                if (this.f42727h.get(i11) != null && this.f42727h.get(i11).getId().equals(campaignEx.getId())) {
                    this.f42727h.set(i11, campaignEx);
                    return;
                }
            }
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                e10.printStackTrace();
            }
        }
    }

    public c(boolean z10) {
        this.f42720a = false;
        this.f42721b = new HashMap();
        this.f42722c = new HashMap();
        this.f42723d = new HashMap();
        this.f42724e = new HashMap();
        this.f42726g = "";
        this.f42727h = new CopyOnWriteArrayList<>();
        this.f42738s = -1;
        this.f42740u = false;
        this.f42742w = false;
        this.D = new CopyOnWriteArrayList<>();
        this.f42720a = z10;
    }

    public long b(String str) {
        Map<String, Long> map;
        try {
            if (TextUtils.isEmpty(str) || (map = this.f42724e) == null || !map.containsKey(str)) {
                return 0L;
            }
            Long l10 = this.f42724e.get(str);
            return System.currentTimeMillis() - (l10 != null ? l10.longValue() : 0L);
        } catch (Exception e10) {
            if (!MBridgeConstans.DEBUG) {
                return 0L;
            }
            e10.printStackTrace();
            return 0L;
        }
    }

    public void a(int i10) {
        this.f42729j = i10;
    }

    public Map<String, String> a(String str) {
        return this.f42722c.containsKey(str) ? this.f42722c.remove(str) : new HashMap();
    }

    public void b(boolean z10) {
        this.f42742w = z10;
    }

    public void a(String str, e eVar) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || eVar == null) {
            return;
        }
        try {
            String str2 = this.f42726g + str;
            Map<String, Map<String, String>> map2 = this.f42721b;
            if (map2 != null) {
                if (map2.containsKey(str2) && (map = this.f42721b.get(str2)) != null) {
                    map.putAll(eVar.a());
                } else {
                    this.f42721b.put(str2, eVar.a());
                }
            }
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                e10.printStackTrace();
            }
        }
    }

    public void b(int i10) {
        this.f42744y = i10;
    }

    private void a(e eVar) {
        if ("2000126".equals(this.f42737r)) {
            String strA = com.mbridge.msdk.foundation.same.net.d.a(l());
            if (eVar != null) {
                eVar.a("dns_ty", Integer.valueOf(com.mbridge.msdk.setting.e.a().a(strA)));
                eVar.a("dns_hs", strA);
            }
        }
    }

    public void a(com.mbridge.msdk.foundation.error.b bVar) {
        this.f42725f = bVar;
    }

    public void c(boolean z10) {
        this.f42741v = z10;
    }

    public void c(int i10) {
        this.f42745z = i10;
    }
}
