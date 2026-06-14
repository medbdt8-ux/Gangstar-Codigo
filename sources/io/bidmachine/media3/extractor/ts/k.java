package io.bidmachine.media3.extractor.ts;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.extractor.ts.i0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class k implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f62633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f62634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.extractor.k[] f62635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f62636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f62637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f62638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f62639g = -9223372036854775807L;

    public k(List<i0.a> list, String str) {
        this.f62633a = list;
        this.f62634b = str;
        this.f62635c = new io.bidmachine.media3.extractor.k[list.size()];
    }

    private boolean a(io.bidmachine.media3.common.util.v vVar, int i10) {
        if (vVar.bytesLeft() == 0) {
            return false;
        }
        if (vVar.readUnsignedByte() != i10) {
            this.f62636d = false;
        }
        this.f62637e--;
        return this.f62636d;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void consume(io.bidmachine.media3.common.util.v vVar) {
        if (this.f62636d) {
            if (this.f62637e != 2 || a(vVar, 32)) {
                if (this.f62637e != 1 || a(vVar, 0)) {
                    int position = vVar.getPosition();
                    int iBytesLeft = vVar.bytesLeft();
                    for (io.bidmachine.media3.extractor.k kVar : this.f62635c) {
                        vVar.setPosition(position);
                        kVar.sampleData(vVar, iBytesLeft);
                    }
                    this.f62638f += iBytesLeft;
                }
            }
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void createTracks(e8.g gVar, i0.d dVar) {
        for (int i10 = 0; i10 < this.f62635c.length; i10++) {
            i0.a aVar = (i0.a) this.f62633a.get(i10);
            dVar.generateNewId();
            io.bidmachine.media3.extractor.k kVarTrack = gVar.track(dVar.getTrackId(), 3);
            kVarTrack.format(new Format.b().setId(dVar.getFormatId()).setContainerMimeType(this.f62634b).setSampleMimeType("application/dvbsubs").setInitializationData(Collections.singletonList(aVar.f62602c)).setLanguage(aVar.f62600a).build());
            this.f62635c[i10] = kVarTrack;
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetFinished(boolean z10) {
        if (this.f62636d) {
            Assertions.checkState(this.f62639g != -9223372036854775807L);
            for (io.bidmachine.media3.extractor.k kVar : this.f62635c) {
                kVar.sampleMetadata(this.f62639g, 1, this.f62638f, 0, null);
            }
            this.f62636d = false;
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f62636d = true;
        this.f62639g = j10;
        this.f62638f = 0;
        this.f62637e = 2;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void seek() {
        this.f62636d = false;
        this.f62639g = -9223372036854775807L;
    }
}
