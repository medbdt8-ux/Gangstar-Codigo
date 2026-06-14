package com.apm.insight.b;

import android.os.SystemClock;
import com.apm.insight.runtime.m;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f6181b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f6182a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6183c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f6184d;

    c(b bVar) {
        Runnable runnable = new Runnable() { // from class: com.apm.insight.b.c.1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                if (c.this.f6183c) {
                    return;
                }
                c.this.f6182a.d();
                long unused = c.f6181b = SystemClock.uptimeMillis();
                if (com.apm.insight.runtime.i.a().b()) {
                    m.a().a(c.this.f6184d, 500L);
                } else {
                    m.a().a(c.this.f6184d, 500L);
                }
                com.apm.insight.runtime.b.a(c.f6181b);
            }
        };
        this.f6184d = runnable;
        this.f6182a = bVar;
        m.a().a(runnable, 5000L);
    }

    public static boolean c() {
        return SystemClock.uptimeMillis() - f6181b <= 15000;
    }

    public final void b() {
        this.f6183c = true;
    }

    public final void a() {
        if (this.f6183c) {
            return;
        }
        m.a().a(this.f6184d, 5000L);
    }
}
