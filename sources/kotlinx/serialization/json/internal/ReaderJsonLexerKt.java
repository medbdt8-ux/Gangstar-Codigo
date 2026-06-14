package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ReaderJsonLexerKt {
    @NotNull
    public static final t0 ReaderJsonLexer(@NotNull Json json, @NotNull z reader, @NotNull char[] buffer) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return !json.getConfiguration().getAllowComments() ? new t0(reader, buffer) : new u0(reader, buffer);
    }

    public static /* synthetic */ t0 ReaderJsonLexer$default(Json json, z zVar, char[] cArr, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            cArr = l.f79582c.take();
        }
        return ReaderJsonLexer(json, zVar, cArr);
    }
}
