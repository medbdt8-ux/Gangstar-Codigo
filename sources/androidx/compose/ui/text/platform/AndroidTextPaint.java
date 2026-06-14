package androidx.compose.ui.text.platform;

import android.text.TextPaint;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidTextPaint extends TextPaint {

    @Nullable
    private Brush brush;

    @Nullable
    private Size brushSize;

    @NotNull
    private Shadow shadow;

    @NotNull
    private TextDecoration textDecoration;

    public AndroidTextPaint(int i10, float f10) {
        super(i10);
        ((TextPaint) this).density = f10;
        this.textDecoration = TextDecoration.Companion.getNone();
        this.shadow = Shadow.Companion.getNone();
    }

    /* JADX INFO: renamed from: setBrush-d16Qtg0, reason: not valid java name */
    public final void m3905setBrushd16Qtg0(@Nullable Brush brush, long j10) {
        if (brush == null) {
            setShader(null);
            return;
        }
        if (Intrinsics.areEqual(this.brush, brush)) {
            Size size = this.brushSize;
            if (size == null ? false : Size.m1660equalsimpl0(size.m1669unboximpl(), j10)) {
                return;
            }
        }
        this.brush = brush;
        this.brushSize = Size.m1652boximpl(j10);
        if (brush instanceof SolidColor) {
            setShader(null);
            m3906setColor8_81llA(((SolidColor) brush).m2117getValue0d7_KjU());
        } else if (brush instanceof ShaderBrush) {
            if (j10 != Size.Companion.m1672getUnspecifiedNHjbRc()) {
                setShader(((ShaderBrush) brush).mo1800createShaderuvyYCjk(j10));
            }
        }
    }

    /* JADX INFO: renamed from: setColor-8_81llA, reason: not valid java name */
    public final void m3906setColor8_81llA(long j10) {
        int iM1886toArgb8_81llA;
        if (j10 == Color.Companion.m1867getUnspecified0d7_KjU() || getColor() == (iM1886toArgb8_81llA = ColorKt.m1886toArgb8_81llA(j10))) {
            return;
        }
        setColor(iM1886toArgb8_81llA);
    }

    public final void setShadow(@Nullable Shadow shadow) {
        if (shadow == null) {
            shadow = Shadow.Companion.getNone();
        }
        if (Intrinsics.areEqual(this.shadow, shadow)) {
            return;
        }
        this.shadow = shadow;
        if (Intrinsics.areEqual(shadow, Shadow.Companion.getNone())) {
            clearShadowLayer();
        } else {
            setShadowLayer(this.shadow.getBlurRadius(), Offset.m1595getXimpl(this.shadow.m2116getOffsetF1C5BW0()), Offset.m1596getYimpl(this.shadow.m2116getOffsetF1C5BW0()), ColorKt.m1886toArgb8_81llA(this.shadow.m2115getColor0d7_KjU()));
        }
    }

    public final void setTextDecoration(@Nullable TextDecoration textDecoration) {
        if (textDecoration == null) {
            textDecoration = TextDecoration.Companion.getNone();
        }
        if (Intrinsics.areEqual(this.textDecoration, textDecoration)) {
            return;
        }
        this.textDecoration = textDecoration;
        TextDecoration.Companion companion = TextDecoration.Companion;
        setUnderlineText(textDecoration.contains(companion.getUnderline()));
        setStrikeThruText(this.textDecoration.contains(companion.getLineThrough()));
    }
}
