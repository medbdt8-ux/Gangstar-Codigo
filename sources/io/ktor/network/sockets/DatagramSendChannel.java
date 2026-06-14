package io.ktor.network.sockets;

import io.ktor.network.util.PoolsKt;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.NotImplementedError;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.unsafe.UnsafeBufferOperations;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DatagramSendChannel implements SendChannel {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f69707e = AtomicReferenceFieldUpdater.newUpdater(DatagramSendChannel.class, Object.class, "onCloseHandler");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f69708f = AtomicIntegerFieldUpdater.newUpdater(DatagramSendChannel.class, "closed");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DatagramChannel f69709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DatagramSocketImpl f69710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Mutex f69711c;

    @NotNull
    private volatile /* synthetic */ int closed;

    @NotNull
    private volatile /* synthetic */ Object closedCause;

    @NotNull
    private volatile /* synthetic */ Object onCloseHandler;

    /* JADX INFO: renamed from: io.ktor.network.sockets.DatagramSendChannel$send$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.network.sockets.DatagramSendChannel", f = "DatagramSendChannel.kt", i = {0, 0, 1}, l = {201, 95}, m = "send", n = {"element", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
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
            return DatagramSendChannel.this.send((h) null, (jc.c<? super kotlin.m>) this);
        }
    }

    public DatagramSendChannel(@NotNull DatagramChannel channel, @NotNull DatagramSocketImpl socket) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(socket, "socket");
        this.f69709a = channel;
        this.f69710b = socket;
        this.onCloseHandler = null;
        this.closed = 0;
        this.closedCause = null;
        this.f69711c = MutexKt.Mutex$default(false, 1, null);
    }

    private final void a() {
        do {
            oc.l lVar = (oc.l) this.onCloseHandler;
            if (lVar == DatagramSendChannelKt.f69713b) {
                return;
            }
            if (lVar != null) {
                if (!androidx.concurrent.futures.a.a(f69707e, this, lVar, DatagramSendChannelKt.f69713b)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                lVar.invoke(this.closedCause);
                return;
            }
        } while (!androidx.concurrent.futures.a.a(f69707e, this, null, DatagramSendChannelKt.f69712a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0058 -> B:18:0x005b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.nio.ByteBuffer r7, io.ktor.network.sockets.l r8, jc.c r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof io.ktor.network.sockets.DatagramSendChannel$sendSuspend$1
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.network.sockets.DatagramSendChannel$sendSuspend$1 r0 = (io.ktor.network.sockets.DatagramSendChannel$sendSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.network.sockets.DatagramSendChannel$sendSuspend$1 r0 = new io.ktor.network.sockets.DatagramSendChannel$sendSuspend$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.L$1
            io.ktor.network.sockets.l r7 = (io.ktor.network.sockets.l) r7
            java.lang.Object r8 = r0.L$0
            java.nio.ByteBuffer r8 = (java.nio.ByteBuffer) r8
            kotlin.ResultKt.throwOnFailure(r9)
            r5 = r8
            r8 = r7
            r7 = r5
            goto L5b
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            kotlin.ResultKt.throwOnFailure(r9)
        L3f:
            io.ktor.network.sockets.DatagramSocketImpl r9 = r6.f69710b
            io.ktor.network.selector.SelectInterest r2 = io.ktor.network.selector.SelectInterest.f69693g
            r9.interestOp(r2, r3)
            io.ktor.network.sockets.DatagramSocketImpl r9 = r6.f69710b
            io.ktor.network.selector.d r9 = r9.getSelector()
            io.ktor.network.sockets.DatagramSocketImpl r4 = r6.f69710b
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r3
            java.lang.Object r9 = r9.select(r4, r2, r0)
            if (r9 != r1) goto L5b
            return r1
        L5b:
            java.nio.channels.DatagramChannel r9 = r6.f69709a
            java.net.SocketAddress r2 = io.ktor.network.sockets.JavaSocketAddressUtilsKt.toJavaAddress(r8)
            int r9 = r9.send(r7, r2)
            if (r9 == 0) goto L3f
            io.ktor.network.sockets.DatagramSocketImpl r7 = r6.f69710b
            io.ktor.network.selector.SelectInterest r8 = io.ktor.network.selector.SelectInterest.f69693g
            r9 = 0
            r7.interestOp(r8, r9)
            kotlin.m r7 = kotlin.m.f77947a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.DatagramSendChannel.b(java.nio.ByteBuffer, io.ktor.network.sockets.l, jc.c):java.lang.Object");
    }

    public static /* synthetic */ void isClosedForSend$annotations() {
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public boolean close(@Nullable Throwable th) {
        if (!f69708f.compareAndSet(this, 0, 1)) {
            return false;
        }
        this.closedCause = th;
        if (!this.f69710b.isClosed()) {
            this.f69710b.close();
        }
        a();
        return true;
    }

    @NotNull
    public final DatagramChannel getChannel() {
        return this.f69709a;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @NotNull
    public kotlinx.coroutines.selects.f getOnSend() {
        throw new NotImplementedError("An operation is not implemented: [DatagramSendChannel] doesn't support [onSend] select clause");
    }

    @NotNull
    public final DatagramSocketImpl getSocket() {
        return this.f69710b;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public void invokeOnClose(@NotNull oc.l handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f69707e;
        if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, null, handler)) {
            return;
        }
        if (this.onCloseHandler != DatagramSendChannelKt.f69712a) {
            DatagramSendChannelKt.e((oc.l) this.onCloseHandler);
        } else {
            if (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, DatagramSendChannelKt.f69712a, DatagramSendChannelKt.f69713b)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            handler.invoke(this.closedCause);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    @Override // kotlinx.coroutines.channels.SendChannel
    public boolean isClosedForSend() {
        return this.closed;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public boolean offer(@NotNull h hVar) {
        return SendChannel.DefaultImpls.offer(this, hVar);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public /* bridge */ /* synthetic */ Object send(Object obj, jc.c cVar) {
        return send((h) obj, (jc.c<? super kotlin.m>) cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object send(@org.jetbrains.annotations.NotNull io.ktor.network.sockets.h r8, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof io.ktor.network.sockets.DatagramSendChannel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.network.sockets.DatagramSendChannel$send$1 r0 = (io.ktor.network.sockets.DatagramSendChannel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.network.sockets.DatagramSendChannel$send$1 r0 = new io.ktor.network.sockets.DatagramSendChannel$send$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r8 = r0.L$0
            kotlinx.coroutines.sync.Mutex r8 = (kotlinx.coroutines.sync.Mutex) r8
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L31
            goto L72
        L31:
            r9 = move-exception
            goto L7e
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            java.lang.Object r8 = r0.L$1
            kotlinx.coroutines.sync.Mutex r8 = (kotlinx.coroutines.sync.Mutex) r8
            java.lang.Object r2 = r0.L$0
            io.ktor.network.sockets.h r2 = (io.ktor.network.sockets.h) r2
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r8
            r8 = r2
            goto L5b
        L49:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.sync.Mutex r9 = r7.f69711c
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r4
            java.lang.Object r2 = r9.lock(r5, r0)
            if (r2 != r1) goto L5b
            return r1
        L5b:
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Throwable -> L7a
            io.ktor.network.sockets.DatagramSendChannel$send$2$1 r4 = new io.ktor.network.sockets.DatagramSendChannel$send$2$1     // Catch: java.lang.Throwable -> L7a
            r4.<init>(r8, r7, r5)     // Catch: java.lang.Throwable -> L7a
            r0.L$0 = r9     // Catch: java.lang.Throwable -> L7a
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L7a
            r0.label = r3     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)     // Catch: java.lang.Throwable -> L7a
            if (r8 != r1) goto L71
            return r1
        L71:
            r8 = r9
        L72:
            kotlin.m r9 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L31
            r8.unlock(r5)
            kotlin.m r8 = kotlin.m.f77947a
            return r8
        L7a:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
        L7e:
            r8.unlock(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.DatagramSendChannel.send(io.ktor.network.sockets.h, jc.c):java.lang.Object");
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @NotNull
    /* JADX INFO: renamed from: trySend-JP2dKIU, reason: not valid java name and merged with bridge method [inline-methods] */
    public Object mo8115trySendJP2dKIU(@NotNull h element) {
        boolean z10;
        Intrinsics.checkNotNullParameter(element, "element");
        if (!Mutex.DefaultImpls.tryLock$default(this.f69711c, null, 1, null)) {
            return ChannelResult.f78523b.m8838failurePtdJZtk();
        }
        try {
            long remaining = ByteReadPacketKt.getRemaining(element.getPacket());
            UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
            Buffer buffer = element.getPacket().getBuffer();
            if (buffer.exhausted()) {
                throw new IllegalArgumentException("Buffer is empty");
            }
            Segment head = buffer.getHead();
            Intrinsics.checkNotNull(head);
            byte[] bArrDataAsByteArray = head.dataAsByteArray(true);
            int pos = head.getPos();
            ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(bArrDataAsByteArray, pos, head.getLimit() - pos).slice().asReadOnlyBuffer();
            Intrinsics.checkNotNull(byteBufferAsReadOnlyBuffer);
            if (byteBufferAsReadOnlyBuffer.remaining() < remaining) {
                z10 = true;
            } else {
                z10 = false;
                if (this.f69709a.send(byteBufferAsReadOnlyBuffer, JavaSocketAddressUtilsKt.toJavaAddress(element.getAddress())) == 0) {
                    byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.limit());
                } else {
                    byteBufferAsReadOnlyBuffer.position(0);
                }
            }
            int iPosition = byteBufferAsReadOnlyBuffer.position();
            if (iPosition != 0) {
                if (iPosition < 0) {
                    throw new IllegalStateException("Returned negative read bytes count");
                }
                if (iPosition > head.getSize()) {
                    throw new IllegalStateException("Returned too many bytes");
                }
                buffer.skip(iPosition);
            }
            if (z10) {
                ObjectPool defaultDatagramByteBufferPool = PoolsKt.getDefaultDatagramByteBufferPool();
                Object objBorrow = defaultDatagramByteBufferPool.borrow();
                try {
                    ByteBuffer byteBuffer = (ByteBuffer) objBorrow;
                    DatagramSendChannelKt.f(element.getPacket().peek(), byteBuffer);
                    if (this.f69709a.send(byteBuffer, JavaSocketAddressUtilsKt.toJavaAddress(element.getAddress())) == 0) {
                        ByteReadPacketKt.discard$default(element.getPacket(), 0L, 1, null);
                    }
                    kotlin.m mVar = kotlin.m.f77947a;
                    defaultDatagramByteBufferPool.recycle(objBorrow);
                } catch (Throwable th) {
                    defaultDatagramByteBufferPool.recycle(objBorrow);
                    throw th;
                }
            }
            Mutex.DefaultImpls.unlock$default(this.f69711c, null, 1, null);
            return ChannelResult.f78523b.m8839successJP2dKIU(kotlin.m.f77947a);
        } catch (Throwable th2) {
            Mutex.DefaultImpls.unlock$default(this.f69711c, null, 1, null);
            throw th2;
        }
    }
}
