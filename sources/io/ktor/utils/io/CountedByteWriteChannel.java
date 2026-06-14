package io.ktor.utils.io;

import io.ktor.utils.io.core.BytePacketBuilderKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.io.Sink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CountedByteWriteChannel implements ByteWriteChannel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteWriteChannel f70041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f70042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f70043d;

    /* JADX INFO: renamed from: io.ktor.utils.io.CountedByteWriteChannel$flush$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.CountedByteWriteChannel", f = "CountedByteWriteChannel.kt", i = {}, l = {32}, m = "flush", n = {}, s = {})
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
            return CountedByteWriteChannel.this.flush(this);
        }
    }

    public CountedByteWriteChannel(@NotNull ByteWriteChannel delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f70041b = delegate;
        this.f70042c = BytePacketBuilderKt.getSize(delegate.getWriteBuffer());
    }

    public static /* synthetic */ void getTotalBytesWritten$annotations() {
    }

    public static /* synthetic */ void getWriteBuffer$annotations() {
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public void cancel(@Nullable Throwable th) {
        this.f70041b.cancel(th);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.ktor.utils.io.ByteWriteChannel
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object flush(@org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof io.ktor.utils.io.CountedByteWriteChannel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            io.ktor.utils.io.CountedByteWriteChannel$flush$1 r0 = (io.ktor.utils.io.CountedByteWriteChannel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.CountedByteWriteChannel$flush$1 r0 = new io.ktor.utils.io.CountedByteWriteChannel$flush$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4c
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            int r5 = r4.f70043d
            kotlinx.io.Sink r2 = r4.getWriteBuffer()
            int r2 = io.ktor.utils.io.core.BytePacketBuilderKt.getSize(r2)
            int r5 = r5 + r2
            r4.f70043d = r5
            io.ktor.utils.io.ByteWriteChannel r5 = r4.f70041b
            r0.label = r3
            java.lang.Object r5 = r5.flush(r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            kotlinx.io.Sink r5 = r4.getWriteBuffer()
            int r5 = io.ktor.utils.io.core.BytePacketBuilderKt.getSize(r5)
            r4.f70042c = r5
            kotlin.m r5 = kotlin.m.f77947a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.CountedByteWriteChannel.flush(jc.c):java.lang.Object");
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    @Nullable
    public Object flushAndClose(@NotNull jc.c<? super m> cVar) {
        Object objFlushAndClose = this.f70041b.flushAndClose(cVar);
        return objFlushAndClose == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlushAndClose : m.f77947a;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    @Nullable
    public Throwable getClosedCause() {
        return this.f70041b.getClosedCause();
    }

    public final long getTotalBytesWritten() {
        return (this.f70043d + BytePacketBuilderKt.getSize(getWriteBuffer())) - this.f70042c;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    @NotNull
    public Sink getWriteBuffer() {
        return this.f70041b.getWriteBuffer();
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public boolean isClosedForWrite() {
        return this.f70041b.isClosedForWrite();
    }
}
