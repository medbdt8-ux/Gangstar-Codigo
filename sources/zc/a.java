package zc;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.bytestring.ByteString;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f83644a = new a();

    private a() {
    }

    public final void withByteArrayUnsafe(@NotNull ByteString byteString, @NotNull l block) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(byteString.getBackingArrayReference());
    }

    @NotNull
    public final ByteString wrapUnsafe(@NotNull byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return ByteString.f79194c.wrap$kotlinx_io_bytestring(array);
    }
}
