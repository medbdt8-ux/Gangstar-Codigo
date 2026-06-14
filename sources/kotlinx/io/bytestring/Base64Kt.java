package kotlinx.io.bytestring;

import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class Base64Kt {
    @NotNull
    public static final byte[] decode(@NotNull Base64 base64, @NotNull ByteString source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(base64, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        return base64.decode(source.getBackingArrayReference(), i10, i11);
    }

    public static /* synthetic */ byte[] decode$default(Base64 base64, ByteString byteString, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = byteString.getSize();
        }
        return decode(base64, byteString, i10, i11);
    }

    public static final int decodeIntoByteArray(@NotNull Base64 base64, @NotNull ByteString source, @NotNull byte[] destination, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(base64, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        return base64.decodeIntoByteArray(source.getBackingArrayReference(), destination, i10, i11, i12);
    }

    public static /* synthetic */ int decodeIntoByteArray$default(Base64 base64, ByteString byteString, byte[] bArr, int i10, int i11, int i12, int i13, Object obj) {
        int i14 = (i13 & 4) != 0 ? 0 : i10;
        int i15 = (i13 & 8) != 0 ? 0 : i11;
        if ((i13 & 16) != 0) {
            i12 = byteString.getSize();
        }
        return decodeIntoByteArray(base64, byteString, bArr, i14, i15, i12);
    }

    @NotNull
    public static final ByteString decodeToByteString(@NotNull Base64 base64, @NotNull CharSequence source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(base64, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        return ByteString.f79194c.wrap$kotlinx_io_bytestring(base64.decode(source, i10, i11));
    }

    public static /* synthetic */ ByteString decodeToByteString$default(Base64 base64, CharSequence charSequence, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = charSequence.length();
        }
        return decodeToByteString(base64, charSequence, i10, i11);
    }

    @NotNull
    public static final String encode(@NotNull Base64 base64, @NotNull ByteString source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(base64, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        return base64.encode(source.getBackingArrayReference(), i10, i11);
    }

    public static /* synthetic */ String encode$default(Base64 base64, ByteString byteString, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = byteString.getSize();
        }
        return encode(base64, byteString, i10, i11);
    }

    public static final int encodeIntoByteArray(@NotNull Base64 base64, @NotNull ByteString source, @NotNull byte[] destination, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(base64, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        return base64.encodeIntoByteArray(source.getBackingArrayReference(), destination, i10, i11, i12);
    }

    public static /* synthetic */ int encodeIntoByteArray$default(Base64 base64, ByteString byteString, byte[] bArr, int i10, int i11, int i12, int i13, Object obj) {
        int i14 = (i13 & 4) != 0 ? 0 : i10;
        int i15 = (i13 & 8) != 0 ? 0 : i11;
        if ((i13 & 16) != 0) {
            i12 = byteString.getSize();
        }
        return encodeIntoByteArray(base64, byteString, bArr, i14, i15, i12);
    }

    @NotNull
    public static final <A extends Appendable> A encodeToAppendable(@NotNull Base64 base64, @NotNull ByteString source, @NotNull A destination, int i10, int i11) {
        Intrinsics.checkNotNullParameter(base64, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        return (A) base64.encodeToAppendable(source.getBackingArrayReference(), destination, i10, i11);
    }

    public static /* synthetic */ Appendable encodeToAppendable$default(Base64 base64, ByteString byteString, Appendable appendable, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = byteString.getSize();
        }
        return encodeToAppendable(base64, byteString, appendable, i10, i11);
    }

    @NotNull
    public static final byte[] encodeToByteArray(@NotNull Base64 base64, @NotNull ByteString source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(base64, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        return base64.encodeToByteArray(source.getBackingArrayReference(), i10, i11);
    }

    public static /* synthetic */ byte[] encodeToByteArray$default(Base64 base64, ByteString byteString, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = byteString.getSize();
        }
        return encodeToByteArray(base64, byteString, i10, i11);
    }

    @NotNull
    public static final ByteString decodeToByteString(@NotNull Base64 base64, @NotNull byte[] source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(base64, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        return ByteString.f79194c.wrap$kotlinx_io_bytestring(base64.decode(source, i10, i11));
    }

    @NotNull
    public static final ByteString decodeToByteString(@NotNull Base64 base64, @NotNull ByteString source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(base64, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        return ByteString.f79194c.wrap$kotlinx_io_bytestring(base64.decode(source.getBackingArrayReference(), i10, i11));
    }

    public static /* synthetic */ ByteString decodeToByteString$default(Base64 base64, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return decodeToByteString(base64, bArr, i10, i11);
    }

    public static /* synthetic */ ByteString decodeToByteString$default(Base64 base64, ByteString byteString, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = byteString.getSize();
        }
        return decodeToByteString(base64, byteString, i10, i11);
    }
}
