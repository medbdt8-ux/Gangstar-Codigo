package io.odeeo.internal.h;

import io.odeeo.internal.s0.g0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class a {
    public static String a(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    public static byte[] adjustRequestData(byte[] bArr) {
        return g0.f74881a >= 27 ? bArr : g0.getUtf8Bytes(a(g0.fromUtf8Bytes(bArr)));
    }

    public static byte[] adjustResponseData(byte[] bArr) {
        if (g0.f74881a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(g0.fromUtf8Bytes(bArr));
            StringBuilder sb2 = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                if (i10 != 0) {
                    sb2.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                sb2.append("{\"k\":\"");
                sb2.append(b(jSONObject2.getString("k")));
                sb2.append("\",\"kid\":\"");
                sb2.append(b(jSONObject2.getString("kid")));
                sb2.append("\",\"kty\":\"");
                sb2.append(jSONObject2.getString("kty"));
                sb2.append("\"}");
            }
            sb2.append("]}");
            return g0.getUtf8Bytes(sb2.toString());
        } catch (JSONException e10) {
            io.odeeo.internal.s0.p.e("ClearKeyUtil", "Failed to adjust response data: " + g0.fromUtf8Bytes(bArr), e10);
            return bArr;
        }
    }

    public static String b(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
