package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.UByteArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class k2 extends PrimitiveArrayBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f79344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79345b;

    public /* synthetic */ k2(byte[] bArr, kotlin.jvm.internal.l lVar) {
        this(bArr);
    }

    /* JADX INFO: renamed from: append-7apg3OU$kotlinx_serialization_core, reason: not valid java name */
    public final void m8890append7apg3OU$kotlinx_serialization_core(byte b10) {
        PrimitiveArrayBuilder.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        byte[] bArr = this.f79344a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.f79345b = position$kotlinx_serialization_core + 1;
        UByteArray.m8259setVurrAj0(bArr, position$kotlinx_serialization_core, b10);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public /* bridge */ /* synthetic */ Object build$kotlinx_serialization_core() {
        return UByteArray.m8247boximpl(m8891buildTcUX1vc$kotlinx_serialization_core());
    }

    @NotNull
    /* JADX INFO: renamed from: build-TcUX1vc$kotlinx_serialization_core, reason: not valid java name */
    public byte[] m8891buildTcUX1vc$kotlinx_serialization_core() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f79344a, getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return UByteArray.m8249constructorimpl(bArrCopyOf);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public void ensureCapacity$kotlinx_serialization_core(int i10) {
        if (UByteArray.m8255getSizeimpl(this.f79344a) < i10) {
            byte[] bArr = this.f79344a;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, kotlin.ranges.m.coerceAtLeast(i10, UByteArray.m8255getSizeimpl(bArr) * 2));
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            this.f79344a = UByteArray.m8249constructorimpl(bArrCopyOf);
        }
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public int getPosition$kotlinx_serialization_core() {
        return this.f79345b;
    }

    private k2(byte[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f79344a = bufferWithData;
        this.f79345b = UByteArray.m8255getSizeimpl(bufferWithData);
        ensureCapacity$kotlinx_serialization_core(10);
    }
}
