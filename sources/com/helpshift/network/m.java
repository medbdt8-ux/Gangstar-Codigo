package com.helpshift.network;

import com.helpshift.log.HSLogger;
import com.helpshift.network.exception.HSRootApiException;
import com.helpshift.network.exception.NetworkException;
import com.helpshift.util.Utils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class m implements g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static String f31056g = "Invalid access token";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static String f31057h = "Missing access token";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static String f31058i = "Access to feature User identity is disallowed. Reason: Feature not enabled";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f31059a = "RetryNetworkWithNewToken";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f31060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f31061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j f31062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f31063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f31064f;

    public m(g gVar, o oVar, j jVar, boolean z10, Map<String, String> map) {
        this.f31060b = gVar;
        this.f31061c = oVar;
        this.f31062d = jVar;
        this.f31063e = map;
        this.f31064f = z10;
    }

    private void a(h hVar) {
        if (this.f31064f) {
            g(hVar.f31051a, (String) Utils.getOrDefault(this.f31063e, "access_token", ""));
        }
    }

    private boolean b(i iVar) {
        try {
            if (iVar.getStatus() != 401) {
                return false;
            }
            return new JSONObject(iVar.getResponseString()).optString("error", "").equals(f31056g);
        } catch (Exception e10) {
            HSLogger.e("RetryNetworkWithNewToken", "Error in checking if access token is invalid", e10);
            return false;
        }
    }

    private boolean c(i iVar) {
        try {
            if (iVar.getStatus() != 403) {
                return false;
            }
            return new JSONObject(iVar.getResponseString()).optString("error", "").equals(f31058i);
        } catch (Exception e10) {
            HSLogger.e("RetryNetworkWithNewToken", "Error in checking if feature is disabled", e10);
            return false;
        }
    }

    private boolean d(i iVar) {
        try {
            if (iVar.getStatus() != 400) {
                return false;
            }
            return new JSONObject(iVar.getResponseString()).optString("error", "").equals(f31057h);
        } catch (Exception e10) {
            HSLogger.e("RetryNetworkWithNewToken", "Error in checking  if token is missing", e10);
            return false;
        }
    }

    private String e() {
        try {
            i iVarMakeRequest = this.f31062d.makeRequest(this.f31061c.getRequestBodyForRotatingToken((String) Utils.getOrDefault(this.f31063e, "refresh_token", "")));
            if (!iVarMakeRequest.isNetworkCallSuccess()) {
                if (iVarMakeRequest.getStatus() >= 400 && iVarMakeRequest.getStatus() < 500) {
                    HSLogger.d("RetryNetworkWithNewToken", "Rotating token network call failed");
                    throw HSRootApiException.wrap(null, NetworkException.SESSION_EXPIRED);
                }
                return null;
            }
            JSONObject jSONObject = new JSONObject(iVarMakeRequest.getResponseString());
            String strOptString = jSONObject.optString("access_token", "");
            String strOptString2 = jSONObject.optString("refresh_token", "");
            long jOptLong = jSONObject.optLong("refresh_token_expiry", 0L);
            if (Utils.isEmpty(strOptString) || Utils.isEmpty(strOptString2)) {
                HSLogger.d("RetryNetworkWithNewToken", "new token is empty, failing the call");
                throw HSRootApiException.wrap(null, NetworkException.SESSION_EXPIRED);
            }
            this.f31061c.updateNewTokensInStorage(strOptString, strOptString2, jOptLong);
            return strOptString;
        } catch (HSRootApiException e10) {
            if (e10.f31035a == NetworkException.SESSION_EXPIRED) {
                throw e10;
            }
            HSLogger.e("RetryNetworkWithNewToken", "HSRoot error in rotating token", e10);
            return null;
        } catch (Exception e11) {
            HSLogger.e("RetryNetworkWithNewToken", "Error in rotating token", e11);
            return null;
        }
    }

    private boolean f(i iVar) {
        return d(iVar) || b(iVar);
    }

    private void g(Map map, String str) {
        map.put("x-hs-access-token", str);
    }

    @Override // com.helpshift.network.g
    public i makeRequest(h hVar) {
        String strE;
        if (!this.f31064f) {
            return this.f31060b.makeRequest(hVar);
        }
        a(hVar);
        i iVarMakeRequest = this.f31060b.makeRequest(hVar);
        if (c(iVarMakeRequest)) {
            HSLogger.e("RetryNetworkWithNewToken", "Received 403.Feature is not enabled");
            throw HSRootApiException.wrap(null, NetworkException.IDENTITY_FEATURE_NOT_ENABLED);
        }
        if (!f(iVarMakeRequest) || (strE = e()) == null) {
            return iVarMakeRequest;
        }
        g(hVar.f31051a, strE);
        i iVarMakeRequest2 = this.f31060b.makeRequest(hVar);
        if (f(iVarMakeRequest2)) {
            throw HSRootApiException.wrap(null, NetworkException.SESSION_EXPIRED);
        }
        return iVarMakeRequest2;
    }
}
