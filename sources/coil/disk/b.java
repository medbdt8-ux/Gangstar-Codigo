package coil.disk;

import coil.disk.DiskCache;
import coil.disk.DiskLruCache;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.CoroutineDispatcher;
import okio.ByteString;
import okio.FileSystem;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements DiskCache {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f5535e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f5536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f5537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FileSystem f5538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DiskLruCache f5539d;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: coil.disk.b$b, reason: collision with other inner class name */
    private static final class C0122b implements DiskCache.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DiskLruCache.a f5540a;

        public C0122b(@NotNull DiskLruCache.a aVar) {
            this.f5540a = aVar;
        }

        @Override // coil.disk.DiskCache.b
        public void abort() {
            this.f5540a.abort();
        }

        @Override // coil.disk.DiskCache.b
        public void commit() {
            this.f5540a.commit();
        }

        @Override // coil.disk.DiskCache.b
        @NotNull
        public Path getData() {
            return this.f5540a.file(1);
        }

        @Override // coil.disk.DiskCache.b
        @NotNull
        public Path getMetadata() {
            return this.f5540a.file(0);
        }

        @Override // coil.disk.DiskCache.b
        @Nullable
        public c commitAndGet() {
            DiskLruCache.c cVarCommitAndGet = this.f5540a.commitAndGet();
            if (cVarCommitAndGet != null) {
                return new c(cVarCommitAndGet);
            }
            return null;
        }
    }

    private static final class c implements DiskCache.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DiskLruCache.c f5541a;

        public c(@NotNull DiskLruCache.c cVar) {
            this.f5541a = cVar;
        }

        @Override // coil.disk.DiskCache.c, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f5541a.close();
        }

        @Override // coil.disk.DiskCache.c
        @NotNull
        public Path getData() {
            return this.f5541a.file(1);
        }

        @Override // coil.disk.DiskCache.c
        @NotNull
        public Path getMetadata() {
            return this.f5541a.file(0);
        }

        @Override // coil.disk.DiskCache.c
        @Nullable
        public C0122b closeAndEdit() {
            DiskLruCache.a aVarCloseAndEdit = this.f5541a.closeAndEdit();
            if (aVarCloseAndEdit != null) {
                return new C0122b(aVarCloseAndEdit);
            }
            return null;
        }
    }

    public b(long j10, @NotNull Path path, @NotNull FileSystem fileSystem, @NotNull CoroutineDispatcher coroutineDispatcher) {
        this.f5536a = j10;
        this.f5537b = path;
        this.f5538c = fileSystem;
        this.f5539d = new DiskLruCache(getFileSystem(), getDirectory(), coroutineDispatcher, getMaxSize(), 1, 2);
    }

    private final String a(String str) {
        return ByteString.f81071c.encodeUtf8(str).sha256().hex();
    }

    @Override // coil.disk.DiskCache
    public void clear() {
        this.f5539d.evictAll();
    }

    @Override // coil.disk.DiskCache
    @Nullable
    public DiskCache.b edit(@NotNull String str) {
        DiskLruCache.a aVarEdit = this.f5539d.edit(a(str));
        if (aVarEdit != null) {
            return new C0122b(aVarEdit);
        }
        return null;
    }

    @Override // coil.disk.DiskCache
    @Nullable
    public DiskCache.c get(@NotNull String str) {
        DiskLruCache.c cVar = this.f5539d.get(a(str));
        if (cVar != null) {
            return new c(cVar);
        }
        return null;
    }

    @Override // coil.disk.DiskCache
    @NotNull
    public Path getDirectory() {
        return this.f5537b;
    }

    @Override // coil.disk.DiskCache
    @NotNull
    public FileSystem getFileSystem() {
        return this.f5538c;
    }

    @Override // coil.disk.DiskCache
    public long getMaxSize() {
        return this.f5536a;
    }

    @Override // coil.disk.DiskCache
    public long getSize() {
        return this.f5539d.size();
    }

    @Override // coil.disk.DiskCache
    public boolean remove(@NotNull String str) {
        return this.f5539d.remove(a(str));
    }
}
