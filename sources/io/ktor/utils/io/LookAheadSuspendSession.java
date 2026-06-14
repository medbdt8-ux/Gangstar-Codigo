package io.ktor.utils.io;

import io.ktor.utils.io.core.ByteReadPacketKt;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class LookAheadSuspendSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteReadChannel f70052a;

    /* JADX INFO: renamed from: io.ktor.utils.io.LookAheadSuspendSession$awaitAtLeast$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.LookAheadSuspendSession", f = "LookAheadSession.kt", i = {0}, l = {42}, m = "awaitAtLeast", n = {"min"}, s = {"I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return LookAheadSuspendSession.this.awaitAtLeast(0, this);
        }
    }

    public LookAheadSuspendSession(@NotNull ByteReadChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.f70052a = channel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteBuffer b(Source it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ByteBuffer.wrap(SourcesKt.readByteArray(it));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object awaitAtLeast(int r9, @org.jetbrains.annotations.NotNull jc.c<? super java.lang.Boolean> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof io.ktor.utils.io.LookAheadSuspendSession.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.utils.io.LookAheadSuspendSession$awaitAtLeast$1 r0 = (io.ktor.utils.io.LookAheadSuspendSession.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.LookAheadSuspendSession$awaitAtLeast$1 r0 = new io.ktor.utils.io.LookAheadSuspendSession$awaitAtLeast$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            int r9 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L57
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            kotlin.ResultKt.throwOnFailure(r10)
            io.ktor.utils.io.ByteReadChannel r10 = r8.f70052a
            kotlinx.io.Source r10 = r10.getReadBuffer()
            long r4 = io.ktor.utils.io.core.ByteReadPacketKt.getRemaining(r10)
            long r6 = (long) r9
            int r10 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r10 < 0) goto L4a
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r9
        L4a:
            io.ktor.utils.io.ByteReadChannel r10 = r8.f70052a
            r0.I$0 = r9
            r0.label = r3
            java.lang.Object r10 = r10.awaitContent(r9, r0)
            if (r10 != r1) goto L57
            return r1
        L57:
            io.ktor.utils.io.ByteReadChannel r10 = r8.f70052a
            kotlinx.io.Source r10 = r10.getReadBuffer()
            long r0 = io.ktor.utils.io.core.ByteReadPacketKt.getRemaining(r10)
            long r9 = (long) r9
            int r9 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r9 < 0) goto L67
            goto L68
        L67:
            r3 = 0
        L68:
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.LookAheadSuspendSession.awaitAtLeast(int, jc.c):java.lang.Object");
    }

    public final void consumed(int i10) throws EOFException {
        ByteReadPacketKt.discard(this.f70052a.getReadBuffer(), i10);
    }

    @Nullable
    public final ByteBuffer request(int i10, int i11) {
        if (ByteReadPacketKt.getRemaining(this.f70052a.getReadBuffer()) < i11 + i10) {
            return null;
        }
        ByteBuffer byteBuffer = (ByteBuffer) ByteReadPacketKt.preview(this.f70052a.getReadBuffer(), new l() { // from class: io.ktor.utils.io.h
            @Override // oc.l
            public final Object invoke(Object obj) {
                return LookAheadSuspendSession.b((Source) obj);
            }
        });
        if (i10 > 0) {
            byteBuffer.position(byteBuffer.position() + i10);
        }
        return byteBuffer;
    }
}
