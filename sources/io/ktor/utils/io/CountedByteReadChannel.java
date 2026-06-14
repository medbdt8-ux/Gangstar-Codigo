package io.ktor.utils.io;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CountedByteReadChannel implements ByteReadChannel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteReadChannel f70037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Buffer f70038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f70039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f70040e;

    /* JADX INFO: renamed from: io.ktor.utils.io.CountedByteReadChannel$awaitContent$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.CountedByteReadChannel", f = "CountedByteReadChannel.kt", i = {}, l = {48}, m = "awaitContent", n = {}, s = {})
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
            return CountedByteReadChannel.this.awaitContent(0, this);
        }
    }

    public CountedByteReadChannel(@NotNull ByteReadChannel delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f70037b = delegate;
        this.f70038c = new Buffer();
    }

    private final void a() {
        b();
        this.f70039d += this.f70038c.transferFrom(this.f70037b.getReadBuffer());
    }

    private final void b() {
        this.f70040e += this.f70039d - this.f70038c.getSize();
        this.f70039d = this.f70038c.getSize();
    }

    public static /* synthetic */ void getReadBuffer$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.ktor.utils.io.ByteReadChannel
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object awaitContent(int r9, @org.jetbrains.annotations.NotNull jc.c<? super java.lang.Boolean> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof io.ktor.utils.io.CountedByteReadChannel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.utils.io.CountedByteReadChannel$awaitContent$1 r0 = (io.ktor.utils.io.CountedByteReadChannel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.CountedByteReadChannel$awaitContent$1 r0 = new io.ktor.utils.io.CountedByteReadChannel$awaitContent$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r10)
            goto L51
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.io.Buffer r10 = r8.getReadBuffer()
            long r4 = r10.getSize()
            long r6 = (long) r9
            int r10 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r10 < 0) goto L46
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r9
        L46:
            io.ktor.utils.io.ByteReadChannel r10 = r8.f70037b
            r0.label = r3
            java.lang.Object r10 = r10.awaitContent(r9, r0)
            if (r10 != r1) goto L51
            return r1
        L51:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r9 = r10.booleanValue()
            if (r9 == 0) goto L61
            r8.a()
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r9
        L61:
            r9 = 0
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.CountedByteReadChannel.awaitContent(int, jc.c):java.lang.Object");
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.a, io.ktor.utils.io.ByteWriteChannel
    public void cancel(@Nullable Throwable th) {
        this.f70037b.cancel(th);
        this.f70038c.close();
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.a, io.ktor.utils.io.ByteWriteChannel
    @Nullable
    public Throwable getClosedCause() {
        return this.f70037b.getClosedCause();
    }

    @NotNull
    public final ByteReadChannel getDelegate() {
        return this.f70037b;
    }

    public final long getTotalBytesRead() {
        b();
        return this.f70040e;
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    public boolean isClosedForRead() {
        return this.f70038c.exhausted() && this.f70037b.isClosedForRead();
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    @NotNull
    public Buffer getReadBuffer() {
        a();
        return this.f70038c;
    }
}
