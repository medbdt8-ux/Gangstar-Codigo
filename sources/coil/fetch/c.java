package coil.fetch;

import coil.ImageLoader;
import coil.decode.DataSource;
import coil.decode.ImageSources;
import coil.fetch.h;
import coil.request.Options;
import java.nio.ByteBuffer;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f5563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Options f5564b;

    public static final class a implements h.a {
        @Override // coil.fetch.h.a
        @NotNull
        public h create(@NotNull ByteBuffer byteBuffer, @NotNull Options options, @NotNull ImageLoader imageLoader) {
            return new c(byteBuffer, options);
        }
    }

    public c(@NotNull ByteBuffer byteBuffer, @NotNull Options options) {
        this.f5563a = byteBuffer;
        this.f5564b = options;
    }

    @Override // coil.fetch.h
    @Nullable
    public Object fetch(@NotNull jc.c<? super g> cVar) {
        try {
            Buffer buffer = new Buffer();
            buffer.write(this.f5563a);
            this.f5563a.position(0);
            return new SourceResult(ImageSources.create(buffer, this.f5564b.getContext()), null, DataSource.MEMORY);
        } catch (Throwable th) {
            this.f5563a.position(0);
            throw th;
        }
    }
}
