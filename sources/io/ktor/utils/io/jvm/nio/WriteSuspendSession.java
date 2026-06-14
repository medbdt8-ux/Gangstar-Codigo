package io.ktor.utils.io.jvm.nio;

import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.core.OutputArraysJVMKt;
import java.nio.ByteBuffer;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Sink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class WriteSuspendSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteWriteChannel f70084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteBuffer f70085b;

    /* JADX INFO: renamed from: io.ktor.utils.io.jvm.nio.WriteSuspendSession$written$1, reason: invalid class name */
    @c(c = "io.ktor.utils.io.jvm.nio.WriteSuspendSession", f = "WriteSuspendSession.kt", i = {}, l = {30, 32}, m = "written", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WriteSuspendSession.this.written(0, this);
        }
    }

    public WriteSuspendSession(@NotNull ByteWriteChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.f70084a = channel;
        this.f70085b = ByteBuffer.allocate(8192);
    }

    @NotNull
    public final ByteWriteChannel getChannel() {
        return this.f70084a;
    }

    @Nullable
    public final ByteBuffer request(int i10) {
        return this.f70085b;
    }

    public final void tryAwait(int i10) {
        Sink writeBuffer = this.f70084a.getWriteBuffer();
        ByteBuffer byteBuffer = this.f70085b;
        Intrinsics.checkNotNullExpressionValue(byteBuffer, "byteBuffer");
        OutputArraysJVMKt.writeByteBuffer(writeBuffer, byteBuffer);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object written(int r6, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r7) {
        /*
            r5 = this;
            boolean r6 = r7 instanceof io.ktor.utils.io.jvm.nio.WriteSuspendSession.AnonymousClass1
            if (r6 == 0) goto L13
            r6 = r7
            io.ktor.utils.io.jvm.nio.WriteSuspendSession$written$1 r6 = (io.ktor.utils.io.jvm.nio.WriteSuspendSession.AnonymousClass1) r6
            int r0 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r6.label = r0
            goto L18
        L13:
            io.ktor.utils.io.jvm.nio.WriteSuspendSession$written$1 r6 = new io.ktor.utils.io.jvm.nio.WriteSuspendSession$written$1
            r6.<init>(r7)
        L18:
            java.lang.Object r7 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L38
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L62
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            java.nio.ByteBuffer r7 = r5.f70085b
            r7.flip()
            io.ktor.utils.io.ByteWriteChannel r7 = r5.f70084a
            java.nio.ByteBuffer r1 = r5.f70085b
            java.lang.String r4 = "byteBuffer"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            r6.label = r3
            java.lang.Object r7 = io.ktor.utils.io.ByteWriteChannelOperations_jvmKt.writeFully(r7, r1, r6)
            if (r7 != r0) goto L52
            return r0
        L52:
            java.nio.ByteBuffer r7 = r5.f70085b
            r7.clear()
            io.ktor.utils.io.ByteWriteChannel r7 = r5.f70084a
            r6.label = r2
            java.lang.Object r6 = r7.flush(r6)
            if (r6 != r0) goto L62
            return r0
        L62:
            kotlin.m r6 = kotlin.m.f77947a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.jvm.nio.WriteSuspendSession.written(int, jc.c):java.lang.Object");
    }
}
