package io.odeeo.internal.s;

import android.util.Pair;
import androidx.media3.extractor.WavUtil;
import io.odeeo.internal.d.g0;
import io.odeeo.internal.i.i;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.x;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f74846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f74847b;

        public a(int i10, long j10) {
            this.f74846a = i10;
            this.f74847b = j10;
        }

        public static a peek(i iVar, x xVar) throws IOException {
            iVar.peekFully(xVar.getData(), 0, 8);
            xVar.setPosition(0);
            return new a(xVar.readInt(), xVar.readLittleEndianUnsignedInt());
        }
    }

    public static a a(int i10, i iVar, x xVar) throws IOException {
        a aVarPeek = a.peek(iVar, xVar);
        while (aVarPeek.f74846a != i10) {
            p.w("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarPeek.f74846a);
            long j10 = aVarPeek.f74847b + 8;
            if (j10 > 2147483647L) {
                throw g0.createForUnsupportedContainerFeature("Chunk is too large (~2GB+) to skip; id: " + aVarPeek.f74846a);
            }
            iVar.skipFully((int) j10);
            aVarPeek = a.peek(iVar, xVar);
        }
        return aVarPeek;
    }

    public static boolean checkFileType(i iVar) throws IOException {
        x xVar = new x(8);
        int i10 = a.peek(iVar, xVar).f74846a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        iVar.peekFully(xVar.getData(), 0, 4);
        xVar.setPosition(0);
        int i11 = xVar.readInt();
        if (i11 == 1463899717) {
            return true;
        }
        p.e("WavHeaderReader", "Unsupported form type: " + i11);
        return false;
    }

    public static b readFormat(i iVar) throws IOException {
        byte[] bArr;
        x xVar = new x(16);
        a aVarA = a(WavUtil.FMT_FOURCC, iVar, xVar);
        io.odeeo.internal.s0.a.checkState(aVarA.f74847b >= 16);
        iVar.peekFully(xVar.getData(), 0, 16);
        xVar.setPosition(0);
        int littleEndianUnsignedShort = xVar.readLittleEndianUnsignedShort();
        int littleEndianUnsignedShort2 = xVar.readLittleEndianUnsignedShort();
        int littleEndianUnsignedIntToInt = xVar.readLittleEndianUnsignedIntToInt();
        int littleEndianUnsignedIntToInt2 = xVar.readLittleEndianUnsignedIntToInt();
        int littleEndianUnsignedShort3 = xVar.readLittleEndianUnsignedShort();
        int littleEndianUnsignedShort4 = xVar.readLittleEndianUnsignedShort();
        int i10 = ((int) aVarA.f74847b) - 16;
        if (i10 > 0) {
            byte[] bArr2 = new byte[i10];
            iVar.peekFully(bArr2, 0, i10);
            bArr = bArr2;
        } else {
            bArr = io.odeeo.internal.s0.g0.f74886f;
        }
        iVar.skipFully((int) (iVar.getPeekPosition() - iVar.getPosition()));
        return new b(littleEndianUnsignedShort, littleEndianUnsignedShort2, littleEndianUnsignedIntToInt, littleEndianUnsignedIntToInt2, littleEndianUnsignedShort3, littleEndianUnsignedShort4, bArr);
    }

    public static long readRf64SampleDataSize(i iVar) throws IOException {
        x xVar = new x(8);
        a aVarPeek = a.peek(iVar, xVar);
        if (aVarPeek.f74846a != 1685272116) {
            iVar.resetPeekPosition();
            return -1L;
        }
        iVar.advancePeekPosition(8);
        xVar.setPosition(0);
        iVar.peekFully(xVar.getData(), 0, 8);
        long littleEndianLong = xVar.readLittleEndianLong();
        iVar.skipFully(((int) aVarPeek.f74847b) + 8);
        return littleEndianLong;
    }

    public static Pair<Long, Long> skipToSampleData(i iVar) throws IOException {
        iVar.resetPeekPosition();
        a aVarA = a(1684108385, iVar, new x(8));
        iVar.skipFully(8);
        return Pair.create(Long.valueOf(iVar.getPosition()), Long.valueOf(aVarA.f74847b));
    }
}
