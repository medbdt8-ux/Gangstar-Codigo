package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class pa extends Throwable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa(@NotNull Throwable throwable) {
        super("Parsing error", throwable);
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }
}
