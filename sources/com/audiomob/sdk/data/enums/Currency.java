package com.audiomob.sdk.data.enums;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class Currency {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ Currency[] $VALUES;
    public static final Currency USD = new Currency("USD", 0);

    private static final /* synthetic */ Currency[] $values() {
        return new Currency[]{USD};
    }

    static {
        Currency[] currencyArr$values = $values();
        $VALUES = currencyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(currencyArr$values);
    }

    private Currency(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static Currency valueOf(String str) {
        return (Currency) Enum.valueOf(Currency.class, str);
    }

    public static Currency[] values() {
        return (Currency[]) $VALUES.clone();
    }
}
