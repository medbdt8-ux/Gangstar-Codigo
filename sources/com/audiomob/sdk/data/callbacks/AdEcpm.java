package com.audiomob.sdk.data.callbacks;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AdEcpm {

    @NotNull
    private String currency;
    private float value;

    public AdEcpm(float f10, @NotNull String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.value = f10;
        this.currency = currency;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    public final float getValue() {
        return this.value;
    }

    public final void setCurrency(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currency = str;
    }

    public final void setValue(float f10) {
        this.value = f10;
    }
}
