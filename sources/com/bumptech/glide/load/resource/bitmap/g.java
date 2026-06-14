package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class g implements s.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f11015a;

    public g(p pVar) {
        this.f11015a = pVar;
    }

    @Override // s.e
    public com.bumptech.glide.load.engine.s decode(@NonNull ByteBuffer byteBuffer, int i10, int i11, @NonNull s.d dVar) throws IOException {
        return this.f11015a.decode(byteBuffer, i10, i11, dVar);
    }

    @Override // s.e
    public boolean handles(@NonNull ByteBuffer byteBuffer, @NonNull s.d dVar) {
        return this.f11015a.handles(byteBuffer);
    }
}
