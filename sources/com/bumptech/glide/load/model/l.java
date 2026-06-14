package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.model.g;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class l implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f10939a;

    public static final class a implements w.g {
        @Override // w.g
        public g build(@NonNull j jVar) {
            return new l(jVar.build(Uri.class, AssetFileDescriptor.class));
        }

        @Override // w.g
        public void teardown() {
        }
    }

    public static class b implements w.g {
        @Override // w.g
        @NonNull
        public g build(@NonNull j jVar) {
            return new l(jVar.build(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // w.g
        public void teardown() {
        }
    }

    public static class c implements w.g {
        @Override // w.g
        @NonNull
        public g build(@NonNull j jVar) {
            return new l(jVar.build(Uri.class, InputStream.class));
        }

        @Override // w.g
        public void teardown() {
        }
    }

    public l(g gVar) {
        this.f10939a = gVar;
    }

    private static Uri a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return b(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? b(str) : uri;
    }

    private static Uri b(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull String str) {
        return true;
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull String str, int i10, int i11, @NonNull s.d dVar) {
        Uri uriA = a(str);
        if (uriA == null || !this.f10939a.handles(uriA)) {
            return null;
        }
        return this.f10939a.buildLoadData(uriA, i10, i11, dVar);
    }
}
