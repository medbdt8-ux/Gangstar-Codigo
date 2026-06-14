package androidx.compose.ui.platform;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class EncodeHelper {

    @NotNull
    private Parcel parcel;

    public EncodeHelper() {
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
        this.parcel = parcelObtain;
    }

    public final void encode(@NotNull SpanStyle spanStyle) {
        Intrinsics.checkNotNullParameter(spanStyle, "spanStyle");
        long jM3686getColor0d7_KjU = spanStyle.m3686getColor0d7_KjU();
        Color.Companion companion = Color.Companion;
        if (!Color.m1832equalsimpl0(jM3686getColor0d7_KjU, companion.m1867getUnspecified0d7_KjU())) {
            encode((byte) 1);
            m3554encode8_81llA(spanStyle.m3686getColor0d7_KjU());
        }
        long jM3687getFontSizeXSAIIZE = spanStyle.m3687getFontSizeXSAIIZE();
        TextUnit.Companion companion2 = TextUnit.Companion;
        if (!TextUnit.m4243equalsimpl0(jM3687getFontSizeXSAIIZE, companion2.m4257getUnspecifiedXSAIIZE())) {
            encode((byte) 2);
            m3551encodeR2X_6o(spanStyle.m3687getFontSizeXSAIIZE());
        }
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight != null) {
            encode((byte) 3);
            encode(fontWeight);
        }
        FontStyle fontStyleM3688getFontStyle4Lr2A7w = spanStyle.m3688getFontStyle4Lr2A7w();
        if (fontStyleM3688getFontStyle4Lr2A7w != null) {
            int iM3794unboximpl = fontStyleM3688getFontStyle4Lr2A7w.m3794unboximpl();
            encode((byte) 4);
            m3556encodenzbMABs(iM3794unboximpl);
        }
        FontSynthesis fontSynthesisM3689getFontSynthesisZQGJjVo = spanStyle.m3689getFontSynthesisZQGJjVo();
        if (fontSynthesisM3689getFontSynthesisZQGJjVo != null) {
            int iM3805unboximpl = fontSynthesisM3689getFontSynthesisZQGJjVo.m3805unboximpl();
            encode((byte) 5);
            m3553encode6p3vJLY(iM3805unboximpl);
        }
        String fontFeatureSettings = spanStyle.getFontFeatureSettings();
        if (fontFeatureSettings != null) {
            encode((byte) 6);
            encode(fontFeatureSettings);
        }
        if (!TextUnit.m4243equalsimpl0(spanStyle.m3690getLetterSpacingXSAIIZE(), companion2.m4257getUnspecifiedXSAIIZE())) {
            encode((byte) 7);
            m3551encodeR2X_6o(spanStyle.m3690getLetterSpacingXSAIIZE());
        }
        BaselineShift baselineShiftM3685getBaselineShift5SSeXJ0 = spanStyle.m3685getBaselineShift5SSeXJ0();
        if (baselineShiftM3685getBaselineShift5SSeXJ0 != null) {
            float fM3928unboximpl = baselineShiftM3685getBaselineShift5SSeXJ0.m3928unboximpl();
            encode((byte) 8);
            m3552encode4Dl_Bck(fM3928unboximpl);
        }
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform != null) {
            encode((byte) 9);
            encode(textGeometricTransform);
        }
        if (!Color.m1832equalsimpl0(spanStyle.m3684getBackground0d7_KjU(), companion.m1867getUnspecified0d7_KjU())) {
            encode((byte) 10);
            m3554encode8_81llA(spanStyle.m3684getBackground0d7_KjU());
        }
        TextDecoration textDecoration = spanStyle.getTextDecoration();
        if (textDecoration != null) {
            encode((byte) 11);
            encode(textDecoration);
        }
        Shadow shadow = spanStyle.getShadow();
        if (shadow != null) {
            encode((byte) 12);
            encode(shadow);
        }
    }

    /* JADX INFO: renamed from: encode--R2X_6o, reason: not valid java name */
    public final void m3551encodeR2X_6o(long j10) {
        long jM4245getTypeUIouoOA = TextUnit.m4245getTypeUIouoOA(j10);
        TextUnitType.Companion companion = TextUnitType.Companion;
        byte b10 = 0;
        if (!TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4280getUnspecifiedUIouoOA())) {
            if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4279getSpUIouoOA())) {
                b10 = 1;
            } else if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4278getEmUIouoOA())) {
                b10 = 2;
            }
        }
        encode(b10);
        if (TextUnitType.m4274equalsimpl0(TextUnit.m4245getTypeUIouoOA(j10), companion.m4280getUnspecifiedUIouoOA())) {
            return;
        }
        encode(TextUnit.m4246getValueimpl(j10));
    }

    /* JADX INFO: renamed from: encode-4Dl_Bck, reason: not valid java name */
    public final void m3552encode4Dl_Bck(float f10) {
        encode(f10);
    }

    /* JADX INFO: renamed from: encode-6p3vJLY, reason: not valid java name */
    public final void m3553encode6p3vJLY(int i10) {
        FontSynthesis.Companion companion = FontSynthesis.Companion;
        byte b10 = 0;
        if (!FontSynthesis.m3800equalsimpl0(i10, companion.m3807getNoneGVVA2EU())) {
            if (FontSynthesis.m3800equalsimpl0(i10, companion.m3806getAllGVVA2EU())) {
                b10 = 1;
            } else if (FontSynthesis.m3800equalsimpl0(i10, companion.m3809getWeightGVVA2EU())) {
                b10 = 2;
            } else if (FontSynthesis.m3800equalsimpl0(i10, companion.m3808getStyleGVVA2EU())) {
                b10 = 3;
            }
        }
        encode(b10);
    }

    /* JADX INFO: renamed from: encode-8_81llA, reason: not valid java name */
    public final void m3554encode8_81llA(long j10) {
        m3555encodeVKZWuLQ(j10);
    }

    /* JADX INFO: renamed from: encode-VKZWuLQ, reason: not valid java name */
    public final void m3555encodeVKZWuLQ(long j10) {
        this.parcel.writeLong(j10);
    }

    /* JADX INFO: renamed from: encode-nzbMABs, reason: not valid java name */
    public final void m3556encodenzbMABs(int i10) {
        FontStyle.Companion companion = FontStyle.Companion;
        byte b10 = 0;
        if (!FontStyle.m3791equalsimpl0(i10, companion.m3796getNormal_LCdwA()) && FontStyle.m3791equalsimpl0(i10, companion.m3795getItalic_LCdwA())) {
            b10 = 1;
        }
        encode(b10);
    }

    @NotNull
    public final String encodedString() {
        String strEncodeToString = Base64.encodeToString(this.parcel.marshall(), 0);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(bytes, Base64.DEFAULT)");
        return strEncodeToString;
    }

    public final void reset() {
        this.parcel.recycle();
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
        this.parcel = parcelObtain;
    }

    public final void encode(@NotNull FontWeight fontWeight) {
        Intrinsics.checkNotNullParameter(fontWeight, "fontWeight");
        encode(fontWeight.getWeight());
    }

    public final void encode(@NotNull TextGeometricTransform textGeometricTransform) {
        Intrinsics.checkNotNullParameter(textGeometricTransform, "textGeometricTransform");
        encode(textGeometricTransform.getScaleX());
        encode(textGeometricTransform.getSkewX());
    }

    public final void encode(@NotNull TextDecoration textDecoration) {
        Intrinsics.checkNotNullParameter(textDecoration, "textDecoration");
        encode(textDecoration.getMask());
    }

    public final void encode(@NotNull Shadow shadow) {
        Intrinsics.checkNotNullParameter(shadow, "shadow");
        m3554encode8_81llA(shadow.m2115getColor0d7_KjU());
        encode(Offset.m1595getXimpl(shadow.m2116getOffsetF1C5BW0()));
        encode(Offset.m1596getYimpl(shadow.m2116getOffsetF1C5BW0()));
        encode(shadow.getBlurRadius());
    }

    public final void encode(byte b10) {
        this.parcel.writeByte(b10);
    }

    public final void encode(int i10) {
        this.parcel.writeInt(i10);
    }

    public final void encode(float f10) {
        this.parcel.writeFloat(f10);
    }

    public final void encode(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.parcel.writeString(string);
    }
}
