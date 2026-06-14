package io.ktor.utils.io.charsets;

import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;
import va.a;

/* JADX INFO: loaded from: classes10.dex */
public final class EncodingKt {
    @NotNull
    public static final String decode(@NotNull CharsetDecoder charsetDecoder, @NotNull Source input, int i10) {
        Intrinsics.checkNotNullParameter(charsetDecoder, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        StringBuilder sb2 = new StringBuilder((int) Math.min(i10, input.getBuffer().getSize()));
        CharsetJVMKt.decode(charsetDecoder, input, sb2, i10);
        return sb2.toString();
    }

    public static /* synthetic */ String decode$default(CharsetDecoder charsetDecoder, Source source, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        return decode(charsetDecoder, source, i10);
    }

    public static final void encode(@NotNull CharsetEncoder charsetEncoder, @NotNull char[] input, int i10, int i11, @NotNull Sink dst) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(dst, "dst");
        encodeArrayImpl(charsetEncoder, input, i10, i11, dst);
    }

    public static /* synthetic */ Source encode$default(CharsetEncoder charsetEncoder, CharSequence charSequence, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = charSequence.length();
        }
        return encode(charsetEncoder, charSequence, i10, i11);
    }

    public static final int encodeArrayImpl(@NotNull CharsetEncoder charsetEncoder, @NotNull char[] input, int i10, int i11, @NotNull Sink dst) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(dst, "dst");
        int i12 = i11 - i10;
        return CharsetJVMKt.encodeImpl(charsetEncoder, new a(input, i10, i12), 0, i12, dst);
    }

    public static final void encodeToImpl(@NotNull CharsetEncoder charsetEncoder, @NotNull Sink destination, @NotNull CharSequence input, int i10, int i11) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(input, "input");
        if (i10 >= i11) {
            return;
        }
        do {
            int iEncodeImpl = CharsetJVMKt.encodeImpl(charsetEncoder, input, i10, i11, destination);
            if (iEncodeImpl < 0) {
                throw new IllegalStateException("Check failed.");
            }
            i10 += iEncodeImpl;
        } while (i10 < i11);
    }

    @NotNull
    public static final Source encode(@NotNull CharsetEncoder charsetEncoder, @NotNull CharSequence input, int i10, int i11) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        Buffer buffer = new Buffer();
        encodeToImpl(charsetEncoder, buffer, input, i10, i11);
        return buffer;
    }
}
