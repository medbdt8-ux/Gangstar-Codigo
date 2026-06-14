package io.odeeo.internal.i;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.OpusUtil;
import com.ironsource.C3411b4;
import io.odeeo.internal.d.t;
import io.odeeo.internal.s0.g0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f72542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f72543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f72544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f72545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f72546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f72547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f72548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f72549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f72550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f72551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final a f72552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final io.odeeo.internal.u.a f72553l;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f72554a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f72555b;

        public a(long[] jArr, long[] jArr2) {
            this.f72554a = jArr;
            this.f72555b = jArr2;
        }
    }

    public p(byte[] bArr, int i10) {
        io.odeeo.internal.s0.w wVar = new io.odeeo.internal.s0.w(bArr);
        wVar.setPosition(i10 * 8);
        this.f72542a = wVar.readBits(16);
        this.f72543b = wVar.readBits(16);
        this.f72544c = wVar.readBits(24);
        this.f72545d = wVar.readBits(24);
        int bits = wVar.readBits(20);
        this.f72546e = bits;
        this.f72547f = b(bits);
        this.f72548g = wVar.readBits(3) + 1;
        int bits2 = wVar.readBits(5) + 1;
        this.f72549h = bits2;
        this.f72550i = a(bits2);
        this.f72551j = wVar.readBitsToLong(36);
        this.f72552k = null;
        this.f72553l = null;
    }

    public static int a(int i10) {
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

    public static int b(int i10) {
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

    public p copyWithPictureFrames(List<io.odeeo.internal.x.a> list) {
        return new p(this.f72542a, this.f72543b, this.f72544c, this.f72545d, this.f72546e, this.f72548g, this.f72549h, this.f72551j, this.f72552k, getMetadataCopyWithAppendedEntriesFrom(a(Collections.emptyList(), list)));
    }

    public p copyWithSeekTable(@Nullable a aVar) {
        return new p(this.f72542a, this.f72543b, this.f72544c, this.f72545d, this.f72546e, this.f72548g, this.f72549h, this.f72551j, aVar, this.f72553l);
    }

    public p copyWithVorbisComments(List<String> list) {
        return new p(this.f72542a, this.f72543b, this.f72544c, this.f72545d, this.f72546e, this.f72548g, this.f72549h, this.f72551j, this.f72552k, getMetadataCopyWithAppendedEntriesFrom(a(list, Collections.emptyList())));
    }

    public long getApproxBytesPerFrame() {
        long j10;
        long j11;
        int i10 = this.f72545d;
        if (i10 > 0) {
            j10 = (((long) i10) + ((long) this.f72544c)) / 2;
            j11 = 1;
        } else {
            int i11 = this.f72542a;
            j10 = ((((i11 != this.f72543b || i11 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i11) * ((long) this.f72548g)) * ((long) this.f72549h)) / 8;
            j11 = 64;
        }
        return j10 + j11;
    }

    public int getDecodedBitrate() {
        return this.f72549h * this.f72546e * this.f72548g;
    }

    public long getDurationUs() {
        long j10 = this.f72551j;
        if (j10 == 0) {
            return -9223372036854775807L;
        }
        return (j10 * 1000000) / ((long) this.f72546e);
    }

    public io.odeeo.internal.d.t getFormat(byte[] bArr, @Nullable io.odeeo.internal.u.a aVar) {
        bArr[4] = -128;
        int i10 = this.f72545d;
        if (i10 <= 0) {
            i10 = -1;
        }
        return new t.b().setSampleMimeType("audio/flac").setMaxInputSize(i10).setChannelCount(this.f72548g).setSampleRate(this.f72546e).setInitializationData(Collections.singletonList(bArr)).setMetadata(getMetadataCopyWithAppendedEntriesFrom(aVar)).build();
    }

    public int getMaxDecodedFrameSize() {
        return this.f72543b * this.f72548g * (this.f72549h / 8);
    }

    @Nullable
    public io.odeeo.internal.u.a getMetadataCopyWithAppendedEntriesFrom(@Nullable io.odeeo.internal.u.a aVar) {
        io.odeeo.internal.u.a aVar2 = this.f72553l;
        return aVar2 == null ? aVar : aVar2.copyWithAppendedEntriesFrom(aVar);
    }

    public long getSampleNumber(long j10) {
        return g0.constrainValue((j10 * ((long) this.f72546e)) / 1000000, 0L, this.f72551j - 1);
    }

    @Nullable
    public static io.odeeo.internal.u.a a(List<String> list, List<io.odeeo.internal.x.a> list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            String[] strArrSplitAtFirst = g0.splitAtFirst(str, C3411b4.j.f36696b);
            if (strArrSplitAtFirst.length != 2) {
                io.odeeo.internal.s0.p.w("FlacStreamMetadata", "Failed to parse Vorbis comment: " + str);
            } else {
                arrayList.add(new io.odeeo.internal.x.b(strArrSplitAtFirst[0], strArrSplitAtFirst[1]));
            }
        }
        arrayList.addAll(list2);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new io.odeeo.internal.u.a(arrayList);
    }

    public p(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, ArrayList<String> arrayList, ArrayList<io.odeeo.internal.x.a> arrayList2) {
        this(i10, i11, i12, i13, i14, i15, i16, j10, (a) null, a(arrayList, arrayList2));
    }

    public p(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, @Nullable a aVar, @Nullable io.odeeo.internal.u.a aVar2) {
        this.f72542a = i10;
        this.f72543b = i11;
        this.f72544c = i12;
        this.f72545d = i13;
        this.f72546e = i14;
        this.f72547f = b(i14);
        this.f72548g = i15;
        this.f72549h = i16;
        this.f72550i = a(i16);
        this.f72551j = j10;
        this.f72552k = aVar;
        this.f72553l = aVar2;
    }
}
