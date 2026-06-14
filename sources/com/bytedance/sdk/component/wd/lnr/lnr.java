package com.bytedance.sdk.component.wd.lnr;

/* JADX INFO: loaded from: classes4.dex */
public class lnr {
    private qdl qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private ud f12371ud;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.wd.lnr.lnr$lnr, reason: collision with other inner class name */
    private static class C0207lnr {
        private static final lnr qdl = new lnr();
    }

    public enum qdl {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    public interface ud {
    }

    public static void qdl(qdl qdlVar) {
        synchronized (lnr.class) {
            C0207lnr.qdl.qdl = qdlVar;
        }
    }

    private lnr() {
        this.qdl = qdl.OFF;
        this.f12371ud = new com.bytedance.sdk.component.wd.lnr.ud();
    }
}
