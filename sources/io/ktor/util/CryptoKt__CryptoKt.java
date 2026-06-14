package io.ktor.util;

import io.ktor.utils.io.core.BytePacketBuilderKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.SourcesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class CryptoKt__CryptoKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f69808a = CharsetKt.toCharArray("0123456789abcdef");

    @Nullable
    public static final Object build(@NotNull p pVar, @NotNull byte[] bArr, @NotNull jc.c<? super byte[]> cVar) {
        pVar.plusAssign(bArr);
        return pVar.build(cVar);
    }

    public static /* synthetic */ Object build$default(p pVar, String str, Charset charset, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            charset = kotlin.text.c.f78271b;
        }
        return CryptoKt.build(pVar, str, charset, cVar);
    }

    @NotNull
    public static final byte[] generateNonce(int i10) {
        Buffer buffer = new Buffer();
        while (BytePacketBuilderKt.getSize(buffer) < i10) {
            StringsKt.writeText$default(buffer, CryptoKt.generateNonce(), 0, 0, (Charset) null, 14, (Object) null);
        }
        return SourcesKt.readByteArray(buffer, i10);
    }

    @NotNull
    public static final String hex(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        char[] cArr = new char[bytes.length * 2];
        char[] cArr2 = f69808a;
        int i10 = 0;
        for (byte b10 : bytes) {
            int i11 = i10 + 1;
            cArr[i10] = cArr2[(b10 & 255) >> 4];
            i10 += 2;
            cArr[i11] = cArr2[b10 & 15];
        }
        return kotlin.text.j.concatToString(cArr);
    }

    @Nullable
    public static final Object build(@NotNull p pVar, @NotNull String str, @NotNull Charset charset, @NotNull jc.c<? super byte[]> cVar) {
        pVar.plusAssign(StringsKt.toByteArray(str, charset));
        return pVar.build(cVar);
    }

    @NotNull
    public static final byte[] hex(@NotNull String s10) {
        Intrinsics.checkNotNullParameter(s10, "s");
        int length = s10.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) (Integer.parseInt(String.valueOf(s10.charAt(i11 + 1)), kotlin.text.b.checkRadix(16)) | (Integer.parseInt(String.valueOf(s10.charAt(i11)), kotlin.text.b.checkRadix(16)) << 4));
        }
        return bArr;
    }
}
