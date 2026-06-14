package com.iab.omid.library.fyber.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.fyber.internal.d;
import com.iab.omid.library.fyber.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class i implements d.a, com.iab.omid.library.fyber.devicevolume.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static i f32961f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f32962a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.fyber.devicevolume.e f32963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.fyber.devicevolume.b f32964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.fyber.devicevolume.d f32965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f32966e;

    public i(com.iab.omid.library.fyber.devicevolume.e eVar, com.iab.omid.library.fyber.devicevolume.b bVar) {
        this.f32963b = eVar;
        this.f32964c = bVar;
    }

    private c a() {
        if (this.f32966e == null) {
            this.f32966e = c.c();
        }
        return this.f32966e;
    }

    public static i c() {
        if (f32961f == null) {
            f32961f = new i(new com.iab.omid.library.fyber.devicevolume.e(), new com.iab.omid.library.fyber.devicevolume.b());
        }
        return f32961f;
    }

    public float b() {
        return this.f32962a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f32965d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f32965d.d();
    }

    @Override // com.iab.omid.library.fyber.devicevolume.c
    public void a(float f10) {
        this.f32962a = f10;
        Iterator<com.iab.omid.library.fyber.adsession.a> it = a().a().iterator();
        while (it.hasNext()) {
            it.next().d().a(f10);
        }
    }

    public void a(Context context) {
        this.f32965d = this.f32963b.a(new Handler(), context, this.f32964c.a(), this);
    }

    @Override // com.iab.omid.library.fyber.internal.d.a
    public void a(boolean z10) {
        if (z10) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }
}
