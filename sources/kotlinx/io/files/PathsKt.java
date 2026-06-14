package kotlinx.io.files;

import ad.c;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import kotlinx.io.CoreKt;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class PathsKt {
    @NotNull
    public static final c Path(@NotNull String base, @NotNull String... parts) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(parts, "parts");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(base);
        for (String str : parts) {
            if (sb2.length() > 0) {
                char c10 = PathsJvmKt.f79206a;
                if (!j.endsWith$default((CharSequence) sb2, c10, false, 2, (Object) null)) {
                    sb2.append(c10);
                }
            }
            sb2.append(str);
        }
        return PathsJvmKt.Path(sb2.toString());
    }

    private static final boolean a(String str) {
        if (str.length() < 2) {
            return false;
        }
        return j.startsWith$default(str, "\\\\", false, 2, (Object) null) || j.startsWith$default(str, "//", false, 2, (Object) null);
    }

    private static final String b(String str) {
        int length = str.length();
        while (length > 1 && str.charAt(length - 1) == '/') {
            length--;
        }
        String strSubstring = str.substring(0, length);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private static final String c(int i10, String str) {
        if (i10 < 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int length = str.length();
        while (length > i10) {
            char cCharAt = str.charAt(length - 1);
            if (cCharAt != '\\' && cCharAt != '/') {
                break;
            }
            length--;
        }
        String strSubstring = str.substring(0, length);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    public static final String removeTrailingSeparators(@NotNull String path, boolean z10) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!z10) {
            return b(path);
        }
        int i10 = 1;
        if (path.length() > 1) {
            if (path.charAt(1) == ':') {
                i10 = 3;
            } else if (a(path)) {
                i10 = 2;
            }
        }
        return c(i10, path);
    }

    public static /* synthetic */ String removeTrailingSeparators$default(String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = FileSystemJvmKt.isWindows();
        }
        return removeTrailingSeparators(str, z10);
    }

    @NotNull
    public static final Sink sinkDeprecated(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return CoreKt.buffered(FileSystem.sink$default(FileSystemJvmKt.f79203b, cVar, false, 2, null));
    }

    @NotNull
    public static final Source sourceDeprecated(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return CoreKt.buffered(FileSystemJvmKt.f79203b.source(cVar));
    }

    @NotNull
    public static final c Path(@NotNull c base, @NotNull String... parts) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(parts, "parts");
        return Path(base.toString(), (String[]) Arrays.copyOf(parts, parts.length));
    }
}
