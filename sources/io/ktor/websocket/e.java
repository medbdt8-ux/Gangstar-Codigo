package io.ktor.websocket;

import io.ktor.util.NIOKt;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f70245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f70246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteBuffer f70247c = ByteBuffer.allocate(4);

    public final boolean getHasRemaining() {
        return this.f70245a > 0;
    }

    public final void handle(@NotNull ByteBuffer bb2) {
        Intrinsics.checkNotNullParameter(bb2, "bb");
        int i10 = this.f70245a;
        ByteBuffer byteBuffer = this.f70246b;
        Intrinsics.checkNotNull(byteBuffer);
        this.f70245a = i10 - NIOKt.moveTo(bb2, byteBuffer, this.f70245a);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void start(int r2, @org.jetbrains.annotations.NotNull java.nio.ByteBuffer r3) {
        /*
            r1 = this;
            java.lang.String r0 = "bb"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = r1.f70245a
            if (r0 != 0) goto L2a
            r1.f70245a = r2
            java.nio.ByteBuffer r0 = r1.f70246b
            if (r0 == 0) goto L18
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.capacity()
            if (r0 >= r2) goto L1e
        L18:
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r2)
            r1.f70246b = r2
        L1e:
            java.nio.ByteBuffer r2 = r1.f70246b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r2.clear()
            r1.handle(r3)
            return
        L2a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "remaining should be 0"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.e.start(int, java.nio.ByteBuffer):void");
    }

    @NotNull
    public final ByteBuffer take(@Nullable Integer num) {
        ByteBuffer byteBuffer = this.f70246b;
        Intrinsics.checkNotNull(byteBuffer);
        byteBuffer.flip();
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        if (num != null) {
            this.f70247c.clear();
            this.f70247c.asIntBuffer().put(num.intValue());
            this.f70247c.clear();
            Intrinsics.checkNotNull(byteBufferSlice);
            ByteBuffer maskBuffer = this.f70247c;
            Intrinsics.checkNotNullExpressionValue(maskBuffer, "maskBuffer");
            UtilsKt.xor(byteBufferSlice, maskBuffer);
        }
        this.f70246b = null;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBufferSlice.asReadOnlyBuffer();
        Intrinsics.checkNotNullExpressionValue(byteBufferAsReadOnlyBuffer, "run(...)");
        return byteBufferAsReadOnlyBuffer;
    }
}
