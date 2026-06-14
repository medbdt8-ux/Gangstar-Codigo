package io.bidmachine.media3.extractor.mp3;

import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.MpegAudioUtil;

/* JADX INFO: loaded from: classes9.dex */
final class XingFrame {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MpegAudioUtil.a f61862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f61863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f61864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f61866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f61867f;

    private XingFrame(MpegAudioUtil.a aVar, long j10, long j11, long[] jArr, int i10, int i11) {
        this.f61862a = new MpegAudioUtil.a(aVar);
        this.f61863b = j10;
        this.f61864c = j11;
        this.f61867f = jArr;
        this.f61865d = i10;
        this.f61866e = i11;
    }

    public static XingFrame parse(MpegAudioUtil.a aVar, v vVar) {
        long[] jArr;
        int i10;
        int i11;
        int i12 = vVar.readInt();
        int unsignedIntToInt = (i12 & 1) != 0 ? vVar.readUnsignedIntToInt() : -1;
        long unsignedInt = (i12 & 2) != 0 ? vVar.readUnsignedInt() : -1L;
        if ((i12 & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i13 = 0; i13 < 100; i13++) {
                jArr2[i13] = vVar.readUnsignedByte();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((i12 & 8) != 0) {
            vVar.skipBytes(4);
        }
        if (vVar.bytesLeft() >= 24) {
            vVar.skipBytes(21);
            int unsignedInt24 = vVar.readUnsignedInt24();
            i11 = unsignedInt24 & 4095;
            i10 = (16773120 & unsignedInt24) >> 12;
        } else {
            i10 = -1;
            i11 = -1;
        }
        return new XingFrame(aVar, unsignedIntToInt, unsignedInt, jArr, i10, i11);
    }

    public long computeDurationUs() {
        long j10 = this.f61863b;
        if (j10 == -1 || j10 == 0) {
            return -9223372036854775807L;
        }
        MpegAudioUtil.a aVar = this.f61862a;
        return Util.sampleCountToDurationUs((j10 * ((long) aVar.f61575g)) - 1, aVar.f61572d);
    }
}
