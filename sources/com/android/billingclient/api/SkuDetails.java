package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class SkuDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f6025b;

    public SkuDetails(@NonNull String str) throws JSONException {
        this.f6024a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f6025b = jSONObject;
        if (TextUtils.isEmpty(jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID))) {
            throw new IllegalArgumentException("SKU cannot be empty.");
        }
        if (TextUtils.isEmpty(jSONObject.optString("type"))) {
            throw new IllegalArgumentException("SkuType cannot be empty.");
        }
    }

    final String a() {
        return this.f6025b.optString("skuDetailsToken");
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SkuDetails) {
            return TextUtils.equals(this.f6024a, ((SkuDetails) obj).f6024a);
        }
        return false;
    }

    @NonNull
    public String getDescription() {
        return this.f6025b.optString("description");
    }

    @NonNull
    public String getFreeTrialPeriod() {
        return this.f6025b.optString("freeTrialPeriod");
    }

    @NonNull
    public String getIconUrl() {
        return this.f6025b.optString("iconUrl");
    }

    @NonNull
    public String getIntroductoryPrice() {
        return this.f6025b.optString("introductoryPrice");
    }

    public long getIntroductoryPriceAmountMicros() {
        return this.f6025b.optLong("introductoryPriceAmountMicros");
    }

    public int getIntroductoryPriceCycles() {
        return this.f6025b.optInt("introductoryPriceCycles");
    }

    @NonNull
    public String getIntroductoryPricePeriod() {
        return this.f6025b.optString("introductoryPricePeriod");
    }

    @NonNull
    public String getOriginalJson() {
        return this.f6024a;
    }

    @NonNull
    public String getOriginalPrice() {
        JSONObject jSONObject = this.f6025b;
        return jSONObject.has("original_price") ? jSONObject.optString("original_price") : getPrice();
    }

    public long getOriginalPriceAmountMicros() {
        JSONObject jSONObject = this.f6025b;
        return jSONObject.has("original_price_micros") ? jSONObject.optLong("original_price_micros") : getPriceAmountMicros();
    }

    @NonNull
    public String getPrice() {
        return this.f6025b.optString("price");
    }

    public long getPriceAmountMicros() {
        return this.f6025b.optLong("price_amount_micros");
    }

    @NonNull
    public String getPriceCurrencyCode() {
        return this.f6025b.optString("price_currency_code");
    }

    @NonNull
    public String getSku() {
        return this.f6025b.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
    }

    @NonNull
    public String getSubscriptionPeriod() {
        return this.f6025b.optString("subscriptionPeriod");
    }

    @NonNull
    public String getTitle() {
        return this.f6025b.optString("title");
    }

    @NonNull
    public String getType() {
        return this.f6025b.optString("type");
    }

    public int hashCode() {
        return this.f6024a.hashCode();
    }

    @NonNull
    public String toString() {
        return "SkuDetails: ".concat(String.valueOf(this.f6024a));
    }

    public int zza() {
        return this.f6025b.optInt(CampaignEx.JSON_KEY_OFFER_TYPE);
    }

    @NonNull
    public String zzb() {
        return this.f6025b.optString("offer_id");
    }

    @NonNull
    public String zzc() {
        JSONObject jSONObject = this.f6025b;
        String strOptString = jSONObject.optString("offerIdToken");
        return strOptString.isEmpty() ? jSONObject.optString("offer_id_token") : strOptString;
    }

    @NonNull
    public final String zzd() {
        return this.f6025b.optString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
    }

    @NonNull
    public String zze() {
        return this.f6025b.optString("serializedDocid");
    }
}
