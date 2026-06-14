package io.bidmachine;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes9.dex */
final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f64785a = Build.MANUFACTURER + Build.MODEL;

    u3() {
    }

    String a(Context context, String str) {
        return k2.h(context, str + f64785a);
    }

    void b(Context context, String str, String str2) {
        k2.I(context, str + f64785a, str2);
    }
}
