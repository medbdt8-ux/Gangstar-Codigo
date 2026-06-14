package com.bumptech.glide.load.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.model.g;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ResourceUriLoader<DataT> implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f10876b;

    private static final class a implements w.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f10877a;

        a(Context context) {
            this.f10877a = context;
        }

        @Override // w.g
        @NonNull
        public g build(@NonNull j jVar) {
            return new ResourceUriLoader(this.f10877a, jVar.build(Integer.class, AssetFileDescriptor.class));
        }

        @Override // w.g
        public void teardown() {
        }
    }

    private static final class b implements w.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f10878a;

        b(Context context) {
            this.f10878a = context;
        }

        @Override // w.g
        @NonNull
        public g build(@NonNull j jVar) {
            return new ResourceUriLoader(this.f10878a, jVar.build(Integer.class, InputStream.class));
        }

        @Override // w.g
        public void teardown() {
        }
    }

    ResourceUriLoader(Context context, g gVar) {
        this.f10875a = context.getApplicationContext();
        this.f10876b = gVar;
    }

    private g.a a(Uri uri, int i10, int i11, s.d dVar) {
        try {
            int i12 = Integer.parseInt(uri.getPathSegments().get(0));
            if (i12 != 0) {
                return this.f10876b.buildLoadData(Integer.valueOf(i12), i10, i11, dVar);
            }
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
            }
            return null;
        } catch (NumberFormatException e10) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e10);
            }
            return null;
        }
    }

    private g.a b(Uri uri, int i10, int i11, s.d dVar) {
        List<String> pathSegments = uri.getPathSegments();
        int identifier = this.f10875a.getResources().getIdentifier(pathSegments.get(1), pathSegments.get(0), this.f10875a.getPackageName());
        if (identifier != 0) {
            return this.f10876b.buildLoadData(Integer.valueOf(identifier), i10, i11, dVar);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
        return null;
    }

    public static w.g newAssetFileDescriptorFactory(Context context) {
        return new a(context);
    }

    public static w.g newStreamFactory(Context context) {
        return new b(context);
    }

    @Override // com.bumptech.glide.load.model.g
    @Nullable
    public g.a buildLoadData(@NonNull Uri uri, int i10, int i11, @NonNull s.d dVar) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return a(uri, i10, i11, dVar);
        }
        if (pathSegments.size() == 2) {
            return b(uri, i10, i11, dVar);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
        return null;
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull Uri uri) {
        return "android.resource".equals(uri.getScheme()) && this.f10875a.getPackageName().equals(uri.getAuthority());
    }
}
