package com.bumptech.glide.request.transition;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.g;

/* JADX INFO: loaded from: classes.dex */
public class d implements h0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f11235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f11236b;

    private static class a implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Animation f11237a;

        a(Animation animation) {
            this.f11237a = animation;
        }

        @Override // com.bumptech.glide.request.transition.g.a
        public Animation build(Context context) {
            return this.f11237a;
        }
    }

    private static class b implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11238a;

        b(int i10) {
            this.f11238a = i10;
        }

        @Override // com.bumptech.glide.request.transition.g.a
        public Animation build(Context context) {
            return AnimationUtils.loadAnimation(context, this.f11238a);
        }
    }

    public d(Animation animation) {
        this(new a(animation));
    }

    @Override // h0.c
    public c build(DataSource dataSource, boolean z10) {
        if (dataSource == DataSource.MEMORY_CACHE || !z10) {
            return NoTransition.get();
        }
        if (this.f11236b == null) {
            this.f11236b = new g(this.f11235a);
        }
        return this.f11236b;
    }

    public d(int i10) {
        this(new b(i10));
    }

    d(g.a aVar) {
        this.f11235a = aVar;
    }
}
