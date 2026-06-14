package com.google.android.exoplayer2.extractor.avi;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.avi.AviExtractor;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes5.dex */
final class StreamFormatChunk implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Format f22004a;

    public StreamFormatChunk(Format format) {
        this.f22004a = format;
    }

    private static String a(int i10) {
        switch (i10) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return "video/mp4v-es";
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return MimeTypes.VIDEO_MP42;
            case 859066445:
                return MimeTypes.VIDEO_MP43;
            case 1196444237:
            case 1735420525:
                return MimeTypes.VIDEO_MJPEG;
            default:
                return null;
        }
    }

    private static String b(int i10) {
        if (i10 == 1) {
            return "audio/raw";
        }
        if (i10 == 85) {
            return "audio/mpeg";
        }
        if (i10 == 255) {
            return "audio/mp4a-latm";
        }
        if (i10 == 8192) {
            return "audio/ac3";
        }
        if (i10 != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    private static a c(q qVar) {
        qVar.skipBytes(4);
        int littleEndianInt = qVar.readLittleEndianInt();
        int littleEndianInt2 = qVar.readLittleEndianInt();
        qVar.skipBytes(4);
        int littleEndianInt3 = qVar.readLittleEndianInt();
        String strA = a(littleEndianInt3);
        if (strA != null) {
            Format.b bVar = new Format.b();
            bVar.setWidth(littleEndianInt).setHeight(littleEndianInt2).setSampleMimeType(strA);
            return new StreamFormatChunk(bVar.build());
        }
        Log.w("StreamFormatChunk", "Ignoring track with unsupported compression " + littleEndianInt3);
        return null;
    }

    private static a d(q qVar) {
        int littleEndianUnsignedShort = qVar.readLittleEndianUnsignedShort();
        String strB = b(littleEndianUnsignedShort);
        if (strB == null) {
            Log.w("StreamFormatChunk", "Ignoring track with unsupported format tag " + littleEndianUnsignedShort);
            return null;
        }
        int littleEndianUnsignedShort2 = qVar.readLittleEndianUnsignedShort();
        int littleEndianInt = qVar.readLittleEndianInt();
        qVar.skipBytes(6);
        int pcmEncoding = Util.getPcmEncoding(qVar.readUnsignedShort());
        int littleEndianUnsignedShort3 = qVar.readLittleEndianUnsignedShort();
        byte[] bArr = new byte[littleEndianUnsignedShort3];
        qVar.readBytes(bArr, 0, littleEndianUnsignedShort3);
        Format.b bVar = new Format.b();
        bVar.setSampleMimeType(strB).setChannelCount(littleEndianUnsignedShort2).setSampleRate(littleEndianInt);
        if ("audio/raw".equals(strB) && pcmEncoding != 0) {
            bVar.setPcmEncoding(pcmEncoding);
        }
        if ("audio/mp4a-latm".equals(strB) && littleEndianUnsignedShort3 > 0) {
            bVar.setInitializationData(ImmutableList.of(bArr));
        }
        return new StreamFormatChunk(bVar.build());
    }

    @Nullable
    public static a parseFrom(int i10, q qVar) {
        if (i10 == 2) {
            return c(qVar);
        }
        if (i10 == 1) {
            return d(qVar);
        }
        Log.w("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + Util.getTrackTypeString(i10));
        return null;
    }

    @Override // com.google.android.exoplayer2.extractor.avi.a
    public int getType() {
        return AviExtractor.FOURCC_strf;
    }
}
