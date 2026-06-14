package coil.decode;

import android.content.Context;
import coil.decode.ImageSource;
import coil.util.Utils;
import java.io.Closeable;
import java.io.File;
import okio.FileSystem;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ImageSources {
    @NotNull
    public static final ImageSource create(@NotNull Path path, @NotNull FileSystem fileSystem, @Nullable String str, @Nullable Closeable closeable) {
        return new h(path, fileSystem, str, closeable, null);
    }

    public static /* synthetic */ ImageSource create$default(Path path, FileSystem fileSystem, String str, Closeable closeable, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            fileSystem = FileSystem.f81094b;
        }
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            closeable = null;
        }
        return create(path, fileSystem, str, closeable);
    }

    @NotNull
    public static final ImageSource create(@NotNull Path path, @NotNull FileSystem fileSystem, @Nullable String str, @Nullable Closeable closeable, @Nullable ImageSource.a aVar) {
        return new h(path, fileSystem, str, closeable, aVar);
    }

    @NotNull
    public static final ImageSource create(@NotNull okio.e eVar, @NotNull Context context) {
        return new j(eVar, Utils.getSafeCacheDir(context), null);
    }

    public static /* synthetic */ ImageSource create$default(Path path, FileSystem fileSystem, String str, Closeable closeable, ImageSource.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            fileSystem = FileSystem.f81094b;
        }
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            closeable = null;
        }
        if ((i10 & 16) != 0) {
            aVar = null;
        }
        return create(path, fileSystem, str, closeable, aVar);
    }

    @NotNull
    public static final ImageSource create(@NotNull okio.e eVar, @NotNull Context context, @Nullable ImageSource.a aVar) {
        return new j(eVar, Utils.getSafeCacheDir(context), aVar);
    }

    @NotNull
    public static final ImageSource create(@NotNull okio.e eVar, @NotNull File file) {
        return new j(eVar, file, null);
    }

    public static /* synthetic */ ImageSource create$default(okio.e eVar, Context context, ImageSource.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        return create(eVar, context, aVar);
    }

    @NotNull
    public static final ImageSource create(@NotNull okio.e eVar, @NotNull File file, @Nullable ImageSource.a aVar) {
        return new j(eVar, file, aVar);
    }

    public static /* synthetic */ ImageSource create$default(okio.e eVar, File file, ImageSource.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        return create(eVar, file, aVar);
    }
}
