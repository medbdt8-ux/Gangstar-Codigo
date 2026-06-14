package io.bidmachine.media3.common.text;

import android.os.Bundle;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class RubySpan implements d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f57962c = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f57963d = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57965b;

    public RubySpan(String str, int i10) {
        this.f57964a = str;
        this.f57965b = i10;
    }

    public static RubySpan fromBundle(Bundle bundle) {
        return new RubySpan((String) Assertions.checkNotNull(bundle.getString(f57962c)), bundle.getInt(f57963d));
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(f57962c, this.f57964a);
        bundle.putInt(f57963d, this.f57965b);
        return bundle;
    }
}
