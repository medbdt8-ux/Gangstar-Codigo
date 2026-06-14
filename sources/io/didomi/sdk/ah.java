package io.didomi.sdk;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.ironsource.C3411b4;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.xg;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class ah extends kc {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah(@NotNull n0 configurationRepository, @NotNull wl vendorRepository, @NotNull h9 languagesHelper, @NotNull p9 logoProvider) {
        super(configurationRepository, vendorRepository, languagesHelper, logoProvider);
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
    }

    private final CharSequence a(Context context) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String string = context.getResources().getString(R.string.didomi_iab_tag);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i10 = 0;
        for (Object obj : l()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            InternalVendor internalVendor = (InternalVendor) obj;
            spannableStringBuilder.append((CharSequence) ("* " + he.k(internalVendor.getName())));
            if (internalVendor.isIabVendor()) {
                StyleSpan styleSpan = new StyleSpan(1);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) (" " + string));
                spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
            }
            if (i10 < kotlin.collections.b0.getLastIndex(l())) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            i10 = i11;
        }
        return he.q(spannableStringBuilder.toString());
    }

    private final String m() {
        return f() == em.f65652d ? h9.a(c(), "legitimate_interest", (ie) null, (Map) null, 6, (Object) null) : h9.a(c(), C3411b4.j.f36697b0, (ie) null, (Map) null, 6, (Object) null);
    }

    private final String n() {
        int size = l().size();
        return h9.a(c(), size == 1 ? "single_partner_count" : "simple_partners_count", null, kotlin.collections.o0.mapOf(TuplesKt.to("{nb}", String.valueOf(size))), null, 10, null);
    }

    @NotNull
    public final List<xg> b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xg.c(0, 1, null));
        arrayList.add(new xg.d(g(), m(), n(), 0, 8, null));
        arrayList.add(new xg.a(a(context), 0, 2, null));
        arrayList.add(new xg.b(0, 1, null));
        return arrayList;
    }
}
