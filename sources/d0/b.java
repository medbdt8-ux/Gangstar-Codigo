package d0;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.resource.bitmap.LazyBitmapDrawableResource;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f54197a;

    public b(@NonNull Context context) {
        this(context.getResources());
    }

    @Override // d0.e
    @Nullable
    public s transcode(@NonNull s sVar, @NonNull s.d dVar) {
        return LazyBitmapDrawableResource.obtain(this.f54197a, sVar);
    }

    @Deprecated
    public b(@NonNull Resources resources, t.d dVar) {
        this(resources);
    }

    public b(@NonNull Resources resources) {
        this.f54197a = (Resources) Preconditions.checkNotNull(resources);
    }
}
