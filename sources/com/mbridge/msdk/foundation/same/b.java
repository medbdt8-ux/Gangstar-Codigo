package com.mbridge.msdk.foundation.same;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile b f42479b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f42480a = null;

    private b() {
    }

    public static b b() {
        if (f42479b == null) {
            synchronized (b.class) {
                try {
                    if (f42479b == null) {
                        f42479b = new b();
                    }
                } finally {
                }
            }
        }
        return f42479b;
    }

    public Boolean a() {
        return this.f42480a;
    }
}
