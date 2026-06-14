package c0;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;

/* JADX INFO: loaded from: classes.dex */
public final class h implements s.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t.d f5036a;

    public h(t.d dVar) {
        this.f5036a = dVar;
    }

    @Override // s.e
    public s decode(@NonNull r.a aVar, int i10, int i11, @NonNull s.d dVar) {
        return BitmapResource.obtain(aVar.getNextFrame(), this.f5036a);
    }

    @Override // s.e
    public boolean handles(@NonNull r.a aVar, @NonNull s.d dVar) {
        return true;
    }
}
