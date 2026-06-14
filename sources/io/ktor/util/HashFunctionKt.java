package io.ktor.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HashFunctionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int a(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    @NotNull
    public static final byte[] digest(@NotNull HashFunction hashFunction, @NotNull byte[] input, int i10, int i11) {
        Intrinsics.checkNotNullParameter(hashFunction, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        hashFunction.b(input, i10, i11);
        return hashFunction.a();
    }

    public static /* synthetic */ byte[] digest$default(HashFunction hashFunction, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return digest(hashFunction, bArr, i10, i11);
    }
}
