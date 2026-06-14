package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes3.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile p f6653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Handler f6654b;

    public static p a() {
        if (f6653a == null) {
            b();
        }
        return f6653a;
    }

    private static HandlerThread b() {
        if (f6653a == null) {
            synchronized (m.class) {
                try {
                    if (f6653a == null) {
                        p pVar = new p("default_npth_thread");
                        f6653a = pVar;
                        pVar.b();
                    }
                } finally {
                }
            }
        }
        return f6653a.c();
    }
}
