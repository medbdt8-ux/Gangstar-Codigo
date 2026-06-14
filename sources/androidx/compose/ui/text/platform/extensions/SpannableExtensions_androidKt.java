package androidx.compose.ui.text.platform.extensions;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.android.style.BaselineShiftSpan;
import androidx.compose.ui.text.android.style.FontFeatureSpan;
import androidx.compose.ui.text.android.style.LetterSpacingSpanEm;
import androidx.compose.ui.text.android.style.LetterSpacingSpanPx;
import androidx.compose.ui.text.android.style.LineHeightSpan;
import androidx.compose.ui.text.android.style.LineHeightStyleSpan;
import androidx.compose.ui.text.android.style.ShadowSpan;
import androidx.compose.ui.text.android.style.SkewXSpan;
import androidx.compose.ui.text.android.style.TextDecorationSpan;
import androidx.compose.ui.text.android.style.TypefaceSpan;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.platform.style.ShaderBrushSpan;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.math.b;
import oc.q;
import oc.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class SpannableExtensions_androidKt {
    /* JADX INFO: renamed from: createLetterSpacingSpan-eAf_CNQ, reason: not valid java name */
    private static final MetricAffectingSpan m3912createLetterSpacingSpaneAf_CNQ(long j10, Density density) {
        long jM4245getTypeUIouoOA = TextUnit.m4245getTypeUIouoOA(j10);
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4279getSpUIouoOA())) {
            return new LetterSpacingSpanPx(density.mo352toPxR2X_6o(j10));
        }
        if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4278getEmUIouoOA())) {
            return new LetterSpacingSpanEm(TextUnit.m4246getValueimpl(j10));
        }
        return null;
    }

    public static final void flattenFontStylesAndApply(@Nullable SpanStyle spanStyle, @NotNull List<AnnotatedString.Range<SpanStyle>> spanStyles, @NotNull q block) {
        Intrinsics.checkNotNullParameter(spanStyles, "spanStyles");
        Intrinsics.checkNotNullParameter(block, "block");
        if (spanStyles.size() <= 1) {
            if (spanStyles.isEmpty()) {
                return;
            }
            block.invoke(merge(spanStyle, spanStyles.get(0).getItem()), Integer.valueOf(spanStyles.get(0).getStart()), Integer.valueOf(spanStyles.get(0).getEnd()));
            return;
        }
        int size = spanStyles.size();
        int i10 = size * 2;
        Integer[] numArr = new Integer[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            numArr[i11] = 0;
        }
        int size2 = spanStyles.size();
        for (int i12 = 0; i12 < size2; i12++) {
            AnnotatedString.Range<SpanStyle> range = spanStyles.get(i12);
            numArr[i12] = Integer.valueOf(range.getStart());
            numArr[i12 + size] = Integer.valueOf(range.getEnd());
        }
        n.sort(numArr);
        int iIntValue = ((Number) n.first(numArr)).intValue();
        for (int i13 = 0; i13 < i10; i13++) {
            Integer num = numArr[i13];
            int iIntValue2 = num.intValue();
            if (iIntValue2 != iIntValue) {
                int size3 = spanStyles.size();
                SpanStyle spanStyleMerge = spanStyle;
                for (int i14 = 0; i14 < size3; i14++) {
                    AnnotatedString.Range<SpanStyle> range2 = spanStyles.get(i14);
                    if (range2.getStart() != range2.getEnd() && AnnotatedStringKt.intersect(iIntValue, iIntValue2, range2.getStart(), range2.getEnd())) {
                        spanStyleMerge = merge(spanStyleMerge, range2.getItem());
                    }
                }
                if (spanStyleMerge != null) {
                    block.invoke(spanStyleMerge, Integer.valueOf(iIntValue), num);
                }
                iIntValue = iIntValue2;
            }
        }
    }

    private static final boolean hasFontAttributes(TextStyle textStyle) {
        return TextPaintExtensions_androidKt.hasFontAttributes(textStyle.toSpanStyle()) || textStyle.m3732getFontSynthesisZQGJjVo() != null;
    }

    private static final SpanStyle merge(SpanStyle spanStyle, SpanStyle spanStyle2) {
        return spanStyle == null ? spanStyle2 : spanStyle.merge(spanStyle2);
    }

    /* JADX INFO: renamed from: resolveLineHeightInPx-o2QH7mI, reason: not valid java name */
    private static final float m3913resolveLineHeightInPxo2QH7mI(long j10, float f10, Density density) {
        long jM4245getTypeUIouoOA = TextUnit.m4245getTypeUIouoOA(j10);
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4279getSpUIouoOA())) {
            return density.mo352toPxR2X_6o(j10);
        }
        if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4278getEmUIouoOA())) {
            return TextUnit.m4246getValueimpl(j10) * f10;
        }
        return Float.NaN;
    }

    /* JADX INFO: renamed from: setBackground-RPmYEkk, reason: not valid java name */
    public static final void m3914setBackgroundRPmYEkk(@NotNull Spannable setBackground, long j10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(setBackground, "$this$setBackground");
        if (j10 != Color.Companion.m1867getUnspecified0d7_KjU()) {
            setSpan(setBackground, new BackgroundColorSpan(ColorKt.m1886toArgb8_81llA(j10)), i10, i11);
        }
    }

    /* JADX INFO: renamed from: setBaselineShift-0ocSgnM, reason: not valid java name */
    private static final void m3915setBaselineShift0ocSgnM(Spannable spannable, BaselineShift baselineShift, int i10, int i11) {
        if (baselineShift != null) {
            setSpan(spannable, new BaselineShiftSpan(baselineShift.m3928unboximpl()), i10, i11);
        }
    }

    private static final void setBrush(Spannable spannable, Brush brush, int i10, int i11) {
        if (brush != null) {
            if (brush instanceof SolidColor) {
                m3916setColorRPmYEkk(spannable, ((SolidColor) brush).m2117getValue0d7_KjU(), i10, i11);
            } else if (brush instanceof ShaderBrush) {
                setSpan(spannable, new ShaderBrushSpan((ShaderBrush) brush), i10, i11);
            }
        }
    }

    /* JADX INFO: renamed from: setColor-RPmYEkk, reason: not valid java name */
    public static final void m3916setColorRPmYEkk(@NotNull Spannable setColor, long j10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(setColor, "$this$setColor");
        if (j10 != Color.Companion.m1867getUnspecified0d7_KjU()) {
            setSpan(setColor, new ForegroundColorSpan(ColorKt.m1886toArgb8_81llA(j10)), i10, i11);
        }
    }

    private static final void setFontAttributes(final Spannable spannable, TextStyle textStyle, List<AnnotatedString.Range<SpanStyle>> list, final r rVar) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            AnnotatedString.Range<SpanStyle> range = list.get(i10);
            AnnotatedString.Range<SpanStyle> range2 = range;
            if (TextPaintExtensions_androidKt.hasFontAttributes(range2.getItem()) || range2.getItem().m3689getFontSynthesisZQGJjVo() != null) {
                arrayList.add(range);
            }
        }
        flattenFontStylesAndApply(hasFontAttributes(textStyle) ? new SpanStyle(0L, 0L, textStyle.getFontWeight(), textStyle.m3731getFontStyle4Lr2A7w(), textStyle.m3732getFontSynthesisZQGJjVo(), textStyle.getFontFamily(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 16323, (l) null) : null, arrayList, new q() { // from class: androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt.setFontAttributes.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // oc.q
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((SpanStyle) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
                return m.f77947a;
            }

            public final void invoke(@NotNull SpanStyle spanStyle, int i11, int i12) {
                Intrinsics.checkNotNullParameter(spanStyle, "spanStyle");
                Spannable spannable2 = spannable;
                r rVar2 = rVar;
                FontFamily fontFamily = spanStyle.getFontFamily();
                FontWeight fontWeight = spanStyle.getFontWeight();
                if (fontWeight == null) {
                    fontWeight = FontWeight.Companion.getNormal();
                }
                FontStyle fontStyleM3688getFontStyle4Lr2A7w = spanStyle.m3688getFontStyle4Lr2A7w();
                FontStyle fontStyleM3788boximpl = FontStyle.m3788boximpl(fontStyleM3688getFontStyle4Lr2A7w != null ? fontStyleM3688getFontStyle4Lr2A7w.m3794unboximpl() : FontStyle.Companion.m3796getNormal_LCdwA());
                FontSynthesis fontSynthesisM3689getFontSynthesisZQGJjVo = spanStyle.m3689getFontSynthesisZQGJjVo();
                spannable2.setSpan(new TypefaceSpan((Typeface) rVar2.invoke(fontFamily, fontWeight, fontStyleM3788boximpl, FontSynthesis.m3797boximpl(fontSynthesisM3689getFontSynthesisZQGJjVo != null ? fontSynthesisM3689getFontSynthesisZQGJjVo.m3805unboximpl() : FontSynthesis.Companion.m3806getAllGVVA2EU()))), i11, i12, 33);
            }
        });
    }

    private static final void setFontFeatureSettings(Spannable spannable, String str, int i10, int i11) {
        if (str != null) {
            setSpan(spannable, new FontFeatureSpan(str), i10, i11);
        }
    }

    /* JADX INFO: renamed from: setFontSize-KmRG4DE, reason: not valid java name */
    public static final void m3917setFontSizeKmRG4DE(@NotNull Spannable setFontSize, long j10, @NotNull Density density, int i10, int i11) {
        Intrinsics.checkNotNullParameter(setFontSize, "$this$setFontSize");
        Intrinsics.checkNotNullParameter(density, "density");
        long jM4245getTypeUIouoOA = TextUnit.m4245getTypeUIouoOA(j10);
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4279getSpUIouoOA())) {
            setSpan(setFontSize, new AbsoluteSizeSpan(b.roundToInt(density.mo352toPxR2X_6o(j10)), false), i10, i11);
        } else if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4278getEmUIouoOA())) {
            setSpan(setFontSize, new RelativeSizeSpan(TextUnit.m4246getValueimpl(j10)), i10, i11);
        }
    }

    private static final void setGeometricTransform(Spannable spannable, TextGeometricTransform textGeometricTransform, int i10, int i11) {
        if (textGeometricTransform != null) {
            setSpan(spannable, new ScaleXSpan(textGeometricTransform.getScaleX()), i10, i11);
            setSpan(spannable, new SkewXSpan(textGeometricTransform.getSkewX()), i10, i11);
        }
    }

    /* JADX INFO: renamed from: setLineHeight-KmRG4DE, reason: not valid java name */
    public static final void m3918setLineHeightKmRG4DE(@NotNull Spannable setLineHeight, long j10, float f10, @NotNull Density density, @NotNull LineHeightStyle lineHeightStyle) {
        Intrinsics.checkNotNullParameter(setLineHeight, "$this$setLineHeight");
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(lineHeightStyle, "lineHeightStyle");
        float fM3913resolveLineHeightInPxo2QH7mI = m3913resolveLineHeightInPxo2QH7mI(j10, f10, density);
        if (Float.isNaN(fM3913resolveLineHeightInPxo2QH7mI)) {
            return;
        }
        setSpan(setLineHeight, new LineHeightStyleSpan(fM3913resolveLineHeightInPxo2QH7mI, 0, setLineHeight.length(), LineHeightStyle.Trim.m3958isTrimFirstLineTopimpl$ui_text_release(lineHeightStyle.m3941getTrimEVpEnUU()), LineHeightStyle.Trim.m3959isTrimLastLineBottomimpl$ui_text_release(lineHeightStyle.m3941getTrimEVpEnUU()), lineHeightStyle.m3940getAlignmentPIaL0Z0()), 0, setLineHeight.length());
    }

    /* JADX INFO: renamed from: setLineHeight-r9BaKPg, reason: not valid java name */
    public static final void m3919setLineHeightr9BaKPg(@NotNull Spannable setLineHeight, long j10, float f10, @NotNull Density density) {
        Intrinsics.checkNotNullParameter(setLineHeight, "$this$setLineHeight");
        Intrinsics.checkNotNullParameter(density, "density");
        float fM3913resolveLineHeightInPxo2QH7mI = m3913resolveLineHeightInPxo2QH7mI(j10, f10, density);
        if (Float.isNaN(fM3913resolveLineHeightInPxo2QH7mI)) {
            return;
        }
        setSpan(setLineHeight, new LineHeightSpan(fM3913resolveLineHeightInPxo2QH7mI), 0, setLineHeight.length());
    }

    public static final void setLocaleList(@NotNull Spannable spannable, @Nullable LocaleList localeList, int i10, int i11) {
        Intrinsics.checkNotNullParameter(spannable, "<this>");
        if (localeList != null) {
            setSpan(spannable, LocaleListHelperMethods.INSTANCE.localeSpan(localeList), i10, i11);
        }
    }

    private static final void setShadow(Spannable spannable, Shadow shadow, int i10, int i11) {
        if (shadow != null) {
            setSpan(spannable, new ShadowSpan(ColorKt.m1886toArgb8_81llA(shadow.m2115getColor0d7_KjU()), Offset.m1595getXimpl(shadow.m2116getOffsetF1C5BW0()), Offset.m1596getYimpl(shadow.m2116getOffsetF1C5BW0()), shadow.getBlurRadius()), i10, i11);
        }
    }

    public static final void setSpan(@NotNull Spannable spannable, @NotNull Object span, int i10, int i11) {
        Intrinsics.checkNotNullParameter(spannable, "<this>");
        Intrinsics.checkNotNullParameter(span, "span");
        spannable.setSpan(span, i10, i11, 33);
    }

    private static final void setSpanStyle(Spannable spannable, AnnotatedString.Range<SpanStyle> range, Density density, ArrayList<SpanRange> arrayList) {
        int start = range.getStart();
        int end = range.getEnd();
        SpanStyle item = range.getItem();
        m3915setBaselineShift0ocSgnM(spannable, item.m3685getBaselineShift5SSeXJ0(), start, end);
        m3916setColorRPmYEkk(spannable, item.m3686getColor0d7_KjU(), start, end);
        setBrush(spannable, item.getBrush(), start, end);
        setTextDecoration(spannable, item.getTextDecoration(), start, end);
        m3917setFontSizeKmRG4DE(spannable, item.m3687getFontSizeXSAIIZE(), density, start, end);
        setFontFeatureSettings(spannable, item.getFontFeatureSettings(), start, end);
        setGeometricTransform(spannable, item.getTextGeometricTransform(), start, end);
        setLocaleList(spannable, item.getLocaleList(), start, end);
        m3914setBackgroundRPmYEkk(spannable, item.m3684getBackground0d7_KjU(), start, end);
        setShadow(spannable, item.getShadow(), start, end);
        MetricAffectingSpan metricAffectingSpanM3912createLetterSpacingSpaneAf_CNQ = m3912createLetterSpacingSpaneAf_CNQ(item.m3690getLetterSpacingXSAIIZE(), density);
        if (metricAffectingSpanM3912createLetterSpacingSpaneAf_CNQ != null) {
            arrayList.add(new SpanRange(metricAffectingSpanM3912createLetterSpacingSpaneAf_CNQ, start, end));
        }
    }

    public static final void setSpanStyles(@NotNull Spannable spannable, @NotNull TextStyle contextTextStyle, @NotNull List<AnnotatedString.Range<SpanStyle>> spanStyles, @NotNull Density density, @NotNull r resolveTypeface) {
        Intrinsics.checkNotNullParameter(spannable, "<this>");
        Intrinsics.checkNotNullParameter(contextTextStyle, "contextTextStyle");
        Intrinsics.checkNotNullParameter(spanStyles, "spanStyles");
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(resolveTypeface, "resolveTypeface");
        setFontAttributes(spannable, contextTextStyle, spanStyles, resolveTypeface);
        ArrayList arrayList = new ArrayList();
        int size = spanStyles.size();
        for (int i10 = 0; i10 < size; i10++) {
            AnnotatedString.Range<SpanStyle> range = spanStyles.get(i10);
            int start = range.getStart();
            int end = range.getEnd();
            if (start >= 0 && start < spannable.length() && end > start && end <= spannable.length()) {
                setSpanStyle(spannable, range, density, arrayList);
            }
        }
        int size2 = arrayList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            SpanRange spanRange = (SpanRange) arrayList.get(i11);
            setSpan(spannable, spanRange.component1(), spanRange.component2(), spanRange.component3());
        }
    }

    public static final void setTextDecoration(@NotNull Spannable spannable, @Nullable TextDecoration textDecoration, int i10, int i11) {
        Intrinsics.checkNotNullParameter(spannable, "<this>");
        if (textDecoration != null) {
            TextDecoration.Companion companion = TextDecoration.Companion;
            setSpan(spannable, new TextDecorationSpan(textDecoration.contains(companion.getUnderline()), textDecoration.contains(companion.getLineThrough())), i10, i11);
        }
    }

    public static final void setTextIndent(@NotNull Spannable spannable, @Nullable TextIndent textIndent, float f10, @NotNull Density density) {
        Intrinsics.checkNotNullParameter(spannable, "<this>");
        Intrinsics.checkNotNullParameter(density, "density");
        if (textIndent != null) {
            if ((TextUnit.m4243equalsimpl0(textIndent.m3994getFirstLineXSAIIZE(), TextUnitKt.getSp(0)) && TextUnit.m4243equalsimpl0(textIndent.m3995getRestLineXSAIIZE(), TextUnitKt.getSp(0))) || TextUnitKt.m4264isUnspecifiedR2X_6o(textIndent.m3994getFirstLineXSAIIZE()) || TextUnitKt.m4264isUnspecifiedR2X_6o(textIndent.m3995getRestLineXSAIIZE())) {
                return;
            }
            long jM4245getTypeUIouoOA = TextUnit.m4245getTypeUIouoOA(textIndent.m3994getFirstLineXSAIIZE());
            TextUnitType.Companion companion = TextUnitType.Companion;
            float fM4246getValueimpl = 0.0f;
            float fMo352toPxR2X_6o = TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4279getSpUIouoOA()) ? density.mo352toPxR2X_6o(textIndent.m3994getFirstLineXSAIIZE()) : TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4278getEmUIouoOA()) ? TextUnit.m4246getValueimpl(textIndent.m3994getFirstLineXSAIIZE()) * f10 : 0.0f;
            long jM4245getTypeUIouoOA2 = TextUnit.m4245getTypeUIouoOA(textIndent.m3995getRestLineXSAIIZE());
            if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA2, companion.m4279getSpUIouoOA())) {
                fM4246getValueimpl = density.mo352toPxR2X_6o(textIndent.m3995getRestLineXSAIIZE());
            } else if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA2, companion.m4278getEmUIouoOA())) {
                fM4246getValueimpl = TextUnit.m4246getValueimpl(textIndent.m3995getRestLineXSAIIZE()) * f10;
            }
            setSpan(spannable, new LeadingMarginSpan.Standard((int) Math.ceil(fMo352toPxR2X_6o), (int) Math.ceil(fM4246getValueimpl)), 0, spannable.length());
        }
    }
}
