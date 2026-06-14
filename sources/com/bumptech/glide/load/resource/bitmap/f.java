package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.util.Util;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements s.g {
    protected abstract Bitmap a(t.d dVar, Bitmap bitmap, int i10, int i11);

    @Override // s.g
    @NonNull
    public final com.bumptech.glide.load.engine.s transform(@NonNull Context context, @NonNull com.bumptech.glide.load.engine.s sVar, int i10, int i11) {
        if (!Util.isValidDimensions(i10, i11)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i10 + " or height: " + i11 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        t.d bitmapPool = Glide.get(context).getBitmapPool();
        Bitmap bitmap = (Bitmap) sVar.get();
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getWidth();
        }
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getHeight();
        }
        Bitmap bitmapA = a(bitmapPool, bitmap, i10, i11);
        return bitmap.equals(bitmapA) ? sVar : BitmapResource.obtain(bitmapA, bitmapPool);
    }

    @Override // s.g, s.b
    public abstract /* synthetic */ void updateDiskCacheKey(@NonNull MessageDigest messageDigest);
}
