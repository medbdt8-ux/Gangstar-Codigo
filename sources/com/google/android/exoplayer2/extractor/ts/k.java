package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.g0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f22640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.extractor.h[] f22641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f22645f = -9223372036854775807L;

    public k(List<g0.a> list) {
        this.f22640a = list;
        this.f22641b = new com.google.android.exoplayer2.extractor.h[list.size()];
    }

    private boolean a(com.google.android.exoplayer2.util.q qVar, int i10) {
        if (qVar.bytesLeft() == 0) {
            return false;
        }
        if (qVar.readUnsignedByte() != i10) {
            this.f22642c = false;
        }
        this.f22643d--;
        return this.f22642c;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void consume(com.google.android.exoplayer2.util.q qVar) {
        if (this.f22642c) {
            if (this.f22643d != 2 || a(qVar, 32)) {
                if (this.f22643d != 1 || a(qVar, 0)) {
                    int position = qVar.getPosition();
                    int iBytesLeft = qVar.bytesLeft();
                    for (com.google.android.exoplayer2.extractor.h hVar : this.f22641b) {
                        qVar.setPosition(position);
                        hVar.sampleData(qVar, iBytesLeft);
                    }
                    this.f22644e += iBytesLeft;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void createTracks(l2.h hVar, g0.d dVar) {
        for (int i10 = 0; i10 < this.f22641b.length; i10++) {
            g0.a aVar = (g0.a) this.f22640a.get(i10);
            dVar.generateNewId();
            com.google.android.exoplayer2.extractor.h hVarTrack = hVar.track(dVar.getTrackId(), 3);
            hVarTrack.format(new Format.b().setId(dVar.getFormatId()).setSampleMimeType("application/dvbsubs").setInitializationData(Collections.singletonList(aVar.f22602c)).setLanguage(aVar.f22600a).build());
            this.f22641b[i10] = hVarTrack;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetFinished() {
        if (this.f22642c) {
            if (this.f22645f != -9223372036854775807L) {
                for (com.google.android.exoplayer2.extractor.h hVar : this.f22641b) {
                    hVar.sampleMetadata(this.f22645f, 1, this.f22644e, 0, null);
                }
            }
            this.f22642c = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f22642c = true;
        if (j10 != -9223372036854775807L) {
            this.f22645f = j10;
        }
        this.f22644e = 0;
        this.f22643d = 2;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void seek() {
        this.f22642c = false;
        this.f22645f = -9223372036854775807L;
    }
}
