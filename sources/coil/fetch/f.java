package coil.fetch;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.ImageLoader;
import coil.decode.DataSource;
import coil.fetch.h;
import coil.request.Options;
import coil.util.Utils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f5567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Options f5568b;

    public static final class a implements h.a {
        @Override // coil.fetch.h.a
        @NotNull
        public h create(@NotNull Drawable drawable, @NotNull Options options, @NotNull ImageLoader imageLoader) {
            return new f(drawable, options);
        }
    }

    public f(@NotNull Drawable drawable, @NotNull Options options) {
        this.f5567a = drawable;
        this.f5568b = options;
    }

    @Override // coil.fetch.h
    @Nullable
    public Object fetch(@NotNull jc.c<? super g> cVar) {
        Drawable bitmapDrawable;
        boolean zIsVector = Utils.isVector(this.f5567a);
        if (zIsVector) {
            bitmapDrawable = new BitmapDrawable(this.f5568b.getContext().getResources(), coil.util.b.f5853a.convertToBitmap(this.f5567a, this.f5568b.getConfig(), this.f5568b.getSize(), this.f5568b.getScale(), this.f5568b.getAllowInexactSize()));
        } else {
            bitmapDrawable = this.f5567a;
        }
        return new DrawableResult(bitmapDrawable, zIsVector, DataSource.MEMORY);
    }
}
