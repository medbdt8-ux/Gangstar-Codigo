package io.ktor.utils.io;

import kotlin.jvm.internal.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ClosedReadChannelException extends ClosedByteChannelException {
    /* JADX WARN: Multi-variable type inference failed */
    public ClosedReadChannelException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ClosedReadChannelException(@Nullable Throwable th) {
        super(th);
    }

    public /* synthetic */ ClosedReadChannelException(Throwable th, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : th);
    }
}
