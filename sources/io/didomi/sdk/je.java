package io.didomi.sdk;

import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class je {
    @NotNull
    public static final String a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return kotlin.text.j.trim(kotlin.text.j.substringBeforeLast$default(str, "→", (String) null, 2, (Object) null)).toString();
    }

    @NotNull
    public static final SpannableString b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String string = kotlin.text.j.trim(str).toString();
        if (!kotlin.text.j.endsWith$default(string, "→", false, 2, (Object) null)) {
            string = kotlin.text.j.trim(string + " →").toString();
        }
        return new SpannableString(string);
    }

    @NotNull
    public static final SpannableString a(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf$default = kotlin.text.j.indexOf$default((CharSequence) spannableString, "→", 0, false, 6, (Object) null) - 1;
        if (iIndexOf$default > 0) {
            spannableString.setSpan(new b0(i10), iIndexOf$default, spannableString.length(), 33);
        }
        return spannableString;
    }

    public static /* synthetic */ SpannableString a(String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 5;
        }
        return a(str, i10);
    }

    public static /* synthetic */ SpannableString a(SpannableString spannableString, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 5;
        }
        return a(spannableString, i10);
    }

    @NotNull
    public static final SpannableString a(@NotNull SpannableString spannableString, int i10) {
        Intrinsics.checkNotNullParameter(spannableString, "<this>");
        int iIndexOf$default = kotlin.text.j.indexOf$default((CharSequence) spannableString, "→", 0, false, 6, (Object) null) - 1;
        if (iIndexOf$default > 0) {
            spannableString.setSpan(new UnderlineSpan(), 0, iIndexOf$default, 33);
            spannableString.setSpan(new b0(i10), iIndexOf$default, spannableString.length(), 33);
            return spannableString;
        }
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
        return spannableString;
    }
}
