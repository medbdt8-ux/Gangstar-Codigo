package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class PsDurationReader {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22515e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimestampAdjuster f22511a = new TimestampAdjuster(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f22516f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f22517g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f22518h = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22512b = new com.google.android.exoplayer2.util.q();

    PsDurationReader() {
    }

    private static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private int b(l2.g gVar) {
        this.f22512b.reset(Util.f25292f);
        this.f22513c = true;
        gVar.resetPeekPosition();
        return 0;
    }

    private int c(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    private int d(l2.g gVar, l2.n nVar) throws IOException {
        int iMin = (int) Math.min(20000L, gVar.getLength());
        long j10 = 0;
        if (gVar.getPosition() != j10) {
            nVar.f79715a = j10;
            return 1;
        }
        this.f22512b.reset(iMin);
        gVar.resetPeekPosition();
        gVar.peekFully(this.f22512b.getData(), 0, iMin);
        this.f22516f = e(this.f22512b);
        this.f22514d = true;
        return 0;
    }

    private long e(com.google.android.exoplayer2.util.q qVar) {
        int iLimit = qVar.limit();
        for (int position = qVar.getPosition(); position < iLimit - 3; position++) {
            if (c(qVar.getData(), position) == 442) {
                qVar.setPosition(position + 4);
                long scrValueFromPack = readScrValueFromPack(qVar);
                if (scrValueFromPack != -9223372036854775807L) {
                    return scrValueFromPack;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int f(l2.g gVar, l2.n nVar) throws IOException {
        long length = gVar.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j10 = length - ((long) iMin);
        if (gVar.getPosition() != j10) {
            nVar.f79715a = j10;
            return 1;
        }
        this.f22512b.reset(iMin);
        gVar.resetPeekPosition();
        gVar.peekFully(this.f22512b.getData(), 0, iMin);
        this.f22517g = g(this.f22512b);
        this.f22515e = true;
        return 0;
    }

    private long g(com.google.android.exoplayer2.util.q qVar) {
        int position = qVar.getPosition();
        for (int iLimit = qVar.limit() - 4; iLimit >= position; iLimit--) {
            if (c(qVar.getData(), iLimit) == 442) {
                qVar.setPosition(iLimit + 4);
                long scrValueFromPack = readScrValueFromPack(qVar);
                if (scrValueFromPack != -9223372036854775807L) {
                    return scrValueFromPack;
                }
            }
        }
        return -9223372036854775807L;
    }

    private static long h(byte[] bArr) {
        byte b10 = bArr[0];
        long j10 = (((((long) b10) & 56) >> 3) << 30) | ((((long) b10) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b11 = bArr[2];
        return j10 | (((((long) b11) & 248) >> 3) << 15) | ((((long) b11) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public static long readScrValueFromPack(com.google.android.exoplayer2.util.q qVar) {
        int position = qVar.getPosition();
        if (qVar.bytesLeft() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        qVar.readBytes(bArr, 0, 9);
        qVar.setPosition(position);
        if (a(bArr)) {
            return h(bArr);
        }
        return -9223372036854775807L;
    }

    public long getDurationUs() {
        return this.f22518h;
    }

    public TimestampAdjuster getScrTimestampAdjuster() {
        return this.f22511a;
    }

    public boolean isDurationReadFinished() {
        return this.f22513c;
    }

    public int readDuration(l2.g gVar, l2.n nVar) throws IOException {
        if (!this.f22515e) {
            return f(gVar, nVar);
        }
        if (this.f22517g == -9223372036854775807L) {
            return b(gVar);
        }
        if (!this.f22514d) {
            return d(gVar, nVar);
        }
        long j10 = this.f22516f;
        if (j10 == -9223372036854775807L) {
            return b(gVar);
        }
        long jAdjustTsTimestamp = this.f22511a.adjustTsTimestamp(this.f22517g) - this.f22511a.adjustTsTimestamp(j10);
        this.f22518h = jAdjustTsTimestamp;
        if (jAdjustTsTimestamp < 0) {
            Log.w("PsDurationReader", "Invalid duration: " + this.f22518h + ". Using TIME_UNSET instead.");
            this.f22518h = -9223372036854775807L;
        }
        return b(gVar);
    }
}
