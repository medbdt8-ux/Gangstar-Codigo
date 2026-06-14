package io.odeeo.internal.g;

import androidx.annotation.Nullable;
import io.odeeo.internal.g.h;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class k extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f72075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public ByteBuffer f72076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f72077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f72078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public ByteBuffer[] f72079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public int[] f72080i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f72081j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public ByteBuffer f72082k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h.a<k> f72083l;

    public k(h.a<k> aVar) {
        this.f72083l = aVar;
    }

    public static boolean a(int i10, int i11) {
        return i10 >= 0 && i11 >= 0 && (i11 <= 0 || i10 < Integer.MAX_VALUE / i11);
    }

    public void init(long j10, int i10, @Nullable ByteBuffer byteBuffer) {
        this.f72054b = j10;
        this.f72075d = i10;
        if (byteBuffer == null || !byteBuffer.hasRemaining()) {
            this.f72082k = null;
            return;
        }
        addFlag(268435456);
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBuffer2 = this.f72082k;
        if (byteBuffer2 == null || byteBuffer2.capacity() < iLimit) {
            this.f72082k = ByteBuffer.allocate(iLimit);
        } else {
            this.f72082k.clear();
        }
        this.f72082k.put(byteBuffer);
        this.f72082k.flip();
        byteBuffer.position(0);
    }

    public void initForPrivateFrame(int i10, int i11) {
        this.f72077f = i10;
        this.f72078g = i11;
    }

    public boolean initForYuvFrame(int i10, int i11, int i12, int i13, int i14) {
        this.f72077f = i10;
        this.f72078g = i11;
        this.f72081j = i14;
        int i15 = (int) ((((long) i11) + 1) / 2);
        if (a(i12, i11) && a(i13, i15)) {
            int i16 = i11 * i12;
            int i17 = i15 * i13;
            int i18 = (i17 * 2) + i16;
            if (a(i17, 2) && i18 >= i16) {
                ByteBuffer byteBuffer = this.f72076e;
                if (byteBuffer == null || byteBuffer.capacity() < i18) {
                    this.f72076e = ByteBuffer.allocateDirect(i18);
                } else {
                    this.f72076e.position(0);
                    this.f72076e.limit(i18);
                }
                if (this.f72079h == null) {
                    this.f72079h = new ByteBuffer[3];
                }
                ByteBuffer byteBuffer2 = this.f72076e;
                ByteBuffer[] byteBufferArr = this.f72079h;
                ByteBuffer byteBufferSlice = byteBuffer2.slice();
                byteBufferArr[0] = byteBufferSlice;
                byteBufferSlice.limit(i16);
                byteBuffer2.position(i16);
                ByteBuffer byteBufferSlice2 = byteBuffer2.slice();
                byteBufferArr[1] = byteBufferSlice2;
                byteBufferSlice2.limit(i17);
                byteBuffer2.position(i16 + i17);
                ByteBuffer byteBufferSlice3 = byteBuffer2.slice();
                byteBufferArr[2] = byteBufferSlice3;
                byteBufferSlice3.limit(i17);
                if (this.f72080i == null) {
                    this.f72080i = new int[3];
                }
                int[] iArr = this.f72080i;
                iArr[0] = i12;
                iArr[1] = i13;
                iArr[2] = i13;
                return true;
            }
        }
        return false;
    }

    @Override // io.odeeo.internal.g.h
    public void release() {
        this.f72083l.releaseOutputBuffer(this);
    }
}
