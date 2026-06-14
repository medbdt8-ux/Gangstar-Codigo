package io.ktor.network.sockets;

import io.ktor.network.selector.SelectInterest;
import io.ktor.network.sockets.BoundDatagramSocket;
import io.ktor.network.util.PoolsKt;
import io.ktor.utils.io.core.BytePacketBuilderExtensions_jvmKt;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.io.Buffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DatagramSocketImpl extends k implements BoundDatagramSocket, ConnectedDatagramSocket {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final DatagramChannel f69714o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final SendChannel f69715p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ReceiveChannel f69716q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatagramSocketImpl(@NotNull DatagramChannel channel, @NotNull io.ktor.network.selector.d selector) {
        super(channel, selector, PoolsKt.getDefaultDatagramByteBufferPool(), null, 8, null);
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(selector, "selector");
        this.f69714o = channel;
        this.f69715p = new DatagramSendChannel(getChannel(), this);
        this.f69716q = ProduceKt.produce$default(this, Dispatchers.getIO(), 0, new DatagramSocketImpl$receiver$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object f(jc.c cVar) {
        ByteBuffer byteBuffer = (ByteBuffer) PoolsKt.getDefaultDatagramByteBufferPool().borrow();
        try {
            SocketAddress socketAddressReceive = getChannel().receive(byteBuffer);
            if (socketAddressReceive == null) {
                return g(byteBuffer, cVar);
            }
            interestOp(SelectInterest.f69692f, false);
            byteBuffer.flip();
            Buffer buffer = new Buffer();
            BytePacketBuilderExtensions_jvmKt.writeFully(buffer, byteBuffer);
            h hVar = new h(buffer, JavaSocketAddressUtilsKt.toSocketAddress(socketAddressReceive));
            return hVar;
        } finally {
            PoolsKt.getDefaultDatagramByteBufferPool().recycle(byteBuffer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0052 -> B:26:0x0055). Please report as a decompilation issue!!! */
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
    public final java.lang.Object g(java.nio.ByteBuffer r6, jc.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1 r0 = (io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1 r0 = new io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r6 = r0.L$1
            io.ktor.network.sockets.DatagramSocketImpl r6 = (io.ktor.network.sockets.DatagramSocketImpl) r6
            java.lang.Object r2 = r0.L$0
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r2
            goto L55
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            r6 = r5
        L3f:
            io.ktor.network.selector.SelectInterest r2 = io.ktor.network.selector.SelectInterest.f69692f
            r6.interestOp(r2, r3)
            io.ktor.network.selector.d r4 = r6.getSelector()
            r0.L$0 = r7
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r2 = r4.select(r6, r2, r0)
            if (r2 != r1) goto L55
            return r1
        L55:
            java.nio.channels.DatagramChannel r2 = r6.getChannel()     // Catch: java.lang.Throwable -> L82
            java.net.SocketAddress r2 = r2.receive(r7)     // Catch: java.lang.Throwable -> L82
            if (r2 != 0) goto L60
            goto L3f
        L60:
            io.ktor.network.selector.SelectInterest r0 = io.ktor.network.selector.SelectInterest.f69692f
            r1 = 0
            r6.interestOp(r0, r1)
            r7.flip()
            kotlinx.io.Buffer r6 = new kotlinx.io.Buffer
            r6.<init>()
            io.ktor.utils.io.core.BytePacketBuilderExtensions_jvmKt.writeFully(r6, r7)
            io.ktor.network.sockets.l r0 = io.ktor.network.sockets.JavaSocketAddressUtilsKt.toSocketAddress(r2)
            io.ktor.network.sockets.h r1 = new io.ktor.network.sockets.h
            r1.<init>(r6, r0)
            io.ktor.utils.io.pool.ObjectPool r6 = io.ktor.network.util.PoolsKt.getDefaultDatagramByteBufferPool()
            r6.recycle(r7)
            return r1
        L82:
            r6 = move-exception
            io.ktor.utils.io.pool.ObjectPool r0 = io.ktor.network.util.PoolsKt.getDefaultDatagramByteBufferPool()
            r0.recycle(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.DatagramSocketImpl.g(java.nio.ByteBuffer, jc.c):java.lang.Object");
    }

    @Override // io.ktor.network.sockets.SocketBase, io.ktor.network.selector.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ReceiveChannel.DefaultImpls.cancel$default(this.f69716q, (CancellationException) null, 1, (Object) null);
        super.close();
        SendChannel.DefaultImpls.close$default(this.f69715p, null, 1, null);
    }

    @Override // io.ktor.network.sockets.BoundDatagramSocket, io.ktor.network.sockets.DatagramReadWriteChannel, io.ktor.network.sockets.DatagramReadChannel
    @NotNull
    public ReceiveChannel getIncoming() {
        return this.f69716q;
    }

    @Override // io.ktor.network.sockets.BoundDatagramSocket, io.ktor.network.sockets.a
    @NotNull
    public l getLocalAddress() {
        l socketAddress;
        SocketAddress localAddress = JavaSocketOptionsKt.getJava7NetworkApisAvailable() ? getChannel().getLocalAddress() : getChannel().socket().getLocalSocketAddress();
        if (localAddress == null || (socketAddress = JavaSocketAddressUtilsKt.toSocketAddress(localAddress)) == null) {
            throw new IllegalStateException("Channel is not yet bound");
        }
        return socketAddress;
    }

    @Override // io.ktor.network.sockets.BoundDatagramSocket, io.ktor.network.sockets.DatagramReadWriteChannel, io.ktor.network.sockets.DatagramWriteChannel
    @NotNull
    public SendChannel getOutgoing() {
        return this.f69715p;
    }

    @Override // io.ktor.network.sockets.ConnectedDatagramSocket, io.ktor.network.sockets.b
    @NotNull
    public l getRemoteAddress() {
        l socketAddress;
        SocketAddress remoteAddress = JavaSocketOptionsKt.getJava7NetworkApisAvailable() ? getChannel().getRemoteAddress() : getChannel().socket().getRemoteSocketAddress();
        if (remoteAddress == null || (socketAddress = JavaSocketAddressUtilsKt.toSocketAddress(remoteAddress)) == null) {
            throw new IllegalStateException("Channel is not yet connected");
        }
        return socketAddress;
    }

    @Override // io.ktor.network.sockets.BoundDatagramSocket, io.ktor.network.sockets.DatagramReadWriteChannel, io.ktor.network.sockets.DatagramReadChannel
    @Nullable
    public Object receive(@NotNull jc.c<? super h> cVar) {
        return BoundDatagramSocket.DefaultImpls.receive(this, cVar);
    }

    @Override // io.ktor.network.sockets.BoundDatagramSocket, io.ktor.network.sockets.DatagramReadWriteChannel, io.ktor.network.sockets.DatagramWriteChannel
    @Nullable
    public Object send(@NotNull h hVar, @NotNull jc.c<? super kotlin.m> cVar) {
        return BoundDatagramSocket.DefaultImpls.send(this, hVar, cVar);
    }

    @Override // io.ktor.network.sockets.k, io.ktor.network.sockets.SocketBase, io.ktor.network.selector.c, io.ktor.network.selector.b
    @NotNull
    public DatagramChannel getChannel() {
        return this.f69714o;
    }
}
