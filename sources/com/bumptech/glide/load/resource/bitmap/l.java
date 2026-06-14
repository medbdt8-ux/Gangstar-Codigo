package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class l extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f11019b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(s.b.f82371a);

    @Override // com.bumptech.glide.load.resource.bitmap.f
    protected Bitmap a(t.d dVar, Bitmap bitmap, int i10, int i11) {
        return TransformationUtils.circleCrop(dVar, bitmap, i10, i11);
    }

    @Override // s.b
    public boolean equals(Object obj) {
        return obj instanceof l;
    }

    @Override // s.b
    public int hashCode() {
        return 1101716364;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.f, s.g, s.b
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f11019b);
    }
}
