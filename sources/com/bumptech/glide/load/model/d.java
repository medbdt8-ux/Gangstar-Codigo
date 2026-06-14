package com.bumptech.glide.load.model;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.model.g;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f10893a;

    public interface a {
        void close(Object obj) throws IOException;

        Object decode(String str) throws IllegalArgumentException;

        Class<Object> getDataClass();
    }

    private static final class b implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f10895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f10896c;

        b(String str, a aVar) {
            this.f10894a = str;
            this.f10895b = aVar;
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cleanup() {
            try {
                this.f10895b.close(this.f10896c);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<Object> getDataClass() {
            return this.f10895b.getDataClass();
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void loadData(@NonNull Priority priority, @NonNull d.a aVar) {
            try {
                Object objDecode = this.f10895b.decode(this.f10894a);
                this.f10896c = objDecode;
                aVar.onDataReady(objDecode);
            } catch (IllegalArgumentException e10) {
                aVar.onLoadFailed(e10);
            }
        }
    }

    public static final class c implements w.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f10897a = new a();

        class a implements a {
            a() {
            }

            @Override // com.bumptech.glide.load.model.d.a
            public Class<InputStream> getDataClass() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.model.d.a
            public void close(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.model.d.a
            public InputStream decode(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // w.g
        @NonNull
        public g build(@NonNull j jVar) {
            return new d(this.f10897a);
        }

        @Override // w.g
        public void teardown() {
        }
    }

    public d(a aVar) {
        this.f10893a = aVar;
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull Object obj, int i10, int i11, @NonNull s.d dVar) {
        return new g.a(new i0.a(obj), new b(obj.toString(), this.f10893a));
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull Object obj) {
        return obj.toString().startsWith("data:image");
    }
}
