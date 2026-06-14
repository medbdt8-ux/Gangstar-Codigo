package io.ktor.network.sockets;

import io.ktor.network.sockets.o;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.ProtocolFamily;
import java.net.StandardProtocolFamily;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.channels.spi.SelectorProvider;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ConnectUtilsJvmKt {

    /* JADX INFO: renamed from: io.ktor.network.sockets.ConnectUtilsJvmKt$tcpConnect$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.network.sockets.ConnectUtilsJvmKt", f = "ConnectUtilsJvm.kt", i = {0}, l = {21}, m = "tcpConnect", n = {"result$iv"}, s = {"L$0"})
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
            return ConnectUtilsJvmKt.tcpConnect(null, null, null, this);
        }
    }

    public static final ServerSocketChannel openServerSocketChannelFor(@NotNull SelectorProvider selectorProvider, @Nullable l lVar) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(selectorProvider, "<this>");
        if (lVar == null) {
            return selectorProvider.openServerSocketChannel();
        }
        if (lVar instanceof InetSocketAddress) {
            return selectorProvider.openServerSocketChannel();
        }
        if (!(lVar instanceof UnixSocketAddress)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objInvoke = SelectorProvider.class.getMethod("openServerSocketChannel", ProtocolFamily.class).invoke(selectorProvider, StandardProtocolFamily.valueOf("UNIX"));
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type java.nio.channels.ServerSocketChannel");
        return (ServerSocketChannel) objInvoke;
    }

    public static final SocketChannel openSocketChannelFor(@NotNull SelectorProvider selectorProvider, @NotNull l address) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(selectorProvider, "<this>");
        Intrinsics.checkNotNullParameter(address, "address");
        if (address instanceof InetSocketAddress) {
            return selectorProvider.openSocketChannel();
        }
        if (!(address instanceof UnixSocketAddress)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objInvoke = SelectorProvider.class.getMethod("openSocketChannel", ProtocolFamily.class).invoke(selectorProvider, StandardProtocolFamily.valueOf("UNIX"));
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type java.nio.channels.SocketChannel");
        return (SocketChannel) objInvoke;
    }

    @Nullable
    public static final Object tcpBind(@NotNull io.ktor.network.selector.d dVar, @Nullable l lVar, @NotNull o.a aVar, @NotNull jc.c<? super ServerSocket> cVar) throws IllegalAccessException, IOException, InvocationTargetException {
        ServerSocketChannel serverSocketChannelOpenServerSocketChannelFor = openServerSocketChannelFor(dVar.getProvider(), lVar);
        try {
            if (lVar instanceof InetSocketAddress) {
                Intrinsics.checkNotNull(serverSocketChannelOpenServerSocketChannelFor);
                JavaSocketOptionsKt.assignOptions(serverSocketChannelOpenServerSocketChannelFor, aVar);
            }
            Intrinsics.checkNotNull(serverSocketChannelOpenServerSocketChannelFor);
            JavaSocketOptionsKt.nonBlocking(serverSocketChannelOpenServerSocketChannelFor);
            ServerSocketImpl serverSocketImpl = new ServerSocketImpl(serverSocketChannelOpenServerSocketChannelFor, dVar);
            if (JavaSocketOptionsKt.getJava7NetworkApisAvailable()) {
                serverSocketImpl.getChannel().bind(lVar != null ? JavaSocketAddressUtilsKt.toJavaAddress(lVar) : null, aVar.getBacklogSize());
            } else {
                serverSocketImpl.getChannel().socket().bind(lVar != null ? JavaSocketAddressUtilsKt.toJavaAddress(lVar) : null, aVar.getBacklogSize());
            }
            return serverSocketImpl;
        } catch (Throwable th) {
            serverSocketChannelOpenServerSocketChannelFor.close();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object tcpConnect(@org.jetbrains.annotations.NotNull io.ktor.network.selector.d r4, @org.jetbrains.annotations.NotNull io.ktor.network.sockets.l r5, @org.jetbrains.annotations.NotNull io.ktor.network.sockets.o.e r6, @org.jetbrains.annotations.NotNull jc.c<? super io.ktor.network.sockets.Socket> r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof io.ktor.network.sockets.ConnectUtilsJvmKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.network.sockets.ConnectUtilsJvmKt$tcpConnect$1 r0 = (io.ktor.network.sockets.ConnectUtilsJvmKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.network.sockets.ConnectUtilsJvmKt$tcpConnect$1 r0 = new io.ktor.network.sockets.ConnectUtilsJvmKt$tcpConnect$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.L$1
            io.ktor.network.sockets.SocketImpl r4 = (io.ktor.network.sockets.SocketImpl) r4
            java.lang.Object r5 = r0.L$0
            java.io.Closeable r5 = (java.io.Closeable) r5
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L31
            goto L71
        L31:
            r4 = move-exception
            goto L72
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.throwOnFailure(r7)
            java.nio.channels.spi.SelectorProvider r7 = r4.getProvider()
            java.nio.channels.SocketChannel r7 = openSocketChannelFor(r7, r5)
            boolean r2 = r5 instanceof io.ktor.network.sockets.InetSocketAddress     // Catch: java.lang.Throwable -> L51
            if (r2 == 0) goto L54
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)     // Catch: java.lang.Throwable -> L51
            io.ktor.network.sockets.JavaSocketOptionsKt.assignOptions(r7, r6)     // Catch: java.lang.Throwable -> L51
            goto L54
        L51:
            r4 = move-exception
            r5 = r7
            goto L72
        L54:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)     // Catch: java.lang.Throwable -> L51
            io.ktor.network.sockets.JavaSocketOptionsKt.nonBlocking(r7)     // Catch: java.lang.Throwable -> L51
            io.ktor.network.sockets.SocketImpl r2 = new io.ktor.network.sockets.SocketImpl     // Catch: java.lang.Throwable -> L51
            r2.<init>(r7, r4, r6)     // Catch: java.lang.Throwable -> L51
            java.net.SocketAddress r4 = io.ktor.network.sockets.JavaSocketAddressUtilsKt.toJavaAddress(r5)     // Catch: java.lang.Throwable -> L51
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L51
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L51
            r0.label = r3     // Catch: java.lang.Throwable -> L51
            java.lang.Object r4 = r2.connect$ktor_network(r4, r0)     // Catch: java.lang.Throwable -> L51
            if (r4 != r1) goto L70
            return r1
        L70:
            r4 = r2
        L71:
            return r4
        L72:
            r5.close()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.ConnectUtilsJvmKt.tcpConnect(io.ktor.network.selector.d, io.ktor.network.sockets.l, io.ktor.network.sockets.o$e, jc.c):java.lang.Object");
    }
}
