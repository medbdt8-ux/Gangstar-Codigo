package coil.fetch;

import android.webkit.MimeTypeMap;
import coil.ImageLoader;
import coil.decode.DataSource;
import coil.decode.ImageSources;
import coil.fetch.h;
import coil.request.Options;
import java.io.File;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f5569a;

    public static final class a implements h.a {
        @Override // coil.fetch.h.a
        @NotNull
        public h create(@NotNull File file, @NotNull Options options, @NotNull ImageLoader imageLoader) {
            return new i(file);
        }
    }

    public i(@NotNull File file) {
        this.f5569a = file;
    }

    @Override // coil.fetch.h
    @Nullable
    public Object fetch(@NotNull jc.c<? super g> cVar) {
        return new SourceResult(ImageSources.create$default(Path.Companion.get$default(Path.f81108b, this.f5569a, false, 1, (Object) null), null, null, null, 14, null), MimeTypeMap.getSingleton().getMimeTypeFromExtension(kotlin.io.b.getExtension(this.f5569a)), DataSource.DISK);
    }
}
