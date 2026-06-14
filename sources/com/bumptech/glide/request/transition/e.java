package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.f;

/* JADX INFO: loaded from: classes.dex */
public class e implements h0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f11239a;

    public e(f.a aVar) {
    }

    @Override // h0.c
    public c build(DataSource dataSource, boolean z10) {
        if (dataSource == DataSource.MEMORY_CACHE || !z10) {
            return NoTransition.get();
        }
        if (this.f11239a == null) {
            this.f11239a = new f(null);
        }
        return this.f11239a;
    }
}
