package com.google.android.exoplayer2.extractor.ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.DtsUtil;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f22630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f22632d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f22636h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Format f22637i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22638j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22629a = new com.google.android.exoplayer2.util.q(new byte[18]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22633e = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f22639k = -9223372036854775807L;

    public j(@Nullable String str) {
        this.f22630b = str;
    }

    private boolean a(com.google.android.exoplayer2.util.q qVar, byte[] bArr, int i10) {
        int iMin = Math.min(qVar.bytesLeft(), i10 - this.f22634f);
        qVar.readBytes(bArr, this.f22634f, iMin);
        int i11 = this.f22634f + iMin;
        this.f22634f = i11;
        return i11 == i10;
    }

    private void b() {
        byte[] data = this.f22629a.getData();
        if (this.f22637i == null) {
            Format dtsFormat = DtsUtil.parseDtsFormat(data, this.f22631c, this.f22630b, null);
            this.f22637i = dtsFormat;
            this.f22632d.format(dtsFormat);
        }
        this.f22638j = DtsUtil.getDtsFrameSize(data);
        this.f22636h = (int) ((((long) DtsUtil.parseDtsAudioSampleCount(data)) * 1000000) / ((long) this.f22637i.A));
    }

    private boolean c(com.google.android.exoplayer2.util.q qVar) {
        while (qVar.bytesLeft() > 0) {
            int i10 = this.f22635g << 8;
            this.f22635g = i10;
            int unsignedByte = i10 | qVar.readUnsignedByte();
            this.f22635g = unsignedByte;
            if (DtsUtil.isSyncWord(unsignedByte)) {
                byte[] data = this.f22629a.getData();
                int i11 = this.f22635g;
                data[0] = (byte) ((i11 >> 24) & 255);
                data[1] = (byte) ((i11 >> 16) & 255);
                data[2] = (byte) ((i11 >> 8) & 255);
                data[3] = (byte) (i11 & 255);
                this.f22634f = 4;
                this.f22635g = 0;
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void consume(com.google.android.exoplayer2.util.q qVar) {
        Assertions.checkStateNotNull(this.f22632d);
        while (qVar.bytesLeft() > 0) {
            int i10 = this.f22633e;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(qVar.bytesLeft(), this.f22638j - this.f22634f);
                    this.f22632d.sampleData(qVar, iMin);
                    int i11 = this.f22634f + iMin;
                    this.f22634f = i11;
                    int i12 = this.f22638j;
                    if (i11 == i12) {
                        long j10 = this.f22639k;
                        if (j10 != -9223372036854775807L) {
                            this.f22632d.sampleMetadata(j10, 1, i12, 0, null);
                            this.f22639k += this.f22636h;
                        }
                        this.f22633e = 0;
                    }
                } else if (a(qVar, this.f22629a.getData(), 18)) {
                    b();
                    this.f22629a.setPosition(0);
                    this.f22632d.sampleData(this.f22629a, 18);
                    this.f22633e = 2;
                }
            } else if (c(qVar)) {
                this.f22633e = 1;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void createTracks(l2.h hVar, g0.d dVar) {
        dVar.generateNewId();
        this.f22631c = dVar.getFormatId();
        this.f22632d = hVar.track(dVar.getTrackId(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f22639k = j10;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void seek() {
        this.f22633e = 0;
        this.f22634f = 0;
        this.f22635g = 0;
        this.f22639k = -9223372036854775807L;
    }
}
