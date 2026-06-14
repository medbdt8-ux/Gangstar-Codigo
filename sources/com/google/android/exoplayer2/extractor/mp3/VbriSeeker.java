package com.google.android.exoplayer2.extractor.mp3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import l2.o;

/* JADX INFO: loaded from: classes5.dex */
final class VbriSeeker implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f22215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f22216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f22217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f22218d;

    private VbriSeeker(long[] jArr, long[] jArr2, long j10, long j11) {
        this.f22215a = jArr;
        this.f22216b = jArr2;
        this.f22217c = j10;
        this.f22218d = j11;
    }

    @Nullable
    public static VbriSeeker create(long j10, long j11, MpegAudioUtil.a aVar, q qVar) {
        int unsignedByte;
        qVar.skipBytes(10);
        int i10 = qVar.readInt();
        if (i10 <= 0) {
            return null;
        }
        int i11 = aVar.f21533d;
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(i10, ((long) (i11 >= 32000 ? 1152 : 576)) * 1000000, i11);
        int unsignedShort = qVar.readUnsignedShort();
        int unsignedShort2 = qVar.readUnsignedShort();
        int unsignedShort3 = qVar.readUnsignedShort();
        qVar.skipBytes(2);
        long j12 = j11 + ((long) aVar.f21532c);
        long[] jArr = new long[unsignedShort];
        long[] jArr2 = new long[unsignedShort];
        int i12 = 0;
        long j13 = j11;
        while (i12 < unsignedShort) {
            int i13 = unsignedShort2;
            long j14 = j12;
            jArr[i12] = (((long) i12) * jScaleLargeTimestamp) / ((long) unsignedShort);
            jArr2[i12] = Math.max(j13, j14);
            if (unsignedShort3 == 1) {
                unsignedByte = qVar.readUnsignedByte();
            } else if (unsignedShort3 == 2) {
                unsignedByte = qVar.readUnsignedShort();
            } else if (unsignedShort3 == 3) {
                unsignedByte = qVar.readUnsignedInt24();
            } else {
                if (unsignedShort3 != 4) {
                    return null;
                }
                unsignedByte = qVar.readUnsignedIntToInt();
            }
            j13 += ((long) unsignedByte) * ((long) i13);
            i12++;
            jArr = jArr;
            unsignedShort2 = i13;
            j12 = j14;
        }
        long[] jArr3 = jArr;
        if (j10 != -1 && j10 != j13) {
            Log.w("VbriSeeker", "VBRI data size mismatch: " + j10 + ", " + j13);
        }
        return new VbriSeeker(jArr3, jArr2, jScaleLargeTimestamp, j13);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public long getDataEndPosition() {
        return this.f22218d;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f, com.google.android.exoplayer2.extractor.g
    public long getDurationUs() {
        return this.f22217c;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f, com.google.android.exoplayer2.extractor.g
    public g.a getSeekPoints(long j10) {
        int iBinarySearchFloor = Util.binarySearchFloor(this.f22215a, j10, true, true);
        o oVar = new o(this.f22215a[iBinarySearchFloor], this.f22216b[iBinarySearchFloor]);
        if (oVar.f79717a >= j10 || iBinarySearchFloor == this.f22215a.length - 1) {
            return new g.a(oVar);
        }
        int i10 = iBinarySearchFloor + 1;
        return new g.a(oVar, new o(this.f22215a[i10], this.f22216b[i10]));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public long getTimeUs(long j10) {
        return this.f22215a[Util.binarySearchFloor(this.f22216b, j10, true, true)];
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f, com.google.android.exoplayer2.extractor.g
    public boolean isSeekable() {
        return true;
    }
}
