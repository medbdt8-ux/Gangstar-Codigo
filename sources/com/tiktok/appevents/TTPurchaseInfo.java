package com.tiktok.appevents;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class TTPurchaseInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JSONObject f53645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f53646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f53648d;

    public static class InvalidTTPurchaseInfoException extends Exception {
        public InvalidTTPurchaseInfoException(String str) {
            super(str);
        }
    }

    public TTPurchaseInfo(JSONObject jSONObject, JSONObject jSONObject2) throws InvalidTTPurchaseInfoException {
        if (!a(jSONObject)) {
            throw new InvalidTTPurchaseInfoException("Not a valid purchase object");
        }
        if (!b(jSONObject2)) {
            throw new InvalidTTPurchaseInfoException("Not a valid skuDetails Object");
        }
        if (!jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID).equals(jSONObject2.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID))) {
            throw new InvalidTTPurchaseInfoException("Product Id does not match");
        }
        this.f53645a = jSONObject;
        this.f53646b = jSONObject2;
    }

    private boolean a(JSONObject jSONObject) {
        return (jSONObject.isNull("orderId") || jSONObject.isNull(InAppPurchaseMetaData.KEY_PRODUCT_ID)) ? false : true;
    }

    private boolean b(JSONObject jSONObject) {
        return (jSONObject.isNull("price") || jSONObject.isNull(InAppPurchaseMetaData.KEY_PRODUCT_ID)) ? false : true;
    }

    public String getEventId() {
        return this.f53647c;
    }

    public JSONObject getPurchase() {
        return this.f53645a;
    }

    public JSONObject getSkuDetails() {
        return this.f53646b;
    }

    public boolean isAutoTrack() {
        return this.f53648d;
    }

    public void setAutoTrack(boolean z10) {
        this.f53648d = z10;
    }

    public TTPurchaseInfo(JSONObject jSONObject, JSONObject jSONObject2, String str) throws InvalidTTPurchaseInfoException {
        this(jSONObject, jSONObject2);
        this.f53647c = str;
    }
}
