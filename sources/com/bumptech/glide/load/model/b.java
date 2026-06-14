package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.model.g;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0160b f10887a;

    public static class a implements w.g {

        /* JADX INFO: renamed from: com.bumptech.glide.load.model.b$a$a, reason: collision with other inner class name */
        class C0159a implements InterfaceC0160b {
            C0159a() {
            }

            @Override // com.bumptech.glide.load.model.b.InterfaceC0160b
            public Class<ByteBuffer> getDataClass() {
                return ByteBuffer.class;
            }

            @Override // com.bumptech.glide.load.model.b.InterfaceC0160b
            public ByteBuffer convert(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // w.g
        @NonNull
        public g build(@NonNull j jVar) {
            return new b(new C0159a());
        }

        @Override // w.g
        public void teardown() {
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.model.b$b, reason: collision with other inner class name */
    public interface InterfaceC0160b {
        Object convert(byte[] bArr);

        Class<Object> getDataClass();
    }

    private static class c implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f10889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC0160b f10890b;

        c(byte[] bArr, InterfaceC0160b interfaceC0160b) {
            this.f10889a = bArr;
            this.f10890b = interfaceC0160b;
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cleanup() {
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<Object> getDataClass() {
            return this.f10890b.getDataClass();
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void loadData(@NonNull Priority priority, @NonNull d.a aVar) {
            aVar.onDataReady(this.f10890b.convert(this.f10889a));
        }
    }

    public static class d implements w.g {

        class a implements InterfaceC0160b {
            a() {
            }

            @Override // com.bumptech.glide.load.model.b.InterfaceC0160b
            public Class<InputStream> getDataClass() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.model.b.InterfaceC0160b
            public InputStream convert(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // w.g
        @NonNull
        public g build(@NonNull j jVar) {
            return new b(new a());
        }

        @Override // w.g
        public void teardown() {
        }
    }

    public b(InterfaceC0160b interfaceC0160b) {
        this.f10887a = interfaceC0160b;
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull byte[] bArr) {
        return true;
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull byte[] bArr, int i10, int i11, @NonNull s.d dVar) {
        return new g.a(new i0.a(bArr), new c(bArr, this.f10887a));
    }
}
