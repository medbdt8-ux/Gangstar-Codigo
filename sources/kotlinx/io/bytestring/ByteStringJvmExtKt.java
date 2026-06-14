package kotlinx.io.bytestring;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.io.bytestring.ByteString;
import org.jetbrains.annotations.NotNull;
import zc.a;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteStringJvmExtKt {
    private static final void a(ByteBuffer byteBuffer, int i10, int i11) {
        if (i10 < 0 || i10 >= byteBuffer.limit()) {
            throw new IndexOutOfBoundsException("Index " + i10 + " is out of this ByteBuffer's bounds: [0, " + byteBuffer.limit() + ')');
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("length should be non-negative (was " + i11 + ')');
        }
        if (i10 + i11 <= byteBuffer.limit()) {
            return;
        }
        throw new IndexOutOfBoundsException("There's not enough space to put ByteString of length " + i11 + " starting from index " + i10);
    }

    @NotNull
    public static final ByteBuffer asReadOnlyByteBuffer(@NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        a aVar = a.f83644a;
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(byteString.getBackingArrayReference()).asReadOnlyBuffer();
        Intrinsics.checkNotNullExpressionValue(byteBufferAsReadOnlyBuffer, "asReadOnlyBuffer(...)");
        return byteBufferAsReadOnlyBuffer;
    }

    @NotNull
    public static final String decodeToString(@NotNull ByteString byteString, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return new String(byteString.getBackingArrayReference(), charset);
    }

    @NotNull
    public static final ByteString encodeToByteString(@NotNull String str, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        ByteString.a aVar = ByteString.f79194c;
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return aVar.wrap$kotlinx_io_bytestring(bytes);
    }

    @NotNull
    public static final ByteString getByteString(@NotNull ByteBuffer byteBuffer, int i10) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("length should be non-negative (was " + i10 + ')');
        }
        if (byteBuffer.remaining() >= i10) {
            byte[] bArr = new byte[i10];
            byteBuffer.get(bArr);
            return a.f83644a.wrapUnsafe(bArr);
        }
        throw new IndexOutOfBoundsException("length (" + i10 + ") exceeds remaining bytes count ({" + byteBuffer.remaining() + "})");
    }

    public static /* synthetic */ ByteString getByteString$default(ByteBuffer byteBuffer, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = byteBuffer.remaining();
        }
        return getByteString(byteBuffer, i10);
    }

    public static final void putByteString(@NotNull ByteBuffer byteBuffer, @NotNull ByteString string) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        a aVar = a.f83644a;
        byteBuffer.put(string.getBackingArrayReference());
    }

    public static final void putByteString(@NotNull ByteBuffer byteBuffer, int i10, @NotNull ByteString string) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        a(byteBuffer, i10, string.getSize());
        IntRange indices = ByteStringKt.getIndices(string);
        int first = indices.getFirst();
        int last = indices.getLast();
        if (first > last) {
            return;
        }
        while (true) {
            byteBuffer.put(i10 + first, string.get(first));
            if (first == last) {
                return;
            } else {
                first++;
            }
        }
    }

    @NotNull
    public static final ByteString getByteString(@NotNull ByteBuffer byteBuffer, int i10, int i11) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        a(byteBuffer, i10, i11);
        byte[] bArr = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = byteBuffer.get(i10 + i12);
        }
        return a.f83644a.wrapUnsafe(bArr);
    }
}
