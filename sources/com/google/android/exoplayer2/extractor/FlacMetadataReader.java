package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.e;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.util.p;
import com.google.android.exoplayer2.util.q;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import l2.m;

/* JADX INFO: loaded from: classes5.dex */
public final class FlacMetadataReader {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e f21963a;

        public a(@Nullable e eVar) {
            this.f21963a = eVar;
        }
    }

    private static e.a a(l2.g gVar, int i10) throws IOException {
        q qVar = new q(i10);
        gVar.readFully(qVar.getData(), 0, i10);
        return readSeekTableMetadataBlock(qVar);
    }

    private static e b(l2.g gVar) throws IOException {
        byte[] bArr = new byte[38];
        gVar.readFully(bArr, 0, 38);
        return new e(bArr, 4);
    }

    private static List c(l2.g gVar, int i10) throws IOException {
        q qVar = new q(i10);
        gVar.readFully(qVar.getData(), 0, i10);
        qVar.skipBytes(4);
        return Arrays.asList(VorbisUtil.readVorbisCommentHeader(qVar, false, false).f21970b);
    }

    public static boolean checkAndPeekStreamMarker(l2.g gVar) throws IOException {
        q qVar = new q(4);
        gVar.peekFully(qVar.getData(), 0, 4);
        return qVar.readUnsignedInt() == 1716281667;
    }

    public static int getFrameStartMarker(l2.g gVar) throws IOException {
        gVar.resetPeekPosition();
        q qVar = new q(2);
        gVar.peekFully(qVar.getData(), 0, 2);
        int unsignedShort = qVar.readUnsignedShort();
        if ((unsignedShort >> 2) == 16382) {
            gVar.resetPeekPosition();
            return unsignedShort;
        }
        gVar.resetPeekPosition();
        throw ParserException.createForMalformedContainer("First frame does not start with sync code.", null);
    }

    @Nullable
    public static Metadata peekId3Metadata(l2.g gVar, boolean z10) throws IOException {
        Metadata metadataPeekId3Data = new m().peekId3Data(gVar, z10 ? null : t2.b.f82595b);
        if (metadataPeekId3Data == null || metadataPeekId3Data.length() == 0) {
            return null;
        }
        return metadataPeekId3Data;
    }

    @Nullable
    public static Metadata readId3Metadata(l2.g gVar, boolean z10) throws IOException {
        gVar.resetPeekPosition();
        long peekPosition = gVar.getPeekPosition();
        Metadata metadataPeekId3Metadata = peekId3Metadata(gVar, z10);
        gVar.skipFully((int) (gVar.getPeekPosition() - peekPosition));
        return metadataPeekId3Metadata;
    }

    public static boolean readMetadataBlock(l2.g gVar, a aVar) throws IOException {
        gVar.resetPeekPosition();
        p pVar = new p(new byte[4]);
        gVar.peekFully(pVar.f25346a, 0, 4);
        boolean bit = pVar.readBit();
        int bits = pVar.readBits(7);
        int bits2 = pVar.readBits(24) + 4;
        if (bits == 0) {
            aVar.f21963a = b(gVar);
        } else {
            e eVar = aVar.f21963a;
            if (eVar == null) {
                throw new IllegalArgumentException();
            }
            if (bits == 3) {
                aVar.f21963a = eVar.copyWithSeekTable(a(gVar, bits2));
            } else if (bits == 4) {
                aVar.f21963a = eVar.copyWithVorbisComments(c(gVar, bits2));
            } else if (bits == 6) {
                q qVar = new q(bits2);
                gVar.readFully(qVar.getData(), 0, bits2);
                qVar.skipBytes(4);
                aVar.f21963a = eVar.copyWithPictureFrames(ImmutableList.of(PictureFrame.fromPictureBlock(qVar)));
            } else {
                gVar.skipFully(bits2);
            }
        }
        return bit;
    }

    public static e.a readSeekTableMetadataBlock(q qVar) {
        qVar.skipBytes(1);
        int unsignedInt24 = qVar.readUnsignedInt24();
        long position = ((long) qVar.getPosition()) + ((long) unsignedInt24);
        int i10 = unsignedInt24 / 18;
        long[] jArrCopyOf = new long[i10];
        long[] jArrCopyOf2 = new long[i10];
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                break;
            }
            long j10 = qVar.readLong();
            if (j10 == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                break;
            }
            jArrCopyOf[i11] = j10;
            jArrCopyOf2[i11] = qVar.readLong();
            qVar.skipBytes(2);
            i11++;
        }
        qVar.skipBytes((int) (position - ((long) qVar.getPosition())));
        return new e.a(jArrCopyOf, jArrCopyOf2);
    }

    public static void readStreamMarker(l2.g gVar) throws IOException {
        q qVar = new q(4);
        gVar.readFully(qVar.getData(), 0, 4);
        if (qVar.readUnsignedInt() != 1716281667) {
            throw ParserException.createForMalformedContainer("Failed to read FLAC stream marker.", null);
        }
    }
}
