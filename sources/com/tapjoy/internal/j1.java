package com.tapjoy.internal;

import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.D5;
import com.tapjoy.TJCurrencyParametersKt;
import com.tapjoy.TJSpendCurrencyListener;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class j1 extends t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f53357i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d2 f53358j = new d2();

    public j1(Integer num) {
        this.f53357i = num;
    }

    public final void a(TJSpendCurrencyListener tJSpendCurrencyListener, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        d2 d2Var = this.f53358j;
        String str = this.f53426h + "managed_currency/spend/v2";
        HashMap map = new HashMap();
        map.put("accept", D5.L);
        map.put("Content-Type", D5.L);
        String string = a().toString();
        d2Var.getClass();
        try {
            String str2 = d2.a(str, map, string).f53290b;
            if (str2 == null) {
                str2 = JsonUtils.EMPTY_JSON;
            }
            JSONObject jSONObject = new JSONObject(str2);
            boolean zOptBoolean = jSONObject.optBoolean("success");
            String strOptString = jSONObject.optString("currency_name");
            int iOptInt = jSONObject.optInt("balance");
            String strOptString2 = jSONObject.optString("message");
            if (strOptString == null) {
                strOptString = "";
            }
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            if (!zOptBoolean && Intrinsics.areEqual(strOptString2, "BalanceTooLowError")) {
                n.f53372a.c();
                if (tJSpendCurrencyListener != null) {
                    tJSpendCurrencyListener.onSpendCurrencyResponseFailure(strOptString2);
                    return;
                }
                return;
            }
            if (!zOptBoolean) {
                if (tJSpendCurrencyListener != null) {
                    tJSpendCurrencyListener.onSpendCurrencyResponseFailure("Failed to spend currency");
                }
            } else {
                sharedPreferences.edit().putInt(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_BALANCE, iOptInt).apply();
                if (tJSpendCurrencyListener != null) {
                    tJSpendCurrencyListener.onSpendCurrencyResponse(strOptString, iOptInt);
                }
            }
        } catch (Exception unused) {
            if (tJSpendCurrencyListener != null) {
                tJSpendCurrencyListener.onSpendCurrencyResponseFailure("Failed to spend currency");
            }
        }
    }

    @Override // com.tapjoy.internal.t0
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("amount", this.f53357i);
        kotlin.m mVar = kotlin.m.f77947a;
        jSONObjectA.put("currency", jSONObject);
        return jSONObjectA;
    }
}
