package okio;

import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: okio.-InflaterSourceExtensions, reason: invalid class name */
/* JADX INFO: loaded from: classes10.dex */
public final class InflaterSourceExtensions {
    @NotNull
    public static final n inflate(@NotNull z zVar, @NotNull Inflater inflater) {
        Intrinsics.checkNotNullParameter(zVar, "<this>");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return new n(zVar, inflater);
    }

    public static /* synthetic */ n inflate$default(z zVar, Inflater inflater, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            inflater = new Inflater();
        }
        Intrinsics.checkNotNullParameter(zVar, "<this>");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return new n(zVar, inflater);
    }
}
