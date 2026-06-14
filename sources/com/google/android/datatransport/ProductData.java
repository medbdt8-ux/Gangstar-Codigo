package com.google.android.datatransport;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class ProductData {
    public static ProductData withProductId(@Nullable Integer num) {
        return new c(num);
    }

    @Nullable
    public abstract Integer getProductId();
}
