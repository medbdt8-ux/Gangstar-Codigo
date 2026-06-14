package okio.internal;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.TypedOptions;
import okio.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: okio.internal.-BufferedSource, reason: invalid class name */
/* JADX INFO: loaded from: classes10.dex */
public final class BufferedSource {
    @Nullable
    public static final <T> T commonSelect(@NotNull e eVar, @NotNull TypedOptions<T> options) throws IOException {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        int iSelect = eVar.select(options.getOptions$okio());
        if (iSelect == -1) {
            return null;
        }
        return options.get(iSelect);
    }
}
