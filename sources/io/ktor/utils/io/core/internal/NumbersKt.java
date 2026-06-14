package io.ktor.utils.io.core.internal;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class NumbersKt {
    @NotNull
    public static final Void failLongToIntConversion(long j10, @NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        throw new IllegalArgumentException("Long value " + j10 + " of " + name + " doesn't fit into 32-bit integer");
    }

    public static final int toIntOrFail(long j10, @NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (j10 < 2147483647L) {
            return (int) j10;
        }
        failLongToIntConversion(j10, name);
        throw new KotlinNothingValueException();
    }
}
