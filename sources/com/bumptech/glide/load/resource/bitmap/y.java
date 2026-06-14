package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.p;
import com.bumptech.glide.util.ExceptionPassthroughInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class y implements s.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f11051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t.b f11052b;

    static class a implements p.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RecyclableBufferedInputStream f11053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ExceptionPassthroughInputStream f11054b;

        a(RecyclableBufferedInputStream recyclableBufferedInputStream, ExceptionPassthroughInputStream exceptionPassthroughInputStream) {
            this.f11053a = recyclableBufferedInputStream;
            this.f11054b = exceptionPassthroughInputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.p.b
        public void onDecodeComplete(t.d dVar, Bitmap bitmap) throws IOException {
            IOException exception = this.f11054b.getException();
            if (exception != null) {
                if (bitmap == null) {
                    throw exception;
                }
                dVar.put(bitmap);
                throw exception;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.p.b
        public void onObtainBounds() {
            this.f11053a.fixMarkLimit();
        }
    }

    public y(p pVar, t.b bVar) {
        this.f11051a = pVar;
        this.f11052b = bVar;
    }

    @Override // s.e
    public com.bumptech.glide.load.engine.s decode(@NonNull InputStream inputStream, int i10, int i11, @NonNull s.d dVar) throws IOException {
        boolean z10;
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream;
            z10 = false;
        } else {
            z10 = true;
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, this.f11052b);
        }
        ExceptionPassthroughInputStream exceptionPassthroughInputStreamObtain = ExceptionPassthroughInputStream.obtain(recyclableBufferedInputStream);
        try {
            return this.f11051a.decode(new j0.c(exceptionPassthroughInputStreamObtain), i10, i11, dVar, new a(recyclableBufferedInputStream, exceptionPassthroughInputStreamObtain));
        } finally {
            exceptionPassthroughInputStreamObtain.release();
            if (z10) {
                recyclableBufferedInputStream.release();
            }
        }
    }

    @Override // s.e
    public boolean handles(@NonNull InputStream inputStream, @NonNull s.d dVar) {
        return this.f11051a.handles(inputStream);
    }
}
