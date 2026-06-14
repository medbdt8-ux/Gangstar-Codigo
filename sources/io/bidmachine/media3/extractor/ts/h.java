package io.bidmachine.media3.extractor.ts;

import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.ts.i0;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class h implements e8.e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final e8.i f62585m = new e8.i() { // from class: io.bidmachine.media3.extractor.ts.g
        @Override // e8.i
        public final e8.e[] createExtractors() {
            return h.e();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f62586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdtsReader f62587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.u f62590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e8.g f62591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f62592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f62593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f62594i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f62595j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f62596k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f62597l;

    public h() {
        this(0);
    }

    private void b(e8.f fVar) throws IOException {
        int bits;
        if (this.f62595j) {
            return;
        }
        this.f62594i = -1;
        fVar.resetPeekPosition();
        long j10 = 0;
        if (fVar.getPosition() == 0) {
            g(fVar);
        }
        int i10 = 0;
        int i11 = 0;
        do {
            try {
                if (!fVar.peekFully(this.f62589d.getData(), 0, 2, true)) {
                    break;
                }
                this.f62589d.setPosition(0);
                if (!AdtsReader.isAdtsSyncWord(this.f62589d.readUnsignedShort())) {
                    break;
                }
                if (!fVar.peekFully(this.f62589d.getData(), 0, 4, true)) {
                    break;
                }
                this.f62590e.setPosition(14);
                bits = this.f62590e.readBits(13);
                if (bits <= 6) {
                    this.f62595j = true;
                    throw ParserException.createForMalformedContainer("Malformed ADTS stream", null);
                }
                j10 += (long) bits;
                i11++;
                if (i11 == 1000) {
                    break;
                }
            } catch (EOFException unused) {
            }
        } while (fVar.advancePeekPosition(bits - 6, true));
        i10 = i11;
        fVar.resetPeekPosition();
        if (i10 > 0) {
            this.f62594i = (int) (j10 / ((long) i10));
        } else {
            this.f62594i = -1;
        }
        this.f62595j = true;
    }

    private static int c(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    private io.bidmachine.media3.extractor.h d(long j10, boolean z10) {
        return new io.bidmachine.media3.extractor.b(j10, this.f62593h, c(this.f62594i, this.f62587b.getSampleDurationUs()), this.f62594i, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e8.e[] e() {
        return new e8.e[]{new h()};
    }

    private void f(long j10, boolean z10) {
        if (this.f62597l) {
            return;
        }
        boolean z11 = (this.f62586a & 1) != 0 && this.f62594i > 0;
        if (z11 && this.f62587b.getSampleDurationUs() == -9223372036854775807L && !z10) {
            return;
        }
        if (!z11 || this.f62587b.getSampleDurationUs() == -9223372036854775807L) {
            this.f62591f.seekMap(new h.b(-9223372036854775807L));
        } else {
            this.f62591f.seekMap(d(j10, (this.f62586a & 2) != 0));
        }
        this.f62597l = true;
    }

    private int g(e8.f fVar) throws IOException {
        int i10 = 0;
        while (true) {
            fVar.peekFully(this.f62589d.getData(), 0, 10);
            this.f62589d.setPosition(0);
            if (this.f62589d.readUnsignedInt24() != 4801587) {
                break;
            }
            this.f62589d.skipBytes(3);
            int synchSafeInt = this.f62589d.readSynchSafeInt();
            i10 += synchSafeInt + 10;
            fVar.advancePeekPosition(synchSafeInt);
        }
        fVar.resetPeekPosition();
        fVar.advancePeekPosition(i10);
        if (this.f62593h == -1) {
            this.f62593h = i10;
        }
        return i10;
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
        return super.getSniffFailureDetails();
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e8.e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    @Override // e8.e
    public void init(e8.g gVar) {
        this.f62591f = gVar;
        this.f62587b.createTracks(gVar, new i0.d(0, 1));
        gVar.endTracks();
    }

    @Override // e8.e
    public int read(e8.f fVar, e8.n nVar) throws IOException {
        Assertions.checkStateNotNull(this.f62591f);
        long length = fVar.getLength();
        int i10 = this.f62586a;
        if ((i10 & 2) != 0 || ((i10 & 1) != 0 && length != -1)) {
            b(fVar);
        }
        int i11 = fVar.read(this.f62588c.getData(), 0, 2048);
        boolean z10 = i11 == -1;
        f(length, z10);
        if (z10) {
            return -1;
        }
        this.f62588c.setPosition(0);
        this.f62588c.setLimit(i11);
        if (!this.f62596k) {
            this.f62587b.packetStarted(this.f62592g, 4);
            this.f62596k = true;
        }
        this.f62587b.consume(this.f62588c);
        return 0;
    }

    @Override // e8.e
    public void release() {
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        this.f62596k = false;
        this.f62587b.seek();
        this.f62592g = j11;
    }

    @Override // e8.e
    public boolean sniff(e8.f fVar) throws IOException {
        int iG = g(fVar);
        int i10 = iG;
        int i11 = 0;
        int i12 = 0;
        do {
            fVar.peekFully(this.f62589d.getData(), 0, 2);
            this.f62589d.setPosition(0);
            if (AdtsReader.isAdtsSyncWord(this.f62589d.readUnsignedShort())) {
                i11++;
                if (i11 >= 4 && i12 > 188) {
                    return true;
                }
                fVar.peekFully(this.f62589d.getData(), 0, 4);
                this.f62590e.setPosition(14);
                int bits = this.f62590e.readBits(13);
                if (bits <= 6) {
                    i10++;
                    fVar.resetPeekPosition();
                    fVar.advancePeekPosition(i10);
                } else {
                    fVar.advancePeekPosition(bits - 6);
                    i12 += bits;
                }
            } else {
                i10++;
                fVar.resetPeekPosition();
                fVar.advancePeekPosition(i10);
            }
            i11 = 0;
            i12 = 0;
        } while (i10 - iG < 8192);
        return false;
    }

    public h(int i10) {
        this.f62586a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f62587b = new AdtsReader(true, "audio/mp4a-latm");
        this.f62588c = new io.bidmachine.media3.common.util.v(2048);
        this.f62594i = -1;
        this.f62593h = -1L;
        io.bidmachine.media3.common.util.v vVar = new io.bidmachine.media3.common.util.v(10);
        this.f62589d = vVar;
        this.f62590e = new io.bidmachine.media3.common.util.u(vVar.getData());
    }
}
