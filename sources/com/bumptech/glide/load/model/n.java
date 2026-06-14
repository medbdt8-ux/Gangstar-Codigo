package com.bumptech.glide.load.model;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.webkit.ProxyConfig;
import com.bumptech.glide.load.model.g;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class n implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f10945b = Collections.unmodifiableSet(new HashSet(Arrays.asList(ProxyConfig.MATCH_HTTP, "https")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f10946a;

    public static class a implements w.g {
        @Override // w.g
        @NonNull
        public g build(j jVar) {
            return new n(jVar.build(w.b.class, InputStream.class));
        }

        @Override // w.g
        public void teardown() {
        }
    }

    public n(g gVar) {
        this.f10946a = gVar;
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull Uri uri, int i10, int i11, @NonNull s.d dVar) {
        return this.f10946a.buildLoadData(new w.b(uri.toString()), i10, i11, dVar);
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull Uri uri) {
        return f10945b.contains(uri.getScheme());
    }
}
