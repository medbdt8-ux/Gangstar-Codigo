package io.bidmachine.media3.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
final class SubtitleViewUtils {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c(Object obj) {
        return !(obj instanceof io.bidmachine.media3.common.text.d);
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

    public static void removeAllEmbeddedStyling(Cue.b bVar) {
        bVar.clearWindowColor();
        if (bVar.getText() instanceof Spanned) {
            if (!(bVar.getText() instanceof Spannable)) {
                bVar.setText(SpannableString.valueOf(bVar.getText()));
            }
            e((Spannable) Assertions.checkNotNull(bVar.getText()), new com.google.common.base.i() { // from class: io.bidmachine.media3.ui.t0
                @Override // com.google.common.base.i
                public final boolean apply(Object obj) {
                    return SubtitleViewUtils.c(obj);
                }
            });
        }
        removeEmbeddedFontSizes(bVar);
    }

    public static void removeEmbeddedFontSizes(Cue.b bVar) {
        bVar.setTextSize(-3.4028235E38f, Integer.MIN_VALUE);
        if (bVar.getText() instanceof Spanned) {
            if (!(bVar.getText() instanceof Spannable)) {
                bVar.setText(SpannableString.valueOf(bVar.getText()));
            }
            e((Spannable) Assertions.checkNotNull(bVar.getText()), new com.google.common.base.i() { // from class: io.bidmachine.media3.ui.s0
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
