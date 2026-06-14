package androidx.compose.runtime;

import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class TraceKt {
    public static final <T> T trace(@NotNull String str, @NotNull oc.a aVar) {
        Trace trace = Trace.INSTANCE;
        Object objBeginSection = trace.beginSection(str);
        try {
            T t10 = (T) aVar.invoke();
            InlineMarker.finallyStart(1);
            trace.endSection(objBeginSection);
            InlineMarker.finallyEnd(1);
            return t10;
        } catch (Throwable th) {
            InlineMarker.finallyStart(1);
            Trace.INSTANCE.endSection(objBeginSection);
            InlineMarker.finallyEnd(1);
            throw th;
        }
    }
}
