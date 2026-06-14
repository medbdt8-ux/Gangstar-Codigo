package com.google.android.exoplayer2.extractor.ts;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.p f22560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f22563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f22564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f22567h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f22568i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f22569j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Format f22570k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f22571l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f22572m;

    public f() {
        this(null);
    }

    private boolean a(com.google.android.exoplayer2.util.q qVar, byte[] bArr, int i10) {
        int iMin = Math.min(qVar.bytesLeft(), i10 - this.f22566g);
        qVar.readBytes(bArr, this.f22566g, iMin);
        int i11 = this.f22566g + iMin;
        this.f22566g = i11;
        return i11 == i10;
    }

    private void b() {
        this.f22560a.setPosition(0);
        Ac4Util.b ac4SyncframeInfo = Ac4Util.parseAc4SyncframeInfo(this.f22560a);
        Format format = this.f22570k;
        if (format == null || ac4SyncframeInfo.f21422c != format.f21111z || ac4SyncframeInfo.f21421b != format.A || !MimeTypes.AUDIO_AC4.equals(format.f21098m)) {
            Format formatBuild = new Format.b().setId(this.f22563d).setSampleMimeType(MimeTypes.AUDIO_AC4).setChannelCount(ac4SyncframeInfo.f21422c).setSampleRate(ac4SyncframeInfo.f21421b).setLanguage(this.f22562c).build();
            this.f22570k = formatBuild;
            this.f22564e.format(formatBuild);
        }
        this.f22571l = ac4SyncframeInfo.f21423d;
        this.f22569j = (((long) ac4SyncframeInfo.f21424e) * 1000000) / ((long) this.f22570k.A);
    }

    private boolean c(com.google.android.exoplayer2.util.q qVar) {
        int unsignedByte;
        while (true) {
            if (qVar.bytesLeft() <= 0) {
                return false;
            }
            if (this.f22567h) {
                unsignedByte = qVar.readUnsignedByte();
                this.f22567h = unsignedByte == 172;
                if (unsignedByte == 64 || unsignedByte == 65) {
                    break;
                }
            } else {
                this.f22567h = qVar.readUnsignedByte() == 172;
            }
        }
        this.f22568i = unsignedByte == 65;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void consume(com.google.android.exoplayer2.util.q qVar) {
        Assertions.checkStateNotNull(this.f22564e);
        while (qVar.bytesLeft() > 0) {
            int i10 = this.f22565f;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(qVar.bytesLeft(), this.f22571l - this.f22566g);
                        this.f22564e.sampleData(qVar, iMin);
                        int i11 = this.f22566g + iMin;
                        this.f22566g = i11;
                        int i12 = this.f22571l;
                        if (i11 == i12) {
                            long j10 = this.f22572m;
                            if (j10 != -9223372036854775807L) {
                                this.f22564e.sampleMetadata(j10, 1, i12, 0, null);
                                this.f22572m += this.f22569j;
                            }
                            this.f22565f = 0;
                        }
                    }
                } else if (a(qVar, this.f22561b.getData(), 16)) {
                    b();
                    this.f22561b.setPosition(0);
                    this.f22564e.sampleData(this.f22561b, 16);
                    this.f22565f = 2;
                }
            } else if (c(qVar)) {
                this.f22565f = 1;
                this.f22561b.getData()[0] = -84;
                this.f22561b.getData()[1] = (byte) (this.f22568i ? 65 : 64);
                this.f22566g = 2;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void createTracks(l2.h hVar, g0.d dVar) {
        dVar.generateNewId();
        this.f22563d = dVar.getFormatId();
        this.f22564e = hVar.track(dVar.getTrackId(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f22572m = j10;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void seek() {
        this.f22565f = 0;
        this.f22566g = 0;
        this.f22567h = false;
        this.f22568i = false;
        this.f22572m = -9223372036854775807L;
    }

    public f(@Nullable String str) {
        com.google.android.exoplayer2.util.p pVar = new com.google.android.exoplayer2.util.p(new byte[16]);
        this.f22560a = pVar;
        this.f22561b = new com.google.android.exoplayer2.util.q(pVar.f25346a);
        this.f22565f = 0;
        this.f22566g = 0;
        this.f22567h = false;
        this.f22568i = false;
        this.f22572m = -9223372036854775807L;
        this.f22562c = str;
    }
}
