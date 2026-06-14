package com.bytedance.sdk.component.tvp.qdl;

/* JADX INFO: loaded from: classes4.dex */
public class qdl {

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private static volatile qdl f12324ud;
    private volatile ud qdl;

    private qdl() {
    }

    public static qdl qdl() {
        if (f12324ud == null) {
            synchronized (qdl.class) {
                try {
                    if (f12324ud == null) {
                        f12324ud = new qdl();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12324ud;
    }

    public ud ud() {
        return this.qdl;
    }

    public void qdl(ud udVar) {
        this.qdl = udVar;
    }
}
