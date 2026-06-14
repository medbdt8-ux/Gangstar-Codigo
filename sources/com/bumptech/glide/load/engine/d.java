package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.cache.a;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class d implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s.a f10697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f10698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s.d f10699c;

    d(s.a aVar, Object obj, s.d dVar) {
        this.f10697a = aVar;
        this.f10698b = obj;
        this.f10699c = dVar;
    }

    @Override // com.bumptech.glide.load.engine.cache.a.b
    public boolean write(@NonNull File file) {
        return this.f10697a.encode(this.f10698b, file, this.f10699c);
    }
}
