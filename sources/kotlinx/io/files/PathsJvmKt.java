package kotlinx.io.files;

import ad.c;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.CoreKt;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class PathsJvmKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char f79206a = File.separatorChar;

    @NotNull
    public static final c Path(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new c(new File(path));
    }

    @NotNull
    public static final Sink sink(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return CoreKt.buffered(FileSystem.sink$default(FileSystemJvmKt.f79203b, cVar, false, 2, null));
    }

    @NotNull
    public static final Source source(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return CoreKt.buffered(FileSystemJvmKt.f79203b.source(cVar));
    }
}
