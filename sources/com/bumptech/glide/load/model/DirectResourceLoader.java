package com.bumptech.glide.load.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.model.g;
import com.bumptech.glide.load.resource.drawable.DrawableDecoderCompat;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class DirectResourceLoader<DataT> implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f10866b;

    private static final class a implements w.g, e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f10867a;

        a(Context context) {
            this.f10867a = context;
        }

        @Override // w.g
        @NonNull
        public g build(@NonNull j jVar) {
            return new DirectResourceLoader(this.f10867a, this);
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.e
        public Class<AssetFileDescriptor> getDataClass() {
            return AssetFileDescriptor.class;
        }

        @Override // w.g
        public void teardown() {
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.e
        public void close(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.e
        public AssetFileDescriptor open(@Nullable Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResourceFd(i10);
        }
    }

    private static final class b implements w.g, e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f10868a;

        b(Context context) {
            this.f10868a = context;
        }

        @Override // w.g
        @NonNull
        public g build(@NonNull j jVar) {
            return new DirectResourceLoader(this.f10868a, this);
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.e
        public void close(Drawable drawable) throws IOException {
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.e
        public Class<Drawable> getDataClass() {
            return Drawable.class;
        }

        @Override // w.g
        public void teardown() {
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.e
        public Drawable open(@Nullable Resources.Theme theme, Resources resources, int i10) {
            return DrawableDecoderCompat.getDrawable(this.f10868a, i10, theme);
        }
    }

    private static final class c implements w.g, e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f10869a;

        c(Context context) {
            this.f10869a = context;
        }

        @Override // w.g
        @NonNull
        public g build(@NonNull j jVar) {
            return new DirectResourceLoader(this.f10869a, this);
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.e
        public Class<InputStream> getDataClass() {
            return InputStream.class;
        }

        @Override // w.g
        public void teardown() {
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.e
        public void close(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // com.bumptech.glide.load.model.DirectResourceLoader.e
        public InputStream open(@Nullable Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResource(i10);
        }
    }

    private static final class d implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources.Theme f10870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Resources f10871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e f10872c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f10873e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Object f10874f;

        d(Resources.Theme theme, Resources resources, e eVar, int i10) {
            this.f10870a = theme;
            this.f10871b = resources;
            this.f10872c = eVar;
            this.f10873e = i10;
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cleanup() {
            Object obj = this.f10874f;
            if (obj != null) {
                try {
                    this.f10872c.close(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<Object> getDataClass() {
            return this.f10872c.getDataClass();
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void loadData(@NonNull Priority priority, @NonNull d.a aVar) {
            try {
                Object objOpen = this.f10872c.open(this.f10870a, this.f10871b, this.f10873e);
                this.f10874f = objOpen;
                aVar.onDataReady(objOpen);
            } catch (Resources.NotFoundException e10) {
                aVar.onLoadFailed(e10);
            }
        }
    }

    private interface e {
        void close(Object obj) throws IOException;

        Class<Object> getDataClass();

        Object open(@Nullable Resources.Theme theme, Resources resources, int i10);
    }

    DirectResourceLoader(Context context, e eVar) {
        this.f10865a = context.getApplicationContext();
        this.f10866b = eVar;
    }

    public static w.g assetFileDescriptorFactory(Context context) {
        return new a(context);
    }

    public static w.g drawableFactory(Context context) {
        return new b(context);
    }

    public static w.g inputStreamFactory(Context context) {
        return new c(context);
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull Integer num) {
        return true;
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull Integer num, int i10, int i11, @NonNull s.d dVar) {
        Resources.Theme theme = (Resources.Theme) dVar.get(a0.i.f3239b);
        return new g.a(new i0.a(num), new d(theme, theme != null ? theme.getResources() : this.f10865a.getResources(), this.f10866b, num.intValue()));
    }
}
