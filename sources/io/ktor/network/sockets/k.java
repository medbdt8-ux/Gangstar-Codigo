package io.ktor.network.sockets;

import io.ktor.network.sockets.o;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ReaderJob;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.WritableByteChannel;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class k extends SocketBase implements ReadWriteSocket {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final SelectableChannel f69753k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final io.ktor.network.selector.d f69754l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ObjectPool f69755m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final o.e f69756n;

    public /* synthetic */ k(SelectableChannel selectableChannel, io.ktor.network.selector.d dVar, ObjectPool objectPool, o.e eVar, int i10, kotlin.jvm.internal.l lVar) {
        this(selectableChannel, dVar, objectPool, (i10 & 8) != 0 ? null : eVar);
    }

    @Override // io.ktor.network.sockets.SocketBase
    @Nullable
    public Throwable actualClose$ktor_network() {
        try {
            getChannel().close();
            super.close();
            this.f69754l.notifyClosed(this);
            return null;
        } catch (Throwable th) {
            this.f69754l.notifyClosed(this);
            return th;
        }
    }

    @Override // io.ktor.network.sockets.SocketBase
    @NotNull
    public final io.ktor.utils.io.j attachForReadingImpl(@NotNull ByteChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return this.f69755m != null ? CIOReaderKt.attachForReadingImpl(this, channel, (ReadableByteChannel) getChannel(), this, this.f69754l, this.f69755m, this.f69756n) : CIOReaderKt.attachForReadingDirectImpl(this, channel, (ReadableByteChannel) getChannel(), this, this.f69754l, this.f69756n);
    }

    @Override // io.ktor.network.sockets.SocketBase
    @NotNull
    public final ReaderJob attachForWritingImpl(@NotNull ByteChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return CIOWriterKt.attachForWritingDirectImpl(this, channel, (WritableByteChannel) getChannel(), this, this.f69754l, this.f69756n);
    }

    @Override // io.ktor.network.sockets.SocketBase, io.ktor.network.selector.c, io.ktor.network.selector.b
    @NotNull
    public SelectableChannel getChannel() {
        return this.f69753k;
    }

    @Nullable
    public final ObjectPool getPool() {
        return this.f69755m;
    }

    @NotNull
    public final io.ktor.network.selector.d getSelector() {
        return this.f69754l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull SelectableChannel channel, @NotNull io.ktor.network.selector.d selector, @Nullable ObjectPool objectPool, @Nullable o.e eVar) {
        super(EmptyCoroutineContext.f77715a);
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(selector, "selector");
        this.f69753k = channel;
        this.f69754l = selector;
        this.f69755m = objectPool;
        this.f69756n = eVar;
    }
}
