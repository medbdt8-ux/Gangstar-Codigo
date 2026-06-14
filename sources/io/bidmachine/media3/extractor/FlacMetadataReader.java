package io.bidmachine.media3.extractor;

import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.u;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.e;
import io.bidmachine.media3.extractor.metadata.flac.PictureFrame;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class FlacMetadataReader {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e f61546a;

        public a(@Nullable e eVar) {
            this.f61546a = eVar;
        }
    }

    private static e.a a(e8.f fVar, int i10) throws IOException {
        v vVar = new v(i10);
        fVar.readFully(vVar.getData(), 0, i10);
        return readSeekTableMetadataBlock(vVar);
    }

    private static e b(e8.f fVar) throws IOException {
        byte[] bArr = new byte[38];
        fVar.readFully(bArr, 0, 38);
        return new e(bArr, 4);
    }

    private static List c(e8.f fVar, int i10) throws IOException {
        v vVar = new v(i10);
        fVar.readFully(vVar.getData(), 0, i10);
        vVar.skipBytes(4);
        return Arrays.asList(VorbisUtil.readVorbisCommentHeader(vVar, false, false).f61577b);
    }

    public static boolean checkAndPeekStreamMarker(e8.f fVar) throws IOException {
        v vVar = new v(4);
        fVar.peekFully(vVar.getData(), 0, 4);
        return vVar.readUnsignedInt() == 1716281667;
    }

    public static int getFrameStartMarker(e8.f fVar) throws IOException {
        fVar.resetPeekPosition();
        v vVar = new v(2);
        fVar.peekFully(vVar.getData(), 0, 2);
        int unsignedShort = vVar.readUnsignedShort();
        if ((unsignedShort >> 2) == 16382) {
            fVar.resetPeekPosition();
            return unsignedShort;
        }
        fVar.resetPeekPosition();
        throw ParserException.createForMalformedContainer("First frame does not start with sync code.", null);
    }

    @Nullable
    public static r peekId3Metadata(e8.f fVar, boolean z10) throws IOException {
        r rVarPeekId3Data = new e8.l().peekId3Data(fVar, z10 ? null : q8.h.f81979b);
        if (rVarPeekId3Data == null || rVarPeekId3Data.length() == 0) {
            return null;
        }
        return rVarPeekId3Data;
    }

    @Nullable
    public static r readId3Metadata(e8.f fVar, boolean z10) throws IOException {
        fVar.resetPeekPosition();
        long peekPosition = fVar.getPeekPosition();
        r rVarPeekId3Metadata = peekId3Metadata(fVar, z10);
        fVar.skipFully((int) (fVar.getPeekPosition() - peekPosition));
        return rVarPeekId3Metadata;
    }

    public static boolean readMetadataBlock(e8.f fVar, a aVar) throws IOException {
        fVar.resetPeekPosition();
        u uVar = new u(new byte[4]);
        fVar.peekFully(uVar.f58120a, 0, 4);
        boolean bit = uVar.readBit();
        int bits = uVar.readBits(7);
        int bits2 = uVar.readBits(24) + 4;
        if (bits == 0) {
            aVar.f61546a = b(fVar);
        } else {
            e eVar = aVar.f61546a;
            if (eVar == null) {
                throw new IllegalArgumentException();
            }
            if (bits == 3) {
                aVar.f61546a = eVar.copyWithSeekTable(a(fVar, bits2));
            } else if (bits == 4) {
                aVar.f61546a = eVar.copyWithVorbisComments(c(fVar, bits2));
            } else if (bits == 6) {
                v vVar = new v(bits2);
                fVar.readFully(vVar.getData(), 0, bits2);
                vVar.skipBytes(4);
                aVar.f61546a = eVar.copyWithPictureFrames(ImmutableList.of(PictureFrame.fromPictureBlock(vVar)));
            } else {
                fVar.skipFully(bits2);
            }
        }
        return bit;
    }

    public static e.a readSeekTableMetadataBlock(v vVar) {
        vVar.skipBytes(1);
        int unsignedInt24 = vVar.readUnsignedInt24();
        long position = ((long) vVar.getPosition()) + ((long) unsignedInt24);
        int i10 = unsignedInt24 / 18;
        long[] jArrCopyOf = new long[i10];
        long[] jArrCopyOf2 = new long[i10];
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                break;
            }
            long j10 = vVar.readLong();
            if (j10 == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                break;
            }
            jArrCopyOf[i11] = j10;
            jArrCopyOf2[i11] = vVar.readLong();
            vVar.skipBytes(2);
            i11++;
        }
        vVar.skipBytes((int) (position - ((long) vVar.getPosition())));
        return new e.a(jArrCopyOf, jArrCopyOf2);
    }

    public static void readStreamMarker(e8.f fVar) throws IOException {
        v vVar = new v(4);
        fVar.readFully(vVar.getData(), 0, 4);
        if (vVar.readUnsignedInt() != 1716281667) {
            throw ParserException.createForMalformedContainer("Failed to read FLAC stream marker.", null);
        }
    }
}
