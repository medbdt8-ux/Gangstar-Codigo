package com.bumptech.glide.load.model;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.model.g;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f10899a;

    public static class a implements w.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f10900a;

        public a(d dVar) {
            this.f10900a = dVar;
        }

        @Override // w.g
        @NonNull
        public final g build(@NonNull j jVar) {
            return new e(this.f10900a);
        }

        @Override // w.g
        public final void teardown() {
        }
    }

    public static class b extends a {

        class a implements d {
            a() {
            }

            @Override // com.bumptech.glide.load.model.e.d
            public Class<ParcelFileDescriptor> getDataClass() {
                return ParcelFileDescriptor.class;
            }

            @Override // com.bumptech.glide.load.model.e.d
            public void close(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }

            @Override // com.bumptech.glide.load.model.e.d
            public ParcelFileDescriptor open(File file) throws FileNotFoundException {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    private static final class c implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f10901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f10902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f10903c;

        c(File file, d dVar) {
            this.f10901a = file;
            this.f10902b = dVar;
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cleanup() {
            Object obj = this.f10903c;
            if (obj != null) {
                try {
                    this.f10902b.close(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<Object> getDataClass() {
            return this.f10902b.getDataClass();
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void loadData(@NonNull Priority priority, @NonNull d.a aVar) {
            try {
                Object objOpen = this.f10902b.open(this.f10901a);
                this.f10903c = objOpen;
                aVar.onDataReady(objOpen);
            } catch (FileNotFoundException e10) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e10);
                }
                aVar.onLoadFailed(e10);
            }
        }
    }

    public interface d {
        void close(Object obj) throws IOException;

        Class<Object> getDataClass();

        Object open(File file) throws FileNotFoundException;
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.model.e$e, reason: collision with other inner class name */
    public static class C0161e extends a {

        /* JADX INFO: renamed from: com.bumptech.glide.load.model.e$e$a */
        class a implements d {
            a() {
            }

            @Override // com.bumptech.glide.load.model.e.d
            public Class<InputStream> getDataClass() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.model.e.d
            public void close(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.model.e.d
            public InputStream open(File file) throws FileNotFoundException {
                return new FileInputStream(file);
            }
        }

        public C0161e() {
            super(new a());
        }
    }

    public e(d dVar) {
        this.f10899a = dVar;
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull File file) {
        return true;
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull File file, int i10, int i11, @NonNull s.d dVar) {
        return new g.a(new i0.a(file), new c(file, this.f10899a));
    }
}
