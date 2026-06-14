package io.odeeo.internal.f;

import androidx.annotation.Nullable;
import io.odeeo.internal.f.f;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class m extends l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public int[] f71744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public int[] f71745j;

    @Override // io.odeeo.internal.f.l
    public void b() {
        this.f71745j = this.f71744i;
    }

    @Override // io.odeeo.internal.f.l
    public void d() {
        this.f71745j = null;
        this.f71744i = null;
    }

    @Override // io.odeeo.internal.f.l
    public f.a onConfigure(f.a aVar) throws f.b {
        int[] iArr = this.f71744i;
        if (iArr == null) {
            return f.a.f71682e;
        }
        if (aVar.f71685c != 2) {
            throw new f.b(aVar);
        }
        boolean z10 = aVar.f71684b != iArr.length;
        int i10 = 0;
        while (i10 < iArr.length) {
            int i11 = iArr[i10];
            if (i11 >= aVar.f71684b) {
                throw new f.b(aVar);
            }
            z10 |= i11 != i10;
            i10++;
        }
        return z10 ? new f.a(aVar.f71683a, iArr.length, 2) : f.a.f71682e;
    }

    @Override // io.odeeo.internal.f.l, io.odeeo.internal.f.f
    public void queueInput(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) io.odeeo.internal.s0.a.checkNotNull(this.f71745j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferA = a(((iLimit - iPosition) / this.f71737b.f71686d) * this.f71738c.f71686d);
        while (iPosition < iLimit) {
            for (int i10 : iArr) {
                byteBufferA.putShort(byteBuffer.getShort((i10 * 2) + iPosition));
            }
            iPosition += this.f71737b.f71686d;
        }
        byteBuffer.position(iLimit);
        byteBufferA.flip();
    }

    public void setChannelMap(@Nullable int[] iArr) {
        this.f71744i = iArr;
    }
}
