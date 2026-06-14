package com.apm.insight.runtime;

import android.os.SystemClock;
import android.util.Printer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static i f6632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f6633b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Printer> f6634c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<Printer> f6635d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6636e = false;

    static {
        new Printer() { // from class: com.apm.insight.runtime.i.1
            @Override // android.util.Printer
            public final void println(String str) {
                if (str == null) {
                    return;
                }
                if (str.charAt(0) == '>') {
                    i.a().a(str);
                } else if (str.charAt(0) == '<') {
                    i.a().b(str);
                }
                i.c();
            }
        };
    }

    private i() {
    }

    public static i a() {
        if (f6632a == null) {
            synchronized (i.class) {
                try {
                    if (f6632a == null) {
                        f6632a = new i();
                    }
                } finally {
                }
            }
        }
        return f6632a;
    }

    static /* synthetic */ Printer c() {
        return null;
    }

    public final boolean b() {
        return this.f6633b != -1 && SystemClock.uptimeMillis() - this.f6633b > 5000;
    }

    final void b(String str) {
        this.f6633b = SystemClock.uptimeMillis();
        try {
            a(this.f6635d, str);
        } catch (Exception e10) {
            com.apm.insight.a.b((Throwable) e10);
        }
    }

    final void a(String str) {
        this.f6633b = -1L;
        try {
            a(this.f6634c, str);
        } catch (Exception e10) {
            com.apm.insight.a.a((Throwable) e10);
        }
    }

    private static void a(List<? extends Printer> list, String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Printer printer = list.get(i10);
                if (printer == null) {
                    return;
                }
                printer.println(str);
            }
        } catch (Throwable th) {
            com.apm.insight.a.a(th);
        }
    }
}
