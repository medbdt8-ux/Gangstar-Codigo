package io.ktor.network.sockets;

import io.ktor.network.selector.SelectInterest;
import io.ktor.network.sockets.o;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CIOReaderKt {

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1", f = "CIOReader.kt", i = {0, 1, 2, 3, 4, 4, 5, 5, 6, 6, 7, 7}, l = {96, 105, 108, 109, 96, 105, 108, 109}, m = "invokeSuspend", n = {"timeout", "timeout", "timeout", "timeout", "timeout", "$this$withTimeout$iv", "timeout", "$this$withTimeout$iv", "timeout", "$this$withTimeout$iv", "timeout", "$this$withTimeout$iv"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements oc.p {
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ ReadableByteChannel $nioChannel;
        final /* synthetic */ io.ktor.network.selector.b $selectable;
        final /* synthetic */ io.ktor.network.selector.d $selector;
        final /* synthetic */ o.e $socketOptions;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(io.ktor.network.selector.b bVar, o.e eVar, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, io.ktor.network.selector.d dVar, jc.c cVar) {
            super(2, cVar);
            this.$selectable = bVar;
            this.$socketOptions = eVar;
            this.$channel = byteChannel;
            this.$nioChannel = readableByteChannel;
            this.$selector = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$selectable, this.$socketOptions, this.$channel, this.$nioChannel, this.$selector, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // oc.p
        public final Object invoke(io.ktor.utils.io.k kVar, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(kVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        /* JADX WARN: Removed duplicated region for block: B:60:0x018d A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x01a1 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x01aa  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0160 -> B:43:0x012a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0164 -> B:43:0x012a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01a8 -> B:58:0x017a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01aa -> B:43:0x012a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x01d4 -> B:87:0x0225). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01d8 -> B:87:0x0225). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x021a -> B:85:0x021d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 668
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOReaderKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOReaderKt$attachForReadingImpl$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingImpl$1", f = "CIOReader.kt", i = {0, 0, 1, 1, 2, 2, 2, 3, 3, 3, 4}, l = {42, 44, 42, 44, 55}, m = "invokeSuspend", n = {"timeout", "rc", "timeout", "rc", "timeout", "rc", "$this$withTimeout$iv", "timeout", "rc", "$this$withTimeout$iv", "timeout"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0"})
    static final class C40441 extends SuspendLambda implements oc.p {
        final /* synthetic */ ByteBuffer $buffer;
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ ReadableByteChannel $nioChannel;
        final /* synthetic */ ObjectPool $pool;
        final /* synthetic */ io.ktor.network.selector.b $selectable;
        final /* synthetic */ io.ktor.network.selector.d $selector;
        final /* synthetic */ o.e $socketOptions;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C40441(o.e eVar, ByteChannel byteChannel, io.ktor.network.selector.b bVar, ByteBuffer byteBuffer, ObjectPool objectPool, ReadableByteChannel readableByteChannel, io.ktor.network.selector.d dVar, jc.c cVar) {
            super(2, cVar);
            this.$socketOptions = eVar;
            this.$channel = byteChannel;
            this.$selectable = bVar;
            this.$buffer = byteBuffer;
            this.$pool = objectPool;
            this.$nioChannel = readableByteChannel;
            this.$selector = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            C40441 c40441 = new C40441(this.$socketOptions, this.$channel, this.$selectable, this.$buffer, this.$pool, this.$nioChannel, this.$selector, cVar);
            c40441.L$0 = obj;
            return c40441;
        }

        @Override // oc.p
        public final Object invoke(io.ktor.utils.io.k kVar, jc.c<? super kotlin.m> cVar) {
            return ((C40441) create(kVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x015e A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #1 {all -> 0x0023, blocks: (B:10:0x001e, B:85:0x022c, B:38:0x00ee, B:40:0x00ff, B:42:0x0107, B:46:0x012d, B:50:0x0158, B:69:0x01ca, B:71:0x01cf, B:73:0x01d6, B:82:0x0202, B:53:0x015e, B:68:0x01c7, B:86:0x0234, B:87:0x0237, B:25:0x0097, B:28:0x00b8, B:31:0x00c5, B:33:0x00c9, B:36:0x00d5, B:55:0x0164, B:57:0x016c, B:61:0x0194, B:65:0x01c1, B:67:0x01c5, B:17:0x004e, B:22:0x0076), top: B:97:0x000e, inners: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x016c A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:55:0x0164, B:57:0x016c, B:61:0x0194, B:65:0x01c1, B:67:0x01c5, B:17:0x004e, B:22:0x0076), top: B:97:0x000e, outer: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:67:0x01c5 A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #0 {all -> 0x0053, blocks: (B:55:0x0164, B:57:0x016c, B:61:0x0194, B:65:0x01c1, B:67:0x01c5, B:17:0x004e, B:22:0x0076), top: B:97:0x000e, outer: #1 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x015a -> B:40:0x00ff). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01c3 -> B:55:0x0164). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0229 -> B:85:0x022c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 607
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOReaderKt.C40441.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @NotNull
    public static final io.ktor.utils.io.j attachForReadingDirectImpl(@NotNull kotlinx.coroutines.s sVar, @NotNull ByteChannel channel, @NotNull ReadableByteChannel nioChannel, @NotNull io.ktor.network.selector.b selectable, @NotNull io.ktor.network.selector.d selector, @Nullable o.e eVar) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(nioChannel, "nioChannel");
        Intrinsics.checkNotNullParameter(selectable, "selectable");
        Intrinsics.checkNotNullParameter(selector, "selector");
        return ByteWriteChannelOperationsKt.writer(sVar, Dispatchers.getIO().plus(new CoroutineName("cio-from-nio-reader")), channel, new AnonymousClass1(selectable, eVar, channel, nioChannel, selector, null));
    }

    public static /* synthetic */ io.ktor.utils.io.j attachForReadingDirectImpl$default(kotlinx.coroutines.s sVar, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, io.ktor.network.selector.b bVar, io.ktor.network.selector.d dVar, o.e eVar, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            eVar = null;
        }
        return attachForReadingDirectImpl(sVar, byteChannel, readableByteChannel, bVar, dVar, eVar);
    }

    @NotNull
    public static final io.ktor.utils.io.j attachForReadingImpl(@NotNull kotlinx.coroutines.s sVar, @NotNull ByteChannel channel, @NotNull ReadableByteChannel nioChannel, @NotNull io.ktor.network.selector.b selectable, @NotNull io.ktor.network.selector.d selector, @NotNull ObjectPool pool, @Nullable o.e eVar) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(nioChannel, "nioChannel");
        Intrinsics.checkNotNullParameter(selectable, "selectable");
        Intrinsics.checkNotNullParameter(selector, "selector");
        Intrinsics.checkNotNullParameter(pool, "pool");
        return ByteWriteChannelOperationsKt.writer(sVar, Dispatchers.getIO().plus(new CoroutineName("cio-from-nio-reader")), channel, new C40441(eVar, channel, selectable, (ByteBuffer) pool.borrow(), pool, nioChannel, selector, null));
    }

    public static /* synthetic */ io.ktor.utils.io.j attachForReadingImpl$default(kotlinx.coroutines.s sVar, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, io.ktor.network.selector.b bVar, io.ktor.network.selector.d dVar, ObjectPool objectPool, o.e eVar, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            eVar = null;
        }
        return attachForReadingImpl(sVar, byteChannel, readableByteChannel, bVar, dVar, objectPool, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(io.ktor.utils.io.ByteWriteChannel r7, final java.nio.channels.ReadableByteChannel r8, jc.c r9) {
        /*
            boolean r0 = r9 instanceof io.ktor.network.sockets.CIOReaderKt$readFrom$1
            if (r0 == 0) goto L14
            r0 = r9
            io.ktor.network.sockets.CIOReaderKt$readFrom$1 r0 = (io.ktor.network.sockets.CIOReaderKt$readFrom$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            io.ktor.network.sockets.CIOReaderKt$readFrom$1 r0 = new io.ktor.network.sockets.CIOReaderKt$readFrom$1
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r7 = r4.L$0
            kotlin.jvm.internal.Ref$IntRef r7 = (kotlin.jvm.internal.Ref$IntRef) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L54
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.jvm.internal.Ref$IntRef r9 = new kotlin.jvm.internal.Ref$IntRef
            r9.<init>()
            io.ktor.network.sockets.e r3 = new io.ktor.network.sockets.e
            r3.<init>()
            r4.L$0 = r9
            r4.label = r2
            r2 = 0
            r5 = 1
            r6 = 0
            r1 = r7
            java.lang.Object r7 = io.ktor.utils.io.ByteWriteChannelOperations_jvmKt.write$default(r1, r2, r3, r4, r5, r6)
            if (r7 != r0) goto L53
            return r0
        L53:
            r7 = r9
        L54:
            int r7 = r7.element
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOReaderKt.b(io.ktor.utils.io.ByteWriteChannel, java.nio.channels.ReadableByteChannel, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m c(Ref$IntRef ref$IntRef, ReadableByteChannel readableByteChannel, ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        ref$IntRef.element = readableByteChannel.read(buffer);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(io.ktor.network.selector.b bVar, io.ktor.network.selector.d dVar, jc.c cVar) {
        SelectInterest selectInterest = SelectInterest.f69692f;
        bVar.interestOp(selectInterest, true);
        Object objSelect = dVar.select(bVar, selectInterest, cVar);
        return objSelect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSelect : kotlin.m.f77947a;
    }
}
