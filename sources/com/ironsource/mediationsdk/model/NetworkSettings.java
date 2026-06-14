package com.ironsource.mediationsdk.model;

import android.text.TextUtils;
import com.ironsource.C3633o4;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class NetworkSettings {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f38153r = "customNetwork";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f38154s = "customNetworkPackage";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f38155t = "customNetworkAdapterName";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f38156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f38157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f38158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONObject f38159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private JSONObject f38160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private JSONObject f38161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private JSONObject f38162g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f38163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f38164i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f38165j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f38166k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f38167l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f38168m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f38169n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f38170o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f38171p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f38172q;

    public NetworkSettings(String str) {
        this.f38156a = str;
        this.f38166k = str;
        this.f38157b = str;
        this.f38171p = str;
        this.f38172q = str;
        this.f38159d = new JSONObject();
        this.f38160e = new JSONObject();
        this.f38161f = new JSONObject();
        this.f38162g = new JSONObject();
        this.f38158c = new JSONObject();
        this.f38167l = -1;
        this.f38168m = -1;
        this.f38169n = -1;
        this.f38170o = -1;
    }

    public String getAdSourceNameForEvents() {
        return this.f38164i;
    }

    public JSONObject getApplicationSettings() {
        return this.f38158c;
    }

    public int getBannerPriority() {
        return this.f38169n;
    }

    public JSONObject getBannerSettings() {
        return this.f38161f;
    }

    public String getCustomNetwork() {
        JSONObject jSONObject = this.f38158c;
        if (jSONObject != null) {
            return jSONObject.optString("customNetwork");
        }
        return null;
    }

    public String getCustomNetworkAdapterName(IronSource.a aVar) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        if (aVar == null && (jSONObject5 = this.f38158c) != null) {
            return jSONObject5.optString(f38155t);
        }
        if (aVar.equals(IronSource.a.REWARDED_VIDEO) && (jSONObject4 = this.f38159d) != null) {
            return jSONObject4.optString(f38155t);
        }
        if (aVar.equals(IronSource.a.INTERSTITIAL) && (jSONObject3 = this.f38160e) != null) {
            return jSONObject3.optString(f38155t);
        }
        if (aVar.equals(IronSource.a.BANNER) && (jSONObject2 = this.f38161f) != null) {
            return jSONObject2.optString(f38155t);
        }
        if (!aVar.equals(IronSource.a.NATIVE_AD) || (jSONObject = this.f38162g) == null) {
            return null;
        }
        return jSONObject.optString(f38155t);
    }

    public String getCustomNetworkPackage() {
        JSONObject jSONObject = this.f38158c;
        return jSONObject != null ? jSONObject.optString(f38154s, "") : "";
    }

    public int getInstanceType(IronSource.a aVar) {
        if (aVar == IronSource.a.REWARDED_VIDEO) {
            return getRewardedVideoSettings().optInt("instanceType");
        }
        if (aVar == IronSource.a.INTERSTITIAL) {
            return getInterstitialSettings().optInt("instanceType");
        }
        if (aVar == IronSource.a.BANNER) {
            return getBannerSettings().optInt("instanceType");
        }
        if (aVar == IronSource.a.NATIVE_AD) {
            return getNativeAdSettings().optInt("instanceType");
        }
        return 1;
    }

    public int getInterstitialPriority() {
        return this.f38168m;
    }

    public JSONObject getInterstitialSettings() {
        return this.f38160e;
    }

    public int getMaxAdsPerSession(IronSource.a aVar) {
        if (aVar == IronSource.a.REWARDED_VIDEO) {
            return getRewardedVideoSettings().optInt("maxAdsPerSession", 99);
        }
        if (aVar == IronSource.a.INTERSTITIAL) {
            return getInterstitialSettings().optInt("maxAdsPerSession", 99);
        }
        if (aVar == IronSource.a.BANNER) {
            return getBannerSettings().optInt("maxAdsPerSession", 99);
        }
        if (aVar == IronSource.a.NATIVE_AD) {
            return getNativeAdSettings().optInt("maxAdsPerSession", 99);
        }
        return 99;
    }

    public int getNativeAdPriority() {
        return this.f38170o;
    }

    public JSONObject getNativeAdSettings() {
        return this.f38162g;
    }

    public String getProviderDefaultInstance() {
        return this.f38171p;
    }

    public String getProviderInstanceName() {
        return this.f38166k;
    }

    public String getProviderName() {
        return this.f38156a;
    }

    public String getProviderNetworkKey() {
        return this.f38172q;
    }

    public String getProviderTypeForReflection() {
        return this.f38157b;
    }

    public int getRewardedVideoPriority() {
        return this.f38167l;
    }

    public JSONObject getRewardedVideoSettings() {
        return this.f38159d;
    }

    public String getSubProviderId() {
        return this.f38163h;
    }

    public boolean isBidder(IronSource.a aVar) {
        return !isCustomNetwork() && getInstanceType(aVar) == 2;
    }

    public boolean isCustomNetwork() {
        return !TextUtils.isEmpty(getCustomNetwork());
    }

    public boolean isIronSource() {
        return getProviderTypeForReflection().equalsIgnoreCase("IronSource");
    }

    public boolean isMultipleInstances() {
        return this.f38165j;
    }

    public void setAdSourceNameForEvents(String str) {
        this.f38164i = str;
    }

    public void setApplicationSettings(JSONObject jSONObject) {
        this.f38158c = jSONObject;
    }

    public void setBannerPriority(int i10) {
        this.f38169n = i10;
    }

    public void setBannerSettings(JSONObject jSONObject) {
        this.f38161f = jSONObject;
    }

    public void setInterstitialPriority(int i10) {
        this.f38168m = i10;
    }

    public void setInterstitialSettings(JSONObject jSONObject) {
        this.f38160e = jSONObject;
    }

    public void setIsMultipleInstances(boolean z10) {
        this.f38165j = z10;
    }

    public void setNativeAdPriority(int i10) {
        this.f38170o = i10;
    }

    public void setNativeAdSettings(JSONObject jSONObject) {
        this.f38162g = jSONObject;
    }

    public void setProviderNetworkKey(String str) {
        this.f38172q = str;
    }

    public void setRewardedVideoPriority(int i10) {
        this.f38167l = i10;
    }

    public void setRewardedVideoSettings(JSONObject jSONObject) {
        this.f38159d = jSONObject;
    }

    public void setSubProviderId(String str) {
        this.f38163h = str;
    }

    public boolean shouldEarlyInit() {
        JSONObject jSONObject = this.f38158c;
        if (jSONObject != null) {
            return jSONObject.optBoolean(IronSourceConstants.EARLY_INIT_FIELD);
        }
        return false;
    }

    public void setBannerSettings(String str, Object obj) {
        try {
            this.f38161f.put(str, obj);
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public void setInterstitialSettings(String str, Object obj) {
        try {
            this.f38160e.put(str, obj);
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public void setNativeAdSettings(String str, Object obj) {
        try {
            this.f38162g.put(str, obj);
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public void setRewardedVideoSettings(String str, Object obj) {
        try {
            this.f38159d.put(str, obj);
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public NetworkSettings(String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5) {
        this.f38156a = str;
        this.f38166k = str;
        this.f38157b = str2;
        this.f38171p = str3;
        this.f38172q = str4;
        this.f38159d = jSONObject2;
        this.f38160e = jSONObject3;
        this.f38161f = jSONObject4;
        this.f38162g = jSONObject5;
        this.f38158c = jSONObject;
        this.f38167l = -1;
        this.f38168m = -1;
        this.f38169n = -1;
        this.f38170o = -1;
    }

    public NetworkSettings(NetworkSettings networkSettings) {
        this.f38156a = networkSettings.getProviderName();
        this.f38166k = networkSettings.getProviderName();
        this.f38157b = networkSettings.getProviderTypeForReflection();
        this.f38159d = networkSettings.getRewardedVideoSettings();
        this.f38160e = networkSettings.getInterstitialSettings();
        this.f38161f = networkSettings.getBannerSettings();
        this.f38162g = networkSettings.getNativeAdSettings();
        this.f38158c = networkSettings.getApplicationSettings();
        this.f38167l = networkSettings.getRewardedVideoPriority();
        this.f38168m = networkSettings.getInterstitialPriority();
        this.f38169n = networkSettings.getBannerPriority();
        this.f38170o = networkSettings.getNativeAdPriority();
        this.f38171p = networkSettings.getProviderDefaultInstance();
        this.f38172q = networkSettings.getProviderNetworkKey();
    }
}
