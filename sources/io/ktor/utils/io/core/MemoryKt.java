package io.ktor.utils.io.core;

import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class MemoryKt {
    public static /* synthetic */ void Memory$annotations() {
    }

    public static final void storeIntAt(@NotNull byte[] bArr, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        bArr[i10] = (byte) (i11 >> 24);
        bArr[i10 + 1] = (byte) (i11 >> 16);
        bArr[i10 + 2] = (byte) (i11 >> 8);
        bArr[i10 + 3] = (byte) i11;
    }

    public static final <T> T withMemory(int i10, @NotNull l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return (T) block.invoke(new byte[i10]);
    }
}
