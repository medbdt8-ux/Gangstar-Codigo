package c0;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class f implements s.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s.g f5012b;

    public f(s.g gVar) {
        this.f5012b = (s.g) Preconditions.checkNotNull(gVar);
    }

    @Override // s.b
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f5012b.equals(((f) obj).f5012b);
        }
        return false;
    }

    @Override // s.b
    public int hashCode() {
        return this.f5012b.hashCode();
    }

    @Override // s.g
    @NonNull
    public s transform(@NonNull Context context, @NonNull s sVar, int i10, int i11) {
        c cVar = (c) sVar.get();
        s bitmapResource = new BitmapResource(cVar.getFirstFrame(), Glide.get(context).getBitmapPool());
        s sVarTransform = this.f5012b.transform(context, bitmapResource, i10, i11);
        if (!bitmapResource.equals(sVarTransform)) {
            bitmapResource.recycle();
        }
        cVar.setFrameTransformation(this.f5012b, (Bitmap) sVarTransform.get());
        return sVar;
    }

    @Override // s.g, s.b
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f5012b.updateDiskCacheKey(messageDigest);
    }
}
