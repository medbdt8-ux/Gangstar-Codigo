package com.google.android.exoplayer2.extractor.ogg;

import com.applovin.shadow.okio.Utf8;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.extractor.VorbisUtil;
import com.google.android.exoplayer2.extractor.ogg.g;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.q;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class OpusReader extends g {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f22428o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f22429p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f22430n;

    OpusReader() {
    }

    private long n(byte[] bArr) {
        int i10;
        byte b10 = bArr[0];
        int i11 = b10 & 255;
        int i12 = b10 & 3;
        if (i12 != 0) {
            i10 = 2;
            if (i12 != 1 && i12 != 2) {
                i10 = bArr[1] & Utf8.REPLACEMENT_BYTE;
            }
        } else {
            i10 = 1;
        }
        int i13 = i11 >> 3;
        int i14 = i13 & 3;
        return ((long) i10) * ((long) (i13 >= 16 ? 2500 << i14 : i13 >= 12 ? 10000 << (i13 & 1) : i14 == 3 ? 60000 : 10000 << i14));
    }

    private static boolean o(q qVar, byte[] bArr) {
        if (qVar.bytesLeft() < bArr.length) {
            return false;
        }
        int position = qVar.getPosition();
        byte[] bArr2 = new byte[bArr.length];
        qVar.readBytes(bArr2, 0, bArr.length);
        qVar.setPosition(position);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean verifyBitstreamType(q qVar) {
        return o(qVar, f22428o);
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    protected long f(q qVar) {
        return c(n(qVar.getData()));
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    protected boolean h(q qVar, long j10, g.b bVar) {
        if (o(qVar, f22428o)) {
            byte[] bArrCopyOf = Arrays.copyOf(qVar.getData(), qVar.limit());
            int channelCount = OpusUtil.getChannelCount(bArrCopyOf);
            List<byte[]> listBuildInitializationData = OpusUtil.buildInitializationData(bArrCopyOf);
            if (bVar.f22487a != null) {
                return true;
            }
            bVar.f22487a = new Format.b().setSampleMimeType("audio/opus").setChannelCount(channelCount).setSampleRate(androidx.media3.extractor.OpusUtil.SAMPLE_RATE).setInitializationData(listBuildInitializationData).build();
            return true;
        }
        byte[] bArr = f22429p;
        if (!o(qVar, bArr)) {
            Assertions.checkStateNotNull(bVar.f22487a);
            return false;
        }
        Assertions.checkStateNotNull(bVar.f22487a);
        if (this.f22430n) {
            return true;
        }
        this.f22430n = true;
        qVar.skipBytes(bArr.length);
        Metadata vorbisComments = VorbisUtil.parseVorbisComments(ImmutableList.copyOf(VorbisUtil.readVorbisCommentHeader(qVar, false, false).f21970b));
        if (vorbisComments == null) {
            return true;
        }
        bVar.f22487a = bVar.f22487a.buildUpon().setMetadata(vorbisComments.copyWithAppendedEntriesFrom(bVar.f22487a.f21096k)).build();
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f22430n = false;
        }
    }
}
