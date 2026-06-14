package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.e;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class k implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RecyclableBufferedInputStream f10587a;

    public static final class a implements e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t.b f10588a;

        public a(t.b bVar) {
            this.f10588a = bVar;
        }

        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public Class<InputStream> getDataClass() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public e build(InputStream inputStream) {
            return new k(inputStream, this.f10588a);
        }
    }

    public k(InputStream inputStream, t.b bVar) {
        RecyclableBufferedInputStream recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, bVar);
        this.f10587a = recyclableBufferedInputStream;
        recyclableBufferedInputStream.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.e
    public void cleanup() {
        this.f10587a.release();
    }

    public void fixMarkLimits() {
        this.f10587a.fixMarkLimit();
    }

    @Override // com.bumptech.glide.load.data.e
    @NonNull
    public InputStream rewindAndGet() throws IOException {
        this.f10587a.reset();
        return this.f10587a;
    }
}
