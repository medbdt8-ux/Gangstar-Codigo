package com.google.android.exoplayer2.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import com.google.android.exoplayer2.util.Assertions;
import z2.b;

/* JADX INFO: loaded from: classes5.dex */
final class SubtitleViewUtils {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c(Object obj) {
        return !(obj instanceof c3.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean d(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    private static void e(Spannable spannable, com.google.common.base.i iVar) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (iVar.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    public static void removeAllEmbeddedStyling(b.C1140b c1140b) {
        c1140b.clearWindowColor();
        if (c1140b.getText() instanceof Spanned) {
            if (!(c1140b.getText() instanceof Spannable)) {
                c1140b.setText(SpannableString.valueOf(c1140b.getText()));
            }
            e((Spannable) Assertions.checkNotNull(c1140b.getText()), new com.google.common.base.i() { // from class: com.google.android.exoplayer2.ui.k0
                @Override // com.google.common.base.i
                public final boolean apply(Object obj) {
                    return SubtitleViewUtils.c(obj);
                }
            });
        }
        removeEmbeddedFontSizes(c1140b);
    }

    public static void removeEmbeddedFontSizes(b.C1140b c1140b) {
        c1140b.setTextSize(-3.4028235E38f, Integer.MIN_VALUE);
        if (c1140b.getText() instanceof Spanned) {
            if (!(c1140b.getText() instanceof Spannable)) {
                c1140b.setText(SpannableString.valueOf(c1140b.getText()));
            }
            e((Spannable) Assertions.checkNotNull(c1140b.getText()), new com.google.common.base.i() { // from class: com.google.android.exoplayer2.ui.l0
                @Override // com.google.common.base.i
                public final boolean apply(Object obj) {
                    return SubtitleViewUtils.d(obj);
                }
            });
        }
    }

    public static float resolveTextSize(int i10, float f10, int i11, int i12) {
        float f11;
        if (f10 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i10 == 0) {
            f11 = i12;
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    return -3.4028235E38f;
                }
                return f10;
            }
            f11 = i11;
        }
        return f10 * f11;
    }
}
