package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.model.g;

/* JADX INFO: loaded from: classes.dex */
public class UnitModelLoader<Model> implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final UnitModelLoader f10879a = new UnitModelLoader();

    public static class Factory<Model> implements w.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Factory f10880a = new Factory();

        @Deprecated
        public Factory() {
        }

        public static <T> Factory<T> getInstance() {
            return f10880a;
        }

        @Override // w.g
        @NonNull
        public g build(j jVar) {
            return UnitModelLoader.getInstance();
        }

        @Override // w.g
        public void teardown() {
        }
    }

    private static class a implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f10881a;

        a(Object obj) {
            this.f10881a = obj;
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
            return this.f10881a.getClass();
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void loadData(@NonNull Priority priority, @NonNull d.a aVar) {
            aVar.onDataReady(this.f10881a);
        }
    }

    @Deprecated
    public UnitModelLoader() {
    }

    public static <T> UnitModelLoader<T> getInstance() {
        return f10879a;
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull Model model, int i10, int i11, @NonNull s.d dVar) {
        return new g.a(new i0.a(model), new a(model));
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull Model model) {
        return true;
    }
}
