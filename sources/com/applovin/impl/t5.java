package com.applovin.impl;

import android.app.ActivityManager;
import android.net.Uri;
import android.os.SystemClock;
import com.applovin.impl.d6;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.network.a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u4;
import com.applovin.impl.v;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.google.android.gms.security.ProviderInstaller;
import com.ironsource.N6;
import com.kpadplayer.sdk.consent.ConsentUtil;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class t5 extends i5 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final AtomicBoolean f9526j = new AtomicBoolean();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f9527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f9528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f9529i;

    public interface b {
        void a(JSONObject jSONObject);
    }

    private class c extends i5 {
        public c(com.applovin.impl.sdk.k kVar) {
            super("TaskTimeoutFetchBasicSettings", kVar, true);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t5.this.f9529i != null) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f7610c.b(this.f7609b, "Timing out fetch basic settings...");
                }
                t5.this.a(new JSONObject());
            }
        }
    }

    public t5(int i10, com.applovin.impl.sdk.k kVar, b bVar) {
        super("TaskFetchBasicSettings", kVar, true);
        this.f9528h = new Object();
        this.f9527g = i10;
        this.f9529i = bVar;
    }

    private HashMap b(String str) {
        return a(str, 0L, 0, null, null);
    }

    private String f() {
        return r0.a((String) this.f7608a.a(x4.f9885k0), "5.0/i", b());
    }

    private String g() {
        return r0.a((String) this.f7608a.a(x4.f9876j0), "5.0/i", b());
    }

    protected JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            com.applovin.impl.sdk.k kVar = this.f7608a;
            x4 x4Var = x4.f10012z5;
            if (((Boolean) kVar.a(x4Var)).booleanValue() || ((Boolean) this.f7608a.a(x4Var)).booleanValue()) {
                jSONObject.put("rid", UUID.randomUUID().toString());
            }
            jSONObject.put("sdk_version", AppLovinSdk.VERSION);
            JsonUtils.putStringIfValid(jSONObject, "ad_review_sdk_version", j.b());
            jSONObject.put("init_count", this.f9527g);
            jSONObject.put("server_installed_at", this.f7608a.a(x4.f9918o));
            if (this.f7608a.C0()) {
                jSONObject.put("first_install", true);
            }
            if (!this.f7608a.z0()) {
                jSONObject.put("first_install_v2", true);
            }
            JsonUtils.putStringIfValid(jSONObject, "process_name", n7.c(a()));
            JsonUtils.putBooleanIfValid(jSONObject, "is_main_process", n7.i(a()));
            JsonUtils.putStringIfValid(jSONObject, "plugin_version", (String) this.f7608a.a(x4.L3));
            JsonUtils.putStringIfValid(jSONObject, "mediation_provider", this.f7608a.V());
            JsonUtils.putStringIfValid(jSONObject, "mediation_provider_v2", this.f7608a.C());
            jSONObject.put("installed_mediation_adapters", w3.b(this.f7608a));
            Map mapG = this.f7608a.A().G();
            jSONObject.put("package_name", mapG.get("package_name"));
            jSONObject.put("app_version", mapG.get("app_version"));
            jSONObject.put("debug", mapG.get("debug"));
            jSONObject.put("tg", mapG.get("tg"));
            jSONObject.put("target_sdk", mapG.get("target_sdk"));
            jSONObject.put(SDKAnalyticsEvents.PARAMETER_SESSION_ID, mapG.get(SDKAnalyticsEvents.PARAMETER_SESSION_ID));
            List list = (List) mapG.get("application_start_info");
            if (!CollectionUtils.isEmpty(list)) {
                JsonUtils.putJsonArray(jSONObject, "application_start_info", new JSONArray((Collection) list));
            }
            List list2 = (List) mapG.get("application_exit_info");
            if (!CollectionUtils.isEmpty(list2)) {
                JsonUtils.putJsonArray(jSONObject, "application_exit_info", new JSONArray((Collection) list2));
            }
            List<String> adUnitIds = this.f7608a.J() != null ? this.f7608a.J().getAdUnitIds() : null;
            if (adUnitIds != null && adUnitIds.size() > 0) {
                List<String> listRemoveTrimmedEmptyStrings = CollectionUtils.removeTrimmedEmptyStrings(adUnitIds);
                jSONObject.put("ad_unit_ids", CollectionUtils.implode(listRemoveTrimmedEmptyStrings, listRemoveTrimmedEmptyStrings.size()));
            }
            jSONObject.put(AndroidTcfDataSource.TCF_TCSTRING_KEY, mapG.get(AndroidTcfDataSource.TCF_TCSTRING_KEY));
            jSONObject.put(ConsentUtil.IABTCF_gdprApplies, mapG.get(ConsentUtil.IABTCF_gdprApplies));
            Object obj = mapG.get("IABTCF_AddtlConsent");
            if (obj instanceof String) {
                JsonUtils.putStringIfValid(jSONObject, "IABTCF_AddtlConsent", (String) obj);
            }
            jSONObject.put("consent_flow_info", this.f7608a.x().b());
            Map mapN = this.f7608a.A().N();
            jSONObject.put(N6.H, mapN.get(N6.H));
            jSONObject.put(N6.F, mapN.get(N6.F));
            jSONObject.put("locale", mapN.get("locale"));
            jSONObject.put("brand", mapN.get("brand"));
            jSONObject.put("brand_name", mapN.get("brand_name"));
            jSONObject.put("hardware", mapN.get("hardware"));
            jSONObject.put("model", mapN.get("model"));
            jSONObject.put("revision", mapN.get("revision"));
            jSONObject.put("is_tablet", mapN.get("is_tablet"));
            jSONObject.put("screen_size_in", mapN.get("screen_size_in"));
            jSONObject.put("supported_abis", mapN.get("supported_abis"));
            Object obj2 = mapN.get("video_decoders");
            if (obj2 != null) {
                jSONObject.put("video_decoders", obj2);
            }
            if (((Boolean) this.f7608a.a(x4.W3)).booleanValue()) {
                jSONObject.put("mtl", this.f7608a.m0().getLastTrimMemoryLevel());
            }
            try {
                ActivityManager activityManager = (ActivityManager) com.applovin.impl.sdk.k.o().getSystemService("activity");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                if (activityManager != null) {
                    activityManager.getMemoryInfo(memoryInfo);
                    jSONObject.put("fm", memoryInfo.availMem);
                    jSONObject.put("tm", memoryInfo.totalMem);
                    jSONObject.put("lmt", memoryInfo.threshold);
                    jSONObject.put("lm", memoryInfo.lowMemory);
                }
            } catch (Throwable unused) {
            }
            v.a aVarF = this.f7608a.A().f();
            jSONObject.put("dnt", aVarF.c());
            jSONObject.put("dnt_code", aVarF.b().b());
            Boolean boolB = p0.c().b(a());
            if (((Boolean) this.f7608a.a(x4.G3)).booleanValue() && StringUtils.isValidString(aVarF.a()) && !Boolean.TRUE.equals(boolB)) {
                jSONObject.put("idfa", aVarF.a());
            }
            l.b bVarH = this.f7608a.A().H();
            if (((Boolean) this.f7608a.a(x4.f10010z3)).booleanValue() && bVarH != null && !Boolean.TRUE.equals(boolB)) {
                jSONObject.put("idfv", bVarH.f9287a);
                jSONObject.put("idfv_scope", bVarH.f9288b);
            }
            if (((Boolean) this.f7608a.a(x4.C3)).booleanValue()) {
                jSONObject.put("compass_random_token", this.f7608a.u());
            }
            if (((Boolean) this.f7608a.a(x4.E3)).booleanValue()) {
                jSONObject.put("applovin_random_token", this.f7608a.h0());
            }
            if (((Boolean) this.f7608a.a(x4.I3)).booleanValue()) {
                JsonUtils.putStringIfValid(jSONObject, "art", this.f7608a.r());
            }
            JsonUtils.putStringIfValid(jSONObject, "eventid", this.f7608a.E());
            if (this.f7608a.s0().c()) {
                jSONObject.put("test_mode", true);
            }
            List listB = this.f7608a.s0().b();
            if (listB != null && !listB.isEmpty()) {
                jSONObject.put("test_mode_networks", listB);
            }
            jSONObject.put("sdk_extra_parameters", new JSONObject(this.f7608a.n0().getExtraParameters()));
            Map mapK0 = this.f7608a.k0();
            if (!CollectionUtils.isEmpty(mapK0)) {
                jSONObject.put("segments", new JSONObject(mapK0));
            }
        } catch (JSONException e10) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Failed to create JSON body", e10);
            }
            this.f7608a.D().a(this.f7609b, "createJSONBody", e10);
        }
        return jSONObject;
    }

    protected Map h() {
        HashMap map = new HashMap();
        if (!((Boolean) this.f7608a.a(x4.A5)).booleanValue() && !((Boolean) this.f7608a.a(x4.f10012z5)).booleanValue()) {
            map.put("rid", UUID.randomUUID().toString());
        }
        if (!((Boolean) this.f7608a.a(x4.f9890k5)).booleanValue()) {
            map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f7608a.i0());
        }
        CollectionUtils.putStringIfValid("connectEventKey", this.f7608a.q(), map);
        Boolean boolB = p0.b().b(a());
        if (boolB != null) {
            map.put("huc", boolB.toString());
        }
        Boolean boolB2 = p0.c().b(a());
        if (boolB2 != null) {
            map.put("aru", boolB2.toString());
        }
        Boolean boolB3 = p0.a().b(a());
        if (boolB3 != null) {
            map.put("dns", boolB3.toString());
        }
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!o0.i() && f9526j.compareAndSet(false, true)) {
            try {
                ProviderInstaller.installIfNeeded(com.applovin.impl.sdk.k.o());
            } catch (Throwable th) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f7610c.a(this.f7609b, "Cannot update security provider", th);
                }
            }
        }
        this.f7608a.v0().d(d2.f7107g, b(g()));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Map mapH = h();
        a.C0149a c0149aB = com.applovin.impl.sdk.network.a.a(this.f7608a).b(g()).a(f()).b(mapH).a(e()).b(((Boolean) this.f7608a.a(x4.L5)).booleanValue()).c("POST").a((Object) new JSONObject()).a(((Integer) this.f7608a.a(x4.f9816c3)).intValue()).b(((Integer) this.f7608a.a(x4.f9843f3)).intValue());
        com.applovin.impl.sdk.k kVar = this.f7608a;
        x4 x4Var = x4.f9807b3;
        com.applovin.impl.sdk.network.a aVarA = c0149aB.c(((Integer) kVar.a(x4Var)).intValue()).e(((Boolean) this.f7608a.a(x4.f9922o3)).booleanValue()).a(u4.a.a(((Integer) this.f7608a.a(x4.f9932p5)).intValue())).f(true).a();
        this.f7608a.q0().a(new c(this.f7608a), d6.b.TIMEOUT, ((long) ((Integer) this.f7608a.a(x4Var)).intValue()) + 250);
        a aVar = new a(aVarA, this.f7608a, d(), jElapsedRealtime);
        aVar.c(x4.f9876j0);
        aVar.b(x4.f9885k0);
        this.f7608a.q0().a(aVar);
    }

    class a extends l6 {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ long f9530m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar, boolean z10, long j10) {
            super(aVar, kVar, z10);
            this.f9530m = j10;
        }

        @Override // com.applovin.impl.l6, com.applovin.impl.q0.e
        public void a(String str, JSONObject jSONObject, int i10) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f9530m;
            t5.this.a(jSONObject);
            this.f7608a.v0().d(d2.f7109h, t5.this.a(str, jElapsedRealtime, i10, jSONObject, null));
        }

        @Override // com.applovin.impl.l6, com.applovin.impl.q0.e
        public void a(String str, int i10, String str2, JSONObject jSONObject) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.b(this.f7609b, "Unable to fetch basic SDK settings: server returned " + i10);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f9530m;
            t5.this.a(jSONObject != null ? jSONObject : new JSONObject());
            this.f7608a.v0().d(d2.f7111i, t5.this.a(str, jElapsedRealtime, i10, jSONObject, str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap a(String str, long j10, int i10, JSONObject jSONObject, String str2) {
        Uri uriBuild = Uri.parse(str).buildUpon().clearQuery().build();
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putString(jSONObject2, "domain", uriBuild.getHost());
        if (jSONObject != null) {
            JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "signal_providers", null);
            JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "auto_init_adapters", null);
            if (jSONArray != null) {
                JsonUtils.putInt(jSONObject2, "signal_provider_count", jSONArray.length());
            }
            if (jSONArray2 != null) {
                JsonUtils.putInt(jSONObject2, "auto_init_adapter_count", jSONArray2.length());
            }
        }
        HashMap map = new HashMap();
        map.put("attempt_number", Integer.toString(this.f9527g));
        map.put("error_message", str2);
        map.put("url", uriBuild.toString());
        map.put("details", jSONObject2.toString());
        map.put("duration_ms", Long.toString(j10));
        map.put("code", Integer.toString(i10));
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        b bVar;
        synchronized (this.f9528h) {
            bVar = this.f9529i;
            this.f9529i = null;
        }
        if (bVar != null) {
            bVar.a(jSONObject);
        }
    }
}
