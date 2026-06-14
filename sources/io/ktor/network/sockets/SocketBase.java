package io.ktor.network.sockets;

import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteChannelUtilsKt;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ReaderJob;
import java.io.IOException;
import java.nio.channels.SelectableChannel;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class SocketBase extends io.ktor.network.selector.c implements ReadWriteSocket, kotlinx.coroutines.s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f69722g = AtomicIntegerFieldUpdater.newUpdater(SocketBase.class, "closeFlag");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f69723h = AtomicIntegerFieldUpdater.newUpdater(SocketBase.class, "actualCloseFlag");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f69724i = AtomicReferenceFieldUpdater.newUpdater(SocketBase.class, Object.class, "readerJob");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f69725j = AtomicReferenceFieldUpdater.newUpdater(SocketBase.class, Object.class, "writerJob");

    @NotNull
    private volatile /* synthetic */ int actualCloseFlag;

    @NotNull
    private volatile /* synthetic */ int closeFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final oc.l f69726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CompletableJob f69727f;

    @NotNull
    volatile /* synthetic */ Object readerJob;

    @NotNull
    volatile /* synthetic */ Object writerJob;

    /* JADX INFO: renamed from: io.ktor.network.sockets.SocketBase$close$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.network.sockets.SocketBase$close$1", f = "SocketBase.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements oc.p {
        int label;

        AnonymousClass1(jc.c cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return SocketBase.this.new AnonymousClass1(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ReaderJob readerJob = (ReaderJob) SocketBase.this.readerJob;
                if (readerJob != null) {
                    this.label = 1;
                    if (readerJob.flushAndClose(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            io.ktor.utils.io.j jVar = (io.ktor.utils.io.j) SocketBase.this.writerJob;
            if (jVar != null) {
                ByteWriteChannelOperationsKt.cancel(jVar);
            }
            SocketBase.this.d();
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public SocketBase(@NotNull CoroutineContext parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.closeFlag = 0;
        this.actualCloseFlag = 0;
        this.readerJob = null;
        this.writerJob = null;
        this.f69726e = new oc.l() { // from class: io.ktor.network.sockets.m
            @Override // oc.l
            public final Object invoke(Object obj) {
                return SocketBase.b(this.f69757a, (Throwable) obj);
            }
        };
        this.f69727f = JobKt.Job((Job) parent.get(Job.Q8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m b(SocketBase socketBase, Throwable th) {
        socketBase.d();
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            r4 = this;
            int r0 = r4.closeFlag
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r4.readerJob
            io.ktor.utils.io.g r0 = (io.ktor.utils.io.g) r0
            if (r0 == 0) goto L10
            boolean r0 = io.ktor.utils.io.ByteWriteChannelOperationsKt.isCompleted(r0)
            if (r0 == 0) goto L7b
        L10:
            java.lang.Object r0 = r4.writerJob
            io.ktor.utils.io.g r0 = (io.ktor.utils.io.g) r0
            if (r0 == 0) goto L1c
            boolean r0 = io.ktor.utils.io.ByteWriteChannelOperationsKt.isCompleted(r0)
            if (r0 == 0) goto L7b
        L1c:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = io.ktor.network.sockets.SocketBase.f69723h
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r4, r1, r2)
            if (r0 != 0) goto L27
            return
        L27:
            java.lang.Object r0 = r4.readerJob
            io.ktor.utils.io.g r0 = (io.ktor.utils.io.g) r0
            r1 = 0
            if (r0 == 0) goto L43
            boolean r2 = io.ktor.utils.io.ByteWriteChannelOperationsKt.isCancelled(r0)
            if (r2 == 0) goto L35
            goto L36
        L35:
            r0 = r1
        L36:
            if (r0 == 0) goto L43
            java.util.concurrent.CancellationException r0 = io.ktor.utils.io.ByteWriteChannelOperationsKt.getCancellationException(r0)
            if (r0 == 0) goto L43
            java.lang.Throwable r0 = r0.getCause()
            goto L44
        L43:
            r0 = r1
        L44:
            java.lang.Object r2 = r4.writerJob
            io.ktor.utils.io.g r2 = (io.ktor.utils.io.g) r2
            if (r2 == 0) goto L5e
            boolean r3 = io.ktor.utils.io.ByteWriteChannelOperationsKt.isCancelled(r2)
            if (r3 == 0) goto L51
            goto L52
        L51:
            r2 = r1
        L52:
            if (r2 == 0) goto L5e
            java.util.concurrent.CancellationException r2 = io.ktor.utils.io.ByteWriteChannelOperationsKt.getCancellationException(r2)
            if (r2 == 0) goto L5e
            java.lang.Throwable r1 = r2.getCause()
        L5e:
            java.lang.Throwable r2 = r4.actualClose$ktor_network()
            java.lang.Throwable r0 = r4.e(r0, r1)
            java.lang.Throwable r0 = r4.e(r0, r2)
            if (r0 != 0) goto L74
            kotlinx.coroutines.CompletableJob r0 = r4.getSocketContext()
            r0.complete()
            goto L7b
        L74:
            kotlinx.coroutines.CompletableJob r1 = r4.getSocketContext()
            r1.completeExceptionally(r0)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.SocketBase.d():void");
    }

    private final Throwable e(Throwable th, Throwable th2) {
        if (th == null) {
            return th2;
        }
        if (th2 == null || th == th2) {
            return th;
        }
        kotlin.c.addSuppressed(th, th2);
        return th;
    }

    @Nullable
    public abstract Throwable actualClose$ktor_network();

    @Override // io.ktor.network.sockets.ReadWriteSocket, io.ktor.network.sockets.c
    @NotNull
    public final io.ktor.utils.io.j attachForReading(@NotNull ByteChannel channel) throws IOException {
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (this.closeFlag != 0) {
            IOException iOException = new IOException("Socket closed");
            ByteWriteChannelOperationsKt.close(channel, iOException);
            throw iOException;
        }
        io.ktor.utils.io.j jVarAttachForReadingImpl = attachForReadingImpl(channel);
        if (!androidx.concurrent.futures.a.a(f69725j, this, null, jVarAttachForReadingImpl)) {
            IllegalStateException illegalStateException = new IllegalStateException("reading channel has already been set");
            ByteWriteChannelOperationsKt.cancel(jVarAttachForReadingImpl);
            throw illegalStateException;
        }
        if (this.closeFlag == 0) {
            ByteChannelUtilsKt.attachJob(channel, jVarAttachForReadingImpl);
            ByteWriteChannelOperationsKt.invokeOnCompletion(jVarAttachForReadingImpl, this.f69726e);
            return jVarAttachForReadingImpl;
        }
        IOException iOException2 = new IOException("Socket closed");
        ByteWriteChannelOperationsKt.cancel(jVarAttachForReadingImpl);
        ByteWriteChannelOperationsKt.close(channel, iOException2);
        throw iOException2;
    }

    @NotNull
    public abstract io.ktor.utils.io.j attachForReadingImpl(@NotNull ByteChannel byteChannel);

    @Override // io.ktor.network.sockets.ReadWriteSocket, io.ktor.network.sockets.d
    @NotNull
    public final ReaderJob attachForWriting(@NotNull ByteChannel channel) throws IOException {
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (this.closeFlag != 0) {
            IOException iOException = new IOException("Socket closed");
            ByteWriteChannelOperationsKt.close(channel, iOException);
            throw iOException;
        }
        ReaderJob readerJobAttachForWritingImpl = attachForWritingImpl(channel);
        if (!androidx.concurrent.futures.a.a(f69724i, this, null, readerJobAttachForWritingImpl)) {
            IllegalStateException illegalStateException = new IllegalStateException("writing channel has already been set");
            ByteWriteChannelOperationsKt.cancel(readerJobAttachForWritingImpl);
            throw illegalStateException;
        }
        if (this.closeFlag == 0) {
            ByteChannelUtilsKt.attachJob(channel, readerJobAttachForWritingImpl);
            ByteWriteChannelOperationsKt.invokeOnCompletion(readerJobAttachForWritingImpl, this.f69726e);
            return readerJobAttachForWritingImpl;
        }
        IOException iOException2 = new IOException("Socket closed");
        ByteWriteChannelOperationsKt.cancel(readerJobAttachForWritingImpl);
        ByteWriteChannelOperationsKt.close(channel, iOException2);
        throw iOException2;
    }

    @NotNull
    public abstract ReaderJob attachForWritingImpl(@NotNull ByteChannel byteChannel);

    @Override // io.ktor.network.selector.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (f69722g.compareAndSet(this, 0, 1)) {
            BuildersKt__Builders_commonKt.launch$default(this, new CoroutineName("socket-close"), null, new AnonymousClass1(null), 2, null);
        }
    }

    @Override // io.ktor.network.selector.c, io.ktor.network.selector.b, kotlinx.coroutines.z
    public void dispose() {
        close();
    }

    @Override // io.ktor.network.selector.c, io.ktor.network.selector.b
    @NotNull
    public abstract /* synthetic */ SelectableChannel getChannel();

    @Override // kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return getSocketContext();
    }

    @Override // io.ktor.network.sockets.ReadWriteSocket, io.ktor.network.sockets.ASocket
    @NotNull
    public CompletableJob getSocketContext() {
        return this.f69727f;
    }
}
