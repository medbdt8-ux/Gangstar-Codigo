package io.bidmachine.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NullUtilsKt {
    public static final <R> R valueOrNew(@Nullable R r10, @NotNull oc.a valueBuilder) {
        Intrinsics.checkNotNullParameter(valueBuilder, "valueBuilder");
        return r10 == null ? (R) valueBuilder.invoke() : r10;
    }
}
