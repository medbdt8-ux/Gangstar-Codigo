package com.tapjoy.internal;

import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.D5;
import com.tapjoy.TJAwardCurrencyListener;
import com.tapjoy.TJCurrencyParametersKt;
import com.tapjoy.TJVerifierKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class s0 extends t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f53416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d2 f53417j = new d2();

    public s0(Integer num) {
        this.f53416i = num;
    }

    public final void a(TJAwardCurrencyListener tJAwardCurrencyListener, SharedPreferences sharedPreferences, JSONObject verifierObject) throws JSONException {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(verifierObject, "verifierObject");
        JSONObject jSONObjectA = a();
        try {
            q.a(jSONObjectA, "timestamp", Long.valueOf(verifierObject.getLong("timestamp")));
            JSONObject jSONObject = jSONObjectA.getJSONObject("sdk");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            q.a(jSONObject, TJVerifierKt.TJC_VERIFIER, verifierObject.getString(TJVerifierKt.TJC_VERIFIER));
            JSONObject jSONObject2 = jSONObjectA.getJSONObject("currency");
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
            q.a(jSONObject2, TJVerifierKt.TJC_GUID, verifierObject.getString(TJVerifierKt.TJC_GUID));
        } catch (JSONException unused) {
        }
        d2 d2Var = this.f53417j;
        String str = this.f53426h + "managed_currency/award/v2";
        HashMap map = new HashMap();
        map.put("accept", D5.L);
        map.put("Content-Type", D5.L);
        String string = jSONObjectA.toString();
        d2Var.getClass();
        try {
            String str2 = d2.a(str, map, string).f53290b;
            if (str2 == null) {
                str2 = JsonUtils.EMPTY_JSON;
            }
            JSONObject jSONObject3 = new JSONObject(str2);
            boolean zOptBoolean = jSONObject3.optBoolean("success");
            String strOptString = jSONObject3.optString("currency_name");
            int iOptInt = jSONObject3.optInt("balance");
            String strOptString2 = jSONObject3.optString("message");
            if (strOptString == null) {
                strOptString = "";
            }
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            if (zOptBoolean) {
                sharedPreferences.edit().putInt(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_BALANCE, iOptInt).apply();
                if (tJAwardCurrencyListener != null) {
                    tJAwardCurrencyListener.onAwardCurrencyResponse(strOptString, iOptInt);
                }
            } else if (tJAwardCurrencyListener != null) {
                if (strOptString2.length() == 0) {
                    strOptString2 = "Failed to award currency";
                }
                tJAwardCurrencyListener.onAwardCurrencyResponseFailure(strOptString2);
            }
        } catch (Exception unused2) {
            if (tJAwardCurrencyListener != null) {
                tJAwardCurrencyListener.onAwardCurrencyResponseFailure("Failed to award currency");
            }
        }
    }

    @Override // com.tapjoy.internal.t0
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("amount", this.f53416i);
        kotlin.m mVar = kotlin.m.f77947a;
        jSONObjectA.put("currency", jSONObject);
        return jSONObjectA;
    }
}
