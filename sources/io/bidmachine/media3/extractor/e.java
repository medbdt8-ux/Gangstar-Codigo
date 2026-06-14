package io.bidmachine.media3.extractor;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.u;
import io.bidmachine.media3.extractor.metadata.flac.PictureFrame;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f61663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f61664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f61665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f61666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f61667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f61668j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f61669k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final r f61670l;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f61671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f61672b;

        public a(long[] jArr, long[] jArr2) {
            this.f61671a = jArr;
            this.f61672b = jArr2;
        }
    }

    public e(byte[] bArr, int i10) {
        u uVar = new u(bArr);
        uVar.setPosition(i10 * 8);
        this.f61659a = uVar.readBits(16);
        this.f61660b = uVar.readBits(16);
        this.f61661c = uVar.readBits(24);
        this.f61662d = uVar.readBits(24);
        int bits = uVar.readBits(20);
        this.f61663e = bits;
        this.f61664f = c(bits);
        this.f61665g = uVar.readBits(3) + 1;
        int bits2 = uVar.readBits(5) + 1;
        this.f61666h = bits2;
        this.f61667i = b(bits2);
        this.f61668j = uVar.readBitsToLong(36);
        this.f61669k = null;
        this.f61670l = null;
    }

    private static r a(List list, List list2) {
        r vorbisComments = VorbisUtil.parseVorbisComments(list);
        if (vorbisComments == null && list2.isEmpty()) {
            return null;
        }
        return new r((List<? extends r.a>) list2).copyWithAppendedEntriesFrom(vorbisComments);
    }

    private static int b(int i10) {
        if (i10 == 8) {
            return 1;
        }
        if (i10 == 12) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 20) {
            return 5;
        }
        if (i10 != 24) {
            return i10 != 32 ? -1 : 7;
        }
        return 6;
    }

    private static int c(int i10) {
        switch (i10) {
            case 8000:
                return 4;
            case androidx.media3.extractor.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND /* 16000 */:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case androidx.media3.extractor.OpusUtil.SAMPLE_RATE /* 48000 */:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case androidx.media3.extractor.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND /* 192000 */:
                return 3;
            default:
                return -1;
        }
    }

    public e copyWithPictureFrames(List<PictureFrame> list) {
        return new e(this.f61659a, this.f61660b, this.f61661c, this.f61662d, this.f61663e, this.f61665g, this.f61666h, this.f61668j, this.f61669k, getMetadataCopyWithAppendedEntriesFrom(new r(list)));
    }

    public e copyWithSeekTable(@Nullable a aVar) {
        return new e(this.f61659a, this.f61660b, this.f61661c, this.f61662d, this.f61663e, this.f61665g, this.f61666h, this.f61668j, aVar, this.f61670l);
    }

    public e copyWithVorbisComments(List<String> list) {
        return new e(this.f61659a, this.f61660b, this.f61661c, this.f61662d, this.f61663e, this.f61665g, this.f61666h, this.f61668j, this.f61669k, getMetadataCopyWithAppendedEntriesFrom(VorbisUtil.parseVorbisComments(list)));
    }

    public long getApproxBytesPerFrame() {
        long j10;
        long j11;
        int i10 = this.f61662d;
        if (i10 > 0) {
            j10 = (((long) i10) + ((long) this.f61661c)) / 2;
            j11 = 1;
        } else {
            int i11 = this.f61659a;
            j10 = ((((i11 != this.f61660b || i11 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i11) * ((long) this.f61665g)) * ((long) this.f61666h)) / 8;
            j11 = 64;
        }
        return j10 + j11;
    }

    public int getDecodedBitrate() {
        return this.f61666h * this.f61663e * this.f61665g;
    }

    public long getDurationUs() {
        long j10 = this.f61668j;
        if (j10 == 0) {
            return -9223372036854775807L;
        }
        return (j10 * 1000000) / ((long) this.f61663e);
    }

    public Format getFormat(byte[] bArr, @Nullable r rVar) {
        bArr[4] = -128;
        int i10 = this.f61662d;
        if (i10 <= 0) {
            i10 = -1;
        }
        return new Format.b().setSampleMimeType("audio/flac").setMaxInputSize(i10).setChannelCount(this.f61665g).setSampleRate(this.f61663e).setPcmEncoding(Util.getPcmEncoding(this.f61666h)).setInitializationData(Collections.singletonList(bArr)).setMetadata(getMetadataCopyWithAppendedEntriesFrom(rVar)).build();
    }

    public int getMaxDecodedFrameSize() {
        return this.f61660b * this.f61665g * (this.f61666h / 8);
    }

    @Nullable
    public r getMetadataCopyWithAppendedEntriesFrom(@Nullable r rVar) {
        r rVar2 = this.f61670l;
        return rVar2 == null ? rVar : rVar2.copyWithAppendedEntriesFrom(rVar);
    }

    public long getSampleNumber(long j10) {
        return Util.constrainValue((j10 * ((long) this.f61663e)) / 1000000, 0L, this.f61668j - 1);
    }

    public e(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, ArrayList<String> arrayList, ArrayList<PictureFrame> arrayList2) {
        this(i10, i11, i12, i13, i14, i15, i16, j10, (a) null, a(arrayList, arrayList2));
    }

    private e(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, a aVar, r rVar) {
        this.f61659a = i10;
        this.f61660b = i11;
        this.f61661c = i12;
        this.f61662d = i13;
        this.f61663e = i14;
        this.f61664f = c(i14);
        this.f61665g = i15;
        this.f61666h = i16;
        this.f61667i = b(i16);
        this.f61668j = j10;
        this.f61669k = aVar;
        this.f61670l = rVar;
    }
}
