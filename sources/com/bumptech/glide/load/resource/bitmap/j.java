package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class j extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f11017b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(s.b.f82371a);

    @Override // com.bumptech.glide.load.resource.bitmap.f
    protected Bitmap a(t.d dVar, Bitmap bitmap, int i10, int i11) {
        return TransformationUtils.centerCrop(dVar, bitmap, i10, i11);
    }

    @Override // s.b
    public boolean equals(Object obj) {
        return obj instanceof j;
    }

    @Override // s.b
    public int hashCode() {
        return -599754482;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.f, s.g, s.b
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f11017b);
    }
}
