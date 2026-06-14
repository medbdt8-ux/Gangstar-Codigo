package io.odeeo.internal.s0;

import android.os.Trace;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes10.dex */
public final class f0 {
    @RequiresApi(18)
    public static void a(String str) {
        Trace.beginSection(str);
    }

    public static void beginSection(String str) {
        if (g0.f74881a >= 18) {
            a(str);
        }
    }

    public static void endSection() {
        if (g0.f74881a >= 18) {
            a();
        }
    }

    @RequiresApi(18)
    public static void a() {
        Trace.endSection();
    }
}
