package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class r implements s.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s.g f11035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f11036c;

    public r(s.g gVar, boolean z10) {
        this.f11035b = gVar;
        this.f11036c = z10;
    }

    private com.bumptech.glide.load.engine.s a(Context context, com.bumptech.glide.load.engine.s sVar) {
        return LazyBitmapDrawableResource.obtain(context.getResources(), sVar);
    }

    @Override // s.b
    public boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f11035b.equals(((r) obj).f11035b);
        }
        return false;
    }

    @Override // s.b
    public int hashCode() {
        return this.f11035b.hashCode();
    }

    @Override // s.g
    @NonNull
    public com.bumptech.glide.load.engine.s transform(@NonNull Context context, @NonNull com.bumptech.glide.load.engine.s sVar, int i10, int i11) {
        t.d bitmapPool = Glide.get(context).getBitmapPool();
        Drawable drawable = (Drawable) sVar.get();
        com.bumptech.glide.load.engine.s sVarA = q.a(bitmapPool, drawable, i10, i11);
        if (sVarA != null) {
            com.bumptech.glide.load.engine.s sVarTransform = this.f11035b.transform(context, sVarA, i10, i11);
            if (!sVarTransform.equals(sVarA)) {
                return a(context, sVarTransform);
            }
            sVarTransform.recycle();
            return sVar;
        }
        if (!this.f11036c) {
            return sVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // s.g, s.b
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f11035b.updateDiskCacheKey(messageDigest);
    }

    public s.g asBitmapDrawable() {
        return this;
    }
}
