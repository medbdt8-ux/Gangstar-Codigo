package com.android.billingclient.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ironsource.C3411b4;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@zzp
public final class UserChoiceDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f6036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f6037c;

    @zzp
    public static class Product {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f6038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f6039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f6040c;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Product)) {
                return false;
            }
            Product product = (Product) obj;
            return this.f6038a.equals(product.getId()) && this.f6039b.equals(product.getType()) && Objects.equals(this.f6040c, product.getOfferToken());
        }

        @NonNull
        public String getId() {
            return this.f6038a;
        }

        @Nullable
        public String getOfferToken() {
            return this.f6040c;
        }

        @NonNull
        public String getType() {
            return this.f6039b;
        }

        public int hashCode() {
            return Objects.hash(this.f6038a, this.f6039b, this.f6040c);
        }

        @NonNull
        public String toString() {
            return String.format("{id: %s, type: %s, offer token: %s}", this.f6038a, this.f6039b, this.f6040c);
        }

        private Product(JSONObject jSONObject) {
            this.f6038a = jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
            this.f6039b = jSONObject.optString(C3411b4.i.f36666m);
            String strOptString = jSONObject.optString("offerToken");
            this.f6040c = true == strOptString.isEmpty() ? null : strOptString;
        }
    }

    UserChoiceDetails(String str) {
        this.f6035a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f6036b = jSONObject;
        this.f6037c = a(jSONObject.optJSONArray("products"));
    }

    private static List a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new Product(jSONObjectOptJSONObject));
                }
            }
        }
        return arrayList;
    }

    @NonNull
    public String getExternalTransactionToken() {
        return this.f6036b.optString("externalTransactionToken");
    }

    @Nullable
    public String getOriginalExternalTransactionId() {
        String strOptString = this.f6036b.optString("originalExternalTransactionId");
        if (strOptString.isEmpty()) {
            return null;
        }
        return strOptString;
    }

    @NonNull
    public List<Product> getProducts() {
        return this.f6037c;
    }
}
