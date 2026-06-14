package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class w0 extends PrimitiveArrayBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f79410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79411b;

    public w0(@NotNull long[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f79410a = bufferWithData;
        this.f79411b = bufferWithData.length;
        ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(long j10) {
        PrimitiveArrayBuilder.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        long[] jArr = this.f79410a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.f79411b = position$kotlinx_serialization_core + 1;
        jArr[position$kotlinx_serialization_core] = j10;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public void ensureCapacity$kotlinx_serialization_core(int i10) {
        long[] jArr = this.f79410a;
        if (jArr.length < i10) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, kotlin.ranges.m.coerceAtLeast(i10, jArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            this.f79410a = jArrCopyOf;
        }
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public int getPosition$kotlinx_serialization_core() {
        return this.f79411b;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    @NotNull
    public long[] build$kotlinx_serialization_core() {
        long[] jArrCopyOf = Arrays.copyOf(this.f79410a, getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }
}
