package io.ktor.utils.io.core;

import java.io.Closeable;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class CloseableKt {
    public static final <T extends Closeable, R> R use(T t10, @NotNull l block) throws Exception {
        Intrinsics.checkNotNullParameter(block, "block");
        T t11 = t10;
        try {
            R r10 = (R) block.invoke(t11);
            InlineMarker.finallyStart(1);
            AutoCloseableKt.closeFinally(t11, null);
            InlineMarker.finallyEnd(1);
            return r10;
        } finally {
        }
    }
}
