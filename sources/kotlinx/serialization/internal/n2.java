package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.UIntArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class n2 extends PrimitiveArrayBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f79364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79365b;

    public /* synthetic */ n2(int[] iArr, kotlin.jvm.internal.l lVar) {
        this(iArr);
    }

    /* JADX INFO: renamed from: append-WZ4Q5Ns$kotlinx_serialization_core, reason: not valid java name */
    public final void m8894appendWZ4Q5Ns$kotlinx_serialization_core(int i10) {
        PrimitiveArrayBuilder.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        int[] iArr = this.f79364a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.f79365b = position$kotlinx_serialization_core + 1;
        UIntArray.m8284setVXSXFK8(iArr, position$kotlinx_serialization_core, i10);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public /* bridge */ /* synthetic */ Object build$kotlinx_serialization_core() {
        return UIntArray.m8272boximpl(m8895buildhP7Qyg$kotlinx_serialization_core());
    }

    @NotNull
    /* JADX INFO: renamed from: build--hP7Qyg$kotlinx_serialization_core, reason: not valid java name */
    public int[] m8895buildhP7Qyg$kotlinx_serialization_core() {
        int[] iArrCopyOf = Arrays.copyOf(this.f79364a, getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return UIntArray.m8274constructorimpl(iArrCopyOf);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public void ensureCapacity$kotlinx_serialization_core(int i10) {
        if (UIntArray.m8280getSizeimpl(this.f79364a) < i10) {
            int[] iArr = this.f79364a;
            int[] iArrCopyOf = Arrays.copyOf(iArr, kotlin.ranges.m.coerceAtLeast(i10, UIntArray.m8280getSizeimpl(iArr) * 2));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.f79364a = UIntArray.m8274constructorimpl(iArrCopyOf);
        }
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public int getPosition$kotlinx_serialization_core() {
        return this.f79365b;
    }

    private n2(int[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f79364a = bufferWithData;
        this.f79365b = UIntArray.m8280getSizeimpl(bufferWithData);
        ensureCapacity$kotlinx_serialization_core(10);
    }
}
