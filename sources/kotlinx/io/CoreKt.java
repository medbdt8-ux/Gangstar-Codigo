package kotlinx.io;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yc.d;

/* JADX INFO: loaded from: classes10.dex */
public final class CoreKt {
    @NotNull
    public static final Source buffered(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return new RealSource(dVar);
    }

    @NotNull
    public static final yc.c discardingSink() {
        return new a();
    }

    @NotNull
    public static final Sink buffered(@NotNull yc.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return new RealSink(cVar);
    }
}
