package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.network.a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u4;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r5 extends i5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final u f8880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f8881h;

    public r5(u uVar, String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
        this.f8880g = uVar;
        this.f8881h = kVar.b();
    }

    private Map g() {
        HashMap map = new HashMap(3);
        map.put("AppLovin-Zone-Id", this.f8880g.e());
        if (this.f8880g.f() != null) {
            map.put("AppLovin-Ad-Size", this.f8880g.f().getLabel());
        }
        if (this.f8880g.g() != null) {
            map.put("AppLovin-Ad-Type", this.f8880g.g().getLabel());
        }
        return map;
    }

    protected abstract i5 a(JSONObject jSONObject);

    protected void a(int i10, String str) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.b(this.f7609b, "Unable to fetch " + this.f8880g + " ad: server returned " + i10);
        }
        this.f7608a.g().a(d2.f7145z, this.f8880g, new AppLovinError(i10, str));
    }

    protected void b(JSONObject jSONObject) {
        r0.c(jSONObject, this.f7608a);
        r0.b(jSONObject, this.f7608a);
        r0.a(jSONObject, this.f7608a);
        u.a(jSONObject);
        this.f7608a.q0().a(a(jSONObject));
    }

    protected abstract String e();

    protected abstract String f();

    protected Map h() {
        HashMap map = new HashMap(4);
        map.put("zone_id", this.f8880g.e());
        if (this.f8880g.f() != null) {
            map.put(TJAdUnitConstants.String.SIZE, this.f8880g.f().getLabel());
        }
        if (this.f8880g.g() != null) {
            map.put("require", this.f8880g.g().getLabel());
        }
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        u4.a aVarA;
        Map map;
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Fetching next ad of zone: " + this.f8880g);
        }
        if (((Boolean) this.f7608a.a(x4.T3)).booleanValue() && n7.k() && com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "User is connected to a VPN");
        }
        n7.a(this.f7608a, this.f7609b);
        this.f7608a.g().a(d2.f7141x, this.f8880g, (AppLovinError) null);
        try {
            JSONObject andResetCustomPostBody = this.f7608a.k().getAndResetCustomPostBody();
            String str = "POST";
            if (((Boolean) this.f7608a.a(x4.f9861h3)).booleanValue()) {
                aVarA = u4.a.a(((Integer) this.f7608a.a(x4.f9956s5)).intValue());
                JSONObject jSONObject = new JSONObject(this.f7608a.A().a(h(), false, true));
                map = new HashMap();
                if (!((Boolean) this.f7608a.a(x4.D5)).booleanValue() && !((Boolean) this.f7608a.a(x4.f10012z5)).booleanValue()) {
                    map.put("rid", UUID.randomUUID().toString());
                }
                if (!((Boolean) this.f7608a.a(x4.f9890k5)).booleanValue()) {
                    map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f7608a.i0());
                }
                JsonUtils.putAll(jSONObject, andResetCustomPostBody);
                andResetCustomPostBody = jSONObject;
            } else {
                u4.a aVarA2 = u4.a.a(((Integer) this.f7608a.a(x4.f9964t5)).intValue());
                Map mapA = n7.a(this.f7608a.A().a(h(), false, false));
                if (!((Boolean) this.f7608a.a(x4.M6)).booleanValue()) {
                    mapA.remove("video_decoders");
                }
                if (andResetCustomPostBody == null) {
                    str = "GET";
                    andResetCustomPostBody = null;
                }
                aVarA = aVarA2;
                map = mapA;
            }
            if (n7.h(a()) || n7.j(a())) {
                map.putAll(this.f7608a.k().getAndResetCustomQueryParams());
            }
            if (StringUtils.isValidString(this.f8881h)) {
                map.put("sts", this.f8881h);
            }
            a.C0149a c0149aF = com.applovin.impl.sdk.network.a.a(this.f7608a).b(f()).a(e()).b(map).c(str).a(g()).a((Object) new JSONObject()).a(((Integer) this.f7608a.a(x4.W2)).intValue()).c(((Boolean) this.f7608a.a(x4.X2)).booleanValue()).d(((Boolean) this.f7608a.a(x4.Y2)).booleanValue()).c(((Integer) this.f7608a.a(x4.V2)).intValue()).a(aVarA).f(true);
            if (andResetCustomPostBody != null) {
                c0149aF.a(andResetCustomPostBody);
                c0149aF.b(((Boolean) this.f7608a.a(x4.N5)).booleanValue());
            }
            a aVar = new a(c0149aF.a(), this.f7608a);
            aVar.c(x4.f9894l0);
            aVar.b(x4.f9903m0);
            this.f7608a.q0().a(aVar);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Unable to fetch ad for zone id: " + this.f8880g, th);
            }
            a(0, th.getMessage());
        }
    }

    class a extends l6 {
        a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
            super(aVar, kVar);
        }

        @Override // com.applovin.impl.l6, com.applovin.impl.q0.e
        public void a(String str, JSONObject jSONObject, int i10) {
            if (i10 == 200) {
                JsonUtils.putLong(jSONObject, "ad_fetch_latency_millis", this.f7804l.a());
                JsonUtils.putLong(jSONObject, "ad_fetch_response_size", this.f7804l.b());
                HashMap map = new HashMap(5);
                CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), map);
                CollectionUtils.putStringIfValid("code", String.valueOf(i10), map);
                CollectionUtils.putStringIfValid("ad_zone_id", r5.this.f8880g.e(), map);
                CollectionUtils.putStringIfValid("latency_ms", String.valueOf(this.f7804l.a()), map);
                CollectionUtils.putStringIfValid("response_size", String.valueOf(this.f7804l.b()), map);
                this.f7608a.g().d(d2.f7143y, map);
                r5.this.b(jSONObject);
                return;
            }
            r5.this.a(i10, MaxAdapterError.NO_FILL.getErrorMessage());
        }

        @Override // com.applovin.impl.l6, com.applovin.impl.q0.e
        public void a(String str, int i10, String str2, JSONObject jSONObject) {
            r5.this.a(i10, str2);
            this.f7608a.D().a("fetchAd", str, i10, str2);
        }
    }
}
