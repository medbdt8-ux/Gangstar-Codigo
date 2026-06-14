package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class a implements s.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s.e f11007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f11008b;

    public a(Context context, s.e eVar) {
        this(context.getResources(), eVar);
    }

    @Override // s.e
    public com.bumptech.glide.load.engine.s decode(@NonNull Object obj, int i10, int i11, @NonNull s.d dVar) throws IOException {
        return LazyBitmapDrawableResource.obtain(this.f11008b, this.f11007a.decode(obj, i10, i11, dVar));
    }

    @Override // s.e
    public boolean handles(@NonNull Object obj, @NonNull s.d dVar) throws IOException {
        return this.f11007a.handles(obj, dVar);
    }

    @Deprecated
    public a(Resources resources, t.d dVar, s.e eVar) {
        this(resources, eVar);
    }

    public a(@NonNull Resources resources, @NonNull s.e eVar) {
        this.f11008b = (Resources) Preconditions.checkNotNull(resources);
        this.f11007a = (s.e) Preconditions.checkNotNull(eVar);
    }
}
