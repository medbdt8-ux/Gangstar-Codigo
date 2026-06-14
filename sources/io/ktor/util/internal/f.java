package io.ktor.util.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69942a;

    public f(@NotNull String symbol) {
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        this.f69942a = symbol;
    }

    @NotNull
    public final String getSymbol() {
        return this.f69942a;
    }

    @NotNull
    public String toString() {
        return this.f69942a;
    }
}
