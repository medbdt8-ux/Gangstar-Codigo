package com.unity3d.ads.core.domain.billing;

import jc.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface ProductDetailsFetcher {
    @Nullable
    Object fetchProductDetails(@NotNull String str, @NotNull c<? super ProductDetailsResult> cVar);
}
