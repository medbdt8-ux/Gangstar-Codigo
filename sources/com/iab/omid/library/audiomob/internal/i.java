package com.iab.omid.library.audiomob.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.audiomob.internal.d;
import com.iab.omid.library.audiomob.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class i implements d.a, com.iab.omid.library.audiomob.devicevolume.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static i f32696f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f32697a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.audiomob.devicevolume.e f32698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.audiomob.devicevolume.b f32699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.audiomob.devicevolume.d f32700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f32701e;

    public i(com.iab.omid.library.audiomob.devicevolume.e eVar, com.iab.omid.library.audiomob.devicevolume.b bVar) {
        this.f32698b = eVar;
        this.f32699c = bVar;
    }

    private c a() {
        if (this.f32701e == null) {
            this.f32701e = c.c();
        }
        return this.f32701e;
    }

    public static i c() {
        if (f32696f == null) {
            f32696f = new i(new com.iab.omid.library.audiomob.devicevolume.e(), new com.iab.omid.library.audiomob.devicevolume.b());
        }
        return f32696f;
    }

    public float b() {
        return this.f32697a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f32700d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f32700d.d();
    }

    @Override // com.iab.omid.library.audiomob.devicevolume.c
    public void a(float f10) {
        this.f32697a = f10;
        Iterator<com.iab.omid.library.audiomob.adsession.a> it = a().a().iterator();
        while (it.hasNext()) {
            it.next().d().a(f10);
        }
    }

    public void a(Context context) {
        this.f32700d = this.f32698b.a(new Handler(), context, this.f32699c.a(), this);
    }

    @Override // com.iab.omid.library.audiomob.internal.d.a
    public void a(boolean z10) {
        if (z10) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }
}
