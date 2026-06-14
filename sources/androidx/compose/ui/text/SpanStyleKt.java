package androidx.compose.ui.text;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.ShadowKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.FontWeightKt;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.BaselineShiftKt;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDrawStyle;
import androidx.compose.ui.text.style.TextDrawStyleKt;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextGeometricTransformKt;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import oc.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class SpanStyleKt {
    private static final long DefaultBackgroundColor;
    private static final long DefaultColor;
    private static final long DefaultFontSize = TextUnitKt.getSp(14);
    private static final long DefaultLetterSpacing = TextUnitKt.getSp(0);

    static {
        Color.Companion companion = Color.Companion;
        DefaultBackgroundColor = companion.m1866getTransparent0d7_KjU();
        DefaultColor = companion.m1857getBlack0d7_KjU();
    }

    @NotNull
    public static final SpanStyle lerp(@NotNull SpanStyle start, @NotNull SpanStyle stop, float f10) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(stop, "stop");
        TextDrawStyle textDrawStyleLerp = TextDrawStyleKt.lerp(start.getTextDrawStyle$ui_text_release(), stop.getTextDrawStyle$ui_text_release(), f10);
        FontFamily fontFamily = (FontFamily) lerpDiscrete(start.getFontFamily(), stop.getFontFamily(), f10);
        long jM3691lerpTextUnitInheritableC3pnCVY = m3691lerpTextUnitInheritableC3pnCVY(start.m3687getFontSizeXSAIIZE(), stop.m3687getFontSizeXSAIIZE(), f10);
        FontWeight fontWeight = start.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.Companion.getNormal();
        }
        FontWeight fontWeight2 = stop.getFontWeight();
        if (fontWeight2 == null) {
            fontWeight2 = FontWeight.Companion.getNormal();
        }
        FontWeight fontWeightLerp = FontWeightKt.lerp(fontWeight, fontWeight2, f10);
        FontStyle fontStyle = (FontStyle) lerpDiscrete(start.m3688getFontStyle4Lr2A7w(), stop.m3688getFontStyle4Lr2A7w(), f10);
        FontSynthesis fontSynthesis = (FontSynthesis) lerpDiscrete(start.m3689getFontSynthesisZQGJjVo(), stop.m3689getFontSynthesisZQGJjVo(), f10);
        String str = (String) lerpDiscrete(start.getFontFeatureSettings(), stop.getFontFeatureSettings(), f10);
        long jM3691lerpTextUnitInheritableC3pnCVY2 = m3691lerpTextUnitInheritableC3pnCVY(start.m3690getLetterSpacingXSAIIZE(), stop.m3690getLetterSpacingXSAIIZE(), f10);
        BaselineShift baselineShiftM3685getBaselineShift5SSeXJ0 = start.m3685getBaselineShift5SSeXJ0();
        float fM3928unboximpl = baselineShiftM3685getBaselineShift5SSeXJ0 != null ? baselineShiftM3685getBaselineShift5SSeXJ0.m3928unboximpl() : BaselineShift.m3923constructorimpl(0.0f);
        BaselineShift baselineShiftM3685getBaselineShift5SSeXJ02 = stop.m3685getBaselineShift5SSeXJ0();
        float fM3935lerpjWV1Mfo = BaselineShiftKt.m3935lerpjWV1Mfo(fM3928unboximpl, baselineShiftM3685getBaselineShift5SSeXJ02 != null ? baselineShiftM3685getBaselineShift5SSeXJ02.m3928unboximpl() : BaselineShift.m3923constructorimpl(0.0f), f10);
        TextGeometricTransform textGeometricTransform = start.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = TextGeometricTransform.Companion.getNone$ui_text_release();
        }
        TextGeometricTransform textGeometricTransform2 = stop.getTextGeometricTransform();
        if (textGeometricTransform2 == null) {
            textGeometricTransform2 = TextGeometricTransform.Companion.getNone$ui_text_release();
        }
        TextGeometricTransform textGeometricTransformLerp = TextGeometricTransformKt.lerp(textGeometricTransform, textGeometricTransform2, f10);
        LocaleList localeList = (LocaleList) lerpDiscrete(start.getLocaleList(), stop.getLocaleList(), f10);
        long jM1883lerpjxsXWHM = ColorKt.m1883lerpjxsXWHM(start.m3684getBackground0d7_KjU(), stop.m3684getBackground0d7_KjU(), f10);
        TextDecoration textDecoration = (TextDecoration) lerpDiscrete(start.getTextDecoration(), stop.getTextDecoration(), f10);
        Shadow shadow = start.getShadow();
        if (shadow == null) {
            shadow = new Shadow(0L, 0L, 0.0f, 7, null);
        }
        Shadow shadow2 = stop.getShadow();
        if (shadow2 == null) {
            shadow2 = new Shadow(0L, 0L, 0.0f, 7, null);
        }
        return new SpanStyle(textDrawStyleLerp, jM3691lerpTextUnitInheritableC3pnCVY, fontWeightLerp, fontStyle, fontSynthesis, fontFamily, str, jM3691lerpTextUnitInheritableC3pnCVY2, BaselineShift.m3922boximpl(fM3935lerpjWV1Mfo), textGeometricTransformLerp, localeList, jM1883lerpjxsXWHM, textDecoration, ShadowKt.lerp(shadow, shadow2, f10), lerpPlatformStyle(start.getPlatformStyle(), stop.getPlatformStyle(), f10), (l) null);
    }

    public static final <T> T lerpDiscrete(T t10, T t11, float f10) {
        return ((double) f10) < 0.5d ? t10 : t11;
    }

    private static final PlatformSpanStyle lerpPlatformStyle(PlatformSpanStyle platformSpanStyle, PlatformSpanStyle platformSpanStyle2, float f10) {
        if (platformSpanStyle == null && platformSpanStyle2 == null) {
            return null;
        }
        if (platformSpanStyle == null) {
            platformSpanStyle = PlatformSpanStyle.Companion.getDefault();
        }
        if (platformSpanStyle2 == null) {
            platformSpanStyle2 = PlatformSpanStyle.Companion.getDefault();
        }
        return AndroidTextStyle_androidKt.lerp(platformSpanStyle, platformSpanStyle2, f10);
    }

    /* JADX INFO: renamed from: lerpTextUnitInheritable-C3pnCVY, reason: not valid java name */
    public static final long m3691lerpTextUnitInheritableC3pnCVY(long j10, long j11, float f10) {
        return (TextUnitKt.m4264isUnspecifiedR2X_6o(j10) || TextUnitKt.m4264isUnspecifiedR2X_6o(j11)) ? ((TextUnit) lerpDiscrete(TextUnit.m4236boximpl(j10), TextUnit.m4236boximpl(j11), f10)).m4255unboximpl() : TextUnitKt.m4266lerpC3pnCVY(j10, j11, f10);
    }

    @NotNull
    public static final SpanStyle resolveSpanStyleDefaults(@NotNull SpanStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        TextDrawStyle textDrawStyleTakeOrElse = style.getTextDrawStyle$ui_text_release().takeOrElse(new a() { // from class: androidx.compose.ui.text.SpanStyleKt.resolveSpanStyleDefaults.1
            @Override // oc.a
            @NotNull
            public final TextDrawStyle invoke() {
                return TextDrawStyle.Companion.m3991from8_81llA(SpanStyleKt.DefaultColor);
            }
        });
        long jM3687getFontSizeXSAIIZE = TextUnitKt.m4264isUnspecifiedR2X_6o(style.m3687getFontSizeXSAIIZE()) ? DefaultFontSize : style.m3687getFontSizeXSAIIZE();
        FontWeight fontWeight = style.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.Companion.getNormal();
        }
        FontWeight fontWeight2 = fontWeight;
        FontStyle fontStyleM3688getFontStyle4Lr2A7w = style.m3688getFontStyle4Lr2A7w();
        FontStyle fontStyleM3788boximpl = FontStyle.m3788boximpl(fontStyleM3688getFontStyle4Lr2A7w != null ? fontStyleM3688getFontStyle4Lr2A7w.m3794unboximpl() : FontStyle.Companion.m3796getNormal_LCdwA());
        FontSynthesis fontSynthesisM3689getFontSynthesisZQGJjVo = style.m3689getFontSynthesisZQGJjVo();
        FontSynthesis fontSynthesisM3797boximpl = FontSynthesis.m3797boximpl(fontSynthesisM3689getFontSynthesisZQGJjVo != null ? fontSynthesisM3689getFontSynthesisZQGJjVo.m3805unboximpl() : FontSynthesis.Companion.m3806getAllGVVA2EU());
        FontFamily fontFamily = style.getFontFamily();
        if (fontFamily == null) {
            fontFamily = FontFamily.Companion.getDefault();
        }
        FontFamily fontFamily2 = fontFamily;
        String fontFeatureSettings = style.getFontFeatureSettings();
        if (fontFeatureSettings == null) {
            fontFeatureSettings = "";
        }
        String str = fontFeatureSettings;
        long jM3690getLetterSpacingXSAIIZE = TextUnitKt.m4264isUnspecifiedR2X_6o(style.m3690getLetterSpacingXSAIIZE()) ? DefaultLetterSpacing : style.m3690getLetterSpacingXSAIIZE();
        BaselineShift baselineShiftM3685getBaselineShift5SSeXJ0 = style.m3685getBaselineShift5SSeXJ0();
        BaselineShift baselineShiftM3922boximpl = BaselineShift.m3922boximpl(baselineShiftM3685getBaselineShift5SSeXJ0 != null ? baselineShiftM3685getBaselineShift5SSeXJ0.m3928unboximpl() : BaselineShift.Companion.m3932getNoney9eOQZs());
        TextGeometricTransform textGeometricTransform = style.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = TextGeometricTransform.Companion.getNone$ui_text_release();
        }
        TextGeometricTransform textGeometricTransform2 = textGeometricTransform;
        LocaleList localeList = style.getLocaleList();
        if (localeList == null) {
            localeList = LocaleList.Companion.getCurrent();
        }
        LocaleList localeList2 = localeList;
        long jM3684getBackground0d7_KjU = style.m3684getBackground0d7_KjU();
        if (jM3684getBackground0d7_KjU == Color.Companion.m1867getUnspecified0d7_KjU()) {
            jM3684getBackground0d7_KjU = DefaultBackgroundColor;
        }
        long j10 = jM3684getBackground0d7_KjU;
        TextDecoration textDecoration = style.getTextDecoration();
        if (textDecoration == null) {
            textDecoration = TextDecoration.Companion.getNone();
        }
        TextDecoration textDecoration2 = textDecoration;
        Shadow shadow = style.getShadow();
        if (shadow == null) {
            shadow = Shadow.Companion.getNone();
        }
        return new SpanStyle(textDrawStyleTakeOrElse, jM3687getFontSizeXSAIIZE, fontWeight2, fontStyleM3788boximpl, fontSynthesisM3797boximpl, fontFamily2, str, jM3690getLetterSpacingXSAIIZE, baselineShiftM3922boximpl, textGeometricTransform2, localeList2, j10, textDecoration2, shadow, style.getPlatformStyle(), (l) null);
    }
}
