package com.iab.omid.library.kidoznet.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.kidoznet.internal.d;
import com.iab.omid.library.kidoznet.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class i implements d.a, com.iab.omid.library.kidoznet.devicevolume.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static i f33497f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f33498a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.kidoznet.devicevolume.e f33499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.kidoznet.devicevolume.b f33500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.kidoznet.devicevolume.d f33501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f33502e;

    public i(com.iab.omid.library.kidoznet.devicevolume.e eVar, com.iab.omid.library.kidoznet.devicevolume.b bVar) {
        this.f33499b = eVar;
        this.f33500c = bVar;
    }

    private c a() {
        if (this.f33502e == null) {
            this.f33502e = c.c();
        }
        return this.f33502e;
    }

    public static i c() {
        if (f33497f == null) {
            f33497f = new i(new com.iab.omid.library.kidoznet.devicevolume.e(), new com.iab.omid.library.kidoznet.devicevolume.b());
        }
        return f33497f;
    }

    public float b() {
        return this.f33498a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f33501d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f33501d.d();
    }

    @Override // com.iab.omid.library.kidoznet.devicevolume.c
    public void a(float f10) {
        this.f33498a = f10;
        Iterator<com.iab.omid.library.kidoznet.adsession.a> it = a().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(f10);
        }
    }

    public void a(Context context) {
        this.f33501d = this.f33499b.a(new Handler(), context, this.f33500c.a(), this);
    }

    @Override // com.iab.omid.library.kidoznet.internal.d.a
    public void a(boolean z10) {
        if (z10) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }
}
