package io.ktor.util;

import com.applovin.shadow.okio.Utf8;
import com.ironsource.D5;
import io.ktor.utils.io.core.InputKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class Base64Kt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f69807a;

    static {
        int[] iArr = new int[256];
        for (int i10 = 0; i10 < 256; i10++) {
            iArr[i10] = kotlin.text.j.indexOf$default((CharSequence) "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", (char) i10, 0, false, 6, (Object) null);
        }
        iArr[45] = iArr[43];
        iArr[95] = iArr[47];
        f69807a = iArr;
    }

    @NotNull
    public static final byte[] decodeBase64Bytes(@NotNull String str) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Buffer buffer = new Buffer();
        int lastIndex = kotlin.text.j.getLastIndex(str);
        while (true) {
            if (-1 >= lastIndex) {
                strSubstring = "";
                break;
            }
            if (str.charAt(lastIndex) != '=') {
                strSubstring = str.substring(0, lastIndex + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                break;
            }
            lastIndex--;
        }
        StringsKt.writeText$default(buffer, strSubstring, 0, 0, (Charset) null, 14, (Object) null);
        return SourcesKt.readByteArray(decodeBase64Bytes(buffer));
    }

    @NotNull
    public static final String decodeBase64String(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bArrDecodeBase64Bytes = decodeBase64Bytes(str);
        return kotlin.text.j.decodeToString$default(bArrDecodeBase64Bytes, 0, bArrDecodeBase64Bytes.length, false, 4, null);
    }

    @NotNull
    public static final String encodeBase64(@NotNull byte[] bArr) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        int i12 = 3;
        char[] cArr = new char[((bArr.length * 8) / 6) + 3];
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int i15 = i13 + 3;
            if (i15 > bArr.length) {
                break;
            }
            int i16 = (bArr[i13 + 2] & 255) | ((bArr[i13] & 255) << 16) | ((bArr[i13 + 1] & 255) << 8);
            int i17 = 3;
            while (-1 < i17) {
                cArr[i14] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt((i16 >> (i17 * 6)) & 63);
                i17--;
                i14++;
            }
            i13 = i15;
        }
        int length = bArr.length - i13;
        if (length == 0) {
            return kotlin.text.j.concatToString(cArr, 0, i14);
        }
        if (length == 1) {
            i10 = (bArr[i13] & 255) << 16;
        } else {
            i10 = ((bArr[i13 + 1] & 255) << 8) | ((bArr[i13] & 255) << 16);
        }
        int i18 = ((3 - length) * 8) / 6;
        if (i18 <= 3) {
            while (true) {
                i11 = i14 + 1;
                cArr[i14] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt((i10 >> (i12 * 6)) & 63);
                if (i12 == i18) {
                    break;
                }
                i12--;
                i14 = i11;
            }
            i14 = i11;
        }
        int i19 = 0;
        while (i19 < i18) {
            cArr[i14] = D5.T;
            i19++;
            i14++;
        }
        return kotlin.text.j.concatToString(cArr, 0, i14);
    }

    public static final byte fromBase64(byte b10) {
        return (byte) (((byte) f69807a[b10 & 255]) & Utf8.REPLACEMENT_BYTE);
    }

    public static final char toBase64(int i10) {
        return "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(i10);
    }

    @NotNull
    public static final Source decodeBase64Bytes(@NotNull Source source) {
        int i10;
        Intrinsics.checkNotNullParameter(source, "<this>");
        Buffer buffer = new Buffer();
        byte[] bArr = new byte[4];
        while (!source.exhausted()) {
            int available$default = InputKt.readAvailable$default(source, bArr, 0, 0, 6, null);
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (i11 < 4) {
                i12 |= ((byte) (((byte) f69807a[bArr[i11] & 255]) & Utf8.REPLACEMENT_BYTE)) << ((3 - i13) * 6);
                i11++;
                i13++;
            }
            int i14 = 4 - available$default;
            if (i14 <= 2) {
                while (true) {
                    buffer.writeByte((byte) ((i12 >> (i10 * 8)) & 255));
                    i10 = i10 != i14 ? i10 - 1 : 2;
                }
            }
        }
        return buffer;
    }

    @NotNull
    public static final String encodeBase64(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return encodeBase64(SourcesKt.readByteArray(source));
    }

    @NotNull
    public static final String encodeBase64(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Buffer buffer = new Buffer();
        StringsKt.writeText$default(buffer, str, 0, 0, (Charset) null, 14, (Object) null);
        return encodeBase64(buffer);
    }
}
