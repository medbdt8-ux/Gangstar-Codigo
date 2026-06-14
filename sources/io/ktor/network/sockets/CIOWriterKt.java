package io.ktor.network.sockets;

import io.ktor.network.sockets.o;
import io.ktor.network.util.Timeout;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ReaderJob;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CIOWriterKt {

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1", f = "CIOWriter.kt", i = {0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3}, l = {33, 75, 79, 50}, m = "invokeSuspend", n = {"timeout", "timeout", "rc", "$this$read_u24default$iv", "consumer$iv", "min$iv", "timeout", "rc", "$this$read_u24default$iv", "consumer$iv", "timeout"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements oc.p {
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ WritableByteChannel $nioChannel;
        final /* synthetic */ io.ktor.network.selector.b $selectable;
        final /* synthetic */ io.ktor.network.selector.d $selector;
        final /* synthetic */ o.e $socketOptions;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(io.ktor.network.selector.b bVar, o.e eVar, ByteChannel byteChannel, io.ktor.network.selector.d dVar, WritableByteChannel writableByteChannel, jc.c cVar) {
            super(2, cVar);
            this.$selectable = bVar;
            this.$socketOptions = eVar;
            this.$channel = byteChannel;
            this.$selector = dVar;
            this.$nioChannel = writableByteChannel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m b(Timeout timeout, Ref$IntRef ref$IntRef, WritableByteChannel writableByteChannel, ByteBuffer byteBuffer) {
            while (byteBuffer.hasRemaining()) {
                if (timeout == null) {
                    do {
                        ref$IntRef.element = writableByteChannel.write(byteBuffer);
                        if (byteBuffer.hasRemaining()) {
                        }
                    } while (ref$IntRef.element > 0);
                } else {
                    timeout.start();
                    do {
                        try {
                            ref$IntRef.element = writableByteChannel.write(byteBuffer);
                            if (!byteBuffer.hasRemaining()) {
                                break;
                            }
                        } catch (Throwable th) {
                            timeout.stop();
                            throw th;
                        }
                    } while (ref$IntRef.element > 0);
                    kotlin.m mVar = kotlin.m.f77947a;
                    timeout.stop();
                }
            }
            return kotlin.m.f77947a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$selectable, this.$socketOptions, this.$channel, this.$selector, this.$nioChannel, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // oc.p
        public final Object invoke(io.ktor.utils.io.i iVar, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(iVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x00b4 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:10:0x001c, B:34:0x00ac, B:36:0x00b4, B:38:0x00bc, B:41:0x00cf, B:45:0x00f3, B:47:0x00fb, B:48:0x0104, B:50:0x0108, B:53:0x0124, B:54:0x014b, B:56:0x014e, B:17:0x003c, B:19:0x0049, B:22:0x0065, B:26:0x0083, B:28:0x0087, B:31:0x0093), top: B:74:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00fb A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:10:0x001c, B:34:0x00ac, B:36:0x00b4, B:38:0x00bc, B:41:0x00cf, B:45:0x00f3, B:47:0x00fb, B:48:0x0104, B:50:0x0108, B:53:0x0124, B:54:0x014b, B:56:0x014e, B:17:0x003c, B:19:0x0049, B:22:0x0065, B:26:0x0083, B:28:0x0087, B:31:0x0093), top: B:74:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0108 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:10:0x001c, B:34:0x00ac, B:36:0x00b4, B:38:0x00bc, B:41:0x00cf, B:45:0x00f3, B:47:0x00fb, B:48:0x0104, B:50:0x0108, B:53:0x0124, B:54:0x014b, B:56:0x014e, B:17:0x003c, B:19:0x0049, B:22:0x0065, B:26:0x0083, B:28:0x0087, B:31:0x0093), top: B:74:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0124 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:10:0x001c, B:34:0x00ac, B:36:0x00b4, B:38:0x00bc, B:41:0x00cf, B:45:0x00f3, B:47:0x00fb, B:48:0x0104, B:50:0x0108, B:53:0x0124, B:54:0x014b, B:56:0x014e, B:17:0x003c, B:19:0x0049, B:22:0x0065, B:26:0x0083, B:28:0x0087, B:31:0x0093), top: B:74:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:56:0x014e A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #0 {all -> 0x0021, blocks: (B:10:0x001c, B:34:0x00ac, B:36:0x00b4, B:38:0x00bc, B:41:0x00cf, B:45:0x00f3, B:47:0x00fb, B:48:0x0104, B:50:0x0108, B:53:0x0124, B:54:0x014b, B:56:0x014e, B:17:0x003c, B:19:0x0049, B:22:0x0065, B:26:0x0083, B:28:0x0087, B:31:0x0093), top: B:74:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:76:0x015e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0106 -> B:34:0x00ac). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0121 -> B:34:0x00ac). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 417
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOWriterKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @NotNull
    public static final ReaderJob attachForWritingDirectImpl(@NotNull kotlinx.coroutines.s sVar, @NotNull ByteChannel channel, @NotNull WritableByteChannel nioChannel, @NotNull io.ktor.network.selector.b selectable, @NotNull io.ktor.network.selector.d selector, @Nullable o.e eVar) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(nioChannel, "nioChannel");
        Intrinsics.checkNotNullParameter(selectable, "selectable");
        Intrinsics.checkNotNullParameter(selector, "selector");
        return ByteReadChannelOperationsKt.reader(sVar, Dispatchers.getIO().plus(new CoroutineName("cio-to-nio-writer")), channel, new AnonymousClass1(selectable, eVar, channel, selector, nioChannel, null));
    }

    public static /* synthetic */ ReaderJob attachForWritingDirectImpl$default(kotlinx.coroutines.s sVar, ByteChannel byteChannel, WritableByteChannel writableByteChannel, io.ktor.network.selector.b bVar, io.ktor.network.selector.d dVar, o.e eVar, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            eVar = null;
        }
        return attachForWritingDirectImpl(sVar, byteChannel, writableByteChannel, bVar, dVar, eVar);
    }
}
