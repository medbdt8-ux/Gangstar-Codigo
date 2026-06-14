package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class b implements s.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t.d f11009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s.f f11010b;

    public b(t.d dVar, s.f fVar) {
        this.f11009a = dVar;
        this.f11010b = fVar;
    }

    @Override // s.f
    @NonNull
    public EncodeStrategy getEncodeStrategy(@NonNull s.d dVar) {
        return this.f11010b.getEncodeStrategy(dVar);
    }

    @Override // s.f, s.a
    public boolean encode(@NonNull com.bumptech.glide.load.engine.s sVar, @NonNull File file, @NonNull s.d dVar) {
        return this.f11010b.encode(new BitmapResource(((BitmapDrawable) sVar.get()).getBitmap(), this.f11009a), file, dVar);
    }
}
