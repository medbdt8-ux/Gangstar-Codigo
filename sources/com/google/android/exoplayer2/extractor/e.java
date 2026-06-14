package com.google.android.exoplayer2.extractor;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.OpusUtil;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f22054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f22055i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f22056j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f22057k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Metadata f22058l;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f22059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f22060b;

        public a(long[] jArr, long[] jArr2) {
            this.f22059a = jArr;
            this.f22060b = jArr2;
        }
    }

    public e(byte[] bArr, int i10) {
        p pVar = new p(bArr);
        pVar.setPosition(i10 * 8);
        this.f22047a = pVar.readBits(16);
        this.f22048b = pVar.readBits(16);
        this.f22049c = pVar.readBits(24);
        this.f22050d = pVar.readBits(24);
        int bits = pVar.readBits(20);
        this.f22051e = bits;
        this.f22052f = c(bits);
        this.f22053g = pVar.readBits(3) + 1;
        int bits2 = pVar.readBits(5) + 1;
        this.f22054h = bits2;
        this.f22055i = b(bits2);
        this.f22056j = pVar.readBitsToLong(36);
        this.f22057k = null;
        this.f22058l = null;
    }

    private static Metadata a(List list, List list2) {
        Metadata vorbisComments = VorbisUtil.parseVorbisComments(list);
        if (vorbisComments == null && list2.isEmpty()) {
            return null;
        }
        return new Metadata((List<? extends Metadata.Entry>) list2).copyWithAppendedEntriesFrom(vorbisComments);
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
        if (i10 != 20) {
            return i10 != 24 ? -1 : 6;
        }
        return 5;
    }

    private static int c(int i10) {
        switch (i10) {
            case 8000:
                return 4;
            case AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND /* 16000 */:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case OpusUtil.SAMPLE_RATE /* 48000 */:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND /* 192000 */:
                return 3;
            default:
                return -1;
        }
    }

    public e copyWithPictureFrames(List<PictureFrame> list) {
        return new e(this.f22047a, this.f22048b, this.f22049c, this.f22050d, this.f22051e, this.f22053g, this.f22054h, this.f22056j, this.f22057k, getMetadataCopyWithAppendedEntriesFrom(new Metadata(list)));
    }

    public e copyWithSeekTable(@Nullable a aVar) {
        return new e(this.f22047a, this.f22048b, this.f22049c, this.f22050d, this.f22051e, this.f22053g, this.f22054h, this.f22056j, aVar, this.f22058l);
    }

    public e copyWithVorbisComments(List<String> list) {
        return new e(this.f22047a, this.f22048b, this.f22049c, this.f22050d, this.f22051e, this.f22053g, this.f22054h, this.f22056j, this.f22057k, getMetadataCopyWithAppendedEntriesFrom(VorbisUtil.parseVorbisComments(list)));
    }

    public long getApproxBytesPerFrame() {
        long j10;
        long j11;
        int i10 = this.f22050d;
        if (i10 > 0) {
            j10 = (((long) i10) + ((long) this.f22049c)) / 2;
            j11 = 1;
        } else {
            int i11 = this.f22047a;
            j10 = ((((i11 != this.f22048b || i11 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i11) * ((long) this.f22053g)) * ((long) this.f22054h)) / 8;
            j11 = 64;
        }
        return j10 + j11;
    }

    public int getDecodedBitrate() {
        return this.f22054h * this.f22051e * this.f22053g;
    }

    public long getDurationUs() {
        long j10 = this.f22056j;
        if (j10 == 0) {
            return -9223372036854775807L;
        }
        return (j10 * 1000000) / ((long) this.f22051e);
    }

    public Format getFormat(byte[] bArr, @Nullable Metadata metadata) {
        bArr[4] = -128;
        int i10 = this.f22050d;
        if (i10 <= 0) {
            i10 = -1;
        }
        return new Format.b().setSampleMimeType("audio/flac").setMaxInputSize(i10).setChannelCount(this.f22053g).setSampleRate(this.f22051e).setInitializationData(Collections.singletonList(bArr)).setMetadata(getMetadataCopyWithAppendedEntriesFrom(metadata)).build();
    }

    public int getMaxDecodedFrameSize() {
        return this.f22048b * this.f22053g * (this.f22054h / 8);
    }

    @Nullable
    public Metadata getMetadataCopyWithAppendedEntriesFrom(@Nullable Metadata metadata) {
        Metadata metadata2 = this.f22058l;
        return metadata2 == null ? metadata : metadata2.copyWithAppendedEntriesFrom(metadata);
    }

    public long getSampleNumber(long j10) {
        return Util.constrainValue((j10 * ((long) this.f22051e)) / 1000000, 0L, this.f22056j - 1);
    }

    public e(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, ArrayList<String> arrayList, ArrayList<PictureFrame> arrayList2) {
        this(i10, i11, i12, i13, i14, i15, i16, j10, (a) null, a(arrayList, arrayList2));
    }

    private e(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, a aVar, Metadata metadata) {
        this.f22047a = i10;
        this.f22048b = i11;
        this.f22049c = i12;
        this.f22050d = i13;
        this.f22051e = i14;
        this.f22052f = c(i14);
        this.f22053g = i15;
        this.f22054h = i16;
        this.f22055i = b(i16);
        this.f22056j = j10;
        this.f22057k = aVar;
        this.f22058l = metadata;
    }
}
