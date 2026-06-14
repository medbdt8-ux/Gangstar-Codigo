package com.mbridge.msdk.tracker.network;

/* JADX INFO: loaded from: classes8.dex */
public class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile l f45747b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u f45748a;

    private l() {
    }

    public static l a() {
        if (f45747b == null) {
            synchronized (l.class) {
                try {
                    if (f45747b == null) {
                        f45747b = new l();
                    }
                } finally {
                }
            }
        }
        return f45747b;
    }

    public u b() {
        if (this.f45748a == null) {
            u uVarA = com.mbridge.msdk.tracker.network.toolbox.o.a(new com.mbridge.msdk.tracker.network.toolbox.b(new com.mbridge.msdk.tracker.network.toolbox.m()), null, 10, new com.mbridge.msdk.tracker.network.toolbox.l());
            this.f45748a = uVarA;
            uVarA.b();
        }
        return this.f45748a;
    }
}
