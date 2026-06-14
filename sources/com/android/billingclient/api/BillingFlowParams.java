package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.billingclient.api.ProductDetails;
import com.google.android.gms.internal.play_billing.zzbg;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BillingFlowParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f5902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SubscriptionUpdateParams f5905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.zzbt f5906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f5907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f5908g;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f5909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f5910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f5911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList f5912d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f5913e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SubscriptionUpdateParams.Builder f5914f;

        /* synthetic */ Builder(zzcf zzcfVar) {
            SubscriptionUpdateParams.Builder builderNewBuilder = SubscriptionUpdateParams.newBuilder();
            SubscriptionUpdateParams.Builder.a(builderNewBuilder);
            this.f5914f = builderNewBuilder;
        }

        @NonNull
        public BillingFlowParams build() {
            ArrayList arrayList = this.f5912d;
            boolean z10 = true;
            boolean z11 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            List list = this.f5911c;
            boolean z12 = (list == null || list.isEmpty()) ? false : true;
            if (!z11 && !z12) {
                throw new IllegalArgumentException("Details of the products must be provided.");
            }
            if (z11 && z12) {
                throw new IllegalArgumentException("Set SkuDetails or ProductDetailsParams, not both.");
            }
            zzcf zzcfVar = null;
            if (!z11) {
                List list2 = this.f5911c;
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (((ProductDetailsParams) it.next()) == null) {
                            throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                        }
                    }
                }
            } else {
                if (this.f5912d.contains(null)) {
                    throw new IllegalArgumentException("SKU cannot be null.");
                }
                if (this.f5912d.size() > 1) {
                    SkuDetails skuDetails = (SkuDetails) this.f5912d.get(0);
                    String type = skuDetails.getType();
                    ArrayList arrayList2 = this.f5912d;
                    int size = arrayList2.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        SkuDetails skuDetails2 = (SkuDetails) arrayList2.get(i10);
                        if (!type.equals("play_pass_subs") && !skuDetails2.getType().equals("play_pass_subs") && !type.equals(skuDetails2.getType())) {
                            throw new IllegalArgumentException("SKUs should have the same type.");
                        }
                    }
                    String strZzd = skuDetails.zzd();
                    ArrayList arrayList3 = this.f5912d;
                    int size2 = arrayList3.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        SkuDetails skuDetails3 = (SkuDetails) arrayList3.get(i11);
                        if (!type.equals("play_pass_subs") && !skuDetails3.getType().equals("play_pass_subs") && !strZzd.equals(skuDetails3.zzd())) {
                            throw new IllegalArgumentException("All SKUs must have the same package name.");
                        }
                    }
                }
            }
            BillingFlowParams billingFlowParams = new BillingFlowParams(zzcfVar);
            if ((!z11 || ((SkuDetails) this.f5912d.get(0)).zzd().isEmpty()) && (!z12 || ((ProductDetailsParams) this.f5911c.get(0)).zza().zza().isEmpty())) {
                z10 = false;
            }
            billingFlowParams.f5902a = z10;
            billingFlowParams.f5903b = this.f5909a;
            billingFlowParams.f5904c = this.f5910b;
            billingFlowParams.f5905d = this.f5914f.build();
            ArrayList arrayList4 = this.f5912d;
            billingFlowParams.f5907f = arrayList4 != null ? new ArrayList(arrayList4) : new ArrayList();
            billingFlowParams.f5908g = this.f5913e;
            List list3 = this.f5911c;
            billingFlowParams.f5906e = list3 != null ? com.google.android.gms.internal.play_billing.zzbt.zzj(list3) : com.google.android.gms.internal.play_billing.zzbt.zzk();
            return billingFlowParams;
        }

        @NonNull
        public Builder setIsOfferPersonalized(boolean z10) {
            this.f5913e = z10;
            return this;
        }

        @NonNull
        public Builder setObfuscatedAccountId(@NonNull String str) {
            this.f5909a = str;
            return this;
        }

        @NonNull
        public Builder setObfuscatedProfileId(@NonNull String str) {
            this.f5910b = str;
            return this;
        }

        @NonNull
        public Builder setProductDetailsParamsList(@NonNull List<ProductDetailsParams> list) {
            this.f5911c = new ArrayList(list);
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setSkuDetails(@NonNull SkuDetails skuDetails) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(skuDetails);
            this.f5912d = arrayList;
            return this;
        }

        @NonNull
        public Builder setSubscriptionUpdateParams(@NonNull SubscriptionUpdateParams subscriptionUpdateParams) {
            this.f5914f = SubscriptionUpdateParams.b(subscriptionUpdateParams);
            return this;
        }
    }

    public static final class ProductDetailsParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ProductDetails f5915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5916b;

        public static class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private ProductDetails f5917a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f5918b;

            /* synthetic */ Builder(zzcf zzcfVar) {
            }

            @NonNull
            public ProductDetailsParams build() {
                zzbg.zzc(this.f5917a, "ProductDetails is required for constructing ProductDetailsParams.");
                return new ProductDetailsParams(this, null);
            }

            @NonNull
            public Builder setOfferToken(@NonNull String str) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("offerToken can not be empty");
                }
                this.f5918b = str;
                return this;
            }

            @NonNull
            public Builder setProductDetails(@NonNull ProductDetails productDetails) {
                this.f5917a = productDetails;
                if (productDetails.getOneTimePurchaseOfferDetails() != null) {
                    productDetails.getOneTimePurchaseOfferDetails().getClass();
                    ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
                    if (oneTimePurchaseOfferDetails.getOfferToken() != null) {
                        this.f5918b = oneTimePurchaseOfferDetails.getOfferToken();
                    }
                }
                return this;
            }
        }

        /* synthetic */ ProductDetailsParams(Builder builder, zzcf zzcfVar) {
            this.f5915a = builder.f5917a;
            this.f5916b = builder.f5918b;
        }

        @NonNull
        public static Builder newBuilder() {
            return new Builder(null);
        }

        @NonNull
        public final ProductDetails zza() {
            return this.f5915a;
        }

        @Nullable
        public final String zzb() {
            return this.f5916b;
        }
    }

    public static class SubscriptionUpdateParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f5919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f5920b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f5921c = 0;

        public static class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f5922a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f5923b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f5924c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f5925d = 0;

            /* synthetic */ Builder(zzcf zzcfVar) {
            }

            static /* synthetic */ Builder a(Builder builder) {
                builder.f5924c = true;
                return builder;
            }

            @NonNull
            public SubscriptionUpdateParams build() {
                boolean z10 = true;
                zzcf zzcfVar = null;
                if (TextUtils.isEmpty(this.f5922a) && TextUtils.isEmpty(null)) {
                    z10 = false;
                }
                boolean zIsEmpty = TextUtils.isEmpty(this.f5923b);
                if (z10 && !zIsEmpty) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                }
                if (!this.f5924c && !z10 && zIsEmpty) {
                    throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                }
                SubscriptionUpdateParams subscriptionUpdateParams = new SubscriptionUpdateParams(zzcfVar);
                subscriptionUpdateParams.f5919a = this.f5922a;
                subscriptionUpdateParams.f5921c = this.f5925d;
                subscriptionUpdateParams.f5920b = this.f5923b;
                return subscriptionUpdateParams;
            }

            @NonNull
            public Builder setOldPurchaseToken(@NonNull String str) {
                this.f5922a = str;
                return this;
            }

            @NonNull
            @zze
            public Builder setOriginalExternalTransactionId(@NonNull String str) {
                this.f5923b = str;
                return this;
            }

            @NonNull
            public Builder setSubscriptionReplacementMode(int i10) {
                this.f5925d = i10;
                return this;
            }

            @NonNull
            @Deprecated
            public final Builder zzb(@NonNull String str) {
                this.f5922a = str;
                return this;
            }
        }

        @Retention(RetentionPolicy.SOURCE)
        public @interface ReplacementMode {
            public static final int CHARGE_FULL_PRICE = 5;
            public static final int CHARGE_PRORATED_PRICE = 2;
            public static final int DEFERRED = 6;
            public static final int UNKNOWN_REPLACEMENT_MODE = 0;
            public static final int WITHOUT_PRORATION = 3;
            public static final int WITH_TIME_PRORATION = 1;
        }

        /* synthetic */ SubscriptionUpdateParams(zzcf zzcfVar) {
        }

        static /* bridge */ /* synthetic */ Builder b(SubscriptionUpdateParams subscriptionUpdateParams) {
            Builder builderNewBuilder = newBuilder();
            builderNewBuilder.zzb(subscriptionUpdateParams.f5919a);
            builderNewBuilder.setSubscriptionReplacementMode(subscriptionUpdateParams.f5921c);
            builderNewBuilder.setOriginalExternalTransactionId(subscriptionUpdateParams.f5920b);
            return builderNewBuilder;
        }

        @NonNull
        public static Builder newBuilder() {
            return new Builder(null);
        }

        final int a() {
            return this.f5921c;
        }

        final String c() {
            return this.f5919a;
        }

        final String d() {
            return this.f5920b;
        }
    }

    /* synthetic */ BillingFlowParams(zzcf zzcfVar) {
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    final BillingResult a() {
        ProductDetails.OneTimePurchaseOfferDetails next;
        if (this.f5906e.isEmpty()) {
            return r.f6088i;
        }
        ProductDetailsParams productDetailsParams = (ProductDetailsParams) this.f5906e.get(0);
        for (int i10 = 1; i10 < this.f5906e.size(); i10++) {
            ProductDetailsParams productDetailsParams2 = (ProductDetailsParams) this.f5906e.get(i10);
            if (!productDetailsParams2.zza().getProductType().equals(productDetailsParams.zza().getProductType()) && !productDetailsParams2.zza().getProductType().equals("play_pass_subs")) {
                return r.a(5, "All products should have same ProductType.");
            }
        }
        String strZza = productDetailsParams.zza().zza();
        HashMap map = new HashMap();
        HashSet<String> hashSet = new HashSet();
        com.google.android.gms.internal.play_billing.zzbt zzbtVar = this.f5906e;
        int size = zzbtVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            ProductDetailsParams productDetailsParams3 = (ProductDetailsParams) zzbtVar.get(i11);
            if (productDetailsParams3.zza().getSubscriptionOfferDetails() != null && productDetailsParams3.zzb() == null) {
                return r.a(5, String.format("offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: %s", productDetailsParams3.zza().getProductId()));
            }
            if (map.containsKey(productDetailsParams3.zza().getProductId())) {
                return r.a(5, String.format("ProductId can not be duplicated. Invalid product id: %s.", productDetailsParams3.zza().getProductId()));
            }
            map.put(productDetailsParams3.zza().getProductId(), productDetailsParams3);
            if (!productDetailsParams.zza().getProductType().equals("play_pass_subs") && !productDetailsParams3.zza().getProductType().equals("play_pass_subs") && !strZza.equals(productDetailsParams3.zza().zza())) {
                return r.a(5, "All products must have the same package name.");
            }
        }
        for (String str : hashSet) {
            if (map.containsKey(str)) {
                return r.a(5, String.format("OldProductId must not be one of the products to be purchased. Invalid old product id: %s.", str));
            }
        }
        List<ProductDetails.OneTimePurchaseOfferDetails> oneTimePurchaseOfferDetailsList = productDetailsParams.zza().getOneTimePurchaseOfferDetailsList();
        String strZzb = productDetailsParams.zzb();
        if (strZzb != null && oneTimePurchaseOfferDetailsList != null) {
            Iterator<ProductDetails.OneTimePurchaseOfferDetails> it = oneTimePurchaseOfferDetailsList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (strZzb.equals(next.getOfferToken())) {
                    break;
                }
            }
            if (next != null && next.zza() != null) {
                return r.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
            }
        }
        return r.f6088i;
    }

    final boolean i() {
        if (this.f5903b != null || this.f5904c != null || this.f5905d.d() != null || this.f5905d.a() != 0 || this.f5902a || this.f5908g) {
            return true;
        }
        com.google.android.gms.internal.play_billing.zzbt zzbtVar = this.f5906e;
        if (zzbtVar != null) {
            int size = zzbtVar.size();
            for (int i10 = 0; i10 < size; i10++) {
            }
        }
        return false;
    }

    public int zza() {
        return 0;
    }

    public final int zzb() {
        return this.f5905d.a();
    }

    public long zzc() {
        return 0L;
    }

    @Nullable
    public final String zze() {
        return this.f5903b;
    }

    @Nullable
    public final String zzf() {
        return this.f5904c;
    }

    @Nullable
    public String zzg() {
        return null;
    }

    @Nullable
    public final String zzh() {
        return this.f5905d.c();
    }

    @Nullable
    public final String zzi() {
        return this.f5905d.d();
    }

    @NonNull
    public final ArrayList zzj() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f5907f);
        return arrayList;
    }

    @NonNull
    public final List zzk() {
        return this.f5906e;
    }

    public final boolean zzs() {
        return this.f5908g;
    }
}
