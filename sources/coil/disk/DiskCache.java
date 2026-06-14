package coil.disk;

import android.os.StatFs;
import androidx.annotation.FloatRange;
import com.google.android.material.color.utilities.Contrast;
import java.io.Closeable;
import java.io.File;
import kotlin.ranges.m;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import okio.FileSystem;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface DiskCache {

    public static final class DefaultImpls {
        public static /* synthetic */ void getDirectory$annotations() {
        }

        public static /* synthetic */ void getFileSystem$annotations() {
        }

        public static /* synthetic */ void getMaxSize$annotations() {
        }

        public static /* synthetic */ void getSize$annotations() {
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Path f5490a;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f5495f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private FileSystem f5491b = FileSystem.f81094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private double f5492c = 0.02d;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f5493d = 10485760;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f5494e = 262144000;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private CoroutineDispatcher f5496g = Dispatchers.getIO();

        @NotNull
        public final DiskCache build() {
            long jCoerceIn;
            Path path = this.f5490a;
            if (path == null) {
                throw new IllegalStateException("directory == null");
            }
            if (this.f5492c > 0.0d) {
                try {
                    StatFs statFs = new StatFs(path.toFile().getAbsolutePath());
                    jCoerceIn = m.coerceIn((long) (this.f5492c * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), this.f5493d, this.f5494e);
                } catch (Exception unused) {
                    jCoerceIn = this.f5493d;
                }
            } else {
                jCoerceIn = this.f5495f;
            }
            return new coil.disk.b(jCoerceIn, path, this.f5491b, this.f5496g);
        }

        @NotNull
        public final a cleanupDispatcher(@NotNull CoroutineDispatcher coroutineDispatcher) {
            this.f5496g = coroutineDispatcher;
            return this;
        }

        @NotNull
        public final a directory(@NotNull File file) {
            return directory(Path.Companion.get$default(Path.f81108b, file, false, 1, (Object) null));
        }

        @NotNull
        public final a fileSystem(@NotNull FileSystem fileSystem) {
            this.f5491b = fileSystem;
            return this;
        }

        @NotNull
        public final a maxSizeBytes(long j10) {
            if (j10 <= 0) {
                throw new IllegalArgumentException("size must be > 0.");
            }
            this.f5492c = 0.0d;
            this.f5495f = j10;
            return this;
        }

        @NotNull
        public final a maxSizePercent(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) double d10) {
            if (0.0d > d10 || d10 > 1.0d) {
                throw new IllegalArgumentException("size must be in the range [0.0, 1.0].");
            }
            this.f5495f = 0L;
            this.f5492c = d10;
            return this;
        }

        @NotNull
        public final a maximumMaxSizeBytes(long j10) {
            if (j10 <= 0) {
                throw new IllegalArgumentException("size must be > 0.");
            }
            this.f5494e = j10;
            return this;
        }

        @NotNull
        public final a minimumMaxSizeBytes(long j10) {
            if (j10 <= 0) {
                throw new IllegalArgumentException("size must be > 0.");
            }
            this.f5493d = j10;
            return this;
        }

        @NotNull
        public final a directory(@NotNull Path path) {
            this.f5490a = path;
            return this;
        }
    }

    public interface b {
        void abort();

        void commit();

        @Nullable
        c commitAndGet();

        @NotNull
        Path getData();

        @NotNull
        Path getMetadata();
    }

    public interface c extends Closeable {
        @Override // java.io.Closeable, java.lang.AutoCloseable
        void close();

        @Nullable
        b closeAndEdit();

        @NotNull
        Path getData();

        @NotNull
        Path getMetadata();
    }

    void clear();

    @Nullable
    b edit(@NotNull String str);

    @Nullable
    c get(@NotNull String str);

    @NotNull
    Path getDirectory();

    @NotNull
    FileSystem getFileSystem();

    long getMaxSize();

    long getSize();

    boolean remove(@NotNull String str);
}
