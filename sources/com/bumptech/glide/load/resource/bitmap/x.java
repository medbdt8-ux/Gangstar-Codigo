package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class x implements s.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0.i f11049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t.d f11050b;

    public x(a0.i iVar, t.d dVar) {
        this.f11049a = iVar;
        this.f11050b = dVar;
    }

    @Override // s.e
    @Nullable
    public com.bumptech.glide.load.engine.s decode(@NonNull Uri uri, int i10, int i11, @NonNull s.d dVar) {
        com.bumptech.glide.load.engine.s sVarDecode = this.f11049a.decode(uri, i10, i11, dVar);
        if (sVarDecode == null) {
            return null;
        }
        return q.a(this.f11050b, (Drawable) sVarDecode.get(), i10, i11);
    }

    @Override // s.e
    public boolean handles(@NonNull Uri uri, @NonNull s.d dVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
