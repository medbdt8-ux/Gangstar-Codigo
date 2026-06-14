package com.bumptech.glide.load.model;

import android.content.ContentResolver;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.model.g;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class m implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f10940b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f10941a;

    public static final class a implements w.g, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f10942a;

        public a(ContentResolver contentResolver) {
            this.f10942a = contentResolver;
        }

        @Override // w.g
        public g build(j jVar) {
            return new m(this);
        }

        @Override // w.g
        public void teardown() {
        }

        @Override // com.bumptech.glide.load.model.m.c
        public com.bumptech.glide.load.data.d build(Uri uri) {
            return new com.bumptech.glide.load.data.a(this.f10942a, uri);
        }
    }

    public static class b implements w.g, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f10943a;

        public b(ContentResolver contentResolver) {
            this.f10943a = contentResolver;
        }

        @Override // com.bumptech.glide.load.model.m.c
        public com.bumptech.glide.load.data.d build(Uri uri) {
            return new com.bumptech.glide.load.data.i(this.f10943a, uri);
        }

        @Override // w.g
        public void teardown() {
        }

        @Override // w.g
        @NonNull
        public g build(j jVar) {
            return new m(this);
        }
    }

    public interface c {
        com.bumptech.glide.load.data.d build(Uri uri);
    }

    public static class d implements w.g, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f10944a;

        public d(ContentResolver contentResolver) {
            this.f10944a = contentResolver;
        }

        @Override // com.bumptech.glide.load.model.m.c
        public com.bumptech.glide.load.data.d build(Uri uri) {
            return new com.bumptech.glide.load.data.n(this.f10944a, uri);
        }

        @Override // w.g
        public void teardown() {
        }

        @Override // w.g
        @NonNull
        public g build(j jVar) {
            return new m(this);
        }
    }

    public m(c cVar) {
        this.f10941a = cVar;
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull Uri uri, int i10, int i11, @NonNull s.d dVar) {
        return new g.a(new i0.a(uri), this.f10941a.build(uri));
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull Uri uri) {
        return f10940b.contains(uri.getScheme());
    }
}
