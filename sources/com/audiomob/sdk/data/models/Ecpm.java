package com.audiomob.sdk.data.models;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Ecpm {

    @SerializedName("currency")
    @NotNull
    private final String currency;

    @SerializedName("value")
    private final int value;

    public Ecpm(int i10, @NotNull String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.value = i10;
        this.currency = currency;
    }

    public static /* synthetic */ Ecpm copy$default(Ecpm ecpm, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = ecpm.value;
        }
        if ((i11 & 2) != 0) {
            str = ecpm.currency;
        }
        return ecpm.copy(i10, str);
    }

    public final int component1() {
        return this.value;
    }

    @NotNull
    public final String component2() {
        return this.currency;
    }

    @NotNull
    public final Ecpm copy(int i10, @NotNull String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new Ecpm(i10, currency);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ecpm)) {
            return false;
        }
        Ecpm ecpm = (Ecpm) obj;
        return this.value == ecpm.value && Intrinsics.areEqual(this.currency, ecpm.currency);
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    public final int getValue() {
        return this.value;
    }

    public int hashCode() {
        return (Integer.hashCode(this.value) * 31) + this.currency.hashCode();
    }

    @NotNull
    public String toString() {
        return "Ecpm(value=" + this.value + ", currency=" + this.currency + ')';
    }
}
