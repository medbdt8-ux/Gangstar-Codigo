package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes.dex */
public class BitmapResource implements com.bumptech.glide.load.engine.s, com.bumptech.glide.load.engine.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f10948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t.d f10949b;

    public BitmapResource(@NonNull Bitmap bitmap, @NonNull t.d dVar) {
        this.f10948a = (Bitmap) Preconditions.checkNotNull(bitmap, "Bitmap must not be null");
        this.f10949b = (t.d) Preconditions.checkNotNull(dVar, "BitmapPool must not be null");
    }

    @Nullable
    public static BitmapResource obtain(@Nullable Bitmap bitmap, @NonNull t.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapResource(bitmap, dVar);
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Class<Bitmap> getResourceClass() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.engine.s
    public int getSize() {
        return Util.getBitmapByteSize(this.f10948a);
    }

    @Override // com.bumptech.glide.load.engine.o
    public void initialize() {
        this.f10948a.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.s
    public void recycle() {
        this.f10949b.put(this.f10948a);
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Bitmap get() {
        return this.f10948a;
    }
}
