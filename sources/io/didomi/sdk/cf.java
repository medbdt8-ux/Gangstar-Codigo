package io.didomi.sdk;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class cf extends x1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf(@NotNull n0 configurationRepository, @NotNull d7 eventsRepository, @NotNull p9 logoProvider, @NotNull h9 languagesHelper) {
        super(configurationRepository, eventsRepository, logoProvider, languagesHelper);
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
    }

    @Override // io.didomi.sdk.x1
    @NotNull
    public String e() {
        return h9.a(f(), "purpose_illustration_explanation", ie.f66102b, null, null, 12, null);
    }

    @NotNull
    public final String l() {
        return h9.a(f(), "additional_data_processing", null, null, null, 14, null);
    }

    @NotNull
    public final Spannable m() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        StyleSpan styleSpan = new StyleSpan(1);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) h());
        spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
        if (!kotlin.text.j.isBlank(b())) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n");
            }
            spannableStringBuilder.append((CharSequence) b());
        }
        List<String> listD = d();
        if (listD.isEmpty()) {
            listD = null;
        }
        if (listD != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n");
            }
            StyleSpan styleSpan2 = new StyleSpan(1);
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) e());
            spannableStringBuilder.setSpan(styleSpan2, length2, spannableStringBuilder.length(), 17);
            Iterator<T> it = listD.iterator();
            while (it.hasNext()) {
                spannableStringBuilder.append((CharSequence) ("\n\n" + ((String) it.next())));
            }
        } else {
            String strC = c();
            String str = strC.length() > 0 ? strC : null;
            if (str != null) {
                if (spannableStringBuilder.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n");
                }
                spannableStringBuilder.append((CharSequence) str);
            }
        }
        return SpannableString.valueOf(spannableStringBuilder);
    }

    @NotNull
    public final a n() {
        return new a(h9.a(f(), "next_additional_data_processing_title", null, null, null, 14, null), h9.a(f(), "next_additional_data_processing_title", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final a o() {
        return new a(h9.a(f(), "previous_additional_data_processing_title", null, null, null, 14, null), h9.a(f(), "previous_additional_data_processing_title", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }
}
