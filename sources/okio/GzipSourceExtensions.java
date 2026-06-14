package okio;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: okio.-GzipSourceExtensions, reason: invalid class name */
/* JADX INFO: loaded from: classes10.dex */
public final class GzipSourceExtensions {
    @NotNull
    public static final m gzip(@NotNull z zVar) {
        Intrinsics.checkNotNullParameter(zVar, "<this>");
        return new m(zVar);
    }
}
