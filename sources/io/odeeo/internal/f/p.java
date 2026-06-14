package io.odeeo.internal.f;

import io.odeeo.internal.f.f;
import io.odeeo.internal.s0.g0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class p extends l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f71803i = Float.floatToIntBits(Float.NaN);

    public static void a(int i10, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i10) * 4.656612875245797E-10d));
        if (iFloatToIntBits == f71803i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // io.odeeo.internal.f.l
    public f.a onConfigure(f.a aVar) throws f.b {
        int i10 = aVar.f71685c;
        if (g0.isEncodingHighResolutionPcm(i10)) {
            return i10 != 4 ? new f.a(aVar.f71683a, aVar.f71684b, 4) : f.a.f71682e;
        }
        throw new f.b(aVar);
    }

    @Override // io.odeeo.internal.f.l, io.odeeo.internal.f.f
    public void queueInput(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferA;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.f71737b.f71685c;
        if (i11 == 536870912) {
            byteBufferA = a((i10 / 3) * 4);
            while (iPosition < iLimit) {
                a(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferA);
                iPosition += 3;
            }
        } else {
            if (i11 != 805306368) {
                throw new IllegalStateException();
            }
            byteBufferA = a(i10);
            while (iPosition < iLimit) {
                a((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferA);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferA.flip();
    }
}
