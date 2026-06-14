package io.didomi.sdk;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class de {
    public static final int a(@NotNull CharSequence charSequence, int i10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        int iIndexOf$default = kotlin.text.j.indexOf$default(charSequence, "\n", i10, false, 4, (Object) null);
        return iIndexOf$default > 0 ? iIndexOf$default : charSequence.length();
    }

    public static final int a(@NotNull CharSequence charSequence, int i10, int i11) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return kotlin.text.j.indexOf$default(charSequence, i10 + ". ", i11, false, 4, (Object) null);
    }

    public static /* synthetic */ int a(CharSequence charSequence, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return a(charSequence, i10, i11);
    }

    @NotNull
    public static final Spannable a(@NotNull Spanned spanned, float f10) {
        Intrinsics.checkNotNullParameter(spanned, "<this>");
        SpannableString spannableStringValueOf = SpannableString.valueOf(spanned);
        int iA = a(spannableStringValueOf, 1, 0, 2, null);
        if (iA >= 0) {
            spannableStringValueOf.setSpan(new LeadingMarginSpan.Standard(0, (int) (2 * f10)), iA, a((CharSequence) spannableStringValueOf, iA), 18);
            int iA2 = a(spannableStringValueOf, 2, 0, 2, null);
            if (iA2 >= 0) {
                int i10 = 2;
                while (a(spannableStringValueOf, i10, 0, 2, null) > 0) {
                    i10++;
                }
                int iA3 = a(spannableStringValueOf, i10 - 1, 0, 2, null);
                int iA4 = a(spannableStringValueOf, 10, iA2);
                if (iA4 < 0) {
                    spannableStringValueOf.setSpan(new LeadingMarginSpan.Standard(0, (int) (((double) f10) * 2.6d)), iA2, a((CharSequence) spannableStringValueOf, iA3), 18);
                } else {
                    double d10 = f10;
                    spannableStringValueOf.setSpan(new LeadingMarginSpan.Standard(0, (int) (2.6d * d10)), iA2, iA4, 18);
                    spannableStringValueOf.setSpan(new LeadingMarginSpan.Standard(0, (int) (d10 * 3.3d)), a(spannableStringValueOf, 10, iA2), a((CharSequence) spannableStringValueOf, iA3), 18);
                }
            }
        }
        int iIndexOf$default = kotlin.text.j.indexOf$default((CharSequence) spannableStringValueOf, "• ", 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0) {
            spannableStringValueOf.setSpan(new LeadingMarginSpan.Standard(0, (int) (((double) f10) * 1.6d)), iIndexOf$default, a((CharSequence) spannableStringValueOf, kotlin.text.j.lastIndexOf$default((CharSequence) spannableStringValueOf, "• ", 0, false, 6, (Object) null)), 18);
        }
        return spannableStringValueOf;
    }

    @NotNull
    public static final Spannable a(@NotNull Spanned spanned, @NotNull TextView container, @NotNull ColorStateList iconColors) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(spanned, "<this>");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(iconColors, "iconColors");
        SpannableString spannableStringValueOf = SpannableString.valueOf(spanned);
        int iIndexOf$default = kotlin.text.j.indexOf$default((CharSequence) spannableStringValueOf, "[§]", 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0 && (drawable = ResourcesCompat.getDrawable(container.getResources(), R.drawable.didomi_ic_external_link, null)) != null) {
            Intrinsics.checkNotNull(drawable);
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicHeight > 0) {
                double textSize = ((double) container.getTextSize()) * 0.8800000000000001d;
                drawable.setBounds(0, 0, kotlin.math.b.roundToInt((((double) drawable.getIntrinsicWidth()) * textSize) / ((double) intrinsicHeight)), kotlin.math.b.roundToInt(textSize));
            }
            DrawableCompat.setTintList(drawable, iconColors);
            while (iIndexOf$default >= 0) {
                int i10 = iIndexOf$default + 3;
                spannableStringValueOf.setSpan(new y6(drawable, 1), iIndexOf$default, i10, 33);
                iIndexOf$default = kotlin.text.j.indexOf$default((CharSequence) spannableStringValueOf, "[§]", i10, false, 4, (Object) null);
            }
        }
        return spannableStringValueOf;
    }
}
