package coil.decode;

import coil.decode.ImageSource;
import coil.util.Utils;
import java.io.Closeable;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends ImageSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f5475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FileSystem f5476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5477c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Closeable f5478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ImageSource.a f5479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f5480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private okio.e f5481h;

    public h(@NotNull Path path, @NotNull FileSystem fileSystem, @Nullable String str, @Nullable Closeable closeable, @Nullable ImageSource.a aVar) {
        super(null);
        this.f5475a = path;
        this.f5476b = fileSystem;
        this.f5477c = str;
        this.f5478e = closeable;
        this.f5479f = aVar;
    }

    private final void d() {
        if (this.f5480g) {
            throw new IllegalStateException("closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            this.f5480g = true;
            okio.e eVar = this.f5481h;
            if (eVar != null) {
                Utils.closeQuietly(eVar);
            }
            Closeable closeable = this.f5478e;
            if (closeable != null) {
                Utils.closeQuietly(closeable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // coil.decode.ImageSource
    @NotNull
    public synchronized Path file() {
        d();
        return this.f5475a;
    }

    @Override // coil.decode.ImageSource
    @NotNull
    public Path fileOrNull() {
        return file();
    }

    @Nullable
    public final String getDiskCacheKey$coil_base_release() {
        return this.f5477c;
    }

    @NotNull
    public final Path getFile$coil_base_release() {
        return this.f5475a;
    }

    @Override // coil.decode.ImageSource
    @NotNull
    public FileSystem getFileSystem() {
        return this.f5476b;
    }

    @Override // coil.decode.ImageSource
    @Nullable
    public ImageSource.a getMetadata() {
        return this.f5479f;
    }

    @Override // coil.decode.ImageSource
    @NotNull
    public synchronized okio.e source() {
        d();
        okio.e eVar = this.f5481h;
        if (eVar != null) {
            return eVar;
        }
        okio.e eVarBuffer = Okio.buffer(getFileSystem().source(this.f5475a));
        this.f5481h = eVarBuffer;
        return eVarBuffer;
    }

    @Override // coil.decode.ImageSource
    @Nullable
    public synchronized okio.e sourceOrNull() {
        d();
        return this.f5481h;
    }
}
