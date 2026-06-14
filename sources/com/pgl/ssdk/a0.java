package com.pgl.ssdk;

import android.os.HandlerThread;
import com.pgl.ssdk.a4;

/* JADX INFO: loaded from: classes8.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a3<a1> f52781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a4 f52782b;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a0 f52783a = new a0();
    }

    public static a0 a() {
        return b.f52783a;
    }

    public a4 b() {
        if (this.f52782b == null) {
            synchronized (a0.class) {
                try {
                    if (this.f52782b == null) {
                        this.f52782b = a("ssdk_net_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f52782b;
    }

    public a4 c() {
        if (this.f52782b == null) {
            synchronized (a0.class) {
                try {
                    if (this.f52782b == null) {
                        this.f52782b = a("ssdk_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f52782b;
    }

    private a0() {
        this.f52781a = a3.a(2);
    }

    public a4 a(String str) {
        return b(null, str);
    }

    private a1 a(a4.a aVar, String str) {
        try {
            HandlerThread handlerThread = new HandlerThread(str);
            handlerThread.start();
            return new a1(handlerThread, aVar);
        } catch (Throwable unused) {
            return null;
        }
    }

    public a4 b(a4.a aVar, String str) {
        a1 a1Var = (a1) this.f52781a.a();
        if (a1Var != null) {
            a1Var.a(aVar);
            a1Var.a(str);
            return a1Var;
        }
        return a(aVar, str);
    }
}
