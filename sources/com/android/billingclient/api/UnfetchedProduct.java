package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@zzo
public final class UnfetchedProduct {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6034e;

    @Retention(RetentionPolicy.SOURCE)
    public @interface StatusCode {

        @zzo
        public static final int INVALID_PRODUCT_ID_FORMAT = 2;

        @zzo
        public static final int NO_ELIGIBLE_OFFER = 4;

        @zzo
        public static final int PRODUCT_NOT_FOUND = 3;

        @zzo
        public static final int UNKNOWN = 0;
    }

    UnfetchedProduct(String str) {
        this.f6030a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f6031b = jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
        String strOptString = jSONObject.optString("type");
        this.f6032c = strOptString;
        this.f6033d = jSONObject.has("statusCode") ? jSONObject.optInt("statusCode") : 0;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f6034e = jSONObject.optString("serializedDocid");
    }

    @NonNull
    @VisibleForTesting
    public static UnfetchedProduct fromJson(@NonNull String str) throws JSONException {
        return new UnfetchedProduct(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UnfetchedProduct) {
            return TextUtils.equals(this.f6030a, ((UnfetchedProduct) obj).f6030a);
        }
        return false;
    }

    @NonNull
    @zzo
    public String getProductId() {
        return this.f6031b;
    }

    @NonNull
    @zzo
    public String getProductType() {
        return this.f6032c;
    }

    @Nullable
    public String getSerializedDocid() {
        return this.f6034e;
    }

    @zzo
    public int getStatusCode() {
        return this.f6033d;
    }

    public int hashCode() {
        return this.f6030a.hashCode();
    }

    @NonNull
    public String toString() {
        return "UnfetchedProduct{productId='" + this.f6031b + "', productType='" + this.f6032c + "', statusCode=" + this.f6033d + "}";
    }
}
