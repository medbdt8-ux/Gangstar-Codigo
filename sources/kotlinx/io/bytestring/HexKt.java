package kotlinx.io.bytestring;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.HexExtensionsKt;
import kotlin.text.HexFormat;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HexKt {
    @NotNull
    public static final ByteString hexToByteString(@NotNull String str, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return ByteString.f79194c.wrap$kotlinx_io_bytestring(HexExtensionsKt.hexToByteArray(str, format));
    }

    public static /* synthetic */ ByteString hexToByteString$default(String str, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return hexToByteString(str, hexFormat);
    }

    @NotNull
    public static final String toHexString(@NotNull ByteString byteString, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return HexExtensionsKt.toHexString(byteString.getBackingArrayReference(), 0, byteString.getBackingArrayReference().length, format);
    }

    public static /* synthetic */ String toHexString$default(ByteString byteString, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return toHexString(byteString, hexFormat);
    }

    @NotNull
    public static final String toHexString(@NotNull ByteString byteString, int i10, int i11, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return HexExtensionsKt.toHexString(byteString.getBackingArrayReference(), i10, i11, format);
    }

    public static /* synthetic */ String toHexString$default(ByteString byteString, int i10, int i11, HexFormat hexFormat, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = byteString.getSize();
        }
        if ((i12 & 4) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return toHexString(byteString, i10, i11, hexFormat);
    }
}
