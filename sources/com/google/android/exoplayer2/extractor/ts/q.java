package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class q implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f22771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22772c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22775f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22770a = new com.google.android.exoplayer2.util.q(10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f22773d = -9223372036854775807L;

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void consume(com.google.android.exoplayer2.util.q qVar) {
        Assertions.checkStateNotNull(this.f22771b);
        if (this.f22772c) {
            int iBytesLeft = qVar.bytesLeft();
            int i10 = this.f22775f;
            if (i10 < 10) {
                int iMin = Math.min(iBytesLeft, 10 - i10);
                System.arraycopy(qVar.getData(), qVar.getPosition(), this.f22770a.getData(), this.f22775f, iMin);
                if (this.f22775f + iMin == 10) {
                    this.f22770a.setPosition(0);
                    if (73 != this.f22770a.readUnsignedByte() || 68 != this.f22770a.readUnsignedByte() || 51 != this.f22770a.readUnsignedByte()) {
                        Log.w("Id3Reader", "Discarding invalid ID3 tag");
                        this.f22772c = false;
                        return;
                    } else {
                        this.f22770a.skipBytes(3);
                        this.f22774e = this.f22770a.readSynchSafeInt() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iBytesLeft, this.f22774e - this.f22775f);
            this.f22771b.sampleData(qVar, iMin2);
            this.f22775f += iMin2;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void createTracks(l2.h hVar, g0.d dVar) {
        dVar.generateNewId();
        com.google.android.exoplayer2.extractor.h hVarTrack = hVar.track(dVar.getTrackId(), 5);
        this.f22771b = hVarTrack;
        hVarTrack.format(new Format.b().setId(dVar.getFormatId()).setSampleMimeType("application/id3").build());
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetFinished() {
        int i10;
        Assertions.checkStateNotNull(this.f22771b);
        if (this.f22772c && (i10 = this.f22774e) != 0 && this.f22775f == i10) {
            long j10 = this.f22773d;
            if (j10 != -9223372036854775807L) {
                this.f22771b.sampleMetadata(j10, 1, i10, 0, null);
            }
            this.f22772c = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f22772c = true;
        if (j10 != -9223372036854775807L) {
            this.f22773d = j10;
        }
        this.f22774e = 0;
        this.f22775f = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void seek() {
        this.f22772c = false;
        this.f22773d = -9223372036854775807L;
    }
}
