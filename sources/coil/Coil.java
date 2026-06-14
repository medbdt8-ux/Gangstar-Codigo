package coil;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import coil.request.ImageRequest;
import coil.request.d;
import jc.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Coil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Coil f5299a = new Coil();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ImageLoader f5300b;

    private Coil() {
    }

    private final synchronized ImageLoader a(Context context) {
        ImageLoader imageLoader = f5300b;
        if (imageLoader != null) {
            return imageLoader;
        }
        context.getApplicationContext();
        ImageLoader imageLoaderCreate = ImageLoaders.create(context);
        f5300b = imageLoaderCreate;
        return imageLoaderCreate;
    }

    @NotNull
    public static final coil.request.a enqueue(@NotNull ImageRequest imageRequest) {
        throw new IllegalStateException("Unsupported");
    }

    @Nullable
    public static final Object execute(@NotNull ImageRequest imageRequest, @NotNull c<? super d> cVar) {
        throw new IllegalStateException("Unsupported");
    }

    @NotNull
    public static final ImageLoader imageLoader(@NotNull Context context) {
        ImageLoader imageLoader = f5300b;
        return imageLoader == null ? f5299a.a(context) : imageLoader;
    }

    public static final synchronized void setImageLoader(@NotNull ImageLoader imageLoader) {
        f5300b = imageLoader;
    }

    @VisibleForTesting
    public final synchronized void reset$coil_singleton_release() {
        f5300b = null;
    }

    public static final synchronized void setImageLoader(@NotNull b bVar) {
        f5300b = null;
    }
}
