package com.fyber.marketplace.fairbid.impl;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.config.k;
import com.fyber.inneractive.sdk.config.u;
import com.fyber.inneractive.sdk.config.v;
import com.fyber.inneractive.sdk.config.w;
import com.fyber.inneractive.sdk.dv.j;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.ignite.h;
import com.fyber.inneractive.sdk.ignite.l;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.o;
import com.fyber.inneractive.sdk.util.z0;
import com.ironsource.C3626ne;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements r1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f19071a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f19072b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.serverapi.d f19073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f19074d;

    public g(com.fyber.inneractive.sdk.serverapi.c cVar) {
        this.f19073c = cVar;
    }

    public static JSONObject a(HashMap map, f... fVarArr) {
        JSONObject jSONObject = new JSONObject();
        for (f fVar : fVarArr) {
            String str = (String) map.get(fVar.marketPlaceParam);
            if (!TextUtils.isEmpty(str)) {
                try {
                    Object objA = a(fVar.type, str);
                    if (objA != null) {
                        jSONObject.put(fVar.fairBidParam, objA);
                    }
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject;
    }

    @Override // r1.b
    public final String getAdvertisingId() {
        w wVar = u.f15434a;
        v vVar = wVar.f15442b;
        if (vVar != null ? vVar.f15440c : false) {
            return null;
        }
        ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).getClass();
        int i10 = k.f15345a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.device");
        if (!TextUtils.isEmpty(property)) {
            return property;
        }
        v vVar2 = wVar.f15442b;
        if (vVar2 != null) {
            return vVar2.f15438a;
        }
        return null;
    }

    @Override // r1.b
    public final String getAmazonAdvertisingId() {
        w wVar = u.f15434a;
        v vVar = wVar.f15442b;
        if (!(vVar != null ? vVar.f15440c : false)) {
            return null;
        }
        ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).getClass();
        int i10 = k.f15345a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.device");
        if (!TextUtils.isEmpty(property)) {
            return property;
        }
        v vVar2 = wVar.f15442b;
        if (vVar2 != null) {
            return vVar2.f15438a;
        }
        return null;
    }

    @Override // r1.b
    public final String getAppVersion() {
        ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).getClass();
        return com.fyber.inneractive.sdk.util.k.l();
    }

    @Override // r1.b
    public final String getBundleId() {
        ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).getClass();
        return o.f18820a.getPackageName();
    }

    @Override // r1.b
    public final String getCarrier() {
        return ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).a();
    }

    @Override // r1.b
    public final String getDeviceModel() {
        ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).getClass();
        return com.fyber.inneractive.sdk.util.k.j();
    }

    @Override // r1.b
    public final r getFeatureProvider(String str) {
        return (r) this.f19071a.get(str);
    }

    @Override // r1.b
    public final int getHeight() {
        ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).getClass();
        return o.c(o.d());
    }

    @Override // r1.b
    public final String getHorizontalAccuracy() {
        return null;
    }

    @Override // r1.b
    public final List getInputLanguages() {
        ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).getClass();
        return IAConfigManager.O.f15245p;
    }

    @Override // r1.b
    public final String getLanguage() {
        ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).getClass();
        return IAConfigManager.O.f15244o;
    }

    @Override // r1.b
    public final String getLatitudeLongitude() {
        return null;
    }

    @Override // r1.b
    public final JSONObject getMarketplaceEntry() {
        HashMap map = new HashMap();
        ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).a(this.f19074d, map);
        if (!InneractiveAdManager.isCurrentUserAChild()) {
            String str = f.KEY_COUNTRY_CODE.marketPlaceParam;
            ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).getClass();
            map.put(str, com.fyber.inneractive.sdk.util.k.i());
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("client_params", a(map, f.KEY_TIME_OF_DAY));
        } catch (Exception unused) {
        }
        try {
            jSONObject.put("device_params", a(map, f.KEY_AVAILABLE_DISK_SPACE, f.KEY_DO_NOT_DISTURB, f.KEY_AIRPLANE_MODE, f.KEY_ANDROID_LEVEL, f.KEY_IS_MUTED, f.KEY_HEADSET, f.KEY_BATTERY_CONNECTED, f.KEY_BATTERY_LEVEL, f.KEY_BLUETOOTH_CONNECTED, f.KEY_LOW_POWER_MODE, f.KEY_COUNTRY_CODE, f.KEY_DARK_MODE, f.KEY_TOTAL_DISK_SPACE, f.KEY_MEDIA_MUTED, f.KEY_AD_SERVICES_VERSION));
        } catch (Exception unused2) {
        }
        try {
            jSONObject.put("content_params", a(map, f.KEY_LAST_BUNDLE_SHOWED, f.KEY_LAST_DOMAIN_SHOWED));
        } catch (Exception unused3) {
        }
        r rVarA = r.a();
        this.f19071a.put(this.f19074d, rVarA);
        rVarA.a(false, this.f19074d);
        JSONArray jSONArrayA = com.fyber.inneractive.sdk.config.global.g.a(rVarA.f15333b, true);
        IAlog.a("%s: active experiments json set = %s", "SupportedFeaturesProvider", jSONArrayA);
        if (jSONArrayA != null && jSONArrayA.length() > 0) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(C3626ne.f38499d, jSONArrayA);
            } catch (Exception unused4) {
            }
            try {
                jSONObject.put("sdk_experiments", jSONObject2);
            } catch (Exception unused5) {
            }
        }
        com.fyber.inneractive.sdk.serverapi.d dVar = this.f19073c;
        String str2 = this.f19074d;
        ((com.fyber.inneractive.sdk.serverapi.c) dVar).getClass();
        IAConfigManager iAConfigManager = IAConfigManager.O;
        j jVarA = iAConfigManager.G.a(com.fyber.inneractive.sdk.serverapi.b.a(str2));
        String str3 = this.f19074d;
        if (jVarA != null) {
            this.f19072b.put(str3, jVarA);
            try {
                jSONObject.put("gdem_signal", jVarA.f15481a.getQuery());
            } catch (JSONException unused6) {
            }
        }
        ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).getClass();
        StringBuilder sb2 = new StringBuilder("2.2.0-Android-8.4.0");
        if (!TextUtils.isEmpty(InneractiveAdManager.getDevPlatform())) {
            sb2.append('-');
            sb2.append(InneractiveAdManager.getDevPlatform());
        }
        try {
            jSONObject.put("version", sb2.toString());
        } catch (JSONException unused7) {
        }
        h hVar = iAConfigManager.E;
        if (hVar != null) {
            l lVar = hVar.f16017p;
            String strI = lVar != null ? lVar.f82585a.i() : null;
            l lVar2 = hVar.f16017p;
            String strD = lVar2 != null ? lVar2.f82585a.d() : null;
            JSONObject jSONObject3 = new JSONObject();
            if (!TextUtils.isEmpty(strI) && !TextUtils.isEmpty(strD)) {
                try {
                    jSONObject3.put("version", strI);
                } catch (JSONException unused8) {
                }
                try {
                    jSONObject3.put("package_name", strD);
                } catch (JSONException unused9) {
                }
                try {
                    jSONObject.put("ignite_params", jSONObject3);
                } catch (Exception unused10) {
                }
            }
        }
        IAConfigManager.b();
        com.fyber.inneractive.sdk.topics.b bVar = iAConfigManager.F;
        if (bVar.f18720i.get() && IAConfigManager.f()) {
            JSONArray jSONArrayB = bVar.b();
            if (jSONArrayB != null) {
                try {
                    jSONObject.put("topics", jSONArrayB);
                } catch (Exception unused11) {
                }
            }
            JSONArray jSONArrayA2 = bVar.a();
            if (jSONArrayA2 != null) {
                try {
                    jSONObject.put("encrypted_topics", jSONArrayA2);
                } catch (Exception unused12) {
                }
            }
        }
        IAlog.a("getMarketplaceEntry:Json object - %s", jSONObject.toString());
        return jSONObject;
    }

    @Override // r1.b
    public final String getMobileCountryCode() {
        String str = ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).f18710b;
        return str == null ? "" : str.substring(0, Math.min(3, str.length()));
    }

    @Override // r1.b
    public final String getMobileNetworkCode() {
        String str = ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).f18710b;
        return str == null ? "" : str.substring(Math.min(3, str.length()));
    }

    @Override // r1.b
    public final String getNetwork() {
        ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).getClass();
        z0 z0VarA = z0.a();
        IAlog.a("ExchangeRequestParamsProvider: getNetwork : type: %s value: %s", z0VarA, z0VarA.b());
        return z0VarA.b();
    }

    @Override // r1.b
    public final List getSupportedApis() {
        ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).getClass();
        return com.fyber.inneractive.sdk.serverapi.c.f18707c;
    }

    @Override // r1.b
    public final List getSupportedProtocols() {
        ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).getClass();
        return com.fyber.inneractive.sdk.serverapi.c.f18708d;
    }

    @Override // r1.b
    public final int getSupportedTypesBitwise() {
        this.f19073c.getClass();
        return 372;
    }

    @Override // r1.b
    public final String getTimeAccuracy() {
        return null;
    }

    @Override // r1.b
    public final String getVerticalAccuracy() {
        return null;
    }

    @Override // r1.b
    public final int getWidth() {
        ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).getClass();
        return o.c(o.e());
    }

    @Override // r1.b
    public final j getWrapperQueryInfo(String str) {
        j jVar = (j) this.f19072b.get(this.f19074d);
        this.f19072b.remove(this.f19074d);
        return jVar;
    }

    @Override // r1.b
    public final boolean hasAmazonAdvertisingId() {
        v vVar = u.f15434a.f15442b;
        if (vVar != null) {
            return vVar.f15440c;
        }
        return false;
    }

    @Override // r1.b
    public final Boolean isLimitTrackingEnabled() {
        ((com.fyber.inneractive.sdk.serverapi.c) this.f19073c).getClass();
        v vVar = u.f15434a.f15442b;
        return Boolean.valueOf(vVar != null ? vVar.f15439b : false);
    }

    public static Object a(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String string = obj.toString();
        if (TextUtils.equals(string, Integer.class.toString())) {
            try {
                return Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        if (TextUtils.equals(string, String.class.toString())) {
            return str;
        }
        if (TextUtils.equals(string, Boolean.class.toString())) {
            if (str.equalsIgnoreCase("1")) {
                return Boolean.TRUE;
            }
            if (str.equalsIgnoreCase("0")) {
                return Boolean.FALSE;
            }
        }
        return null;
    }
}
