package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import androidx.annotation.NonNull;
import com.ironsource.C3411b4;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class e implements s.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t.d f11014a = new t.e();

    @Override // s.e
    public /* bridge */ /* synthetic */ com.bumptech.glide.load.engine.s decode(@NonNull Object obj, int i10, int i11, @NonNull s.d dVar) throws IOException {
        return decode(d.a(obj), i10, i11, dVar);
    }

    @Override // s.e
    public /* bridge */ /* synthetic */ boolean handles(@NonNull Object obj, @NonNull s.d dVar) throws IOException {
        return handles(d.a(obj), dVar);
    }

    public com.bumptech.glide.load.engine.s decode(@NonNull ImageDecoder.Source source, int i10, int i11, @NonNull s.d dVar) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new y.i(i10, i11, dVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i10 + "x" + i11 + C3411b4.j.f36702e);
        }
        return new BitmapResource(bitmapDecodeBitmap, this.f11014a);
    }

    public boolean handles(@NonNull ImageDecoder.Source source, @NonNull s.d dVar) throws IOException {
        return true;
    }
}
