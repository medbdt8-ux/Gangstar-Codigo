package com.bumptech.glide.load.model;

import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.model.g;

/* JADX INFO: loaded from: classes.dex */
public class a implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f10882c = 22;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f10883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0158a f10884b;

    /* JADX INFO: renamed from: com.bumptech.glide.load.model.a$a, reason: collision with other inner class name */
    public interface InterfaceC0158a {
        com.bumptech.glide.load.data.d buildFetcher(AssetManager assetManager, String str);
    }

    public static class b implements w.g, InterfaceC0158a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f10885a;

        public b(AssetManager assetManager) {
            this.f10885a = assetManager;
        }

        @Override // w.g
        @NonNull
        public g build(j jVar) {
            return new a(this.f10885a, this);
        }

        @Override // com.bumptech.glide.load.model.a.InterfaceC0158a
        public com.bumptech.glide.load.data.d buildFetcher(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.h(assetManager, str);
        }

        @Override // w.g
        public void teardown() {
        }
    }

    public static class c implements w.g, InterfaceC0158a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f10886a;

        public c(AssetManager assetManager) {
            this.f10886a = assetManager;
        }

        @Override // w.g
        @NonNull
        public g build(j jVar) {
            return new a(this.f10886a, this);
        }

        @Override // com.bumptech.glide.load.model.a.InterfaceC0158a
        public com.bumptech.glide.load.data.d buildFetcher(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.m(assetManager, str);
        }

        @Override // w.g
        public void teardown() {
        }
    }

    public a(AssetManager assetManager, InterfaceC0158a interfaceC0158a) {
        this.f10883a = assetManager;
        this.f10884b = interfaceC0158a;
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull Uri uri, int i10, int i11, @NonNull s.d dVar) {
        return new g.a(new i0.a(uri), this.f10884b.buildFetcher(this.f10883a, uri.toString().substring(f10882c)));
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
