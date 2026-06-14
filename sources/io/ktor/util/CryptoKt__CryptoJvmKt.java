package io.ktor.util;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.channels.ChannelResult;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class CryptoKt__CryptoJvmKt {
    @NotNull
    public static final p Digest(@NotNull String name) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(name, "name");
        MessageDigest messageDigest = MessageDigest.getInstance(name);
        Intrinsics.checkNotNullExpressionValue(messageDigest, "getInstance(...)");
        return DigestImpl.m8133boximpl(DigestImpl.m8135constructorimpl(messageDigest));
    }

    private static final String b() {
        NonceKt.ensureNonceGeneratorRunning();
        return (String) BuildersKt__BuildersKt.runBlocking$default(null, new CryptoKt__CryptoJvmKt$generateNonceBlocking$1(null), 1, null);
    }

    private static final byte[] c(String str, String str2, oc.l lVar) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str2);
        String str3 = (String) lVar.invoke(str);
        Charset charset = kotlin.text.c.f78271b;
        byte[] bytes = str3.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        messageDigest.update(bytes);
        byte[] bytes2 = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes2);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "with(...)");
        return bArrDigest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] d(String str, oc.l lVar, String e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        return c(e10, str, lVar);
    }

    @NotNull
    public static final String generateNonce() {
        String str = (String) ChannelResult.m8829getOrNullimpl(NonceKt.getSeedChannel().mo8816tryReceivePtdJZtk());
        return str != null ? str : b();
    }

    @NotNull
    public static final oc.l getDigestFunction(@NotNull final String algorithm, @NotNull final oc.l salt) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(salt, "salt");
        return new oc.l() { // from class: io.ktor.util.m
            @Override // oc.l
            public final Object invoke(Object obj) {
                return CryptoKt__CryptoJvmKt.d(algorithm, salt, (String) obj);
            }
        };
    }

    @NotNull
    public static final byte[] sha1(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return bArrDigest;
    }
}
