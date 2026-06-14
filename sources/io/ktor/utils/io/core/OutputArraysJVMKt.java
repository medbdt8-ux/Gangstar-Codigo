package io.ktor.utils.io.core;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Sink;
import kotlinx.io.SinksJvmKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class OutputArraysJVMKt {
    public static final void writeByteBuffer(@NotNull Sink sink, @NotNull ByteBuffer bb2) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        Intrinsics.checkNotNullParameter(bb2, "bb");
        SinksJvmKt.write(sink, bb2);
    }
}
