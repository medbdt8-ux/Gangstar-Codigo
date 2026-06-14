package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class t2 extends PrimitiveArrayBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private short[] f79395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79396b;

    public /* synthetic */ t2(short[] sArr, kotlin.jvm.internal.l lVar) {
        this(sArr);
    }

    /* JADX INFO: renamed from: append-xj2QHRw$kotlinx_serialization_core, reason: not valid java name */
    public final void m8902appendxj2QHRw$kotlinx_serialization_core(short s10) {
        PrimitiveArrayBuilder.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        short[] sArr = this.f79395a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.f79396b = position$kotlinx_serialization_core + 1;
        UShortArray.m8334set01HTLdE(sArr, position$kotlinx_serialization_core, s10);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public /* bridge */ /* synthetic */ Object build$kotlinx_serialization_core() {
        return UShortArray.m8322boximpl(m8903buildamswpOA$kotlinx_serialization_core());
    }

    @NotNull
    /* JADX INFO: renamed from: build-amswpOA$kotlinx_serialization_core, reason: not valid java name */
    public short[] m8903buildamswpOA$kotlinx_serialization_core() {
        short[] sArrCopyOf = Arrays.copyOf(this.f79395a, getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return UShortArray.m8324constructorimpl(sArrCopyOf);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public void ensureCapacity$kotlinx_serialization_core(int i10) {
        if (UShortArray.m8330getSizeimpl(this.f79395a) < i10) {
            short[] sArr = this.f79395a;
            short[] sArrCopyOf = Arrays.copyOf(sArr, kotlin.ranges.m.coerceAtLeast(i10, UShortArray.m8330getSizeimpl(sArr) * 2));
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
            this.f79395a = UShortArray.m8324constructorimpl(sArrCopyOf);
        }
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public int getPosition$kotlinx_serialization_core() {
        return this.f79396b;
    }

    private t2(short[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f79395a = bufferWithData;
        this.f79396b = UShortArray.m8330getSizeimpl(bufferWithData);
        ensureCapacity$kotlinx_serialization_core(10);
    }
}
