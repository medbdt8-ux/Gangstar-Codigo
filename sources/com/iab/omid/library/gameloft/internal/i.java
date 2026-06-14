package com.iab.omid.library.gameloft.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.gameloft.internal.d;
import com.iab.omid.library.gameloft.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class i implements d.a, com.iab.omid.library.gameloft.devicevolume.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static i f33096f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f33097a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.gameloft.devicevolume.e f33098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.gameloft.devicevolume.b f33099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.gameloft.devicevolume.d f33100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f33101e;

    public i(com.iab.omid.library.gameloft.devicevolume.e eVar, com.iab.omid.library.gameloft.devicevolume.b bVar) {
        this.f33098b = eVar;
        this.f33099c = bVar;
    }

    private c a() {
        if (this.f33101e == null) {
            this.f33101e = c.c();
        }
        return this.f33101e;
    }

    public static i c() {
        if (f33096f == null) {
            f33096f = new i(new com.iab.omid.library.gameloft.devicevolume.e(), new com.iab.omid.library.gameloft.devicevolume.b());
        }
        return f33096f;
    }

    public float b() {
        return this.f33097a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f33100d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f33100d.d();
    }

    @Override // com.iab.omid.library.gameloft.devicevolume.c
    public void a(float f10) {
        this.f33097a = f10;
        Iterator<com.iab.omid.library.gameloft.adsession.a> it = a().a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(f10);
        }
    }

    public void a(Context context) {
        this.f33100d = this.f33098b.a(new Handler(), context, this.f33099c.a(), this);
    }

    @Override // com.iab.omid.library.gameloft.internal.d.a
    public void a(boolean z10) {
        if (z10) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }
}
