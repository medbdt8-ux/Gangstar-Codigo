package com.bumptech.glide.load.resource.bitmap;

import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class v implements s.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f11047a = new e();

    @Override // s.e
    public com.bumptech.glide.load.engine.s decode(@NonNull InputStream inputStream, int i10, int i11, @NonNull s.d dVar) throws IOException {
        return this.f11047a.decode(ImageDecoder.createSource(ByteBufferUtil.fromStream(inputStream)), i10, i11, dVar);
    }

    @Override // s.e
    public boolean handles(@NonNull InputStream inputStream, @NonNull s.d dVar) throws IOException {
        return true;
    }
}
