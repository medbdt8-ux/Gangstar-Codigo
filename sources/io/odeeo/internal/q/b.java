package io.odeeo.internal.q;

import androidx.annotation.Nullable;
import io.odeeo.internal.i.m;
import io.odeeo.internal.i.n;
import io.odeeo.internal.i.o;
import io.odeeo.internal.i.p;
import io.odeeo.internal.i.v;
import io.odeeo.internal.q.h;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.x;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public p f73970n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public a f73971o;

    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p f73972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p.a f73973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f73974c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f73975d = -1;

        public a(p pVar, p.a aVar) {
            this.f73972a = pVar;
            this.f73973b = aVar;
        }

        @Override // io.odeeo.internal.q.f
        public v createSeekMap() {
            io.odeeo.internal.s0.a.checkState(this.f73974c != -1);
            return new o(this.f73972a, this.f73974c);
        }

        @Override // io.odeeo.internal.q.f
        public long read(io.odeeo.internal.i.i iVar) {
            long j10 = this.f73975d;
            if (j10 < 0) {
                return -1L;
            }
            long j11 = -(j10 + 2);
            this.f73975d = -1L;
            return j11;
        }

        public void setFirstFrameOffset(long j10) {
            this.f73974c = j10;
        }

        @Override // io.odeeo.internal.q.f
        public void startSeek(long j10) {
            long[] jArr = this.f73973b.f72554a;
            this.f73975d = jArr[g0.binarySearchFloor(jArr, j10, true, true)];
        }
    }

    public static boolean verifyBitstreamType(x xVar) {
        return xVar.bytesLeft() >= 5 && xVar.readUnsignedByte() == 127 && xVar.readUnsignedInt() == 1179402563;
    }

    @Override // io.odeeo.internal.q.h
    public void a(boolean z10) {
        super.a(z10);
        if (z10) {
            this.f73970n = null;
            this.f73971o = null;
        }
    }

    public final int b(x xVar) {
        int i10 = (xVar.getData()[2] & 255) >> 4;
        if (i10 == 6 || i10 == 7) {
            xVar.skipBytes(4);
            xVar.readUtf8EncodedLong();
        }
        int frameBlockSizeSamplesFromKey = m.readFrameBlockSizeSamplesFromKey(xVar, i10);
        xVar.setPosition(0);
        return frameBlockSizeSamplesFromKey;
    }

    public static boolean a(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // io.odeeo.internal.q.h
    public long a(x xVar) {
        if (a(xVar.getData())) {
            return b(xVar);
        }
        return -1L;
    }

    @Override // io.odeeo.internal.q.h
    public boolean a(x xVar, long j10, h.b bVar) {
        byte[] data = xVar.getData();
        p pVar = this.f73970n;
        if (pVar == null) {
            p pVar2 = new p(data, 17);
            this.f73970n = pVar2;
            bVar.f74011a = pVar2.getFormat(Arrays.copyOfRange(data, 9, xVar.limit()), null);
            return true;
        }
        if ((data[0] & 127) == 3) {
            p.a seekTableMetadataBlock = n.readSeekTableMetadataBlock(xVar);
            p pVarCopyWithSeekTable = pVar.copyWithSeekTable(seekTableMetadataBlock);
            this.f73970n = pVarCopyWithSeekTable;
            this.f73971o = new a(pVarCopyWithSeekTable, seekTableMetadataBlock);
            return true;
        }
        if (!a(data)) {
            return true;
        }
        a aVar = this.f73971o;
        if (aVar != null) {
            aVar.setFirstFrameOffset(j10);
            bVar.f74012b = this.f73971o;
        }
        io.odeeo.internal.s0.a.checkNotNull(bVar.f74011a);
        return false;
    }
}
