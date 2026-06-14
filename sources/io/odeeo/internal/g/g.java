package io.odeeo.internal.g;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.r;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class g extends io.odeeo.internal.g.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f72045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public ByteBuffer f72046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f72047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f72048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public ByteBuffer f72049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f72050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f72051h;

    public static final class a extends IllegalStateException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f72053b;

        public a(int i10, int i11) {
            super("Buffer too small (" + i10 + " < " + i11 + ")");
            this.f72052a = i10;
            this.f72053b = i11;
        }
    }

    static {
        r.registerModule("goog.exo.decoder");
    }

    public g(int i10) {
        this(i10, 0);
    }

    public static g newNoDataInstance() {
        return new g(0);
    }

    public final ByteBuffer b(int i10) {
        int i11 = this.f72050g;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f72046c;
        throw new a(byteBuffer == null ? 0 : byteBuffer.capacity(), i10);
    }

    @Override // io.odeeo.internal.g.a
    public void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.f72046c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f72049f;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f72047d = false;
    }

    public void ensureSpaceForWrite(int i10) {
        int i11 = i10 + this.f72051h;
        ByteBuffer byteBuffer = this.f72046c;
        if (byteBuffer == null) {
            this.f72046c = b(i11);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i12 = i11 + iPosition;
        if (iCapacity >= i12) {
            this.f72046c = byteBuffer;
            return;
        }
        ByteBuffer byteBufferB = b(i12);
        byteBufferB.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferB.put(byteBuffer);
        }
        this.f72046c = byteBufferB;
    }

    public final void flip() {
        ByteBuffer byteBuffer = this.f72046c;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f72049f;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean isEncrypted() {
        return a(1073741824);
    }

    public void resetSupplementalData(int i10) {
        ByteBuffer byteBuffer = this.f72049f;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            this.f72049f = ByteBuffer.allocate(i10);
        } else {
            this.f72049f.clear();
        }
    }

    public g(int i10, int i11) {
        this.f72045b = new c();
        this.f72050g = i10;
        this.f72051h = i11;
    }
}
