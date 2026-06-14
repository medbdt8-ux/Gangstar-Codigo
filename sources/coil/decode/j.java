package coil.decode;

import coil.decode.ImageSource;
import coil.util.Utils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends ImageSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f5485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImageSource.a f5486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5487c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private okio.e f5488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Path f5489f;

    public j(@NotNull okio.e eVar, @NotNull File file, @Nullable ImageSource.a aVar) {
        super(null);
        this.f5485a = file;
        this.f5486b = aVar;
        this.f5488e = eVar;
        if (!file.isDirectory()) {
            throw new IllegalArgumentException("cacheDirectory must be a directory.");
        }
    }

    private final void d() {
        if (this.f5487c) {
            throw new IllegalStateException("closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            this.f5487c = true;
            okio.e eVar = this.f5488e;
            if (eVar != null) {
                Utils.closeQuietly(eVar);
            }
            Path path = this.f5489f;
            if (path != null) {
                getFileSystem().delete(path);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // coil.decode.ImageSource
    @NotNull
    public synchronized Path file() {
        Long lValueOf;
        try {
            d();
            Path path = this.f5489f;
            if (path != null) {
                return path;
            }
            Path path2 = Path.Companion.get$default(Path.f81108b, File.createTempFile("tmp", null, this.f5485a), false, 1, (Object) null);
            okio.d dVarBuffer = Okio.buffer(getFileSystem().sink(path2, false));
            try {
                okio.e eVar = this.f5488e;
                Intrinsics.checkNotNull(eVar);
                lValueOf = Long.valueOf(dVarBuffer.writeAll(eVar));
                th = null;
            } catch (Throwable th) {
                th = th;
                lValueOf = null;
            }
            if (dVarBuffer != null) {
                try {
                    dVarBuffer.close();
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    } else {
                        kotlin.c.addSuppressed(th, th2);
                    }
                }
            }
            if (th != null) {
                throw th;
            }
            Intrinsics.checkNotNull(lValueOf);
            this.f5488e = null;
            this.f5489f = path2;
            return path2;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // coil.decode.ImageSource
    @Nullable
    public synchronized Path fileOrNull() {
        d();
        return this.f5489f;
    }

    @Override // coil.decode.ImageSource
    @NotNull
    public FileSystem getFileSystem() {
        return FileSystem.f81094b;
    }

    @Override // coil.decode.ImageSource
    @Nullable
    public ImageSource.a getMetadata() {
        return this.f5486b;
    }

    @Override // coil.decode.ImageSource
    @NotNull
    public synchronized okio.e source() {
        d();
        okio.e eVar = this.f5488e;
        if (eVar != null) {
            return eVar;
        }
        FileSystem fileSystem = getFileSystem();
        Path path = this.f5489f;
        Intrinsics.checkNotNull(path);
        okio.e eVarBuffer = Okio.buffer(fileSystem.source(path));
        this.f5488e = eVarBuffer;
        return eVarBuffer;
    }

    @Override // coil.decode.ImageSource
    @NotNull
    public okio.e sourceOrNull() {
        return source();
    }
}
