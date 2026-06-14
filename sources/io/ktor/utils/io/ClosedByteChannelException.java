package io.ktor.utils.io;

import java.io.IOException;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class ClosedByteChannelException extends IOException {
    /* JADX WARN: Multi-variable type inference failed */
    public ClosedByteChannelException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ClosedByteChannelException(@Nullable Throwable th) {
        super(th != null ? th.getMessage() : null, th);
    }

    public /* synthetic */ ClosedByteChannelException(Throwable th, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : th);
    }
}
