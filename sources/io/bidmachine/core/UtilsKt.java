package io.bidmachine.core;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class UtilsKt {
    @Nullable
    public static final Boolean convertToBooleanOrNull(@Nullable Integer num) {
        if (num != null && num.intValue() == 1) {
            return Boolean.TRUE;
        }
        if (num != null && num.intValue() == 0) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final int convertToInt(boolean z10) {
        return z10 ? 1 : 0;
    }

    @Nullable
    public static final Integer convertToIntOrNull(@Nullable Boolean bool) {
        if (bool != null) {
            return Integer.valueOf(convertToInt(bool.booleanValue()));
        }
        return null;
    }
}
