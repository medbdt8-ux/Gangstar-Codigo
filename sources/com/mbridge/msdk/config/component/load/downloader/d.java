package com.mbridge.msdk.config.component.load.downloader;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f40899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f40900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f40901c;

    public a a() {
        return this.f40899a;
    }

    public boolean b() {
        return this.f40900b;
    }

    public boolean c() {
        return this.f40901c;
    }

    public void a(a aVar) {
        this.f40899a = aVar;
        b(false);
    }

    public void b(boolean z10) {
        this.f40901c = z10;
    }

    public void a(Exception exc) {
        a(new a(exc));
    }

    public void a(boolean z10) {
        this.f40900b = z10;
    }
}
