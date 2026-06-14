package io.ktor.util;

import java.nio.charset.Charset;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CryptoKt {
    @NotNull
    public static final p Digest(@NotNull String str) {
        return CryptoKt__CryptoJvmKt.Digest(str);
    }

    @Nullable
    public static final Object build(@NotNull p pVar, @NotNull String str, @NotNull Charset charset, @NotNull jc.c<? super byte[]> cVar) {
        return CryptoKt__CryptoKt.build(pVar, str, charset, cVar);
    }

    @NotNull
    public static final String generateNonce() {
        return CryptoKt__CryptoJvmKt.generateNonce();
    }

    @NotNull
    public static final oc.l getDigestFunction(@NotNull String str, @NotNull oc.l lVar) {
        return CryptoKt__CryptoJvmKt.getDigestFunction(str, lVar);
    }

    @NotNull
    public static final String hex(@NotNull byte[] bArr) {
        return CryptoKt__CryptoKt.hex(bArr);
    }

    @NotNull
    public static final byte[] sha1(@NotNull byte[] bArr) {
        return CryptoKt__CryptoJvmKt.sha1(bArr);
    }

    @Nullable
    public static final Object build(@NotNull p pVar, @NotNull byte[] bArr, @NotNull jc.c<? super byte[]> cVar) {
        return CryptoKt__CryptoKt.build(pVar, bArr, cVar);
    }

    @NotNull
    public static final byte[] generateNonce(int i10) {
        return CryptoKt__CryptoKt.generateNonce(i10);
    }

    @NotNull
    public static final byte[] hex(@NotNull String str) {
        return CryptoKt__CryptoKt.hex(str);
    }
}
