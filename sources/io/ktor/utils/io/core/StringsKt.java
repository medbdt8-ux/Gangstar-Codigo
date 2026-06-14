package io.ktor.utils.io.core;

import io.ktor.utils.io.charsets.CharsetJVMKt;
import io.ktor.utils.io.charsets.EncodingKt;
import java.io.EOFException;
import java.nio.charset.Charset;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;
import kotlin.text.j;
import kotlinx.io.Buffer;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import kotlinx.io.Utf8Kt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class StringsKt {
    @NotNull
    public static final String String(@NotNull byte[] bytes, int i10, int i11, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (Intrinsics.areEqual(charset, c.f78271b)) {
            return j.decodeToString$default(bytes, i10, i10 + i11, false, 4, null);
        }
        Buffer buffer = new Buffer();
        BytePacketBuilderKt.writeFully(buffer, bytes, i10, i11);
        return readText$default(buffer, charset, 0, 2, null);
    }

    public static /* synthetic */ String String$default(byte[] bArr, int i10, int i11, Charset charset, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        if ((i12 & 8) != 0) {
            charset = c.f78271b;
        }
        return String(bArr, i10, i11, charset);
    }

    private static final Void a(int i10) throws EOFException {
        throw new EOFException("Not enough input bytes to read " + i10 + " characters.");
    }

    @NotNull
    public static final byte[] readBytes(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return SourcesKt.readByteArray(source);
    }

    @NotNull
    public static final String readText(@NotNull Source source, @NotNull Charset charset, int i10) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return Intrinsics.areEqual(charset, c.f78271b) ? i10 == Integer.MAX_VALUE ? Utf8Kt.readString(source) : Utf8Kt.readString(source, Math.min(source.getBuffer().getSize(), i10)) : EncodingKt.decode(charset.newDecoder(), source, i10);
    }

    public static /* synthetic */ String readText$default(Source source, Charset charset, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = c.f78271b;
        }
        if ((i11 & 2) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        return readText(source, charset, i10);
    }

    @NotNull
    public static final String readTextExact(@NotNull Source source, @NotNull Charset charset, int i10) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return readTextExactCharacters(source, i10, charset);
    }

    public static /* synthetic */ String readTextExact$default(Source source, Charset charset, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = c.f78271b;
        }
        return readTextExact(source, charset, i10);
    }

    @NotNull
    public static final String readTextExactCharacters(@NotNull Source source, int i10, @NotNull Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        String text = readText(source, charset, i10);
        if (text.length() >= i10) {
            return text;
        }
        a(i10);
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ String readTextExactCharacters$default(Source source, int i10, Charset charset, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            charset = c.f78271b;
        }
        return readTextExactCharacters(source, i10, charset);
    }

    @NotNull
    public static final byte[] toByteArray(@NotNull String str, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return Intrinsics.areEqual(charset, c.f78271b) ? j.encodeToByteArray$default(str, 0, 0, true, 3, null) : CharsetJVMKt.encodeToByteArray(charset.newEncoder(), str, 0, str.length());
    }

    public static /* synthetic */ byte[] toByteArray$default(String str, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = c.f78271b;
        }
        return toByteArray(str, charset);
    }

    public static final void writeText(@NotNull Sink sink, @NotNull CharSequence text, int i10, int i11, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (charset == c.f78271b) {
            Utf8Kt.writeString(sink, text.toString(), i10, i11);
        } else {
            EncodingKt.encodeToImpl(charset.newEncoder(), sink, text, i10, i11);
        }
    }

    public static /* synthetic */ void writeText$default(Sink sink, CharSequence charSequence, int i10, int i11, Charset charset, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = charSequence.length();
        }
        if ((i12 & 8) != 0) {
            charset = c.f78271b;
        }
        writeText(sink, charSequence, i10, i11, charset);
    }

    @NotNull
    public static final byte[] readBytes(@NotNull Source source, int i10) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return SourcesKt.readByteArray(source, i10);
    }

    public static final void writeText(@NotNull Sink sink, @NotNull char[] text, int i10, int i11, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (charset == c.f78271b) {
            Utf8Kt.writeString(sink, j.concatToString(text, i10, i10 + i11), 0, i11 - i10);
        } else {
            EncodingKt.encode(charset.newEncoder(), text, i10, i11, sink);
        }
    }

    public static /* synthetic */ void writeText$default(Sink sink, char[] cArr, int i10, int i11, Charset charset, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = cArr.length;
        }
        if ((i12 & 8) != 0) {
            charset = c.f78271b;
        }
        writeText(sink, cArr, i10, i11, charset);
    }
}
