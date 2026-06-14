package io.ktor.network.sockets;

import io.ktor.network.selector.SelectInterest;
import io.ktor.network.sockets.ServerSocket;
import java.io.IOException;
import java.net.SocketAddress;
import java.net.SocketOption;
import java.net.StandardSocketOptions;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ServerSocketImpl extends io.ktor.network.selector.c implements ServerSocket {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ServerSocketChannel f69719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final io.ktor.network.selector.d f69720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final CompletableJob f69721g;

    public ServerSocketImpl(@NotNull ServerSocketChannel channel, @NotNull io.ktor.network.selector.d selector) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(selector, "selector");
        this.f69719e = channel;
        this.f69720f = selector;
        if (getChannel().isBlocking()) {
            throw new IllegalArgumentException("Channel need to be configured as non-blocking.");
        }
        this.f69721g = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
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
    public final java.lang.Object a(jc.c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof io.ktor.network.sockets.ServerSocketImpl$acceptSuspend$1
            if (r0 == 0) goto L13
            r0 = r5
            io.ktor.network.sockets.ServerSocketImpl$acceptSuspend$1 r0 = (io.ktor.network.sockets.ServerSocketImpl$acceptSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.network.sockets.ServerSocketImpl$acceptSuspend$1 r0 = new io.ktor.network.sockets.ServerSocketImpl$acceptSuspend$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L44
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
        L34:
            io.ktor.network.selector.SelectInterest r5 = io.ktor.network.selector.SelectInterest.f69694h
            r4.interestOp(r5, r3)
            io.ktor.network.selector.d r2 = r4.f69720f
            r0.label = r3
            java.lang.Object r5 = r2.select(r4, r5, r0)
            if (r5 != r1) goto L44
            return r1
        L44:
            java.nio.channels.ServerSocketChannel r5 = r4.getChannel()
            java.nio.channels.SocketChannel r5 = r5.accept()
            if (r5 == 0) goto L34
            io.ktor.network.sockets.Socket r5 = r4.b(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.ServerSocketImpl.a(jc.c):java.lang.Object");
    }

    private final Socket b(SocketChannel socketChannel) throws IOException {
        interestOp(SelectInterest.f69694h, false);
        socketChannel.configureBlocking(false);
        if (getLocalAddress() instanceof InetSocketAddress) {
            if (JavaSocketOptionsKt.getJava7NetworkApisAvailable()) {
                socketChannel.setOption((SocketOption<Boolean>) StandardSocketOptions.TCP_NODELAY, Boolean.TRUE);
            } else {
                socketChannel.socket().setTcpNoDelay(true);
            }
        }
        return new SocketImpl(socketChannel, this.f69720f, null, 4, null);
    }

    @Override // io.ktor.network.sockets.ServerSocket, io.ktor.network.sockets.Acceptable
    @Nullable
    public Object accept(@NotNull jc.c<? super Socket> cVar) throws IOException {
        SocketChannel socketChannelAccept = getChannel().accept();
        return socketChannelAccept != null ? b(socketChannelAccept) : a(cVar);
    }

    @Override // io.ktor.network.selector.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            try {
                getChannel().close();
                this.f69720f.notifyClosed(this);
                getSocketContext().complete();
            } catch (Throwable th) {
                this.f69720f.notifyClosed(this);
                throw th;
            }
        } catch (Throwable th2) {
            getSocketContext().completeExceptionally(th2);
        }
    }

    @Override // io.ktor.network.selector.c, io.ktor.network.selector.b, kotlinx.coroutines.z
    public void dispose() {
        ServerSocket.DefaultImpls.dispose(this);
    }

    @Override // io.ktor.network.sockets.ServerSocket, io.ktor.network.sockets.a
    @NotNull
    public l getLocalAddress() {
        SocketAddress localAddress = JavaSocketOptionsKt.getJava7NetworkApisAvailable() ? getChannel().getLocalAddress() : getChannel().socket().getLocalSocketAddress();
        Intrinsics.checkNotNull(localAddress);
        return JavaSocketAddressUtilsKt.toSocketAddress(localAddress);
    }

    @NotNull
    public final io.ktor.network.selector.d getSelector() {
        return this.f69720f;
    }

    @Override // io.ktor.network.selector.c, io.ktor.network.selector.b
    @NotNull
    public ServerSocketChannel getChannel() {
        return this.f69719e;
    }

    @Override // io.ktor.network.sockets.ServerSocket, io.ktor.network.sockets.ASocket
    @NotNull
    public CompletableJob getSocketContext() {
        return this.f69721g;
    }
}
