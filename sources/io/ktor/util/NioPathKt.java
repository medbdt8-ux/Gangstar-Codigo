package io.ktor.util;

import java.io.File;
import java.nio.file.Path;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class NioPathKt {
    private static final Path a(Path path) {
        Iterator it = path.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            Object next = it.next();
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            if (!Intrinsics.areEqual(com.applovin.shadow.okio.h.a(next).toString(), "..")) {
                break;
            }
            i10++;
        }
        if (i10 <= 0) {
            return path;
        }
        Path pathSubpath = path.subpath(i10, path.getNameCount());
        Intrinsics.checkNotNullExpressionValue(pathSubpath, "subpath(...)");
        return pathSubpath;
    }

    @NotNull
    public static final Path combineSafe(@NotNull Path path, @NotNull Path relativePath) {
        Intrinsics.checkNotNullParameter(path, "<this>");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Path pathNormalizeAndRelativize = normalizeAndRelativize(relativePath);
        if (pathNormalizeAndRelativize.startsWith("..")) {
            b0.a();
            throw a0.a(relativePath.toString(), "Relative path " + relativePath + " beginning with .. is invalid");
        }
        if (pathNormalizeAndRelativize.isAbsolute()) {
            throw new IllegalStateException(("Bad relative path " + relativePath).toString());
        }
        if (path.getNameCount() == 0) {
            return pathNormalizeAndRelativize;
        }
        Path pathResolve = path.resolve(pathNormalizeAndRelativize);
        Intrinsics.checkNotNullExpressionValue(pathResolve, "resolve(...)");
        return pathResolve;
    }

    @NotNull
    public static final Path normalizeAndRelativize(@NotNull Path path) {
        Path pathRelativize;
        Path pathNormalize;
        Path pathA;
        Intrinsics.checkNotNullParameter(path, "<this>");
        Path root = path.getRoot();
        if (root != null && (pathRelativize = root.relativize(path)) != null && (pathNormalize = pathRelativize.normalize()) != null && (pathA = a(pathNormalize)) != null) {
            return pathA;
        }
        Path pathNormalize2 = path.normalize();
        Intrinsics.checkNotNullExpressionValue(pathNormalize2, "normalize(...)");
        return a(pathNormalize2);
    }

    @NotNull
    public static final File combineSafe(@NotNull File file, @NotNull Path relativePath) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Path pathNormalizeAndRelativize = normalizeAndRelativize(relativePath);
        if (!pathNormalizeAndRelativize.startsWith("..")) {
            if (!pathNormalizeAndRelativize.isAbsolute()) {
                return new File(file, pathNormalizeAndRelativize.toString());
            }
            throw new IllegalStateException(("Bad relative path " + relativePath).toString());
        }
        b0.a();
        throw a0.a(relativePath.toString(), "Relative path " + relativePath + " beginning with .. is invalid");
    }
}
