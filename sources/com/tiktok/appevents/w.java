package com.tiktok.appevents;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.math.BigDecimal;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f53817a = "com.tiktok.appevents.w";

    private static JSONObject a(String str, JSONObject jSONObject) throws JSONException {
        double dDoubleValue;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObjectPut = new JSONObject().put("content_id", str);
        if (jSONObject != null) {
            jSONObjectPut.put("content_type", c(jSONObject, "type"));
            jSONObject2.put("currency", c(jSONObject, "price_currency_code"));
            jSONObjectPut.put("quantity", 1);
            try {
                dDoubleValue = new BigDecimal(jSONObject.optLong("price_amount_micros", 0L) / 1000000.0d).doubleValue();
            } catch (Exception unused) {
                dDoubleValue = 0.0d;
            }
            jSONObjectPut.put("price", dDoubleValue);
            jSONObject2.put("value", dDoubleValue);
        }
        jSONObject2.put("contents", new JSONArray().put(jSONObjectPut));
        return jSONObject2;
    }

    static JSONObject b(TTPurchaseInfo tTPurchaseInfo) {
        try {
            JSONObject jSONObjectA = a(tTPurchaseInfo.getPurchase().getString(InAppPurchaseMetaData.KEY_PRODUCT_ID), tTPurchaseInfo.getSkuDetails());
            if (tTPurchaseInfo.isAutoTrack() && jSONObjectA != null) {
                jSONObjectA.putOpt("type", TtmlNode.TEXT_EMPHASIS_AUTO);
                jSONObjectA.putOpt("order_id", tTPurchaseInfo.getPurchase().optString("orderId"));
            }
            return jSONObjectA;
        } catch (JSONException e10) {
            TTCrashHandler.handleCrash(f53817a, e10, 2);
            return null;
        }
    }

    private static String c(JSONObject jSONObject, String str) {
        try {
            return jSONObject.get(str).toString();
        } catch (JSONException unused) {
            return "";
        }
    }
}
