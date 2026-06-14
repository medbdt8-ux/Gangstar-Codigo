package com.mbridge.msdk.config.component.load.downloader.core;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j f40873a;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final i f40874a = new i();
    }

    public static i b() {
        return b.f40874a;
    }

    public void a(int i10) {
        this.f40873a = new com.mbridge.msdk.config.component.load.downloader.core.a(i10);
    }

    private i() {
    }

    public j a() {
        if (this.f40873a == null) {
            this.f40873a = new com.mbridge.msdk.config.component.load.downloader.core.a(10);
        }
        return this.f40873a;
    }
}
