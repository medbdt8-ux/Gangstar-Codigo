package okio;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: okio.-GzipSinkExtensions, reason: invalid class name */
/* JADX INFO: loaded from: classes10.dex */
public final class GzipSinkExtensions {
    @NotNull
    public static final l gzip(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        return new l(xVar);
    }
}
