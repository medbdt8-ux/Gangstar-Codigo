package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tapjoy.TapjoyConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class ProductDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f5944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f5946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f5947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f5949g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f5950h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f5951i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f5952j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f5953k;

    @zzj
    public static final class InstallmentPlanDetails {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5955b;

        InstallmentPlanDetails(JSONObject jSONObject) {
            this.f5954a = jSONObject.getInt("commitmentPaymentsCount");
            this.f5955b = jSONObject.optInt("subsequentCommitmentPaymentsCount");
        }

        @zzj
        public int getInstallmentPlanCommitmentPaymentsCount() {
            return this.f5954a;
        }

        @zzj
        public int getSubsequentInstallmentPlanCommitmentPaymentsCount() {
            return this.f5955b;
        }
    }

    public static final class OneTimePurchaseOfferDetails {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f5957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f5958c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f5959d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f5960e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f5961f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final List f5962g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Long f5963h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final DiscountDisplayInfo f5964i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final ValidTimeWindow f5965j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final LimitedQuantityInfo f5966k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f5967l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final RentalDetails f5968m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final zzcs f5969n;

        @zzl
        public static final class DiscountDisplayInfo {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Integer f5970a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final DiscountAmount f5971b;

            @zzl
            public static final class DiscountAmount {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final String f5972a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final long f5973b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private final String f5974c;

                DiscountAmount(JSONObject jSONObject) {
                    this.f5972a = jSONObject.optString("formattedDiscountAmount");
                    this.f5973b = jSONObject.optLong("discountAmountMicros");
                    this.f5974c = jSONObject.optString("discountAmountCurrencyCode");
                }

                @NonNull
                public String getDiscountAmountCurrencyCode() {
                    return this.f5974c;
                }

                public long getDiscountAmountMicros() {
                    return this.f5973b;
                }

                @NonNull
                public String getFormattedDiscountAmount() {
                    return this.f5972a;
                }
            }

            DiscountDisplayInfo(JSONObject jSONObject) {
                this.f5970a = jSONObject.has("percentageDiscount") ? Integer.valueOf(jSONObject.optInt("percentageDiscount")) : null;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountAmount");
                this.f5971b = jSONObjectOptJSONObject != null ? new DiscountAmount(jSONObjectOptJSONObject) : null;
            }

            @Nullable
            @zzl
            public DiscountAmount getDiscountAmount() {
                return this.f5971b;
            }

            @Nullable
            @zzl
            public Integer getPercentageDiscount() {
                return this.f5970a;
            }
        }

        @zzl
        public static final class LimitedQuantityInfo {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f5975a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f5976b;

            LimitedQuantityInfo(JSONObject jSONObject) {
                this.f5975a = jSONObject.getInt("maximumQuantity");
                this.f5976b = jSONObject.getInt("remainingQuantity");
            }

            @zzl
            public int getMaximumQuantity() {
                return this.f5975a;
            }

            @zzl
            public int getRemainingQuantity() {
                return this.f5976b;
            }
        }

        @zzm
        public static final class RentalDetails {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f5977a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f5978b;

            RentalDetails(JSONObject jSONObject) {
                this.f5977a = jSONObject.getString("rentalPeriod");
                String strOptString = jSONObject.optString("rentalExpirationPeriod");
                this.f5978b = true == strOptString.isEmpty() ? null : strOptString;
            }

            @Nullable
            @zzm
            public String getRentalExpirationPeriod() {
                return this.f5978b;
            }

            @NonNull
            @zzm
            public String getRentalPeriod() {
                return this.f5977a;
            }
        }

        @zzl
        public static final class ValidTimeWindow {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Long f5979a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Long f5980b;

            ValidTimeWindow(JSONObject jSONObject) {
                this.f5979a = jSONObject.has("startTimeMillis") ? Long.valueOf(jSONObject.optLong("startTimeMillis")) : null;
                this.f5980b = jSONObject.has("endTimeMillis") ? Long.valueOf(jSONObject.optLong("endTimeMillis")) : null;
            }

            @Nullable
            @zzl
            public Long getEndTimeMillis() {
                return this.f5980b;
            }

            @Nullable
            @zzl
            public Long getStartTimeMillis() {
                return this.f5979a;
            }
        }

        OneTimePurchaseOfferDetails(JSONObject jSONObject) throws JSONException {
            this.f5956a = jSONObject.optString("formattedPrice");
            this.f5957b = jSONObject.optLong("priceAmountMicros");
            this.f5958c = jSONObject.optString("priceCurrencyCode");
            String strOptString = jSONObject.optString("offerIdToken");
            this.f5959d = true == strOptString.isEmpty() ? null : strOptString;
            String strOptString2 = jSONObject.optString(TapjoyConstants.TJC_PLACEMENT_OFFER_ID);
            this.f5960e = true == strOptString2.isEmpty() ? null : strOptString2;
            String strOptString3 = jSONObject.optString("purchaseOptionId");
            this.f5961f = true == strOptString3.isEmpty() ? null : strOptString3;
            jSONObject.optInt("offerType");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            this.f5962g = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    this.f5962g.add(jSONArrayOptJSONArray.getString(i10));
                }
            }
            this.f5963h = jSONObject.has("fullPriceMicros") ? Long.valueOf(jSONObject.optLong("fullPriceMicros")) : null;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            this.f5964i = jSONObjectOptJSONObject == null ? null : new DiscountDisplayInfo(jSONObjectOptJSONObject);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            this.f5965j = jSONObjectOptJSONObject2 == null ? null : new ValidTimeWindow(jSONObjectOptJSONObject2);
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            this.f5966k = jSONObjectOptJSONObject3 == null ? null : new LimitedQuantityInfo(jSONObjectOptJSONObject3);
            this.f5967l = jSONObject.optString("serializedDocid");
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("preorderDetails");
            if (jSONObjectOptJSONObject4 != null) {
                jSONObjectOptJSONObject4.getLong("preorderReleaseTimeMillis");
                jSONObjectOptJSONObject4.getLong("preorderPresaleEndTimeMillis");
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rentalDetails");
            this.f5968m = jSONObjectOptJSONObject5 == null ? null : new RentalDetails(jSONObjectOptJSONObject5);
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("autoPayDetails");
            this.f5969n = jSONObjectOptJSONObject6 != null ? new zzcs(jSONObjectOptJSONObject6) : null;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("pricingPhases");
            if (jSONArrayOptJSONArray2 == null) {
                return;
            }
            new PricingPhases(jSONArrayOptJSONArray2);
        }

        final String a() {
            return this.f5967l;
        }

        @Nullable
        @zzl
        public DiscountDisplayInfo getDiscountDisplayInfo() {
            return this.f5964i;
        }

        @NonNull
        public String getFormattedPrice() {
            return this.f5956a;
        }

        @Nullable
        @zzl
        public Long getFullPriceMicros() {
            return this.f5963h;
        }

        @Nullable
        @zzl
        public LimitedQuantityInfo getLimitedQuantityInfo() {
            return this.f5966k;
        }

        @Nullable
        @zzm
        @zzl
        public String getOfferId() {
            return this.f5960e;
        }

        @Nullable
        @zzl
        public List<String> getOfferTags() {
            return this.f5962g;
        }

        @Nullable
        @zzm
        @zzl
        public String getOfferToken() {
            return this.f5959d;
        }

        public long getPriceAmountMicros() {
            return this.f5957b;
        }

        @NonNull
        public String getPriceCurrencyCode() {
            return this.f5958c;
        }

        @Nullable
        @zzm
        public String getPurchaseOptionId() {
            return this.f5961f;
        }

        @Nullable
        @zzm
        public RentalDetails getRentalDetails() {
            return this.f5968m;
        }

        @Nullable
        @zzl
        public ValidTimeWindow getValidTimeWindow() {
            return this.f5965j;
        }

        @Nullable
        public final zzcs zza() {
            return this.f5969n;
        }
    }

    public static final class PricingPhase {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f5982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f5983c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f5984d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f5985e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f5986f;

        PricingPhase(JSONObject jSONObject) {
            this.f5984d = jSONObject.optString("billingPeriod");
            this.f5983c = jSONObject.optString("priceCurrencyCode");
            this.f5981a = jSONObject.optString("formattedPrice");
            this.f5982b = jSONObject.optLong("priceAmountMicros");
            this.f5986f = jSONObject.optInt("recurrenceMode");
            this.f5985e = jSONObject.optInt("billingCycleCount");
        }

        public int getBillingCycleCount() {
            return this.f5985e;
        }

        @NonNull
        public String getBillingPeriod() {
            return this.f5984d;
        }

        @NonNull
        public String getFormattedPrice() {
            return this.f5981a;
        }

        public long getPriceAmountMicros() {
            return this.f5982b;
        }

        @NonNull
        public String getPriceCurrencyCode() {
            return this.f5983c;
        }

        public int getRecurrenceMode() {
            return this.f5986f;
        }
    }

    public static class PricingPhases {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f5987a;

        PricingPhases(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new PricingPhase(jSONObjectOptJSONObject));
                    }
                }
            }
            this.f5987a = arrayList;
        }

        @NonNull
        public List<PricingPhase> getPricingPhaseList() {
            return this.f5987a;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RecurrenceMode {
        public static final int FINITE_RECURRING = 2;
        public static final int INFINITE_RECURRING = 1;
        public static final int NON_RECURRING = 3;
    }

    public static final class SubscriptionOfferDetails {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f5990c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final PricingPhases f5991d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f5992e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final InstallmentPlanDetails f5993f;

        SubscriptionOfferDetails(JSONObject jSONObject) throws JSONException {
            this.f5988a = jSONObject.optString("basePlanId");
            String strOptString = jSONObject.optString(TapjoyConstants.TJC_PLACEMENT_OFFER_ID);
            this.f5989b = true == strOptString.isEmpty() ? null : strOptString;
            this.f5990c = jSONObject.getString("offerIdToken");
            this.f5991d = new PricingPhases(jSONObject.getJSONArray("pricingPhases"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.f5993f = jSONObjectOptJSONObject != null ? new InstallmentPlanDetails(jSONObjectOptJSONObject) : null;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                jSONObjectOptJSONObject2.optString("title");
                jSONObjectOptJSONObject2.optString("name");
                jSONObjectOptJSONObject2.optString("description");
                jSONObjectOptJSONObject2.optString("basePlanId");
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("pricingPhase");
                if (jSONObjectOptJSONObject3 != null) {
                    new PricingPhase(jSONObjectOptJSONObject3);
                }
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i10));
                }
            }
            this.f5992e = arrayList;
        }

        @NonNull
        public String getBasePlanId() {
            return this.f5988a;
        }

        @Nullable
        @zzj
        public InstallmentPlanDetails getInstallmentPlanDetails() {
            return this.f5993f;
        }

        @Nullable
        public String getOfferId() {
            return this.f5989b;
        }

        @NonNull
        public List<String> getOfferTags() {
            return this.f5992e;
        }

        @NonNull
        public String getOfferToken() {
            return this.f5990c;
        }

        @NonNull
        public PricingPhases getPricingPhases() {
            return this.f5991d;
        }
    }

    ProductDetails(String str) {
        this.f5943a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f5944b = jSONObject;
        String strOptString = jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
        this.f5945c = strOptString;
        String strOptString2 = jSONObject.optString("type");
        this.f5946d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f5947e = jSONObject.optString("title");
        this.f5948f = jSONObject.optString("name");
        this.f5949g = jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f5950h = jSONObject.optString("skuDetailsToken");
        this.f5951i = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                arrayList.add(new SubscriptionOfferDetails(jSONArrayOptJSONArray.getJSONObject(i10)));
            }
            this.f5952j = arrayList;
        } else {
            this.f5952j = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject = this.f5944b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray2 = this.f5944b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                arrayList2.add(new OneTimePurchaseOfferDetails(jSONArrayOptJSONArray2.getJSONObject(i11)));
            }
            this.f5953k = arrayList2;
            return;
        }
        if (jSONObjectOptJSONObject == null) {
            this.f5953k = null;
        } else {
            arrayList2.add(new OneTimePurchaseOfferDetails(jSONObjectOptJSONObject));
            this.f5953k = arrayList2;
        }
    }

    final String a() {
        return this.f5950h;
    }

    final List b() {
        return this.f5953k;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProductDetails) {
            return TextUtils.equals(this.f5943a, ((ProductDetails) obj).f5943a);
        }
        return false;
    }

    @NonNull
    public String getDescription() {
        return this.f5949g;
    }

    @NonNull
    public String getName() {
        return this.f5948f;
    }

    @Nullable
    public OneTimePurchaseOfferDetails getOneTimePurchaseOfferDetails() {
        List list = this.f5953k;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (OneTimePurchaseOfferDetails) list.get(0);
    }

    @Nullable
    @zzm
    @zzl
    public List<OneTimePurchaseOfferDetails> getOneTimePurchaseOfferDetailsList() {
        return this.f5953k;
    }

    @NonNull
    public String getProductId() {
        return this.f5945c;
    }

    @NonNull
    public String getProductType() {
        return this.f5946d;
    }

    @Nullable
    public List<SubscriptionOfferDetails> getSubscriptionOfferDetails() {
        return this.f5952j;
    }

    @NonNull
    public String getTitle() {
        return this.f5947e;
    }

    public int hashCode() {
        return this.f5943a.hashCode();
    }

    @NonNull
    public String toString() {
        List list = this.f5952j;
        return "ProductDetails{jsonString='" + this.f5943a + "', parsedJson=" + this.f5944b.toString() + ", productId='" + this.f5945c + "', productType='" + this.f5946d + "', title='" + this.f5947e + "', productDetailsToken='" + this.f5950h + "', subscriptionOfferDetails=" + String.valueOf(list) + "}";
    }

    @NonNull
    public final String zza() {
        return this.f5944b.optString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
    }

    @Nullable
    public String zzc() {
        return this.f5951i;
    }
}
