package androidx.work;

import androidx.annotation.RestrictTo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface Tracer {
    void beginAsyncSection(@NotNull String str, int i10);

    void beginSection(@NotNull String str);

    void endAsyncSection(@NotNull String str, int i10);

    void endSection();

    boolean isEnabled();
}
