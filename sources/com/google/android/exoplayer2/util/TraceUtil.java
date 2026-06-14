package com.google.android.exoplayer2.util;

import android.os.Trace;

/* JADX INFO: loaded from: classes5.dex */
public final class TraceUtil {
    private static void a(String str) {
        Trace.beginSection(str);
    }

    private static void b() {
        Trace.endSection();
    }

    public static void beginSection(String str) {
        if (Util.f25287a >= 18) {
            a(str);
        }
    }

    public static void endSection() {
        if (Util.f25287a >= 18) {
            b();
        }
    }
}
