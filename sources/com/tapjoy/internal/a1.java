package com.tapjoy.internal;

import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.D5;
import com.tapjoy.TJCurrencyParametersKt;
import com.tapjoy.TJEarnedCurrencyListener;
import com.tapjoy.TJGetCurrencyBalanceListener;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class a1 extends t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d2 f53240i = new d2();

    public final void a(TJGetCurrencyBalanceListener tJGetCurrencyBalanceListener, TJEarnedCurrencyListener tJEarnedCurrencyListener, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        d2 d2Var = this.f53240i;
        String str = this.f53426h + "managed_currency/get/v2";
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
            jSONObject.optString("message");
            String str3 = strOptString == null ? "" : strOptString;
            if (!zOptBoolean) {
                if (tJGetCurrencyBalanceListener != null) {
                    tJGetCurrencyBalanceListener.onGetCurrencyBalanceResponseFailure("Failed to get currency balance");
                    return;
                }
                return;
            }
            int i10 = sharedPreferences.getInt(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_BALANCE, -9999);
            if (i10 != -9999 && iOptInt > i10 && tJEarnedCurrencyListener != null) {
                tJEarnedCurrencyListener.onEarnedCurrency(strOptString, iOptInt - i10);
            }
            sharedPreferences.edit().putInt(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_BALANCE, iOptInt).apply();
            if (tJGetCurrencyBalanceListener != null) {
                tJGetCurrencyBalanceListener.onGetCurrencyBalanceResponse(str3, iOptInt);
            }
        } catch (Exception unused) {
            if (tJGetCurrencyBalanceListener != null) {
                tJGetCurrencyBalanceListener.onGetCurrencyBalanceResponseFailure("Failed to get currency balance");
            }
        }
    }
}
