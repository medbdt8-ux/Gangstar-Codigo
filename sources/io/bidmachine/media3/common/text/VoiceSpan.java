package io.bidmachine.media3.common.text;

import android.os.Bundle;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class VoiceSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f57972b = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57973a;

    public VoiceSpan(String str) {
        this.f57973a = str;
    }

    public static VoiceSpan fromBundle(Bundle bundle) {
        return new VoiceSpan((String) Assertions.checkNotNull(bundle.getString(f57972b)));
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(f57972b, this.f57973a);
        return bundle;
    }
}
