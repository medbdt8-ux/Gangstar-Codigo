package com.helpshift.proactive;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;
import com.helpshift.log.HSLogger;

/* JADX INFO: loaded from: classes7.dex */
public class CustomTypefaceSpan extends TypefaceSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f31147a;

    public CustomTypefaceSpan(Typeface typeface) {
        super("");
        this.f31147a = typeface;
    }

    private static void c(Paint paint, Typeface typeface) {
        try {
            Typeface typeface2 = paint.getTypeface();
            int style = (typeface2 == null ? 0 : typeface2.getStyle()) & (~typeface.getStyle());
            if ((style & 1) != 0) {
                paint.setFakeBoldText(true);
            }
            if ((style & 2) != 0) {
                paint.setTextSkewX(-0.25f);
            }
            paint.setTypeface(typeface);
        } catch (Exception e10) {
            HSLogger.e("CustomTf", "Error in setting typeface", e10);
        }
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        c(textPaint, this.f31147a);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        c(textPaint, this.f31147a);
    }
}
