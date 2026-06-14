package com.google.android.gms.analytics;

import android.text.TextUtils;
import androidx.annotation.RecentlyNonNull;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzfa;
import com.google.android.gms.internal.gtm.zzfs;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@VisibleForTesting
public class HitBuilders {

    @VisibleForTesting
    @Deprecated
    public static class AppViewBuilder extends HitBuilder<AppViewBuilder> {
        public AppViewBuilder() {
            set("&t", "screenview");
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@RecentlyNonNull Product product, @RecentlyNonNull String str) {
            super.addImpression(product, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@RecentlyNonNull Product product) {
            super.addProduct(product);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@RecentlyNonNull Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@RecentlyNonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @RecentlyNonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@RecentlyNonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@RecentlyNonNull String str) {
            super.setPromotionAction(str);
            return this;
        }
    }

    @VisibleForTesting
    public static class ExceptionBuilder extends HitBuilder<ExceptionBuilder> {
        public ExceptionBuilder() {
            set("&t", "exception");
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@RecentlyNonNull Product product, @RecentlyNonNull String str) {
            super.addImpression(product, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@RecentlyNonNull Product product) {
            super.addProduct(product);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@RecentlyNonNull Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@RecentlyNonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @RecentlyNonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @RecentlyNonNull
        public ExceptionBuilder setDescription(@RecentlyNonNull String str) {
            set("&exd", str);
            return this;
        }

        @RecentlyNonNull
        public ExceptionBuilder setFatal(boolean z10) {
            set("&exf", zzfs.zzc(z10));
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@RecentlyNonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@RecentlyNonNull String str) {
            super.setPromotionAction(str);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    public static class HitBuilder<T extends HitBuilder> {
        ProductAction zza;
        private Map<String, String> zze = new HashMap();
        Map<String, List<Product>> zzb = new HashMap();
        List<Promotion> zzc = new ArrayList();
        List<Product> zzd = new ArrayList();

        protected HitBuilder() {
        }

        private final T zza(String str, String str2) {
            if (str2 != null) {
                this.zze.put(str, str2);
            }
            return this;
        }

        @RecentlyNonNull
        public T addImpression(@RecentlyNonNull Product product, @RecentlyNonNull String str) {
            if (product == null) {
                zzfa.zze("product should be non-null");
                return this;
            }
            if (str == null) {
                str = "";
            }
            if (!this.zzb.containsKey(str)) {
                this.zzb.put(str, new ArrayList());
            }
            this.zzb.get(str).add(product);
            return this;
        }

        @RecentlyNonNull
        public T addProduct(@RecentlyNonNull Product product) {
            if (product == null) {
                zzfa.zze("product should be non-null");
                return this;
            }
            this.zzd.add(product);
            return this;
        }

        @RecentlyNonNull
        public T addPromotion(@RecentlyNonNull Promotion promotion) {
            if (promotion == null) {
                zzfa.zze("promotion should be non-null");
                return this;
            }
            this.zzc.add(promotion);
            return this;
        }

        @RecentlyNonNull
        public Map<String, String> build() {
            HashMap map = new HashMap(this.zze);
            ProductAction productAction = this.zza;
            if (productAction != null) {
                map.putAll(productAction.zza());
            }
            Iterator<Promotion> it = this.zzc.iterator();
            int i10 = 1;
            while (it.hasNext()) {
                map.putAll(it.next().zza(zzd.zzl(i10)));
                i10++;
            }
            Iterator<Product> it2 = this.zzd.iterator();
            int i11 = 1;
            while (it2.hasNext()) {
                map.putAll(it2.next().zza(zzd.zzj(i11)));
                i11++;
            }
            int i12 = 1;
            for (Map.Entry<String, List<Product>> entry : this.zzb.entrySet()) {
                List<Product> value = entry.getValue();
                String strZzg = zzd.zzg(i12);
                int i13 = 1;
                for (Product product : value) {
                    String strValueOf = String.valueOf(strZzg);
                    String strValueOf2 = String.valueOf(zzd.zzi(i13));
                    map.putAll(product.zza(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf)));
                    i13++;
                }
                if (!TextUtils.isEmpty(entry.getKey())) {
                    map.put(String.valueOf(strZzg).concat("nm"), entry.getKey());
                }
                i12++;
            }
            return map;
        }

        @RecentlyNonNull
        @VisibleForTesting
        protected String get(@RecentlyNonNull String str) {
            return this.zze.get(str);
        }

        @RecentlyNonNull
        public final T set(@RecentlyNonNull String str, @RecentlyNonNull String str2) {
            if (str != null) {
                this.zze.put(str, str2);
            } else {
                zzfa.zze("HitBuilder.set() called with a null paramName.");
            }
            return this;
        }

        @RecentlyNonNull
        public final T setAll(@RecentlyNonNull Map<String, String> map) {
            if (map == null) {
                return this;
            }
            this.zze.putAll(new HashMap(map));
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
        @androidx.annotation.RecentlyNonNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public T setCampaignParamsFromUrl(@androidx.annotation.RecentlyNonNull java.lang.String r15) {
            /*
                Method dump skipped, instruction units count: 299
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.analytics.HitBuilders.HitBuilder.setCampaignParamsFromUrl(java.lang.String):com.google.android.gms.analytics.HitBuilders$HitBuilder");
        }

        @RecentlyNonNull
        public T setCustomDimension(int i10, @RecentlyNonNull String str) {
            set(zzd.zza(i10), str);
            return this;
        }

        @RecentlyNonNull
        public T setCustomMetric(int i10, float f10) {
            set(zzd.zzd(i10), Float.toString(f10));
            return this;
        }

        @RecentlyNonNull
        protected T setHitType(@RecentlyNonNull String str) {
            set("&t", str);
            return this;
        }

        @RecentlyNonNull
        public T setNewSession() {
            set("&sc", "start");
            return this;
        }

        @RecentlyNonNull
        public T setNonInteraction(boolean z10) {
            set("&ni", zzfs.zzc(z10));
            return this;
        }

        @RecentlyNonNull
        public T setProductAction(@RecentlyNonNull ProductAction productAction) {
            this.zza = productAction;
            return this;
        }

        @RecentlyNonNull
        public T setPromotionAction(@RecentlyNonNull String str) {
            this.zze.put("&promoa", str);
            return this;
        }
    }

    @VisibleForTesting
    @Deprecated
    public static class ItemBuilder extends HitBuilder<ItemBuilder> {
        public ItemBuilder() {
            set("&t", "item");
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@RecentlyNonNull Product product, @RecentlyNonNull String str) {
            super.addImpression(product, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@RecentlyNonNull Product product) {
            super.addProduct(product);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@RecentlyNonNull Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@RecentlyNonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @RecentlyNonNull
        public ItemBuilder setCategory(@RecentlyNonNull String str) {
            set("&iv", str);
            return this;
        }

        @RecentlyNonNull
        public ItemBuilder setCurrencyCode(@RecentlyNonNull String str) {
            set("&cu", str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @RecentlyNonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @RecentlyNonNull
        public ItemBuilder setName(@RecentlyNonNull String str) {
            set("&in", str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @RecentlyNonNull
        public ItemBuilder setPrice(double d10) {
            set("&ip", Double.toString(d10));
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@RecentlyNonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@RecentlyNonNull String str) {
            super.setPromotionAction(str);
            return this;
        }

        @RecentlyNonNull
        public ItemBuilder setQuantity(long j10) {
            set("&iq", Long.toString(j10));
            return this;
        }

        @RecentlyNonNull
        public ItemBuilder setSku(@RecentlyNonNull String str) {
            set("&ic", str);
            return this;
        }

        @RecentlyNonNull
        public ItemBuilder setTransactionId(@RecentlyNonNull String str) {
            set("&ti", str);
            return this;
        }
    }

    @VisibleForTesting
    public static class ScreenViewBuilder extends HitBuilder<ScreenViewBuilder> {
        public ScreenViewBuilder() {
            set("&t", "screenview");
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@RecentlyNonNull Product product, @RecentlyNonNull String str) {
            super.addImpression(product, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@RecentlyNonNull Product product) {
            super.addProduct(product);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@RecentlyNonNull Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@RecentlyNonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @RecentlyNonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@RecentlyNonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@RecentlyNonNull String str) {
            super.setPromotionAction(str);
            return this;
        }
    }

    @VisibleForTesting
    public static class SocialBuilder extends HitBuilder<SocialBuilder> {
        public SocialBuilder() {
            set("&t", NotificationCompat.CATEGORY_SOCIAL);
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@RecentlyNonNull Product product, @RecentlyNonNull String str) {
            super.addImpression(product, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@RecentlyNonNull Product product) {
            super.addProduct(product);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@RecentlyNonNull Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @RecentlyNonNull
        public SocialBuilder setAction(@RecentlyNonNull String str) {
            set("&sa", str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@RecentlyNonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @RecentlyNonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @RecentlyNonNull
        public SocialBuilder setNetwork(@RecentlyNonNull String str) {
            set("&sn", str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@RecentlyNonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@RecentlyNonNull String str) {
            super.setPromotionAction(str);
            return this;
        }

        @RecentlyNonNull
        public SocialBuilder setTarget(@RecentlyNonNull String str) {
            set("&st", str);
            return this;
        }
    }

    @VisibleForTesting
    @Deprecated
    public static class TransactionBuilder extends HitBuilder<TransactionBuilder> {
        public TransactionBuilder() {
            set("&t", "transaction");
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@RecentlyNonNull Product product, @RecentlyNonNull String str) {
            super.addImpression(product, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@RecentlyNonNull Product product) {
            super.addProduct(product);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@RecentlyNonNull Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @RecentlyNonNull
        public TransactionBuilder setAffiliation(@RecentlyNonNull String str) {
            set("&ta", str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@RecentlyNonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @RecentlyNonNull
        public TransactionBuilder setCurrencyCode(@RecentlyNonNull String str) {
            set("&cu", str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @RecentlyNonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@RecentlyNonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@RecentlyNonNull String str) {
            super.setPromotionAction(str);
            return this;
        }

        @RecentlyNonNull
        public TransactionBuilder setRevenue(double d10) {
            set("&tr", Double.toString(d10));
            return this;
        }

        @RecentlyNonNull
        public TransactionBuilder setShipping(double d10) {
            set("&ts", Double.toString(d10));
            return this;
        }

        @RecentlyNonNull
        public TransactionBuilder setTax(double d10) {
            set("&tt", Double.toString(d10));
            return this;
        }

        @RecentlyNonNull
        public TransactionBuilder setTransactionId(@RecentlyNonNull String str) {
            set("&ti", str);
            return this;
        }
    }

    @VisibleForTesting
    public static class EventBuilder extends HitBuilder<EventBuilder> {
        public EventBuilder() {
            set("&t", NotificationCompat.CATEGORY_EVENT);
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@RecentlyNonNull Product product, @RecentlyNonNull String str) {
            super.addImpression(product, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@RecentlyNonNull Product product) {
            super.addProduct(product);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@RecentlyNonNull Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @RecentlyNonNull
        public EventBuilder setAction(@RecentlyNonNull String str) {
            set("&ea", str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@RecentlyNonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @RecentlyNonNull
        public EventBuilder setCategory(@RecentlyNonNull String str) {
            set("&ec", str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @RecentlyNonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @RecentlyNonNull
        public EventBuilder setLabel(@RecentlyNonNull String str) {
            set("&el", str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@RecentlyNonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@RecentlyNonNull String str) {
            super.setPromotionAction(str);
            return this;
        }

        @RecentlyNonNull
        public EventBuilder setValue(long j10) {
            set("&ev", Long.toString(j10));
            return this;
        }

        public EventBuilder(@RecentlyNonNull String str, @RecentlyNonNull String str2) {
            this();
            setCategory(str);
            setAction(str2);
        }
    }

    @VisibleForTesting
    public static class TimingBuilder extends HitBuilder<TimingBuilder> {
        public TimingBuilder() {
            set("&t", "timing");
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addImpression(@RecentlyNonNull Product product, @RecentlyNonNull String str) {
            super.addImpression(product, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addProduct(@RecentlyNonNull Product product) {
            super.addProduct(product);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder addPromotion(@RecentlyNonNull Promotion promotion) {
            super.addPromotion(promotion);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCampaignParamsFromUrl(@RecentlyNonNull String str) {
            super.setCampaignParamsFromUrl(str);
            return this;
        }

        @RecentlyNonNull
        public TimingBuilder setCategory(@RecentlyNonNull String str) {
            set("&utc", str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomDimension(int i10, @RecentlyNonNull String str) {
            super.setCustomDimension(i10, str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setCustomMetric(int i10, float f10) {
            super.setCustomMetric(i10, f10);
            return this;
        }

        @RecentlyNonNull
        public TimingBuilder setLabel(@RecentlyNonNull String str) {
            set("&utl", str);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNewSession() {
            super.setNewSession();
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setNonInteraction(boolean z10) {
            super.setNonInteraction(z10);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setProductAction(@RecentlyNonNull ProductAction productAction) {
            super.setProductAction(productAction);
            return this;
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        @RecentlyNonNull
        public final /* bridge */ /* synthetic */ HitBuilder setPromotionAction(@RecentlyNonNull String str) {
            super.setPromotionAction(str);
            return this;
        }

        @RecentlyNonNull
        public TimingBuilder setValue(long j10) {
            set("&utt", Long.toString(j10));
            return this;
        }

        @RecentlyNonNull
        public TimingBuilder setVariable(@RecentlyNonNull String str) {
            set("&utv", str);
            return this;
        }

        public TimingBuilder(@RecentlyNonNull String str, @RecentlyNonNull String str2, long j10) {
            this();
            setVariable(str2);
            setValue(j10);
            setCategory(str);
        }
    }
}
