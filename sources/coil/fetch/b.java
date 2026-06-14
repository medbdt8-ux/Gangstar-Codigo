package coil.fetch;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import coil.ImageLoader;
import coil.decode.DataSource;
import coil.fetch.h;
import coil.request.Options;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f5561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Options f5562b;

    public static final class a implements h.a {
        @Override // coil.fetch.h.a
        @NotNull
        public h create(@NotNull Bitmap bitmap, @NotNull Options options, @NotNull ImageLoader imageLoader) {
            return new b(bitmap, options);
        }
    }

    public b(@NotNull Bitmap bitmap, @NotNull Options options) {
        this.f5561a = bitmap;
        this.f5562b = options;
    }

    @Override // coil.fetch.h
    @Nullable
    public Object fetch(@NotNull jc.c<? super g> cVar) {
        return new DrawableResult(new BitmapDrawable(this.f5562b.getContext().getResources(), this.f5561a), false, DataSource.MEMORY);
    }
}
