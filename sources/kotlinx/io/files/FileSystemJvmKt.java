package kotlinx.io.files;

import ad.c;
import ad.d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import kotlin.collections.b0;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import kotlinx.io.JvmCoreKt;
import kotlinx.io.files.FileSystemJvmKt;

/* JADX INFO: loaded from: classes10.dex */
public final class FileSystemJvmKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f79202a = g.lazy(new oc.a() { // from class: ad.b
        @Override // oc.a
        public final Object invoke() {
            return FileSystemJvmKt.c();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FileSystem f79203b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f79204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f79205d;

    public static final class a extends d {
        a() {
        }

        @Override // ad.d, kotlinx.io.files.FileSystem
        public void atomicMove(c source, c destination) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(destination, "destination");
            FileSystemJvmKt.b().move(source, destination);
        }

        @Override // ad.d, kotlinx.io.files.FileSystem
        public void createDirectories(c path, boolean z10) throws IOException {
            Intrinsics.checkNotNullParameter(path, "path");
            if (path.getFile$kotlinx_io_core().mkdirs()) {
                return;
            }
            if (z10) {
                throw new IOException("Path already exist: " + path);
            }
            if (path.getFile$kotlinx_io_core().isFile()) {
                throw new IOException("Path already exists and it's a file: " + path);
            }
        }

        @Override // ad.d, kotlinx.io.files.FileSystem
        public void delete(c path, boolean z10) throws IOException {
            Intrinsics.checkNotNullParameter(path, "path");
            if (exists(path)) {
                if (!path.getFile$kotlinx_io_core().delete()) {
                    throw new IOException("Deletion failed");
                }
            } else if (z10) {
                throw new FileNotFoundException("File does not exist: " + path.getFile$kotlinx_io_core());
            }
        }

        @Override // ad.d, kotlinx.io.files.FileSystem
        public boolean exists(c path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return path.getFile$kotlinx_io_core().exists();
        }

        @Override // ad.d, kotlinx.io.files.FileSystem
        public Collection<c> list(c directory) throws IOException {
            Intrinsics.checkNotNullParameter(directory, "directory");
            File file$kotlinx_io_core = directory.getFile$kotlinx_io_core();
            if (!file$kotlinx_io_core.exists()) {
                throw new FileNotFoundException(file$kotlinx_io_core.getAbsolutePath());
            }
            if (!file$kotlinx_io_core.isDirectory()) {
                throw new IOException("Not a directory: " + file$kotlinx_io_core.getAbsolutePath());
            }
            List listCreateListBuilder = b0.createListBuilder();
            String[] list = file$kotlinx_io_core.list();
            if (list != null) {
                for (String str : list) {
                    listCreateListBuilder.add(PathsKt.Path(directory, str));
                }
            }
            return b0.build(listCreateListBuilder);
        }

        @Override // ad.d, kotlinx.io.files.FileSystem
        public ad.a metadataOrNull(c path) {
            Intrinsics.checkNotNullParameter(path, "path");
            if (path.getFile$kotlinx_io_core().exists()) {
                return new ad.a(path.getFile$kotlinx_io_core().isFile(), path.getFile$kotlinx_io_core().isDirectory(), path.getFile$kotlinx_io_core().isFile() ? path.getFile$kotlinx_io_core().length() : -1L);
            }
            return null;
        }

        @Override // ad.d, kotlinx.io.files.FileSystem
        public c resolve(c path) throws IOException {
            Intrinsics.checkNotNullParameter(path, "path");
            if (!path.getFile$kotlinx_io_core().exists()) {
                throw new FileNotFoundException(path.getFile$kotlinx_io_core().getAbsolutePath());
            }
            File canonicalFile = path.getFile$kotlinx_io_core().getCanonicalFile();
            Intrinsics.checkNotNullExpressionValue(canonicalFile, "getCanonicalFile(...)");
            return new c(canonicalFile);
        }

        @Override // ad.d, kotlinx.io.files.FileSystem
        public yc.c sink(c path, boolean z10) {
            Intrinsics.checkNotNullParameter(path, "path");
            return JvmCoreKt.asSink(new FileOutputStream(path.getFile$kotlinx_io_core(), z10));
        }

        @Override // ad.d, kotlinx.io.files.FileSystem
        public yc.d source(c path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return JvmCoreKt.asSource(new FileInputStream(path.getFile$kotlinx_io_core()));
        }
    }

    public static final class b implements kotlinx.io.files.a {
        b() {
        }

        @Override // kotlinx.io.files.a
        public void move(c source, c destination) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(destination, "destination");
            throw new UnsupportedOperationException("Atomic move not supported");
        }
    }

    static {
        String property = System.getProperty("java.io.tmpdir");
        Intrinsics.checkNotNullExpressionValue(property, "getProperty(...)");
        f79204c = PathsJvmKt.Path(property);
        String property2 = System.getProperty("os.name");
        f79205d = property2 != null ? j.startsWith$default(property2, "Windows", false, 2, (Object) null) : false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.io.files.a b() {
        return (kotlinx.io.files.a) f79202a.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.io.files.a c() {
        try {
            Class.forName("java.nio.file.Files");
            return new kotlinx.io.files.b();
        } catch (ClassNotFoundException unused) {
            return new b();
        }
    }

    public static final boolean isWindows() {
        return f79205d;
    }
}
