package io.odeeo.internal.k2;

/* JADX INFO: loaded from: classes10.dex */
public final class j {
    public static final float round(float f10, int i10) {
        return kotlin.math.b.roundToInt(f10 * r5) / ((float) Math.pow(10.0d, i10));
    }

    public static final float roundTwo(float f10) {
        return round(f10, 2);
    }
}
