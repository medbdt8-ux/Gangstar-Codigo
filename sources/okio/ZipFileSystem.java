package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path;
import okio.internal.ZipFilesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ZipFileSystem extends FileSystem {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f81137i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Path f81138j = Path.Companion.get$default(Path.f81108b, "/", false, 1, (Object) null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f81139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FileSystem f81140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f81141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f81142h;

    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final Path getROOT() {
            return ZipFileSystem.f81138j;
        }

        private a() {
        }
    }

    public ZipFileSystem(@NotNull Path zipPath, @NotNull FileSystem fileSystem, @NotNull Map<Path, okio.internal.c> entries, @Nullable String str) {
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.f81139e = zipPath;
        this.f81140f = fileSystem;
        this.f81141g = entries;
        this.f81142h = str;
    }

    private final Path a(Path path) {
        return f81138j.resolve(path, true);
    }

    private final List b(Path path, boolean z10) throws IOException {
        okio.internal.c cVar = (okio.internal.c) this.f81141g.get(a(path));
        if (cVar != null) {
            return b0.toList(cVar.getChildren());
        }
        if (!z10) {
            return null;
        }
        throw new IOException("not a directory: " + path);
    }

    @Override // okio.FileSystem
    @NotNull
    public x appendingSink(@NotNull Path file, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public void atomicMove(@NotNull Path source, @NotNull Path target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    @NotNull
    public Path canonicalize(@NotNull Path path) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(path, "path");
        Path pathA = a(path);
        if (this.f81141g.containsKey(pathA)) {
            return pathA;
        }
        throw new FileNotFoundException(String.valueOf(path));
    }

    @Override // okio.FileSystem
    public void createDirectory(@NotNull Path dir, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public void createSymlink(@NotNull Path source, @NotNull Path target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public void delete(@NotNull Path path, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    @NotNull
    public List<Path> list(@NotNull Path dir) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List<Path> listB = b(dir, true);
        Intrinsics.checkNotNull(listB);
        return listB;
    }

    @Override // okio.FileSystem
    @Nullable
    public List<Path> listOrNull(@NotNull Path dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        return b(dir, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d A[Catch: all -> 0x004d, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x004d, blocks: (B:8:0x0027, B:33:0x005d, B:21:0x0049, B:9:0x0033, B:18:0x0044), top: B:59:0x0027, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006d  */
    @Override // okio.FileSystem
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public okio.FileMetadata metadataOrNull(@org.jetbrains.annotations.NotNull okio.Path r14) throws java.lang.Throwable {
        /*
            r13 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            okio.Path r14 = r13.a(r14)
            java.util.Map r0 = r13.f81141g
            java.lang.Object r14 = r0.get(r14)
            okio.internal.c r14 = (okio.internal.c) r14
            r0 = 0
            if (r14 != 0) goto L15
            return r0
        L15:
            long r1 = r14.getOffset()
            r3 = -1
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L6e
            okio.FileSystem r1 = r13.f81140f
            okio.Path r2 = r13.f81139e
            okio.FileHandle r1 = r1.openReadOnly(r2)
            long r2 = r14.getOffset()     // Catch: java.lang.Throwable -> L4d
            okio.z r2 = r1.source(r2)     // Catch: java.lang.Throwable -> L4d
            okio.e r2 = okio.Okio.buffer(r2)     // Catch: java.lang.Throwable -> L4d
            okio.internal.c r14 = okio.internal.ZipFilesKt.readLocalHeader(r2, r14)     // Catch: java.lang.Throwable -> L41
            if (r2 == 0) goto L3f
            r2.close()     // Catch: java.lang.Throwable -> L3d
            goto L3f
        L3d:
            r2 = move-exception
            goto L51
        L3f:
            r2 = r0
            goto L51
        L41:
            r14 = move-exception
            if (r2 == 0) goto L4f
            r2.close()     // Catch: java.lang.Throwable -> L48
            goto L4f
        L48:
            r2 = move-exception
            kotlin.c.addSuppressed(r14, r2)     // Catch: java.lang.Throwable -> L4d
            goto L4f
        L4d:
            r14 = move-exception
            goto L5e
        L4f:
            r2 = r14
            r14 = r0
        L51:
            if (r2 != 0) goto L5d
            if (r1 == 0) goto L5b
            r1.close()     // Catch: java.lang.Throwable -> L59
            goto L5b
        L59:
            r1 = move-exception
            goto L6a
        L5b:
            r1 = r0
            goto L6a
        L5d:
            throw r2     // Catch: java.lang.Throwable -> L4d
        L5e:
            if (r1 == 0) goto L68
            r1.close()     // Catch: java.lang.Throwable -> L64
            goto L68
        L64:
            r1 = move-exception
            kotlin.c.addSuppressed(r14, r1)
        L68:
            r1 = r14
            r14 = r0
        L6a:
            if (r1 != 0) goto L6d
            goto L6e
        L6d:
            throw r1
        L6e:
            okio.FileMetadata r12 = new okio.FileMetadata
            boolean r1 = r14.isDirectory()
            r2 = r1 ^ 1
            boolean r3 = r14.isDirectory()
            boolean r1 = r14.isDirectory()
            if (r1 == 0) goto L82
        L80:
            r5 = r0
            goto L8b
        L82:
            long r0 = r14.getSize()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            goto L80
        L8b:
            java.lang.Long r6 = r14.getCreatedAtMillis$okio()
            java.lang.Long r7 = r14.getLastModifiedAtMillis$okio()
            java.lang.Long r8 = r14.getLastAccessedAtMillis$okio()
            r10 = 128(0x80, float:1.8E-43)
            r11 = 0
            r4 = 0
            r9 = 0
            r1 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.ZipFileSystem.metadataOrNull(okio.Path):okio.FileMetadata");
    }

    @Override // okio.FileSystem
    @NotNull
    public FileHandle openReadOnly(@NotNull Path file) {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // okio.FileSystem
    @NotNull
    public FileHandle openReadWrite(@NotNull Path file, boolean z10, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("zip entries are not writable");
    }

    @Override // okio.FileSystem
    @NotNull
    public x sink(@NotNull Path file, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // okio.FileSystem
    @NotNull
    public z source(@NotNull Path file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        okio.internal.c cVar = (okio.internal.c) this.f81141g.get(a(file));
        if (cVar == null) {
            throw new FileNotFoundException("no such file: " + file);
        }
        FileHandle fileHandleOpenReadOnly = this.f81140f.openReadOnly(this.f81139e);
        e th = null;
        try {
            e eVarBuffer = Okio.buffer(fileHandleOpenReadOnly.source(cVar.getOffset()));
            if (fileHandleOpenReadOnly != null) {
                try {
                    fileHandleOpenReadOnly.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            th = th;
            th = eVarBuffer;
        } catch (Throwable th3) {
            th = th3;
            if (fileHandleOpenReadOnly != null) {
                try {
                    fileHandleOpenReadOnly.close();
                } catch (Throwable th4) {
                    kotlin.c.addSuppressed(th, th4);
                }
            }
        }
        if (th != 0) {
            throw th;
        }
        ZipFilesKt.skipLocalHeader(th);
        return cVar.getCompressionMethod() == 0 ? new okio.internal.b(th, cVar.getSize(), true) : new okio.internal.b(new n(new okio.internal.b(th, cVar.getCompressedSize(), true), new Inflater(true)), cVar.getSize(), false);
    }
}
