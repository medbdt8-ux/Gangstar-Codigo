package com.bumptech.glide.manager;

import android.content.Context;
import com.bumptech.glide.manager.c;

/* JADX INFO: loaded from: classes.dex */
final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c.a f11074b;

    e(Context context, c.a aVar) {
        this.f11073a = context.getApplicationContext();
        this.f11074b = aVar;
    }

    private void a() {
        u.a(this.f11073a).d(this.f11074b);
    }

    private void b() {
        u.a(this.f11073a).e(this.f11074b);
    }

    @Override // com.bumptech.glide.manager.c, com.bumptech.glide.manager.m
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.c, com.bumptech.glide.manager.m
    public void onStart() {
        a();
    }

    @Override // com.bumptech.glide.manager.c, com.bumptech.glide.manager.m
    public void onStop() {
        b();
    }
}
