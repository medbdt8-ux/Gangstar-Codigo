package io.bidmachine.media3.common.text;

import android.os.Bundle;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class TextEmphasisSpan implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f57966d = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f57967e = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f57968f = Util.intToStringMaxRadix(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57971c;

    public TextEmphasisSpan(int i10, int i11, int i12) {
        this.f57969a = i10;
        this.f57970b = i11;
        this.f57971c = i12;
    }

    public static TextEmphasisSpan fromBundle(Bundle bundle) {
        return new TextEmphasisSpan(bundle.getInt(f57966d), bundle.getInt(f57967e), bundle.getInt(f57968f));
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f57966d, this.f57969a);
        bundle.putInt(f57967e, this.f57970b);
        bundle.putInt(f57968f, this.f57971c);
        return bundle;
    }
}
