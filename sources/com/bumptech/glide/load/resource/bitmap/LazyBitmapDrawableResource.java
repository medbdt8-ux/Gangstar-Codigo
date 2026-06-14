package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class LazyBitmapDrawableResource implements com.bumptech.glide.load.engine.s, com.bumptech.glide.load.engine.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f10978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.s f10979b;

    private LazyBitmapDrawableResource(Resources resources, com.bumptech.glide.load.engine.s sVar) {
        this.f10978a = (Resources) Preconditions.checkNotNull(resources);
        this.f10979b = (com.bumptech.glide.load.engine.s) Preconditions.checkNotNull(sVar);
    }

    @Deprecated
    public static LazyBitmapDrawableResource obtain(Context context, Bitmap bitmap) {
        return (LazyBitmapDrawableResource) obtain(context.getResources(), BitmapResource.obtain(bitmap, Glide.get(context).getBitmapPool()));
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Class<BitmapDrawable> getResourceClass() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.s
    public int getSize() {
        return this.f10979b.getSize();
    }

    @Override // com.bumptech.glide.load.engine.o
    public void initialize() {
        com.bumptech.glide.load.engine.s sVar = this.f10979b;
        if (sVar instanceof com.bumptech.glide.load.engine.o) {
            ((com.bumptech.glide.load.engine.o) sVar).initialize();
        }
    }

    @Override // com.bumptech.glide.load.engine.s
    public void recycle() {
        this.f10979b.recycle();
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f10978a, (Bitmap) this.f10979b.get());
    }

    @Deprecated
    public static LazyBitmapDrawableResource obtain(Resources resources, t.d dVar, Bitmap bitmap) {
        return (LazyBitmapDrawableResource) obtain(resources, BitmapResource.obtain(bitmap, dVar));
    }

    @Nullable
    public static com.bumptech.glide.load.engine.s obtain(@NonNull Resources resources, @Nullable com.bumptech.glide.load.engine.s sVar) {
        if (sVar == null) {
            return null;
        }
        return new LazyBitmapDrawableResource(resources, sVar);
    }
}
