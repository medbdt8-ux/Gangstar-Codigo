package com.google.android.exoplayer2.extractor.ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.p f22531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f22534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f22535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22537g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f22538h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f22539i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Format f22540j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f22541k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f22542l;

    public c() {
        this(null);
    }

    private boolean a(com.google.android.exoplayer2.util.q qVar, byte[] bArr, int i10) {
        int iMin = Math.min(qVar.bytesLeft(), i10 - this.f22537g);
        qVar.readBytes(bArr, this.f22537g, iMin);
        int i11 = this.f22537g + iMin;
        this.f22537g = i11;
        return i11 == i10;
    }

    private void b() {
        this.f22531a.setPosition(0);
        Ac3Util.b ac3SyncframeInfo = Ac3Util.parseAc3SyncframeInfo(this.f22531a);
        Format format = this.f22540j;
        if (format == null || ac3SyncframeInfo.f21416d != format.f21111z || ac3SyncframeInfo.f21415c != format.A || !Util.areEqual(ac3SyncframeInfo.f21413a, format.f21098m)) {
            Format formatBuild = new Format.b().setId(this.f22534d).setSampleMimeType(ac3SyncframeInfo.f21413a).setChannelCount(ac3SyncframeInfo.f21416d).setSampleRate(ac3SyncframeInfo.f21415c).setLanguage(this.f22533c).build();
            this.f22540j = formatBuild;
            this.f22535e.format(formatBuild);
        }
        this.f22541k = ac3SyncframeInfo.f21417e;
        this.f22539i = (((long) ac3SyncframeInfo.f21418f) * 1000000) / ((long) this.f22540j.A);
    }

    private boolean c(com.google.android.exoplayer2.util.q qVar) {
        while (true) {
            if (qVar.bytesLeft() <= 0) {
                return false;
            }
            if (this.f22538h) {
                int unsignedByte = qVar.readUnsignedByte();
                if (unsignedByte == 119) {
                    this.f22538h = false;
                    return true;
                }
                this.f22538h = unsignedByte == 11;
            } else {
                this.f22538h = qVar.readUnsignedByte() == 11;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void consume(com.google.android.exoplayer2.util.q qVar) {
        Assertions.checkStateNotNull(this.f22535e);
        while (qVar.bytesLeft() > 0) {
            int i10 = this.f22536f;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(qVar.bytesLeft(), this.f22541k - this.f22537g);
                        this.f22535e.sampleData(qVar, iMin);
                        int i11 = this.f22537g + iMin;
                        this.f22537g = i11;
                        int i12 = this.f22541k;
                        if (i11 == i12) {
                            long j10 = this.f22542l;
                            if (j10 != -9223372036854775807L) {
                                this.f22535e.sampleMetadata(j10, 1, i12, 0, null);
                                this.f22542l += this.f22539i;
                            }
                            this.f22536f = 0;
                        }
                    }
                } else if (a(qVar, this.f22532b.getData(), 128)) {
                    b();
                    this.f22532b.setPosition(0);
                    this.f22535e.sampleData(this.f22532b, 128);
                    this.f22536f = 2;
                }
            } else if (c(qVar)) {
                this.f22536f = 1;
                this.f22532b.getData()[0] = 11;
                this.f22532b.getData()[1] = 119;
                this.f22537g = 2;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void createTracks(l2.h hVar, g0.d dVar) {
        dVar.generateNewId();
        this.f22534d = dVar.getFormatId();
        this.f22535e = hVar.track(dVar.getTrackId(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f22542l = j10;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void seek() {
        this.f22536f = 0;
        this.f22537g = 0;
        this.f22538h = false;
        this.f22542l = -9223372036854775807L;
    }

    public c(@Nullable String str) {
        com.google.android.exoplayer2.util.p pVar = new com.google.android.exoplayer2.util.p(new byte[128]);
        this.f22531a = pVar;
        this.f22532b = new com.google.android.exoplayer2.util.q(pVar.f25346a);
        this.f22536f = 0;
        this.f22542l = -9223372036854775807L;
        this.f22533c = str;
    }
}
