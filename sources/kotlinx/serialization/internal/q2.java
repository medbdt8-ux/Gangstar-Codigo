package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.ULongArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class q2 extends PrimitiveArrayBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f79383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79384b;

    public /* synthetic */ q2(long[] jArr, kotlin.jvm.internal.l lVar) {
        this(jArr);
    }

    /* JADX INFO: renamed from: append-VKZWuLQ$kotlinx_serialization_core, reason: not valid java name */
    public final void m8898appendVKZWuLQ$kotlinx_serialization_core(long j10) {
        PrimitiveArrayBuilder.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        long[] jArr = this.f79383a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.f79384b = position$kotlinx_serialization_core + 1;
        ULongArray.m8309setk8EXiF4(jArr, position$kotlinx_serialization_core, j10);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public /* bridge */ /* synthetic */ Object build$kotlinx_serialization_core() {
        return ULongArray.m8297boximpl(m8899buildY2RjT0g$kotlinx_serialization_core());
    }

    @NotNull
    /* JADX INFO: renamed from: build-Y2RjT0g$kotlinx_serialization_core, reason: not valid java name */
    public long[] m8899buildY2RjT0g$kotlinx_serialization_core() {
        long[] jArrCopyOf = Arrays.copyOf(this.f79383a, getPosition$kotlinx_serialization_core());
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return ULongArray.m8299constructorimpl(jArrCopyOf);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public void ensureCapacity$kotlinx_serialization_core(int i10) {
        if (ULongArray.m8305getSizeimpl(this.f79383a) < i10) {
            long[] jArr = this.f79383a;
            long[] jArrCopyOf = Arrays.copyOf(jArr, kotlin.ranges.m.coerceAtLeast(i10, ULongArray.m8305getSizeimpl(jArr) * 2));
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            this.f79383a = ULongArray.m8299constructorimpl(jArrCopyOf);
        }
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public int getPosition$kotlinx_serialization_core() {
        return this.f79384b;
    }

    private q2(long[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.f79383a = bufferWithData;
        this.f79384b = ULongArray.m8305getSizeimpl(bufferWithData);
        ensureCapacity$kotlinx_serialization_core(10);
    }
}
