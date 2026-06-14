package io.ktor.websocket;

import io.ktor.util.NIOKt;
import java.nio.ByteBuffer;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayBlockingQueue f70240a = new ArrayBlockingQueue(1024);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f70241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer f70242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FrameType f70243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f70244e;

    private final int a(Frame frame, boolean z10) {
        int iRemaining = frame.getBuffer().remaining();
        return (iRemaining < 126 ? 2 : iRemaining <= 32767 ? 4 : 10) + b(z10);
    }

    private final int b(boolean z10) {
        return z10 ? 4 : 0;
    }

    private final ByteBuffer c(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = this.f70242c;
        if (byteBuffer2 == null) {
            return byteBuffer;
        }
        ByteBuffer byteBufferCopy$default = NIOKt.copy$default(byteBuffer, 0, 1, null);
        UtilsKt.xor(byteBufferCopy$default, byteBuffer2);
        return byteBufferCopy$default == null ? byteBuffer : byteBufferCopy$default;
    }

    private final void d(Frame frame, ByteBuffer byteBuffer, boolean z10) {
        int opcode;
        ByteBuffer byteBufferDuplicate;
        int iRemaining = frame.getBuffer().remaining();
        if (iRemaining >= 126) {
            iRemaining = iRemaining <= 65535 ? 126 : 127;
        }
        FrameType frameType = this.f70243d;
        if (frameType == null) {
            if (!frame.getFin()) {
                this.f70243d = frame.getFrameType();
            }
            opcode = frame.getFrameType().getOpcode();
        } else if (frameType == frame.getFrameType()) {
            if (frame.getFin()) {
                this.f70243d = null;
            }
            opcode = 0;
        } else {
            if (!frame.getFrameType().getControlFrame()) {
                throw new IllegalStateException("Can't continue with different data frame opcode");
            }
            opcode = frame.getFrameType().getOpcode();
        }
        byteBuffer.put((byte) (opcode | (frame.getFin() ? 128 : 0) | (frame.getRsv1() ? 64 : 0) | (frame.getRsv2() ? 32 : 0) | (frame.getRsv3() ? 16 : 0)));
        byteBuffer.put((byte) ((z10 ? 128 : 0) | iRemaining));
        if (iRemaining == 126) {
            byteBuffer.putShort((short) frame.getBuffer().remaining());
        } else if (iRemaining == 127) {
            byteBuffer.putLong(frame.getBuffer().remaining());
        }
        ByteBuffer byteBuffer2 = this.f70242c;
        if (byteBuffer2 == null || (byteBufferDuplicate = byteBuffer2.duplicate()) == null) {
            return;
        }
        NIOKt.moveTo$default(byteBufferDuplicate, byteBuffer, 0, 2, null);
    }

    private final void e(boolean z10) {
        ByteBuffer byteBufferAllocate;
        if (z10) {
            byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.putInt(Random.f77961a.nextInt());
            byteBufferAllocate.clear();
        } else {
            byteBufferAllocate = null;
        }
        this.f70242c = byteBufferAllocate;
    }

    private final boolean f(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = this.f70241b;
        if (byteBuffer2 == null) {
            return true;
        }
        NIOKt.moveTo$default(byteBuffer2, byteBuffer, 0, 2, null);
        if (byteBuffer2.hasRemaining()) {
            return false;
        }
        this.f70241b = null;
        return true;
    }

    public final void enqueue(@NotNull Frame f10) throws InterruptedException {
        Intrinsics.checkNotNullParameter(f10, "f");
        this.f70240a.put(f10);
    }

    public final boolean getHasOutstandingBytes() {
        return (this.f70240a.isEmpty() && this.f70241b == null) ? false : true;
    }

    public final boolean getMasking() {
        return this.f70244e;
    }

    public final int getRemainingCapacity() {
        return this.f70240a.remainingCapacity();
    }

    public final void serialize(@NotNull ByteBuffer buffer) {
        Frame frame;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        while (f(buffer) && (frame = (Frame) this.f70240a.peek()) != null) {
            boolean z10 = this.f70244e;
            e(z10);
            if (buffer.remaining() < a(frame, z10)) {
                return;
            }
            d(frame, buffer, z10);
            this.f70240a.remove();
            this.f70241b = c(frame.getBuffer());
        }
    }

    public final void setMasking(boolean z10) {
        this.f70244e = z10;
    }
}
