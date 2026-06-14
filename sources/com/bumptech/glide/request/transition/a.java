package com.bumptech.glide.request.transition;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements h0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0.c f11230a;

    /* JADX INFO: renamed from: com.bumptech.glide.request.transition.a$a, reason: collision with other inner class name */
    private final class C0164a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f11231a;

        C0164a(c cVar) {
            this.f11231a = cVar;
        }

        @Override // com.bumptech.glide.request.transition.c
        public boolean transition(Object obj, c.a aVar) {
            return this.f11231a.transition(new BitmapDrawable(aVar.getView().getResources(), a.this.a(obj)), aVar);
        }
    }

    public a(h0.c cVar) {
        this.f11230a = cVar;
    }

    protected abstract Bitmap a(Object obj);

    @Override // h0.c
    public c build(DataSource dataSource, boolean z10) {
        return new C0164a(this.f11230a.build(dataSource, z10));
    }
}
