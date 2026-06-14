package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface bg {
    void a() throws C3523he;

    default void a(boolean z10, @NotNull oc.a lazyError) {
        Intrinsics.checkNotNullParameter(lazyError, "lazyError");
        if (!z10) {
            throw new C3523he((IronSourceError) lazyError.invoke());
        }
    }
}
