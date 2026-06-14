package com.tapjoy;

import android.content.Context;
import com.applovin.shadow.okhttp3.HttpUrl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class TJCurrencyParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f53019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f53020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f53021c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f53022d = new HashMap();

    public final void fetchCurrencyParams(@Nullable Context context) {
        if (context == null) {
            return;
        }
        TJKeyValueStorage tJKeyValueStorage = new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE);
        if (tJKeyValueStorage.contains(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_IDS)) {
            String string = tJKeyValueStorage.getString(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_IDS, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    String strOptString = jSONObject.optString("currency_id");
                    this.f53019a = Intrinsics.areEqual(jSONObject.optString("currency_type"), TapjoyConstants.PREF_CURRENCY_SELF_MANAGED);
                    this.f53020b = jSONObject.optBoolean("allow_pub_currency_set_balance");
                    arrayList.add(strOptString);
                }
            } catch (JSONException unused) {
                TapjoyLog.d("Failed to parse currency id list");
            }
            if (!arrayList.isEmpty()) {
                this.f53021c = arrayList;
            }
        }
        if (this.f53019a || this.f53020b) {
            return;
        }
        int i11 = tJKeyValueStorage.getInt(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_BALANCE, -9999);
        if (this.f53021c.isEmpty()) {
            return;
        }
        saveCurrencyBalance((String) kotlin.collections.b0.first((List) this.f53021c), i11);
    }

    public final boolean getAllowCurrencySetBalance() {
        return this.f53020b;
    }

    public final int getCurrencyAmountRequired(@NotNull String currencyId) {
        Pair pair;
        Integer num;
        Intrinsics.checkNotNullParameter(currencyId, "currencyId");
        if (!this.f53022d.containsKey(currencyId) || (pair = (Pair) this.f53022d.get(currencyId)) == null || (num = (Integer) pair.getSecond()) == null) {
            return -1;
        }
        return num.intValue();
    }

    public final int getCurrencyBalance(@NotNull String currencyId) {
        Pair pair;
        Integer num;
        Intrinsics.checkNotNullParameter(currencyId, "currencyId");
        if (!this.f53022d.containsKey(currencyId) || (pair = (Pair) this.f53022d.get(currencyId)) == null || (num = (Integer) pair.getFirst()) == null) {
            return -1;
        }
        return num.intValue();
    }

    @NotNull
    public final ArrayList<String> getCurrencyIdList() {
        return this.f53021c;
    }

    @NotNull
    public final HashMap<String, Pair<Integer, Integer>> getCurrencyMap() {
        return this.f53022d;
    }

    public final boolean isSelfManaged() {
        return this.f53019a;
    }

    public final void saveCurrencyAmountRequired(@NotNull String currencyId, int i10) {
        Pair pair;
        Intrinsics.checkNotNullParameter(currencyId, "currencyId");
        HashMap map = this.f53022d;
        Pair pair2 = (Pair) map.get(currencyId);
        if (pair2 == null || (pair = Pair.copy$default(pair2, null, Integer.valueOf(i10), 1, null)) == null) {
            pair = new Pair(null, Integer.valueOf(i10));
        }
        map.put(currencyId, pair);
    }

    public final void saveCurrencyBalance(@NotNull String currencyId, int i10) {
        Pair pair;
        Intrinsics.checkNotNullParameter(currencyId, "currencyId");
        HashMap map = this.f53022d;
        Pair pair2 = (Pair) map.get(currencyId);
        if (pair2 == null || (pair = Pair.copy$default(pair2, Integer.valueOf(i10), null, 2, null)) == null) {
            pair = new Pair(Integer.valueOf(i10), null);
        }
        map.put(currencyId, pair);
    }

    public final void setAllowCurrencySetBalance(boolean z10) {
        this.f53020b = z10;
    }

    public final void setCurrencyIdList(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.f53021c = arrayList;
    }

    public final void setSelfManaged(boolean z10) {
        this.f53019a = z10;
    }

    public final void setCurrencyIdList(@Nullable List<String> list) {
        this.f53021c.clear();
        if (list != null) {
            this.f53021c.addAll(list);
        }
    }
}
