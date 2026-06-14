package io.bidmachine.util;

import android.graphics.Color;
import android.os.Build;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.Size;
import androidx.core.view.ViewCompat;
import com.google.android.material.color.utilities.Contrast;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ColorUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorUtils f64792a = new ColorUtils();

    private ColorUtils() {
    }

    public static /* synthetic */ int avg$default(ColorUtils colorUtils, int[] iArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 1;
        }
        return colorUtils.avg(iArr, z10, i10);
    }

    public static /* synthetic */ int rgba$default(ColorUtils colorUtils, float f10, float f11, float f12, Float f13, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            f13 = null;
        }
        return colorUtils.rgba(f10, f11, f12, f13);
    }

    @ColorInt
    public final int alpha(@ColorInt int i10) {
        return Color.alpha(i10);
    }

    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    public final float alphaNormalized(@ColorInt int i10) {
        return normalized(alpha(i10));
    }

    @ColorInt
    public final int argb(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f11, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f12, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f13) {
        return Build.VERSION.SDK_INT >= 26 ? Color.argb(f10, f11, f12, f13) : (toColorInt(f10) << 24) | (toColorInt(f11) << 16) | (toColorInt(f12) << 8) | toColorInt(f13);
    }

    @ColorInt
    public final int avg(@NotNull int[] pixels, boolean z10, @Size(min = 1) int i10) {
        Intrinsics.checkNotNullParameter(pixels, "pixels");
        int i11 = z10 ? 4 : 3;
        float[] fArr = new float[i11];
        int length = pixels.length - 1;
        if (i10 <= 0) {
            throw new IllegalArgumentException("Step must be positive, was: " + i10 + '.');
        }
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, length, i10);
        long j10 = 0;
        if (progressionLastElement >= 0) {
            int i12 = 0;
            while (true) {
                int i13 = pixels[i12];
                float f10 = fArr[0];
                ColorUtils colorUtils = f64792a;
                fArr[0] = f10 + colorUtils.redNormalized(i13);
                fArr[1] = fArr[1] + colorUtils.greenNormalized(i13);
                fArr[2] = fArr[2] + colorUtils.blueNormalized(i13);
                if (i11 > 3) {
                    fArr[3] = fArr[3] + colorUtils.alphaNormalized(i13);
                }
                j10++;
                if (i12 == progressionLastElement) {
                    break;
                }
                i12 += i10;
            }
        }
        float f11 = j10;
        float f12 = fArr[0] / f11;
        float f13 = fArr[1] / f11;
        float f14 = fArr[2] / f11;
        Float orNull = kotlin.collections.n.getOrNull(fArr, 3);
        return rgba(f12, f13, f14, orNull != null ? Float.valueOf(orNull.floatValue() / f11) : null);
    }

    @ColorInt
    public final int blerp(@ColorInt int i10, @ColorInt int i11, @ColorInt int i12, @ColorInt int i13, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f11, boolean z10) {
        return lerp(lerp(i10, i11, f10, z10), lerp(i12, i13, f10, z10), f11, z10);
    }

    @ColorInt
    public final int blue(@ColorInt int i10) {
        return Color.blue(i10);
    }

    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    public final float blueNormalized(@ColorInt int i10) {
        return normalized(blue(i10));
    }

    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    public final float brightness(@ColorInt int i10) {
        return Math.max(redNormalized(i10), Math.max(greenNormalized(i10), blueNormalized(i10)));
    }

    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    public final float dist(@ColorInt int i10, @ColorInt int i11) {
        float fRedNormalized = redNormalized(i10) - redNormalized(i11);
        float fGreenNormalized = greenNormalized(i10) - greenNormalized(i11);
        float fBlueNormalized = blueNormalized(i10) - blueNormalized(i11);
        return (float) Math.sqrt((fRedNormalized * fRedNormalized) + (fGreenNormalized * fGreenNormalized) + (fBlueNormalized * fBlueNormalized));
    }

    @ColorInt
    public final int green(@ColorInt int i10) {
        return Color.green(i10);
    }

    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    public final float greenNormalized(@ColorInt int i10) {
        return normalized(green(i10));
    }

    @ColorInt
    public final int lerp(@ColorInt int i10, @ColorInt int i11, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10, boolean z10) {
        return rgba(MathUtils.lerp(redNormalized(i10), redNormalized(i11), f10), MathUtils.lerp(greenNormalized(i10), greenNormalized(i11), f10), MathUtils.lerp(blueNormalized(i10), blueNormalized(i11), f10), z10 ? Float.valueOf(MathUtils.lerp(alphaNormalized(i10), alphaNormalized(i11), f10)) : null);
    }

    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    public final float normalized(@ColorInt int i10) {
        return kotlin.ranges.m.coerceIn(i10 / 255.0f, 0.0f, 1.0f);
    }

    @ColorInt
    public final int red(@ColorInt int i10) {
        return Color.red(i10);
    }

    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    public final float redNormalized(@ColorInt int i10) {
        return normalized(red(i10));
    }

    @ColorInt
    public final int rgb(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f11, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f12) {
        return Build.VERSION.SDK_INT >= 26 ? Color.rgb(f10, f11, f12) : (toColorInt(f10) << 16) | ViewCompat.MEASURED_STATE_MASK | (toColorInt(f11) << 8) | toColorInt(f12);
    }

    @ColorInt
    public final int rgba(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f11, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f12, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) @Nullable Float f13) {
        return f13 != null ? argb(f13.floatValue(), f10, f11, f12) : rgb(f10, f11, f12);
    }

    public final int toColorInt(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10) {
        return (int) ((f10 * 255.0f) + 0.5f);
    }
}
