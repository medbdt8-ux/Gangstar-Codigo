package io.bidmachine.rendering.internal;

import androidx.annotation.CallSuper;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface s extends io.bidmachine.util.m {
    @Override // io.bidmachine.util.m, io.bidmachine.util.f
    @CallSuper
    /* bridge */ /* synthetic */ default void execute(Object obj) {
        super.execute(obj);
    }

    @Override // io.bidmachine.util.m, io.bidmachine.util.f
    /* bridge */ /* synthetic */ default boolean executeSafely(@Nullable Object obj) {
        return super.executeSafely(obj);
    }

    @Override // io.bidmachine.util.m
    /* synthetic */ void onExecute(Object obj) throws Throwable;

    @Override // io.bidmachine.util.m
    default void onThrows(Throwable th) {
        n.b(th);
    }
}
