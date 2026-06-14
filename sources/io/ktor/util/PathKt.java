package io.ktor.util;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class PathKt {
    private static final File a(File file, File file2) {
        File fileNormalizeAndRelativize = normalizeAndRelativize(file2);
        if (kotlin.io.b.startsWith(fileNormalizeAndRelativize, "..")) {
            throw new IllegalArgumentException("Bad relative path " + file2);
        }
        if (!fileNormalizeAndRelativize.isAbsolute()) {
            return new File(file, fileNormalizeAndRelativize.getPath());
        }
        throw new IllegalStateException(("Bad relative path " + file2).toString());
    }

    private static final File b(File file) {
        String path = file.getPath();
        if (path == null) {
            path = "";
        }
        int iDropLeadingTopDirs = dropLeadingTopDirs(path);
        if (iDropLeadingTopDirs == 0) {
            return file;
        }
        if (iDropLeadingTopDirs >= file.getPath().length()) {
            return new File(".");
        }
        String path2 = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
        String strSubstring = path2.substring(iDropLeadingTopDirs);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return new File(strSubstring);
    }

    private static final boolean c(char c10) {
        return c10 == '\\' || c10 == '/';
    }

    @NotNull
    public static final File combineSafe(@NotNull File file, @NotNull String relativePath) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        return a(file, new File(relativePath));
    }

    private static final File d(File file) {
        String strSubstring;
        if (!kotlin.io.b.isRooted(file)) {
            return file;
        }
        File file2 = file;
        while (true) {
            File parentFile = file2.getParentFile();
            if (parentFile == null) {
                break;
            }
            file2 = parentFile;
        }
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        String strDrop = kotlin.text.j.drop(path, file2.getName().length());
        int length = strDrop.length();
        int i10 = 0;
        while (true) {
            if (i10 < length) {
                char cCharAt = strDrop.charAt(i10);
                if (cCharAt != '\\' && cCharAt != '/') {
                    strSubstring = strDrop.substring(i10);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    break;
                }
                i10++;
            } else {
                strSubstring = "";
                break;
            }
        }
        return new File(strSubstring);
    }

    public static final int dropLeadingTopDirs(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        int length = path.length() - 1;
        int i10 = 0;
        while (i10 <= length) {
            char cCharAt = path.charAt(i10);
            if (c(cCharAt)) {
                i10++;
            } else {
                if (cCharAt != '.') {
                    return i10;
                }
                if (i10 == length) {
                    return i10 + 1;
                }
                char cCharAt2 = path.charAt(i10 + 1);
                int i11 = 2;
                if (!c(cCharAt2)) {
                    if (cCharAt2 != '.') {
                        return i10;
                    }
                    int i12 = i10 + 2;
                    if (i12 != path.length()) {
                        if (!c(path.charAt(i12))) {
                            return i10;
                        }
                        i11 = 3;
                    }
                }
                i10 += i11;
            }
        }
        return i10;
    }

    @NotNull
    public static final File normalizeAndRelativize(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return b(d(kotlin.io.b.normalize(file)));
    }
}
