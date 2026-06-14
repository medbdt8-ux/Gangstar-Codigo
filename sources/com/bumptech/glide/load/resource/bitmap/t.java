package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class t extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f11037b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(s.b.f82371a);

    @Override // com.bumptech.glide.load.resource.bitmap.f
    protected Bitmap a(t.d dVar, Bitmap bitmap, int i10, int i11) {
        return TransformationUtils.fitCenter(dVar, bitmap, i10, i11);
    }

    @Override // s.b
    public boolean equals(Object obj) {
        return obj instanceof t;
    }

    @Override // s.b
    public int hashCode() {
        return 1572326941;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.f, s.g, s.b
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f11037b);
    }
}
