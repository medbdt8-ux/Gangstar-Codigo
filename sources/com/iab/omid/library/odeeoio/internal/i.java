package com.iab.omid.library.odeeoio.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.odeeoio.internal.d;
import com.iab.omid.library.odeeoio.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class i implements d.a, com.iab.omid.library.odeeoio.devicevolume.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static i f33761f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f33762a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.odeeoio.devicevolume.e f33763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.odeeoio.devicevolume.b f33764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.odeeoio.devicevolume.d f33765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f33766e;

    public i(com.iab.omid.library.odeeoio.devicevolume.e eVar, com.iab.omid.library.odeeoio.devicevolume.b bVar) {
        this.f33763b = eVar;
        this.f33764c = bVar;
    }

    private c a() {
        if (this.f33766e == null) {
            this.f33766e = c.c();
        }
        return this.f33766e;
    }

    public static i c() {
        if (f33761f == null) {
            f33761f = new i(new com.iab.omid.library.odeeoio.devicevolume.e(), new com.iab.omid.library.odeeoio.devicevolume.b());
        }
        return f33761f;
    }

    public float b() {
        return this.f33762a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f33765d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f33765d.d();
    }

    @Override // com.iab.omid.library.odeeoio.devicevolume.c
    public void a(float f10) {
        this.f33762a = f10;
        Iterator<com.iab.omid.library.odeeoio.adsession.a> it = a().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(f10);
        }
    }

    public void a(Context context) {
        this.f33765d = this.f33763b.a(new Handler(), context, this.f33764c.a(), this);
    }

    @Override // com.iab.omid.library.odeeoio.internal.d.a
    public void a(boolean z10) {
        if (z10) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }
}
