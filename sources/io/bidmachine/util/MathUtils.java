package io.bidmachine.util;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class MathUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MathUtils f64800a = new MathUtils();

    private MathUtils() {
    }

    public static final double lerp(double d10, double d11, double d12) {
        return d10 + (d12 * (d11 - d10));
    }

    @Nullable
    public static final Integer max(@Nullable Integer num, @Nullable Integer num2) {
        return num != null ? num2 != null ? Integer.valueOf(Math.max(num.intValue(), num2.intValue())) : num : num2;
    }

    @Nullable
    public static final Integer min(@Nullable Integer num, @Nullable Integer num2) {
        return num != null ? num2 != null ? Integer.valueOf(Math.min(num.intValue(), num2.intValue())) : num : num2;
    }

    public static final float lerp(float f10, float f11, float f12) {
        return f10 + (f12 * (f11 - f10));
    }

    @Nullable
    public static final Long max(@Nullable Long l10, @Nullable Long l11) {
        return l10 != null ? l11 != null ? Long.valueOf(Math.max(l10.longValue(), l11.longValue())) : l10 : l11;
    }

    @Nullable
    public static final Long min(@Nullable Long l10, @Nullable Long l11) {
        return l10 != null ? l11 != null ? Long.valueOf(Math.min(l10.longValue(), l11.longValue())) : l10 : l11;
    }

    @Nullable
    public static final Float max(@Nullable Float f10, @Nullable Float f11) {
        return f10 != null ? f11 != null ? Float.valueOf(Math.max(f10.floatValue(), f11.floatValue())) : f10 : f11;
    }

    @Nullable
    public static final Float min(@Nullable Float f10, @Nullable Float f11) {
        return f10 != null ? f11 != null ? Float.valueOf(Math.min(f10.floatValue(), f11.floatValue())) : f10 : f11;
    }

    @Nullable
    public static final Double max(@Nullable Double d10, @Nullable Double d11) {
        return d10 != null ? d11 != null ? Double.valueOf(Math.max(d10.doubleValue(), d11.doubleValue())) : d10 : d11;
    }

    @Nullable
    public static final Double min(@Nullable Double d10, @Nullable Double d11) {
        return d10 != null ? d11 != null ? Double.valueOf(Math.min(d10.doubleValue(), d11.doubleValue())) : d10 : d11;
    }
}
