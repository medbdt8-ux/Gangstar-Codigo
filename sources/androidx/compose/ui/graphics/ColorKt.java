package androidx.compose.ui.graphics;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaceKt;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.util.MathHelpersKt;
import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ColorKt {
    @Stable
    public static final long Color(float f10, float f11, float f12, float f13, @NotNull ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        float minValue = colorSpace.getMinValue(0);
        if (f10 <= colorSpace.getMaxValue(0) && minValue <= f10) {
            float minValue2 = colorSpace.getMinValue(1);
            if (f11 <= colorSpace.getMaxValue(1) && minValue2 <= f11) {
                float minValue3 = colorSpace.getMinValue(2);
                if (f12 <= colorSpace.getMaxValue(2) && minValue3 <= f12 && 0.0f <= f13 && f13 <= 1.0f) {
                    if (colorSpace.isSrgb()) {
                        return Color.m1827constructorimpl(ULong.m8291constructorimpl(ULong.m8291constructorimpl(ULong.m8291constructorimpl((((((int) ((f10 * 255.0f) + 0.5f)) << 16) | (((int) ((f13 * 255.0f) + 0.5f)) << 24)) | (((int) ((f11 * 255.0f) + 0.5f)) << 8)) | ((int) ((f12 * 255.0f) + 0.5f))) & 4294967295L) << 32));
                    }
                    if (colorSpace.getComponentCount() != 3) {
                        throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
                    }
                    int id$ui_graphics_release = colorSpace.getId$ui_graphics_release();
                    if (id$ui_graphics_release == -1) {
                        throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
                    }
                    short sM1925constructorimpl = Float16.m1925constructorimpl(f10);
                    return Color.m1827constructorimpl(ULong.m8291constructorimpl(ULong.m8291constructorimpl(ULong.m8291constructorimpl(ULong.m8291constructorimpl(ULong.m8291constructorimpl(ULong.m8291constructorimpl(ULong.m8291constructorimpl(Float16.m1925constructorimpl(f11)) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ULong.m8291constructorimpl(ULong.m8291constructorimpl(ULong.m8291constructorimpl(sM1925constructorimpl) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48)) | ULong.m8291constructorimpl(ULong.m8291constructorimpl(ULong.m8291constructorimpl(Float16.m1925constructorimpl(f12)) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16)) | ULong.m8291constructorimpl(ULong.m8291constructorimpl(ULong.m8291constructorimpl((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6)) | ULong.m8291constructorimpl(ULong.m8291constructorimpl(id$ui_graphics_release) & 63)));
                }
            }
        }
        throw new IllegalArgumentException(("red = " + f10 + ", green = " + f11 + ", blue = " + f12 + ", alpha = " + f13 + " outside the range for " + colorSpace).toString());
    }

    public static /* synthetic */ long Color$default(float f10, float f11, float f12, float f13, ColorSpace colorSpace, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            f13 = 1.0f;
        }
        if ((i10 & 16) != 0) {
            colorSpace = ColorSpaces.INSTANCE.getSrgb();
        }
        return Color(f10, f11, f12, f13, colorSpace);
    }

    private static final float compositeComponent(float f10, float f11, float f12, float f13, float f14) {
        if (f14 == 0.0f) {
            return 0.0f;
        }
        return ((f10 * f12) + ((f11 * f13) * (1.0f - f12))) / f14;
    }

    @Stable
    /* JADX INFO: renamed from: compositeOver--OWjLjI, reason: not valid java name */
    public static final long m1877compositeOverOWjLjI(long j10, long j11) {
        long jM1828convertvNxB06k = Color.m1828convertvNxB06k(j10, Color.m1835getColorSpaceimpl(j11));
        float fM1833getAlphaimpl = Color.m1833getAlphaimpl(j11);
        float fM1833getAlphaimpl2 = Color.m1833getAlphaimpl(jM1828convertvNxB06k);
        float f10 = 1.0f - fM1833getAlphaimpl2;
        float f11 = (fM1833getAlphaimpl * f10) + fM1833getAlphaimpl2;
        return Color(f11 == 0.0f ? 0.0f : ((Color.m1837getRedimpl(jM1828convertvNxB06k) * fM1833getAlphaimpl2) + ((Color.m1837getRedimpl(j11) * fM1833getAlphaimpl) * f10)) / f11, f11 == 0.0f ? 0.0f : ((Color.m1836getGreenimpl(jM1828convertvNxB06k) * fM1833getAlphaimpl2) + ((Color.m1836getGreenimpl(j11) * fM1833getAlphaimpl) * f10)) / f11, f11 != 0.0f ? ((Color.m1834getBlueimpl(jM1828convertvNxB06k) * fM1833getAlphaimpl2) + ((Color.m1834getBlueimpl(j11) * fM1833getAlphaimpl) * f10)) / f11 : 0.0f, f11, Color.m1835getColorSpaceimpl(j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getComponents-8_81llA, reason: not valid java name */
    public static final float[] m1878getComponents8_81llA(long j10) {
        return new float[]{Color.m1837getRedimpl(j10), Color.m1836getGreenimpl(j10), Color.m1834getBlueimpl(j10), Color.m1833getAlphaimpl(j10)};
    }

    /* JADX INFO: renamed from: isSpecified-8_81llA, reason: not valid java name */
    public static final boolean m1879isSpecified8_81llA(long j10) {
        return j10 != Color.Companion.m1867getUnspecified0d7_KjU();
    }

    @Stable
    /* JADX INFO: renamed from: isSpecified-8_81llA$annotations, reason: not valid java name */
    public static /* synthetic */ void m1880isSpecified8_81llA$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified-8_81llA, reason: not valid java name */
    public static final boolean m1881isUnspecified8_81llA(long j10) {
        return j10 == Color.Companion.m1867getUnspecified0d7_KjU();
    }

    @Stable
    /* JADX INFO: renamed from: isUnspecified-8_81llA$annotations, reason: not valid java name */
    public static /* synthetic */ void m1882isUnspecified8_81llA$annotations(long j10) {
    }

    @Stable
    /* JADX INFO: renamed from: lerp-jxsXWHM, reason: not valid java name */
    public static final long m1883lerpjxsXWHM(long j10, long j11, float f10) {
        ColorSpace oklab = ColorSpaces.INSTANCE.getOklab();
        long jM1828convertvNxB06k = Color.m1828convertvNxB06k(j10, oklab);
        long jM1828convertvNxB06k2 = Color.m1828convertvNxB06k(j11, oklab);
        float fM1833getAlphaimpl = Color.m1833getAlphaimpl(jM1828convertvNxB06k);
        float fM1837getRedimpl = Color.m1837getRedimpl(jM1828convertvNxB06k);
        float fM1836getGreenimpl = Color.m1836getGreenimpl(jM1828convertvNxB06k);
        float fM1834getBlueimpl = Color.m1834getBlueimpl(jM1828convertvNxB06k);
        float fM1833getAlphaimpl2 = Color.m1833getAlphaimpl(jM1828convertvNxB06k2);
        float fM1837getRedimpl2 = Color.m1837getRedimpl(jM1828convertvNxB06k2);
        float fM1836getGreenimpl2 = Color.m1836getGreenimpl(jM1828convertvNxB06k2);
        float fM1834getBlueimpl2 = Color.m1834getBlueimpl(jM1828convertvNxB06k2);
        return Color.m1828convertvNxB06k(Color(MathHelpersKt.lerp(fM1837getRedimpl, fM1837getRedimpl2, f10), MathHelpersKt.lerp(fM1836getGreenimpl, fM1836getGreenimpl2, f10), MathHelpersKt.lerp(fM1834getBlueimpl, fM1834getBlueimpl2, f10), MathHelpersKt.lerp(fM1833getAlphaimpl, fM1833getAlphaimpl2, f10), oklab), Color.m1835getColorSpaceimpl(j11));
    }

    @Stable
    /* JADX INFO: renamed from: luminance-8_81llA, reason: not valid java name */
    public static final float m1884luminance8_81llA(long j10) {
        ColorSpace colorSpaceM1835getColorSpaceimpl = Color.m1835getColorSpaceimpl(j10);
        if (ColorModel.m2189equalsimpl0(colorSpaceM1835getColorSpaceimpl.m2198getModelxdoWZVw(), ColorModel.Companion.m2196getRgbxdoWZVw())) {
            oc.l eotf = ((Rgb) colorSpaceM1835getColorSpaceimpl).getEotf();
            return saturate((float) ((((Number) eotf.invoke(Double.valueOf(Color.m1837getRedimpl(j10)))).doubleValue() * 0.2126d) + (((Number) eotf.invoke(Double.valueOf(Color.m1836getGreenimpl(j10)))).doubleValue() * 0.7152d) + (((Number) eotf.invoke(Double.valueOf(Color.m1834getBlueimpl(j10)))).doubleValue() * 0.0722d)));
        }
        throw new IllegalArgumentException(("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) ColorModel.m2192toStringimpl(colorSpaceM1835getColorSpaceimpl.m2198getModelxdoWZVw()))).toString());
    }

    private static final float saturate(float f10) {
        float f11 = 0.0f;
        if (f10 > 0.0f) {
            f11 = 1.0f;
            if (f10 < 1.0f) {
                return f10;
            }
        }
        return f11;
    }

    /* JADX INFO: renamed from: takeOrElse-DxMtmZc, reason: not valid java name */
    public static final long m1885takeOrElseDxMtmZc(long j10, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return j10 != Color.Companion.m1867getUnspecified0d7_KjU() ? j10 : ((Color) block.invoke()).m1841unboximpl();
    }

    @Stable
    /* JADX INFO: renamed from: toArgb-8_81llA, reason: not valid java name */
    public static final int m1886toArgb8_81llA(long j10) {
        ColorSpace colorSpaceM1835getColorSpaceimpl = Color.m1835getColorSpaceimpl(j10);
        if (colorSpaceM1835getColorSpaceimpl.isSrgb()) {
            return (int) ULong.m8291constructorimpl(j10 >>> 32);
        }
        float[] fArrM1878getComponents8_81llA = m1878getComponents8_81llA(j10);
        ColorSpaceKt.m2200connectYBCOT_4$default(colorSpaceM1835getColorSpaceimpl, null, 0, 3, null).transform(fArrM1878getComponents8_81llA);
        return ((int) ((fArrM1878getComponents8_81llA[2] * 255.0f) + 0.5f)) | (((int) ((fArrM1878getComponents8_81llA[3] * 255.0f) + 0.5f)) << 24) | (((int) ((fArrM1878getComponents8_81llA[0] * 255.0f) + 0.5f)) << 16) | (((int) ((fArrM1878getComponents8_81llA[1] * 255.0f) + 0.5f)) << 8);
    }

    public static /* synthetic */ long Color$default(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i13 = 255;
        }
        return Color(i10, i11, i12, i13);
    }

    @Stable
    public static final long Color(int i10) {
        return Color.m1827constructorimpl(ULong.m8291constructorimpl(ULong.m8291constructorimpl(i10) << 32));
    }

    @Stable
    public static final long Color(long j10) {
        return Color.m1827constructorimpl(ULong.m8291constructorimpl(ULong.m8291constructorimpl(ULong.m8291constructorimpl(j10) & 4294967295L) << 32));
    }

    @Stable
    public static final long Color(int i10, int i11, int i12, int i13) {
        return Color(((i10 & 255) << 16) | ((i13 & 255) << 24) | ((i11 & 255) << 8) | (i12 & 255));
    }
}
