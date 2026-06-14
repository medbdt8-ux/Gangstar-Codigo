package io.bidmachine.media3.common.text;

import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
final class CustomSpanBundler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f57957a = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f57958b = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f57959c = Util.intToStringMaxRadix(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f57960d = Util.intToStringMaxRadix(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f57961e = Util.intToStringMaxRadix(4);

    private static Bundle a(Spanned spanned, Object obj, int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f57957a, spanned.getSpanStart(obj));
        bundle2.putInt(f57958b, spanned.getSpanEnd(obj));
        bundle2.putInt(f57959c, spanned.getSpanFlags(obj));
        bundle2.putInt(f57960d, i10);
        if (bundle != null) {
            bundle2.putBundle(f57961e, bundle);
        }
        return bundle2;
    }

    public static ArrayList<Bundle> bundleCustomSpans(Spanned spanned) {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        for (RubySpan rubySpan : (RubySpan[]) spanned.getSpans(0, spanned.length(), RubySpan.class)) {
            arrayList.add(a(spanned, rubySpan, 1, rubySpan.toBundle()));
        }
        for (TextEmphasisSpan textEmphasisSpan : (TextEmphasisSpan[]) spanned.getSpans(0, spanned.length(), TextEmphasisSpan.class)) {
            arrayList.add(a(spanned, textEmphasisSpan, 2, textEmphasisSpan.toBundle()));
        }
        for (c cVar : (c[]) spanned.getSpans(0, spanned.length(), c.class)) {
            arrayList.add(a(spanned, cVar, 3, null));
        }
        for (VoiceSpan voiceSpan : (VoiceSpan[]) spanned.getSpans(0, spanned.length(), VoiceSpan.class)) {
            arrayList.add(a(spanned, voiceSpan, 4, voiceSpan.toBundle()));
        }
        return arrayList;
    }

    public static void unbundleAndApplyCustomSpan(Bundle bundle, Spannable spannable) {
        int i10 = bundle.getInt(f57957a);
        int i11 = bundle.getInt(f57958b);
        int i12 = bundle.getInt(f57959c);
        int i13 = bundle.getInt(f57960d, -1);
        Bundle bundle2 = bundle.getBundle(f57961e);
        if (i13 == 1) {
            spannable.setSpan(RubySpan.fromBundle((Bundle) Assertions.checkNotNull(bundle2)), i10, i11, i12);
            return;
        }
        if (i13 == 2) {
            spannable.setSpan(TextEmphasisSpan.fromBundle((Bundle) Assertions.checkNotNull(bundle2)), i10, i11, i12);
        } else if (i13 == 3) {
            spannable.setSpan(new c(), i10, i11, i12);
        } else {
            if (i13 != 4) {
                return;
            }
            spannable.setSpan(VoiceSpan.fromBundle((Bundle) Assertions.checkNotNull(bundle2)), i10, i11, i12);
        }
    }
}
