package q7;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import q7.e;

/* JADX INFO: loaded from: classes9.dex */
public class g extends e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f81947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f81948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f81949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f81950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ByteBuffer[] f81951j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f81952k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f81953l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ByteBuffer f81954m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final e.a f81955n;

    public g(e.a aVar) {
        this.f81955n = aVar;
    }

    private static boolean b(int i10, int i11) {
        return i10 >= 0 && i11 >= 0 && (i11 <= 0 || i10 < Integer.MAX_VALUE / i11);
    }

    public void init(long j10, int i10, @Nullable ByteBuffer byteBuffer) {
        this.f81929b = j10;
        this.f81947f = i10;
        if (byteBuffer == null || !byteBuffer.hasRemaining()) {
            this.f81954m = null;
            return;
        }
        addFlag(268435456);
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBuffer2 = this.f81954m;
        if (byteBuffer2 == null || byteBuffer2.capacity() < iLimit) {
            this.f81954m = ByteBuffer.allocate(iLimit);
        } else {
            this.f81954m.clear();
        }
        this.f81954m.put(byteBuffer);
        this.f81954m.flip();
        byteBuffer.position(0);
    }

    public void initForPrivateFrame(int i10, int i11) {
        this.f81949h = i10;
        this.f81950i = i11;
    }

    public boolean initForYuvFrame(int i10, int i11, int i12, int i13, int i14) {
        this.f81949h = i10;
        this.f81950i = i11;
        this.f81953l = i14;
        int i15 = (int) ((((long) i11) + 1) / 2);
        if (b(i12, i11) && b(i13, i15)) {
            int i16 = i11 * i12;
            int i17 = i15 * i13;
            int i18 = (i17 * 2) + i16;
            if (b(i17, 2) && i18 >= i16) {
                ByteBuffer byteBuffer = this.f81948g;
                if (byteBuffer == null || byteBuffer.capacity() < i18) {
                    this.f81948g = ByteBuffer.allocateDirect(i18);
                } else {
                    this.f81948g.position(0);
                    this.f81948g.limit(i18);
                }
                if (this.f81951j == null) {
                    this.f81951j = new ByteBuffer[3];
                }
                ByteBuffer byteBuffer2 = this.f81948g;
                ByteBuffer[] byteBufferArr = this.f81951j;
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
                if (this.f81952k == null) {
                    this.f81952k = new int[3];
                }
                int[] iArr = this.f81952k;
                iArr[0] = i12;
                iArr[1] = i13;
                iArr[2] = i13;
                return true;
            }
        }
        return false;
    }

    @Override // q7.e
    public void release() {
        this.f81955n.releaseOutputBuffer(this);
    }
}
