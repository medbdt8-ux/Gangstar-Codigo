package androidx.compose.ui.text.platform.extensions;

import android.graphics.Typeface;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import oc.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class TextPaintExtensions_androidKt {
    @NotNull
    public static final SpanStyle applySpanStyle(@NotNull AndroidTextPaint androidTextPaint, @NotNull SpanStyle style, @NotNull r resolveTypeface, @NotNull Density density) {
        Intrinsics.checkNotNullParameter(androidTextPaint, "<this>");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(resolveTypeface, "resolveTypeface");
        Intrinsics.checkNotNullParameter(density, "density");
        long jM4245getTypeUIouoOA = TextUnit.m4245getTypeUIouoOA(style.m3687getFontSizeXSAIIZE());
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4279getSpUIouoOA())) {
            androidTextPaint.setTextSize(density.mo352toPxR2X_6o(style.m3687getFontSizeXSAIIZE()));
        } else if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4278getEmUIouoOA())) {
            androidTextPaint.setTextSize(androidTextPaint.getTextSize() * TextUnit.m4246getValueimpl(style.m3687getFontSizeXSAIIZE()));
        }
        if (hasFontAttributes(style)) {
            FontFamily fontFamily = style.getFontFamily();
            FontWeight fontWeight = style.getFontWeight();
            if (fontWeight == null) {
                fontWeight = FontWeight.Companion.getNormal();
            }
            FontStyle fontStyleM3688getFontStyle4Lr2A7w = style.m3688getFontStyle4Lr2A7w();
            FontStyle fontStyleM3788boximpl = FontStyle.m3788boximpl(fontStyleM3688getFontStyle4Lr2A7w != null ? fontStyleM3688getFontStyle4Lr2A7w.m3794unboximpl() : FontStyle.Companion.m3796getNormal_LCdwA());
            FontSynthesis fontSynthesisM3689getFontSynthesisZQGJjVo = style.m3689getFontSynthesisZQGJjVo();
            androidTextPaint.setTypeface((Typeface) resolveTypeface.invoke(fontFamily, fontWeight, fontStyleM3788boximpl, FontSynthesis.m3797boximpl(fontSynthesisM3689getFontSynthesisZQGJjVo != null ? fontSynthesisM3689getFontSynthesisZQGJjVo.m3805unboximpl() : FontSynthesis.Companion.m3806getAllGVVA2EU())));
        }
        if (style.getLocaleList() != null && !Intrinsics.areEqual(style.getLocaleList(), LocaleList.Companion.getCurrent())) {
            LocaleListHelperMethods.INSTANCE.setTextLocales(androidTextPaint, style.getLocaleList());
        }
        long jM4245getTypeUIouoOA2 = TextUnit.m4245getTypeUIouoOA(style.m3690getLetterSpacingXSAIIZE());
        if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA2, companion.m4278getEmUIouoOA())) {
            androidTextPaint.setLetterSpacing(TextUnit.m4246getValueimpl(style.m3690getLetterSpacingXSAIIZE()));
        } else {
            TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA2, companion.m4279getSpUIouoOA());
        }
        if (style.getFontFeatureSettings() != null && !Intrinsics.areEqual(style.getFontFeatureSettings(), "")) {
            androidTextPaint.setFontFeatureSettings(style.getFontFeatureSettings());
        }
        if (style.getTextGeometricTransform() != null && !Intrinsics.areEqual(style.getTextGeometricTransform(), TextGeometricTransform.Companion.getNone$ui_text_release())) {
            androidTextPaint.setTextScaleX(androidTextPaint.getTextScaleX() * style.getTextGeometricTransform().getScaleX());
            androidTextPaint.setTextSkewX(androidTextPaint.getTextSkewX() + style.getTextGeometricTransform().getSkewX());
        }
        androidTextPaint.m3906setColor8_81llA(style.m3686getColor0d7_KjU());
        androidTextPaint.m3905setBrushd16Qtg0(style.getBrush(), Size.Companion.m1672getUnspecifiedNHjbRc());
        androidTextPaint.setShadow(style.getShadow());
        androidTextPaint.setTextDecoration(style.getTextDecoration());
        long jM4257getUnspecifiedXSAIIZE = (!TextUnitType.m4274equalsimpl0(TextUnit.m4245getTypeUIouoOA(style.m3690getLetterSpacingXSAIIZE()), companion.m4279getSpUIouoOA()) || TextUnit.m4246getValueimpl(style.m3690getLetterSpacingXSAIIZE()) == 0.0f) ? TextUnit.Companion.m4257getUnspecifiedXSAIIZE() : style.m3690getLetterSpacingXSAIIZE();
        long jM3684getBackground0d7_KjU = style.m3684getBackground0d7_KjU();
        Color.Companion companion2 = Color.Companion;
        long jM1867getUnspecified0d7_KjU = Color.m1832equalsimpl0(jM3684getBackground0d7_KjU, companion2.m1866getTransparent0d7_KjU()) ? companion2.m1867getUnspecified0d7_KjU() : style.m3684getBackground0d7_KjU();
        BaselineShift baselineShiftM3685getBaselineShift5SSeXJ0 = style.m3685getBaselineShift5SSeXJ0();
        return new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, jM4257getUnspecifiedXSAIIZE, baselineShiftM3685getBaselineShift5SSeXJ0 == null ? false : BaselineShift.m3925equalsimpl0(baselineShiftM3685getBaselineShift5SSeXJ0.m3928unboximpl(), BaselineShift.Companion.m3932getNoney9eOQZs()) ? null : style.m3685getBaselineShift5SSeXJ0(), (TextGeometricTransform) null, (LocaleList) null, jM1867getUnspecified0d7_KjU, (TextDecoration) null, (Shadow) null, 13951, (l) null);
    }

    public static final boolean hasFontAttributes(@NotNull SpanStyle spanStyle) {
        Intrinsics.checkNotNullParameter(spanStyle, "<this>");
        return (spanStyle.getFontFamily() == null && spanStyle.m3688getFontStyle4Lr2A7w() == null && spanStyle.getFontWeight() == null) ? false : true;
    }
}
