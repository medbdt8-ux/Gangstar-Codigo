package io.ktor.utils.io;

import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.intrinsics.CancellableKt;
import kotlinx.coroutines.s;
import kotlinx.coroutines.z;
import kotlinx.io.Buffer;
import kotlinx.io.CoreKt;
import kotlinx.io.Sink;
import kotlinx.io.SinksKt;
import kotlinx.io.Source;
import oc.l;
import oc.p;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteWriteChannelOperationsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f70029a = new a();

    public static final class a implements jc.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CoroutineContext f70030a = EmptyCoroutineContext.f77715a;

        a() {
        }

        @Override // jc.c
        public CoroutineContext getContext() {
            return this.f70030a;
        }

        @Override // jc.c
        public void resumeWith(Object obj) {
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelOperationsKt$close$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements l {
        AnonymousClass1(Object obj) {
            super(1, obj, ByteWriteChannel.class, "flushAndClose", "flushAndClose(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // oc.l
        public final Object invoke(jc.c<? super m> cVar) {
            return ((ByteWriteChannel) this.receiver).flushAndClose(cVar);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelOperationsKt$write$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ByteWriteChannelOperationsKt", f = "ByteWriteChannelOperations.kt", i = {0}, l = {224}, m = "write", n = {"written"}, s = {"I$0"})
    static final class C40771 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        C40771(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteWriteChannelOperationsKt.write(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelOperationsKt$writePacket$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ByteWriteChannelOperationsKt", f = "ByteWriteChannelOperations.kt", i = {0, 0}, l = {116}, m = "writePacket", n = {"$this$writePacket", "source"}, s = {"L$0", "L$1"})
    static final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteWriteChannelOperationsKt.writePacket((ByteWriteChannel) null, (Source) null, this);
        }
    }

    @Nullable
    public static final Object awaitFreeSpace(@NotNull ByteWriteChannel byteWriteChannel, @NotNull jc.c<? super m> cVar) {
        Object objFlush = byteWriteChannel.flush(cVar);
        return objFlush == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlush : m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m c(oc.a aVar, Throwable th) {
        aVar.invoke();
        return m.f77947a;
    }

    public static final void cancel(@NotNull g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Job.DefaultImpls.cancel$default(gVar.getJob(), (CancellationException) null, 1, (Object) null);
    }

    public static final void close(@NotNull ByteWriteChannel byteWriteChannel, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(byteWriteChannel, "<this>");
        if (th == null) {
            fireAndForget(new AnonymousClass1(byteWriteChannel));
        } else {
            byteWriteChannel.cancel(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m d(ByteChannel byteChannel, Throwable th) {
        if (th != null && !byteChannel.isClosedForWrite()) {
            byteChannel.cancel(th);
        }
        return m.f77947a;
    }

    public static final <R> void fireAndForget(@NotNull l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        CancellableKt.startCoroutineCancellable(lVar, f70029a);
    }

    @NotNull
    public static final CancellationException getCancellationException(@NotNull g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        return gVar.getJob().getCancellationException();
    }

    @NotNull
    public static final z invokeOnCompletion(@NotNull g gVar, @NotNull l block) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return gVar.getJob().invokeOnCompletion(block);
    }

    public static final boolean isCancelled(@NotNull g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        return gVar.getJob().isCancelled();
    }

    public static final boolean isCompleted(@NotNull g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        return gVar.getJob().isCompleted();
    }

    @Nullable
    public static final Object join(@NotNull g gVar, @NotNull jc.c<? super m> cVar) {
        Object objJoin = gVar.getJob().join(cVar);
        return objJoin == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objJoin : m.f77947a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object write(@org.jetbrains.annotations.NotNull io.ktor.utils.io.ByteWriteChannel r8, int r9, @org.jetbrains.annotations.NotNull oc.q r10, @org.jetbrains.annotations.NotNull jc.c<? super java.lang.Integer> r11) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteWriteChannelOperationsKt.write(io.ktor.utils.io.ByteWriteChannel, int, oc.q, jc.c):java.lang.Object");
    }

    public static /* synthetic */ Object write$default(ByteWriteChannel byteWriteChannel, int i10, q qVar, jc.c cVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 1;
        }
        return write(byteWriteChannel, i10, qVar, cVar);
    }

    @Nullable
    public static final Object writeBuffer(@NotNull ByteWriteChannel byteWriteChannel, @NotNull yc.d dVar, @NotNull jc.c<? super m> cVar) {
        Object objWritePacket = writePacket(byteWriteChannel, CoreKt.buffered(dVar), cVar);
        return objWritePacket == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWritePacket : m.f77947a;
    }

    @Nullable
    public static final Object writeByte(@NotNull ByteWriteChannel byteWriteChannel, byte b10, @NotNull jc.c<? super m> cVar) {
        byteWriteChannel.getWriteBuffer().writeByte(b10);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, cVar);
        return objFlushIfNeeded == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : m.f77947a;
    }

    @Nullable
    public static final Object writeByteArray(@NotNull ByteWriteChannel byteWriteChannel, @NotNull byte[] bArr, @NotNull jc.c<? super m> cVar) {
        Sink.write$default(byteWriteChannel.getWriteBuffer(), bArr, 0, 0, 6, null);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, cVar);
        return objFlushIfNeeded == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : m.f77947a;
    }

    @Nullable
    public static final Object writeDouble(@NotNull ByteWriteChannel byteWriteChannel, double d10, @NotNull jc.c<? super m> cVar) {
        SinksKt.writeDouble(byteWriteChannel.getWriteBuffer(), d10);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, cVar);
        return objFlushIfNeeded == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : m.f77947a;
    }

    @Nullable
    public static final Object writeFloat(@NotNull ByteWriteChannel byteWriteChannel, float f10, @NotNull jc.c<? super m> cVar) {
        SinksKt.writeFloat(byteWriteChannel.getWriteBuffer(), f10);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, cVar);
        return objFlushIfNeeded == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : m.f77947a;
    }

    @Nullable
    public static final Object writeFully(@NotNull ByteWriteChannel byteWriteChannel, @NotNull byte[] bArr, int i10, int i11, @NotNull jc.c<? super m> cVar) {
        byteWriteChannel.getWriteBuffer().write(bArr, i10, i11);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, cVar);
        return objFlushIfNeeded == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : m.f77947a;
    }

    public static /* synthetic */ Object writeFully$default(ByteWriteChannel byteWriteChannel, byte[] bArr, int i10, int i11, jc.c cVar, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return writeFully(byteWriteChannel, bArr, i10, i11, cVar);
    }

    @Nullable
    public static final Object writeInt(@NotNull ByteWriteChannel byteWriteChannel, int i10, @NotNull jc.c<? super m> cVar) {
        byteWriteChannel.getWriteBuffer().writeInt(i10);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, cVar);
        return objFlushIfNeeded == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : m.f77947a;
    }

    @Nullable
    public static final Object writeLong(@NotNull ByteWriteChannel byteWriteChannel, long j10, @NotNull jc.c<? super m> cVar) {
        byteWriteChannel.getWriteBuffer().writeLong(j10);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, cVar);
        return objFlushIfNeeded == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : m.f77947a;
    }

    @Nullable
    public static final Object writePacket(@NotNull ByteWriteChannel byteWriteChannel, @NotNull Buffer buffer, @NotNull jc.c<? super m> cVar) {
        byteWriteChannel.getWriteBuffer().transferFrom(buffer);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, cVar);
        return objFlushIfNeeded == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : m.f77947a;
    }

    @Nullable
    public static final Object writeShort(@NotNull ByteWriteChannel byteWriteChannel, short s10, @NotNull jc.c<? super m> cVar) {
        byteWriteChannel.getWriteBuffer().writeShort(s10);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, cVar);
        return objFlushIfNeeded == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : m.f77947a;
    }

    @Nullable
    public static final Object writeSource(@NotNull ByteWriteChannel byteWriteChannel, @NotNull Source source, @NotNull jc.c<? super m> cVar) {
        Object objWritePacket = writePacket(byteWriteChannel, source, cVar);
        return objWritePacket == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWritePacket : m.f77947a;
    }

    @Nullable
    public static final Object writeString(@NotNull ByteWriteChannel byteWriteChannel, @NotNull String str, @NotNull jc.c<? super m> cVar) {
        StringsKt.writeText$default(byteWriteChannel.getWriteBuffer(), str, 0, 0, (Charset) null, 14, (Object) null);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, cVar);
        return objFlushIfNeeded == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : m.f77947a;
    }

    @Nullable
    public static final Object writeStringUtf8(@NotNull ByteWriteChannel byteWriteChannel, @NotNull String str, @NotNull jc.c<? super m> cVar) {
        StringsKt.writeText$default(byteWriteChannel.getWriteBuffer(), str, 0, 0, (Charset) null, 14, (Object) null);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, cVar);
        return objFlushIfNeeded == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlushIfNeeded : m.f77947a;
    }

    @NotNull
    public static final j writer(@NotNull s sVar, @NotNull CoroutineContext coroutineContext, boolean z10, @NotNull p block) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(block, "block");
        return writer(sVar, coroutineContext, new ByteChannel(false, 1, null), block);
    }

    public static /* synthetic */ j writer$default(s sVar, CoroutineContext coroutineContext, boolean z10, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f77715a;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return writer(sVar, coroutineContext, z10, pVar);
    }

    public static final /* synthetic */ void invokeOnCompletion(g gVar, final oc.a block) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        gVar.getJob().invokeOnCompletion(new l() { // from class: io.ktor.utils.io.f
            @Override // oc.l
            public final Object invoke(Object obj) {
                return ByteWriteChannelOperationsKt.c(block, (Throwable) obj);
            }
        });
    }

    @NotNull
    public static final j writer(@NotNull s sVar, @NotNull CoroutineContext coroutineContext, @NotNull final ByteChannel channel, @NotNull p block) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(block, "block");
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(sVar, coroutineContext, null, new ByteWriteChannelOperationsKt$writer$job$1(block, channel, null), 2, null);
        jobLaunch$default.invokeOnCompletion(new l() { // from class: io.ktor.utils.io.e
            @Override // oc.l
            public final Object invoke(Object obj) {
                return ByteWriteChannelOperationsKt.d(channel, (Throwable) obj);
            }
        });
        return new j(channel, jobLaunch$default);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object writePacket(@org.jetbrains.annotations.NotNull io.ktor.utils.io.ByteWriteChannel r7, @org.jetbrains.annotations.NotNull kotlinx.io.Source r8, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r9) {
        /*
            boolean r0 = r9 instanceof io.ktor.utils.io.ByteWriteChannelOperationsKt.AnonymousClass2
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.utils.io.ByteWriteChannelOperationsKt$writePacket$2 r0 = (io.ktor.utils.io.ByteWriteChannelOperationsKt.AnonymousClass2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteWriteChannelOperationsKt$writePacket$2 r0 = new io.ktor.utils.io.ByteWriteChannelOperationsKt$writePacket$2
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.L$1
            kotlinx.io.Source r7 = (kotlinx.io.Source) r7
            java.lang.Object r8 = r0.L$0
            io.ktor.utils.io.ByteWriteChannel r8 = (io.ktor.utils.io.ByteWriteChannel) r8
            kotlin.ResultKt.throwOnFailure(r9)
            r6 = r8
            r8 = r7
            r7 = r6
            goto L3f
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            kotlin.ResultKt.throwOnFailure(r9)
        L3f:
            boolean r9 = r8.exhausted()
            if (r9 != 0) goto L5d
            kotlinx.io.Sink r9 = r7.getWriteBuffer()
            long r4 = io.ktor.utils.io.core.ByteReadPacketKt.getRemaining(r8)
            r9.write(r8, r4)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r3
            java.lang.Object r9 = io.ktor.utils.io.ByteWriteChannelKt.flushIfNeeded(r7, r0)
            if (r9 != r1) goto L3f
            return r1
        L5d:
            kotlin.m r7 = kotlin.m.f77947a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteWriteChannelOperationsKt.writePacket(io.ktor.utils.io.ByteWriteChannel, kotlinx.io.Source, jc.c):java.lang.Object");
    }

    public static /* synthetic */ j writer$default(s sVar, CoroutineContext coroutineContext, ByteChannel byteChannel, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f77715a;
        }
        return writer(sVar, coroutineContext, byteChannel, pVar);
    }
}
