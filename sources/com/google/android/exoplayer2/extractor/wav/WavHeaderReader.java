package com.google.android.exoplayer2.extractor.wav;

import android.util.Pair;
import androidx.media3.extractor.WavUtil;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import l2.g;

/* JADX INFO: loaded from: classes5.dex */
final class WavHeaderReader {

    private static final class ChunkHeader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f22852b;

        private ChunkHeader(int i10, long j10) {
            this.f22851a = i10;
            this.f22852b = j10;
        }

        public static ChunkHeader peek(g gVar, q qVar) throws IOException {
            gVar.peekFully(qVar.getData(), 0, 8);
            qVar.setPosition(0);
            return new ChunkHeader(qVar.readInt(), qVar.readLittleEndianUnsignedInt());
        }
    }

    private static ChunkHeader a(int i10, g gVar, q qVar) throws IOException {
        ChunkHeader chunkHeaderPeek = ChunkHeader.peek(gVar, qVar);
        while (chunkHeaderPeek.f22851a != i10) {
            Log.w("WavHeaderReader", "Ignoring unknown WAV chunk: " + chunkHeaderPeek.f22851a);
            long j10 = chunkHeaderPeek.f22852b + 8;
            if (j10 > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Chunk is too large (~2GB+) to skip; id: " + chunkHeaderPeek.f22851a);
            }
            gVar.skipFully((int) j10);
            chunkHeaderPeek = ChunkHeader.peek(gVar, qVar);
        }
        return chunkHeaderPeek;
    }

    public static boolean checkFileType(g gVar) throws IOException {
        q qVar = new q(8);
        int i10 = ChunkHeader.peek(gVar, qVar).f22851a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        gVar.peekFully(qVar.getData(), 0, 4);
        qVar.setPosition(0);
        int i11 = qVar.readInt();
        if (i11 == 1463899717) {
            return true;
        }
        Log.e("WavHeaderReader", "Unsupported form type: " + i11);
        return false;
    }

    public static c readFormat(g gVar) throws IOException {
        byte[] bArr;
        q qVar = new q(16);
        ChunkHeader chunkHeaderA = a(WavUtil.FMT_FOURCC, gVar, qVar);
        Assertions.checkState(chunkHeaderA.f22852b >= 16);
        gVar.peekFully(qVar.getData(), 0, 16);
        qVar.setPosition(0);
        int littleEndianUnsignedShort = qVar.readLittleEndianUnsignedShort();
        int littleEndianUnsignedShort2 = qVar.readLittleEndianUnsignedShort();
        int littleEndianUnsignedIntToInt = qVar.readLittleEndianUnsignedIntToInt();
        int littleEndianUnsignedIntToInt2 = qVar.readLittleEndianUnsignedIntToInt();
        int littleEndianUnsignedShort3 = qVar.readLittleEndianUnsignedShort();
        int littleEndianUnsignedShort4 = qVar.readLittleEndianUnsignedShort();
        int i10 = ((int) chunkHeaderA.f22852b) - 16;
        if (i10 > 0) {
            byte[] bArr2 = new byte[i10];
            gVar.peekFully(bArr2, 0, i10);
            bArr = bArr2;
        } else {
            bArr = Util.f25292f;
        }
        gVar.skipFully((int) (gVar.getPeekPosition() - gVar.getPosition()));
        return new c(littleEndianUnsignedShort, littleEndianUnsignedShort2, littleEndianUnsignedIntToInt, littleEndianUnsignedIntToInt2, littleEndianUnsignedShort3, littleEndianUnsignedShort4, bArr);
    }

    public static long readRf64SampleDataSize(g gVar) throws IOException {
        q qVar = new q(8);
        ChunkHeader chunkHeaderPeek = ChunkHeader.peek(gVar, qVar);
        if (chunkHeaderPeek.f22851a != 1685272116) {
            gVar.resetPeekPosition();
            return -1L;
        }
        gVar.advancePeekPosition(8);
        qVar.setPosition(0);
        gVar.peekFully(qVar.getData(), 0, 8);
        long littleEndianLong = qVar.readLittleEndianLong();
        gVar.skipFully(((int) chunkHeaderPeek.f22852b) + 8);
        return littleEndianLong;
    }

    public static Pair<Long, Long> skipToSampleData(g gVar) throws IOException {
        gVar.resetPeekPosition();
        ChunkHeader chunkHeaderA = a(1684108385, gVar, new q(8));
        gVar.skipFully(8);
        return Pair.create(Long.valueOf(gVar.getPosition()), Long.valueOf(chunkHeaderA.f22852b));
    }
}
