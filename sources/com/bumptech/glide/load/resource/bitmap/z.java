package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes.dex */
public final class z implements s.e {

    private static final class a implements com.bumptech.glide.load.engine.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bitmap f11055a;

        a(Bitmap bitmap) {
            this.f11055a = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.s
        @NonNull
        public Class<Bitmap> getResourceClass() {
            return Bitmap.class;
        }

        @Override // com.bumptech.glide.load.engine.s
        public int getSize() {
            return Util.getBitmapByteSize(this.f11055a);
        }

        @Override // com.bumptech.glide.load.engine.s
        public void recycle() {
        }

        @Override // com.bumptech.glide.load.engine.s
        @NonNull
        public Bitmap get() {
            return this.f11055a;
        }
    }

    @Override // s.e
    public com.bumptech.glide.load.engine.s decode(@NonNull Bitmap bitmap, int i10, int i11, @NonNull s.d dVar) {
        return new a(bitmap);
    }

    @Override // s.e
    public boolean handles(@NonNull Bitmap bitmap, @NonNull s.d dVar) {
        return true;
    }
}
