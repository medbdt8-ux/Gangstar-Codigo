package app.cash.zipline;

import kotlin.jvm.internal.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ZiplineException extends RuntimeException {
    /* JADX WARN: Multi-variable type inference failed */
    public ZiplineException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public /* synthetic */ ZiplineException(String str, Throwable th, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : th);
    }

    public ZiplineException(@Nullable String str, @Nullable Throwable th) {
        super(str, th);
    }
}
