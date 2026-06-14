package kotlinx.io.bytestring;

import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteStringBuilderKt {
    public static final void append(@NotNull ByteStringBuilder byteStringBuilder, @NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteStringBuilder, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        ByteStringBuilder.append$default(byteStringBuilder, byteString.getBackingArrayReference(), 0, 0, 6, null);
    }

    /* JADX INFO: renamed from: append-EK-6454, reason: not valid java name */
    public static final void m8884appendEK6454(@NotNull ByteStringBuilder append, byte b10) {
        Intrinsics.checkNotNullParameter(append, "$this$append");
        append.append(b10);
    }

    @NotNull
    public static final ByteString buildByteString(int i10, @NotNull l builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        ByteStringBuilder byteStringBuilder = new ByteStringBuilder(i10);
        builderAction.invoke(byteStringBuilder);
        return byteStringBuilder.toByteString();
    }

    public static /* synthetic */ ByteString buildByteString$default(int i10, l builderAction, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        ByteStringBuilder byteStringBuilder = new ByteStringBuilder(i10);
        builderAction.invoke(byteStringBuilder);
        return byteStringBuilder.toByteString();
    }

    public static final void append(@NotNull ByteStringBuilder byteStringBuilder, @NotNull byte... bytes) {
        Intrinsics.checkNotNullParameter(byteStringBuilder, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ByteStringBuilder.append$default(byteStringBuilder, bytes, 0, 0, 6, null);
    }
}
