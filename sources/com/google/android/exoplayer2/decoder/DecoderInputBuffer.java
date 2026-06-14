package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import java.nio.ByteBuffer;
import k2.a;
import k2.c;

/* JADX INFO: loaded from: classes5.dex */
public class DecoderInputBuffer extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f21777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteBuffer f21778c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f21780f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f21781g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f21782h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f21783i;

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
        ExoPlayerLibraryInfo.registerModule("goog.exo.decoder");
    }

    public DecoderInputBuffer(int i10) {
        this(i10, 0);
    }

    private ByteBuffer b(int i10) {
        int i11 = this.f21782h;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f21778c;
        throw new InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i10);
    }

    public static DecoderInputBuffer newNoDataInstance() {
        return new DecoderInputBuffer(0);
    }

    @Override // k2.a
    public void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.f21778c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f21781g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f21779e = false;
    }

    public void ensureSpaceForWrite(int i10) {
        int i11 = i10 + this.f21783i;
        ByteBuffer byteBuffer = this.f21778c;
        if (byteBuffer == null) {
            this.f21778c = b(i11);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i12 = i11 + iPosition;
        if (iCapacity >= i12) {
            this.f21778c = byteBuffer;
            return;
        }
        ByteBuffer byteBufferB = b(i12);
        byteBufferB.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferB.put(byteBuffer);
        }
        this.f21778c = byteBufferB;
    }

    public final void flip() {
        ByteBuffer byteBuffer = this.f21778c;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f21781g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean isEncrypted() {
        return a(1073741824);
    }

    public void resetSupplementalData(int i10) {
        ByteBuffer byteBuffer = this.f21781g;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            this.f21781g = ByteBuffer.allocate(i10);
        } else {
            this.f21781g.clear();
        }
    }

    public DecoderInputBuffer(int i10, int i11) {
        this.f21777b = new c();
        this.f21782h = i10;
        this.f21783i = i11;
    }
}
