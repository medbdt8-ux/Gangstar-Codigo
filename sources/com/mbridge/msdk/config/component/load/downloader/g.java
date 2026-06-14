package com.mbridge.msdk.config.component.load.downloader;

import com.mbridge.msdk.config.component.load.downloader.core.i;
import com.mbridge.msdk.config.component.load.downloader.core.l;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f40957a;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final g f40958a = new g();
    }

    public static g a() {
        return b.f40958a;
    }

    public synchronized String b(String str) {
        return com.mbridge.msdk.config.component.load.downloader.resource.a.a().a(str);
    }

    private g() {
        this.f40957a = false;
    }

    public synchronized void a(String str) {
        com.mbridge.msdk.config.component.load.downloader.core.f.a().a(str);
    }

    public boolean b() {
        return this.f40957a;
    }

    public synchronized com.mbridge.msdk.config.component.load.downloader.core.e a(com.mbridge.msdk.config.component.load.downloader.b<?> bVar) {
        return new com.mbridge.msdk.config.component.load.downloader.core.e(bVar);
    }

    public void a(f fVar) {
        if (this.f40957a) {
            return;
        }
        l.c().a(fVar);
        i.b().a(fVar.e());
        com.mbridge.msdk.config.component.load.downloader.core.f.a().c();
        this.f40957a = true;
    }
}
