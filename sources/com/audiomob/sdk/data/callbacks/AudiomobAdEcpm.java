package com.audiomob.sdk.data.callbacks;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AudiomobAdEcpm extends AudiomobAd {

    @NotNull
    private final String currency;
    private final float ecpm;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudiomobAdEcpm(@NotNull String adUnit, @NotNull String id2, float f10, @NotNull String currency) {
        super(adUnit, id2);
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.ecpm = f10;
        this.currency = currency;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    public final float getEcpm() {
        return this.ecpm;
    }
}
