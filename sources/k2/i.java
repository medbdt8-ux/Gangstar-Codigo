package k2;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import k2.f;

/* JADX INFO: loaded from: classes5.dex */
public class i extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f77409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteBuffer f77410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f77411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f77412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ByteBuffer[] f77413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f77414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f77415k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ByteBuffer f77416l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final f.a f77417m;

    public i(f.a aVar) {
        this.f77417m = aVar;
    }

    private static boolean b(int i10, int i11) {
        return i10 >= 0 && i11 >= 0 && (i11 <= 0 || i10 < Integer.MAX_VALUE / i11);
    }

    public void init(long j10, int i10, @Nullable ByteBuffer byteBuffer) {
        this.f77388b = j10;
        this.f77409e = i10;
        if (byteBuffer == null || !byteBuffer.hasRemaining()) {
            this.f77416l = null;
            return;
        }
        addFlag(268435456);
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBuffer2 = this.f77416l;
        if (byteBuffer2 == null || byteBuffer2.capacity() < iLimit) {
            this.f77416l = ByteBuffer.allocate(iLimit);
        } else {
            this.f77416l.clear();
        }
        this.f77416l.put(byteBuffer);
        this.f77416l.flip();
        byteBuffer.position(0);
    }

    public void initForPrivateFrame(int i10, int i11) {
        this.f77411g = i10;
        this.f77412h = i11;
    }

    public boolean initForYuvFrame(int i10, int i11, int i12, int i13, int i14) {
        this.f77411g = i10;
        this.f77412h = i11;
        this.f77415k = i14;
        int i15 = (int) ((((long) i11) + 1) / 2);
        if (b(i12, i11) && b(i13, i15)) {
            int i16 = i11 * i12;
            int i17 = i15 * i13;
            int i18 = (i17 * 2) + i16;
            if (b(i17, 2) && i18 >= i16) {
                ByteBuffer byteBuffer = this.f77410f;
                if (byteBuffer == null || byteBuffer.capacity() < i18) {
                    this.f77410f = ByteBuffer.allocateDirect(i18);
                } else {
                    this.f77410f.position(0);
                    this.f77410f.limit(i18);
                }
                if (this.f77413i == null) {
                    this.f77413i = new ByteBuffer[3];
                }
                ByteBuffer byteBuffer2 = this.f77410f;
                ByteBuffer[] byteBufferArr = this.f77413i;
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
                if (this.f77414j == null) {
                    this.f77414j = new int[3];
                }
                int[] iArr = this.f77414j;
                iArr[0] = i12;
                iArr[1] = i13;
                iArr[2] = i13;
                return true;
            }
        }
        return false;
    }

    @Override // k2.f
    public void release() {
        this.f77417m.releaseOutputBuffer(this);
    }
}
