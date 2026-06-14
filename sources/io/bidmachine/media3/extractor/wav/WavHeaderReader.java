package io.bidmachine.media3.extractor.wav;

import android.util.Pair;
import androidx.media3.extractor.WavUtil;
import e8.f;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class WavHeaderReader {

    private static final class ChunkHeader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f62877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f62878b;

        private ChunkHeader(int i10, long j10) {
            this.f62877a = i10;
            this.f62878b = j10;
        }

        public static ChunkHeader peek(f fVar, v vVar) throws IOException {
            fVar.peekFully(vVar.getData(), 0, 8);
            vVar.setPosition(0);
            return new ChunkHeader(vVar.readInt(), vVar.readLittleEndianUnsignedInt());
        }
    }

    private static ChunkHeader a(int i10, f fVar, v vVar) throws IOException {
        ChunkHeader chunkHeaderPeek = ChunkHeader.peek(fVar, vVar);
        while (chunkHeaderPeek.f62877a != i10) {
            Log.w("WavHeaderReader", "Ignoring unknown WAV chunk: " + chunkHeaderPeek.f62877a);
            long j10 = chunkHeaderPeek.f62878b;
            long j11 = 8 + j10;
            if (j10 % 2 != 0) {
                j11 = 9 + j10;
            }
            if (j11 > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Chunk is too large (~2GB+) to skip; id: " + chunkHeaderPeek.f62877a);
            }
            fVar.skipFully((int) j11);
            chunkHeaderPeek = ChunkHeader.peek(fVar, vVar);
        }
        return chunkHeaderPeek;
    }

    public static boolean checkFileType(f fVar) throws IOException {
        v vVar = new v(8);
        int i10 = ChunkHeader.peek(fVar, vVar).f62877a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        fVar.peekFully(vVar.getData(), 0, 4);
        vVar.setPosition(0);
        int i11 = vVar.readInt();
        if (i11 == 1463899717) {
            return true;
        }
        Log.e("WavHeaderReader", "Unsupported form type: " + i11);
        return false;
    }

    public static c readFormat(f fVar) throws IOException {
        byte[] bArr;
        v vVar = new v(16);
        ChunkHeader chunkHeaderA = a(WavUtil.FMT_FOURCC, fVar, vVar);
        Assertions.checkState(chunkHeaderA.f62878b >= 16);
        fVar.peekFully(vVar.getData(), 0, 16);
        vVar.setPosition(0);
        int littleEndianUnsignedShort = vVar.readLittleEndianUnsignedShort();
        int littleEndianUnsignedShort2 = vVar.readLittleEndianUnsignedShort();
        int littleEndianUnsignedIntToInt = vVar.readLittleEndianUnsignedIntToInt();
        int littleEndianUnsignedIntToInt2 = vVar.readLittleEndianUnsignedIntToInt();
        int littleEndianUnsignedShort3 = vVar.readLittleEndianUnsignedShort();
        int littleEndianUnsignedShort4 = vVar.readLittleEndianUnsignedShort();
        int i10 = ((int) chunkHeaderA.f62878b) - 16;
        if (i10 > 0) {
            byte[] bArr2 = new byte[i10];
            fVar.peekFully(bArr2, 0, i10);
            bArr = bArr2;
        } else {
            bArr = Util.f58031f;
        }
        fVar.skipFully((int) (fVar.getPeekPosition() - fVar.getPosition()));
        return new c(littleEndianUnsignedShort, littleEndianUnsignedShort2, littleEndianUnsignedIntToInt, littleEndianUnsignedIntToInt2, littleEndianUnsignedShort3, littleEndianUnsignedShort4, bArr);
    }

    public static long readRf64SampleDataSize(f fVar) throws IOException {
        v vVar = new v(8);
        ChunkHeader chunkHeaderPeek = ChunkHeader.peek(fVar, vVar);
        if (chunkHeaderPeek.f62877a != 1685272116) {
            fVar.resetPeekPosition();
            return -1L;
        }
        fVar.advancePeekPosition(8);
        vVar.setPosition(0);
        fVar.peekFully(vVar.getData(), 0, 8);
        long littleEndianLong = vVar.readLittleEndianLong();
        fVar.skipFully(((int) chunkHeaderPeek.f62878b) + 8);
        return littleEndianLong;
    }

    public static Pair<Long, Long> skipToSampleData(f fVar) throws IOException {
        fVar.resetPeekPosition();
        ChunkHeader chunkHeaderA = a(1684108385, fVar, new v(8));
        fVar.skipFully(8);
        return Pair.create(Long.valueOf(fVar.getPosition()), Long.valueOf(chunkHeaderA.f62878b));
    }
}
