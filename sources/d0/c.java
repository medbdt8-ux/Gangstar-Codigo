package d0;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t.d f54198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f54199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f54200c;

    public c(@NonNull t.d dVar, @NonNull e eVar, @NonNull e eVar2) {
        this.f54198a = dVar;
        this.f54199b = eVar;
        this.f54200c = eVar2;
    }

    @Override // d0.e
    @Nullable
    public s transcode(@NonNull s sVar, @NonNull s.d dVar) {
        Drawable drawable = (Drawable) sVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f54199b.transcode(BitmapResource.obtain(((BitmapDrawable) drawable).getBitmap(), this.f54198a), dVar);
        }
        if (drawable instanceof c0.c) {
            return this.f54200c.transcode(a(sVar), dVar);
        }
        return null;
    }

    private static s a(s sVar) {
        return sVar;
    }
}
