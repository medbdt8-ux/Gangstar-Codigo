package com.iab.omid.library.appodeal.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.appodeal.internal.d;
import com.iab.omid.library.appodeal.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class i implements d.a, com.iab.omid.library.appodeal.devicevolume.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static i f32561f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f32562a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.appodeal.devicevolume.e f32563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.appodeal.devicevolume.b f32564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.iab.omid.library.appodeal.devicevolume.d f32565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f32566e;

    public i(com.iab.omid.library.appodeal.devicevolume.e eVar, com.iab.omid.library.appodeal.devicevolume.b bVar) {
        this.f32563b = eVar;
        this.f32564c = bVar;
    }

    private c a() {
        if (this.f32566e == null) {
            this.f32566e = c.c();
        }
        return this.f32566e;
    }

    public static i c() {
        if (f32561f == null) {
            f32561f = new i(new com.iab.omid.library.appodeal.devicevolume.e(), new com.iab.omid.library.appodeal.devicevolume.b());
        }
        return f32561f;
    }

    public float b() {
        return this.f32562a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f32565d.b();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f32565d.c();
    }

    @Override // com.iab.omid.library.appodeal.devicevolume.c
    public void a(float f10) {
        this.f32562a = f10;
        Iterator<com.iab.omid.library.appodeal.adsession.a> it = a().a().iterator();
        while (it.hasNext()) {
            it.next().d().a(f10);
        }
    }

    public void a(Context context) {
        this.f32565d = this.f32563b.a(new Handler(), context, this.f32564c.a(), this);
    }

    @Override // com.iab.omid.library.appodeal.internal.d.a
    public void a(boolean z10) {
        if (z10) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }
}
