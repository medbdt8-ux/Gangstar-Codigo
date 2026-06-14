package io.ktor.utils.io.pool;

import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class PoolKt {
    public static final <T, R> R useBorrowed(@NotNull ObjectPool objectPool, @NotNull l block) {
        Intrinsics.checkNotNullParameter(objectPool, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Object objBorrow = objectPool.borrow();
        try {
            return (R) block.invoke(objBorrow);
        } finally {
            InlineMarker.finallyStart(1);
            objectPool.recycle(objBorrow);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final <T, R> R useInstance(@NotNull ObjectPool objectPool, @NotNull l block) {
        Intrinsics.checkNotNullParameter(objectPool, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Object objBorrow = objectPool.borrow();
        try {
            return (R) block.invoke(objBorrow);
        } finally {
            InlineMarker.finallyStart(1);
            objectPool.recycle(objBorrow);
            InlineMarker.finallyEnd(1);
        }
    }
}
