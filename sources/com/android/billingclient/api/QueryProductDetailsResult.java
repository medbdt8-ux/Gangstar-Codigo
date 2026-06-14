package com.android.billingclient.api;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@zzo
public final class QueryProductDetailsResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f6019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f6020b;

    QueryProductDetailsResult(List list, List list2) {
        this.f6019a = list;
        this.f6020b = list2;
    }

    @NonNull
    public static QueryProductDetailsResult create(@NonNull List<ProductDetails> list, @NonNull List<UnfetchedProduct> list2) {
        return new QueryProductDetailsResult(list, list2);
    }

    @NonNull
    @zzo
    public List<ProductDetails> getProductDetailsList() {
        return this.f6019a;
    }

    @NonNull
    @zzo
    public List<UnfetchedProduct> getUnfetchedProductList() {
        return this.f6020b;
    }
}
