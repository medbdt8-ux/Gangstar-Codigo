package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.model.g;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class k implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f10934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f10935b;

    public static final class a implements w.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f10936a;

        public a(Resources resources) {
            this.f10936a = resources;
        }

        @Override // w.g
        public g build(j jVar) {
            return new k(this.f10936a, jVar.build(Uri.class, AssetFileDescriptor.class));
        }

        @Override // w.g
        public void teardown() {
        }
    }

    public static class b implements w.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f10937a;

        public b(Resources resources) {
            this.f10937a = resources;
        }

        @Override // w.g
        @NonNull
        public g build(j jVar) {
            return new k(this.f10937a, jVar.build(Uri.class, InputStream.class));
        }

        @Override // w.g
        public void teardown() {
        }
    }

    public static class c implements w.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f10938a;

        public c(Resources resources) {
            this.f10938a = resources;
        }

        @Override // w.g
        @NonNull
        public g build(j jVar) {
            return new k(this.f10938a, UnitModelLoader.getInstance());
        }

        @Override // w.g
        public void teardown() {
        }
    }

    public k(Resources resources, g gVar) {
        this.f10935b = resources;
        this.f10934a = gVar;
    }

    private Uri a(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f10935b.getResourcePackageName(num.intValue()) + '/' + this.f10935b.getResourceTypeName(num.intValue()) + '/' + this.f10935b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e10) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e10);
            return null;
        }
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull Integer num) {
        return true;
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull Integer num, int i10, int i11, @NonNull s.d dVar) {
        Uri uriA = a(num);
        if (uriA == null) {
            return null;
        }
        return this.f10934a.buildLoadData(uriA, i10, i11, dVar);
    }
}
