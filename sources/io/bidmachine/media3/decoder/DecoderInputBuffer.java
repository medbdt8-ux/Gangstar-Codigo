package io.bidmachine.media3.decoder;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaLibraryInfo;
import java.nio.ByteBuffer;
import q7.a;
import q7.c;

/* JADX INFO: loaded from: classes9.dex */
public class DecoderInputBuffer extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Format f58452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f58453c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ByteBuffer f58454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f58455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f58456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ByteBuffer f58457h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f58458i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f58459j;

    public static final class InsufficientCapacityException extends IllegalStateException {
        public final int currentCapacity;
        public final int requiredCapacity;

        public InsufficientCapacityException(int i10, int i11) {
            super("Buffer too small (" + i10 + " < " + i11 + ")");
            this.currentCapacity = i10;
            this.requiredCapacity = i11;
        }
    }

    static {
        MediaLibraryInfo.registerModule("media3.decoder");
    }

    public DecoderInputBuffer(int i10) {
        this(i10, 0);
    }

    private ByteBuffer b(int i10) {
        int i11 = this.f58458i;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f58454e;
        throw new InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i10);
    }

    public static DecoderInputBuffer newNoDataInstance() {
        return new DecoderInputBuffer(0);
    }

    @Override // q7.a
    public void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.f58454e;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f58457h;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f58455f = false;
    }

    public void ensureSpaceForWrite(int i10) {
        int i11 = i10 + this.f58459j;
        ByteBuffer byteBuffer = this.f58454e;
        if (byteBuffer == null) {
            this.f58454e = b(i11);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i12 = i11 + iPosition;
        if (iCapacity >= i12) {
            this.f58454e = byteBuffer;
            return;
        }
        ByteBuffer byteBufferB = b(i12);
        byteBufferB.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferB.put(byteBuffer);
        }
        this.f58454e = byteBufferB;
    }

    public final void flip() {
        ByteBuffer byteBuffer = this.f58454e;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f58457h;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean isEncrypted() {
        return a(1073741824);
    }

    public void resetSupplementalData(int i10) {
        ByteBuffer byteBuffer = this.f58457h;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            this.f58457h = ByteBuffer.allocate(i10);
        } else {
            this.f58457h.clear();
        }
    }

    public DecoderInputBuffer(int i10, int i11) {
        this.f58453c = new c();
        this.f58458i = i10;
        this.f58459j = i11;
    }
}
