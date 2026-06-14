package io.ktor.websocket.internals;

import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.io.core.BytePacketBuilderExtensions_jvmKt;
import io.ktor.utils.io.core.BytePacketBuilderKt;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.io.Buffer;
import kotlinx.io.Sink;
import kotlinx.io.SourcesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DeflaterUtilsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f70253a = {0, 0, 0, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f70254b = {0, 0, -1, -1};

    private static final int a(Sink sink, Deflater deflater, ByteBuffer byteBuffer, boolean z10) {
        byteBuffer.clear();
        int iDeflate = z10 ? deflater.deflate(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit(), 2) : deflater.deflate(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit());
        if (iDeflate == 0) {
            return 0;
        }
        byteBuffer.position(byteBuffer.position() + iDeflate);
        byteBuffer.flip();
        BytePacketBuilderExtensions_jvmKt.writeFully(sink, byteBuffer);
        return iDeflate;
    }

    @NotNull
    public static final byte[] deflateFully(@NotNull Deflater deflater, @NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(deflater, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        deflater.setInput(data);
        Buffer buffer = new Buffer();
        ObjectPool ktorDefaultPool = ByteBufferPoolKt.getKtorDefaultPool();
        Object objBorrow = ktorDefaultPool.borrow();
        try {
            ByteBuffer byteBuffer = (ByteBuffer) objBorrow;
            while (!deflater.needsInput()) {
                a(buffer, deflater, byteBuffer, false);
            }
            while (a(buffer, deflater, byteBuffer, true) != 0) {
            }
            m mVar = m.f77947a;
            ktorDefaultPool.recycle(objBorrow);
            if (BytePacketUtilsKt.endsWith(buffer, f70253a)) {
                byte[] byteArray = SourcesKt.readByteArray(buffer, ((int) ByteReadPacketKt.getRemaining(buffer)) - f70254b.length);
                buffer.close();
                return byteArray;
            }
            Buffer buffer2 = new Buffer();
            BytePacketBuilderKt.writePacket(buffer2, buffer);
            buffer2.writeByte((byte) 0);
            return SourcesKt.readByteArray(buffer2);
        } catch (Throwable th) {
            ktorDefaultPool.recycle(objBorrow);
            throw th;
        }
    }

    @NotNull
    public static final byte[] inflateFully(@NotNull Inflater inflater, @NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(inflater, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] bArrPlus = n.plus(data, f70254b);
        inflater.setInput(bArrPlus);
        Buffer buffer = new Buffer();
        ObjectPool ktorDefaultPool = ByteBufferPoolKt.getKtorDefaultPool();
        Object objBorrow = ktorDefaultPool.borrow();
        try {
            ByteBuffer byteBuffer = (ByteBuffer) objBorrow;
            long length = ((long) bArrPlus.length) + inflater.getBytesRead();
            while (inflater.getBytesRead() < length) {
                byteBuffer.clear();
                byteBuffer.position(byteBuffer.position() + inflater.inflate(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit()));
                byteBuffer.flip();
                BytePacketBuilderExtensions_jvmKt.writeFully(buffer, byteBuffer);
            }
            m mVar = m.f77947a;
            ktorDefaultPool.recycle(objBorrow);
            return SourcesKt.readByteArray(buffer);
        } catch (Throwable th) {
            ktorDefaultPool.recycle(objBorrow);
            throw th;
        }
    }
}
