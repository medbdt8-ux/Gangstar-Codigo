package com.fyber.marketplace.fairbid.impl;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.dv.j;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.network.n;
import com.fyber.inneractive.sdk.network.t;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.response.k;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.r;
import com.fyber.marketplace.fairbid.bridge.MarketplaceAdLoadError;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s1.c f19044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    s1.e f19045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f19046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f19047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected j f19048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    r1.b f19049f;

    public e(String str, JSONObject jSONObject, Map map, boolean z10, r1.b bVar) {
        Map<String, String> mapLowerCaseHeaders = lowerCaseHeaders(map);
        com.fyber.inneractive.sdk.response.a responseAdType = getResponseAdType(mapLowerCaseHeaders);
        this.f19049f = bVar;
        this.f19047d = str;
        if (responseAdType != null) {
            this.f19044a = new s1.c(jSONObject, responseAdType, mapLowerCaseHeaders);
        }
        this.f19046c = z10;
    }

    public static void access$000(e eVar, InneractiveUnitController inneractiveUnitController, r1.a aVar, com.fyber.inneractive.sdk.response.e eVar2, com.fyber.inneractive.sdk.interfaces.c cVar) {
        eVar.getClass();
        if (eVar2 == null || cVar == null) {
            return;
        }
        r.f18828b.post(new b(eVar, inneractiveUnitController, aVar, eVar2, cVar));
    }

    public com.fyber.inneractive.sdk.interfaces.c getAdContentLoader(r1.a aVar, com.fyber.inneractive.sdk.response.a aVar2) {
        com.fyber.inneractive.sdk.factories.e eVar = (com.fyber.inneractive.sdk.factories.e) com.fyber.inneractive.sdk.factories.d.f15546a.f15547a.get(aVar2);
        com.fyber.inneractive.sdk.interfaces.c cVarA = eVar != null ? eVar.a() : null;
        if (cVarA != null) {
            return cVarA;
        }
        notifyFailToListener(MarketplaceAdLoadError.UNSUPPORTED_AD_TYPE, aVar);
        return null;
    }

    public com.fyber.inneractive.sdk.response.a getResponseAdType(Map<String, String> map) {
        String str = map.get(n.RETURNED_AD_TYPE.a().toLowerCase(Locale.ENGLISH));
        if (str == null) {
            return null;
        }
        try {
            return com.fyber.inneractive.sdk.response.a.a(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public abstract void internalOnAdLoaded(e eVar, s1.e eVar2);

    public abstract boolean isFullscreen();

    public boolean isMuted() {
        return this.f19046c;
    }

    public void loadAd(InneractiveUnitController<?> inneractiveUnitController, r1.a aVar) {
        s1.c cVar = this.f19044a;
        if (cVar == null) {
            notifyFailToListener(MarketplaceAdLoadError.FAILED_TO_PARSE_AD_CONTENT, aVar);
            return;
        }
        com.fyber.inneractive.sdk.response.a aVar2 = cVar.f82382b;
        String str = cVar.f82381a;
        Map map = cVar.f82383c;
        if (aVar2 == null || str == null || map.isEmpty()) {
            notifyFailToListener(MarketplaceAdLoadError.FAILED_TO_PARSE_AD_CONTENT, aVar);
        } else {
            r.f18827a.execute(new s1.a(this, aVar, aVar2, str, map, inneractiveUnitController));
        }
    }

    public Map<String, String> lowerCaseHeaders(Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            for (String str : map.keySet()) {
                map2.put(TextUtils.isEmpty(str) ? str : str.toLowerCase(Locale.ENGLISH), map.get(str));
            }
        }
        return map2;
    }

    public void notifyFailToListener(MarketplaceAdLoadError marketplaceAdLoadError, r1.a aVar) {
        if (isFullscreen()) {
            IAlog.a("Firing Event 801 - AdLoadFailed - errorCode - %s", marketplaceAdLoadError.getErrorMessage());
            w wVar = new w(t.IA_AD_LOAD_FAILED, (InneractiveAdRequest) null, (com.fyber.inneractive.sdk.response.e) null);
            JSONObject jSONObject = new JSONObject();
            String string = marketplaceAdLoadError.toString();
            try {
                jSONObject.put("message", string);
            } catch (Exception unused) {
                IAlog.f("Got exception adding param to json object: %s, %s", "message", string);
            }
            String errorMessage = marketplaceAdLoadError.getErrorMessage();
            try {
                jSONObject.put("extra_description", errorMessage);
            } catch (Exception unused2) {
                IAlog.f("Got exception adding param to json object: %s, %s", "extra_description", errorMessage);
            }
            wVar.f16353f.put(jSONObject);
            wVar.a((String) null);
        }
        aVar.a(marketplaceAdLoadError);
    }

    public com.fyber.inneractive.sdk.response.e parseResponseData(r1.a aVar, com.fyber.inneractive.sdk.response.a aVar2, String str, Map<String, String> map) {
        com.fyber.inneractive.sdk.factories.e eVar = (com.fyber.inneractive.sdk.factories.e) com.fyber.inneractive.sdk.factories.d.f15546a.f15547a.get(aVar2);
        com.fyber.inneractive.sdk.response.b bVarB = eVar != null ? eVar.b() : null;
        IAlog.a("IA Exchange response handler: final headers: %s", map);
        if (bVarB != null) {
            s1.b bVar = new s1.b(map, str);
            bVarB.f18642a = bVarB.a();
            bVarB.f18644c = new k(bVar);
        }
        try {
            com.fyber.inneractive.sdk.response.e eVarA = bVarB.a(str);
            j jVar = this.f19048e;
            if (jVar != null) {
                eVarA.f18673u = jVar;
            }
            InneractiveErrorCode inneractiveErrorCodeB = eVarA.b();
            if (inneractiveErrorCodeB == null) {
                return eVarA;
            }
            notifyFailToListener(MarketplaceAdLoadError.RESPONSE_VALIDATION_FAILED, aVar);
            IAlog.a("failed parsing response data with error: %s", inneractiveErrorCodeB.toString());
            return null;
        } catch (Exception e10) {
            notifyFailToListener(MarketplaceAdLoadError.FAILED_TO_PARSE_AD_CONTENT, aVar);
            if (e10.getMessage() != null) {
                IAlog.a("failed parsing response data with error: %s", e10.getMessage());
            }
            return null;
        }
    }

    public void setQueryInfo(j jVar) {
        this.f19048e = jVar;
    }
}
