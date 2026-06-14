package com.hyprmx.android.sdk.api.data;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.m0;
import com.hyprmx.android.sdk.utility.t0;
import com.hyprmx.android.sdk.utility.u0;
import com.hyprmx.android.sdk.utility.v0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {
    public static v0 a(String str) {
        if (str == null) {
            return new t0("Calendar repeat rule JSON is null", 0, null);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strA = m0.a(jSONObject, "frequency");
            short sOptDouble = (short) jSONObject.optDouble("interval");
            String strA2 = m0.a(jSONObject, "expires");
            m0.a(jSONObject, "exceptionDates");
            return new u0(new e(strA, sOptDouble, strA2, a(jSONObject.optJSONArray("daysInWeek")), a(jSONObject.optJSONArray("daysInMonth")), a(jSONObject.optJSONArray("daysInYear")), a(jSONObject.optJSONArray("weeksInMonth")), a(jSONObject.optJSONArray("monthsInYear"))));
        } catch (JSONException e10) {
            return new t0("Exception parsing calendar repeat rule.", 0, e10);
        }
    }

    public static short[] a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return new short[0];
        }
        try {
            int length = jSONArray.length();
            short[] sArr = new short[length];
            for (int i10 = 0; i10 < length; i10++) {
                sArr[i10] = (short) jSONArray.getDouble(i10);
            }
            return sArr;
        } catch (JSONException unused) {
            HyprMXLog.e("Exception parsing JSON array");
            return new short[0];
        }
    }
}
