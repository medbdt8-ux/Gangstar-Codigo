package io.didomi.sdk;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class rh extends xd {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final od f67539f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh(@NotNull n0 configurationRepository, @NotNull h9 languagesHelper, @NotNull p9 logoProvider, @NotNull od resourcesHelper) {
        super(configurationRepository, languagesHelper, logoProvider);
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
        Intrinsics.checkNotNullParameter(resourcesHelper, "resourcesHelper");
        this.f67539f = resourcesHelper;
    }

    @NotNull
    public final SpannableString i() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int iA = this.f67539f.a(R.color.didomi_tv_common_text_with_alpha);
        int i10 = 0;
        for (Object obj : f()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            String str = (String) pair.component1();
            String str2 = (String) pair.component2();
            SpannableString spannableString = new SpannableString(i10 > 0 ? "\n•\t" + str + "\t\t" + str2 : "•\t" + str + "\t\t" + str2);
            spannableString.setSpan(new ForegroundColorSpan(iA), kotlin.text.j.lastIndexOf$default((CharSequence) spannableString, "\t", 0, false, 6, (Object) null) + 1, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            i10 = i11;
        }
        return new SpannableString(spannableStringBuilder);
    }
}
