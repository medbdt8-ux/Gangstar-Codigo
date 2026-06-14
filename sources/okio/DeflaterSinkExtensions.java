package okio;

import java.util.zip.Deflater;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: okio.-DeflaterSinkExtensions, reason: invalid class name */
/* JADX INFO: loaded from: classes10.dex */
public final class DeflaterSinkExtensions {
    @NotNull
    public static final h deflate(@NotNull x xVar, @NotNull Deflater deflater) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(deflater, "deflater");
        return new h(xVar, deflater);
    }

    public static /* synthetic */ h deflate$default(x xVar, Deflater deflater, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            deflater = new Deflater();
        }
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        Intrinsics.checkNotNullParameter(deflater, "deflater");
        return new h(xVar, deflater);
    }
}
