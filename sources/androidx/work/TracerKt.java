package androidx.work;

import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class TracerKt {
    public static final <T> T traced(@NotNull Tracer tracer, @NotNull String label, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(tracer, "<this>");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(block, "block");
        boolean zIsEnabled = tracer.isEnabled();
        if (zIsEnabled) {
            try {
                tracer.beginSection(label);
            } catch (Throwable th) {
                InlineMarker.finallyStart(1);
                if (zIsEnabled) {
                    tracer.endSection();
                }
                InlineMarker.finallyEnd(1);
                throw th;
            }
        }
        T t10 = (T) block.invoke();
        InlineMarker.finallyStart(1);
        if (zIsEnabled) {
            tracer.endSection();
        }
        InlineMarker.finallyEnd(1);
        return t10;
    }
}
