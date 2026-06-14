package com.bumptech.glide.signature;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import s.b;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidResourceSignature implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f11242c;

    private AndroidResourceSignature(int i10, b bVar) {
        this.f11241b = i10;
        this.f11242c = bVar;
    }

    @NonNull
    public static b obtain(@NonNull Context context) {
        return new AndroidResourceSignature(context.getResources().getConfiguration().uiMode & 48, ApplicationVersionSignature.obtain(context));
    }

    @Override // s.b
    public boolean equals(Object obj) {
        if (!(obj instanceof AndroidResourceSignature)) {
            return false;
        }
        AndroidResourceSignature androidResourceSignature = (AndroidResourceSignature) obj;
        return this.f11241b == androidResourceSignature.f11241b && this.f11242c.equals(androidResourceSignature.f11242c);
    }

    @Override // s.b
    public int hashCode() {
        return Util.hashCode(this.f11242c, this.f11241b);
    }

    @Override // s.b
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f11242c.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f11241b).array());
    }
}
