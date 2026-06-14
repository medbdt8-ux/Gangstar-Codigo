package com.google.android.exoplayer2.extractor.ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public final class s implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MpegAudioUtil.a f22798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f22800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f22801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f22804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f22805i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f22806j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f22807k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f22808l;

    public s() {
        this(null);
    }

    private void a(com.google.android.exoplayer2.util.q qVar) {
        byte[] data = qVar.getData();
        int iLimit = qVar.limit();
        for (int position = qVar.getPosition(); position < iLimit; position++) {
            byte b10 = data[position];
            boolean z10 = (b10 & 255) == 255;
            boolean z11 = this.f22805i && (b10 & 224) == 224;
            this.f22805i = z10;
            if (z11) {
                qVar.setPosition(position + 1);
                this.f22805i = false;
                this.f22797a.getData()[1] = data[position];
                this.f22803g = 2;
                this.f22802f = 1;
                return;
            }
        }
        qVar.setPosition(iLimit);
    }

    private void b(com.google.android.exoplayer2.util.q qVar) {
        int iMin = Math.min(qVar.bytesLeft(), this.f22807k - this.f22803g);
        this.f22800d.sampleData(qVar, iMin);
        int i10 = this.f22803g + iMin;
        this.f22803g = i10;
        int i11 = this.f22807k;
        if (i10 < i11) {
            return;
        }
        long j10 = this.f22808l;
        if (j10 != -9223372036854775807L) {
            this.f22800d.sampleMetadata(j10, 1, i11, 0, null);
            this.f22808l += this.f22806j;
        }
        this.f22803g = 0;
        this.f22802f = 0;
    }

    private void c(com.google.android.exoplayer2.util.q qVar) {
        int iMin = Math.min(qVar.bytesLeft(), 4 - this.f22803g);
        qVar.readBytes(this.f22797a.getData(), this.f22803g, iMin);
        int i10 = this.f22803g + iMin;
        this.f22803g = i10;
        if (i10 < 4) {
            return;
        }
        this.f22797a.setPosition(0);
        if (!this.f22798b.setForHeaderData(this.f22797a.readInt())) {
            this.f22803g = 0;
            this.f22802f = 1;
            return;
        }
        MpegAudioUtil.a aVar = this.f22798b;
        this.f22807k = aVar.f21532c;
        if (!this.f22804h) {
            this.f22806j = (((long) aVar.f21536g) * 1000000) / ((long) aVar.f21533d);
            this.f22800d.format(new Format.b().setId(this.f22801e).setSampleMimeType(this.f22798b.f21531b).setMaxInputSize(4096).setChannelCount(this.f22798b.f21534e).setSampleRate(this.f22798b.f21533d).setLanguage(this.f22799c).build());
            this.f22804h = true;
        }
        this.f22797a.setPosition(0);
        this.f22800d.sampleData(this.f22797a, 4);
        this.f22802f = 2;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void consume(com.google.android.exoplayer2.util.q qVar) {
        Assertions.checkStateNotNull(this.f22800d);
        while (qVar.bytesLeft() > 0) {
            int i10 = this.f22802f;
            if (i10 == 0) {
                a(qVar);
            } else if (i10 == 1) {
                c(qVar);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                b(qVar);
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void createTracks(l2.h hVar, g0.d dVar) {
        dVar.generateNewId();
        this.f22801e = dVar.getFormatId();
        this.f22800d = hVar.track(dVar.getTrackId(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f22808l = j10;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void seek() {
        this.f22802f = 0;
        this.f22803g = 0;
        this.f22805i = false;
        this.f22808l = -9223372036854775807L;
    }

    public s(@Nullable String str) {
        this.f22802f = 0;
        com.google.android.exoplayer2.util.q qVar = new com.google.android.exoplayer2.util.q(4);
        this.f22797a = qVar;
        qVar.getData()[0] = -1;
        this.f22798b = new MpegAudioUtil.a();
        this.f22808l = -9223372036854775807L;
        this.f22799c = str;
    }
}
