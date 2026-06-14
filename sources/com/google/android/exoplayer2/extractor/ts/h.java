package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements l2.f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final l2.j f22612m = new l2.j() { // from class: com.google.android.exoplayer2.extractor.ts.g
        @Override // l2.j
        public final l2.f[] createExtractors() {
            return h.e();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdtsReader f22614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.p f22617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private l2.h f22618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f22619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f22620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f22622j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f22623k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f22624l;

    public h() {
        this(0);
    }

    private void b(l2.g gVar) throws IOException {
        int bits;
        if (this.f22622j) {
            return;
        }
        this.f22621i = -1;
        gVar.resetPeekPosition();
        long j10 = 0;
        if (gVar.getPosition() == 0) {
            g(gVar);
        }
        int i10 = 0;
        int i11 = 0;
        do {
            try {
                if (!gVar.peekFully(this.f22616d.getData(), 0, 2, true)) {
                    break;
                }
                this.f22616d.setPosition(0);
                if (!AdtsReader.isAdtsSyncWord(this.f22616d.readUnsignedShort())) {
                    break;
                }
                if (!gVar.peekFully(this.f22616d.getData(), 0, 4, true)) {
                    break;
                }
                this.f22617e.setPosition(14);
                bits = this.f22617e.readBits(13);
                if (bits <= 6) {
                    this.f22622j = true;
                    throw ParserException.createForMalformedContainer("Malformed ADTS stream", null);
                }
                j10 += (long) bits;
                i11++;
                if (i11 == 1000) {
                    break;
                }
            } catch (EOFException unused) {
            }
        } while (gVar.advancePeekPosition(bits - 6, true));
        i10 = i11;
        gVar.resetPeekPosition();
        if (i10 > 0) {
            this.f22621i = (int) (j10 / ((long) i10));
        } else {
            this.f22621i = -1;
        }
        this.f22622j = true;
    }

    private static int c(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    private com.google.android.exoplayer2.extractor.g d(long j10, boolean z10) {
        return new com.google.android.exoplayer2.extractor.b(j10, this.f22620h, c(this.f22621i, this.f22614b.getSampleDurationUs()), this.f22621i, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l2.f[] e() {
        return new l2.f[]{new h()};
    }

    private void f(long j10, boolean z10) {
        if (this.f22624l) {
            return;
        }
        boolean z11 = (this.f22613a & 1) != 0 && this.f22621i > 0;
        if (z11 && this.f22614b.getSampleDurationUs() == -9223372036854775807L && !z10) {
            return;
        }
        if (!z11 || this.f22614b.getSampleDurationUs() == -9223372036854775807L) {
            this.f22618f.seekMap(new g.b(-9223372036854775807L));
        } else {
            this.f22618f.seekMap(d(j10, (this.f22613a & 2) != 0));
        }
        this.f22624l = true;
    }

    private int g(l2.g gVar) throws IOException {
        int i10 = 0;
        while (true) {
            gVar.peekFully(this.f22616d.getData(), 0, 10);
            this.f22616d.setPosition(0);
            if (this.f22616d.readUnsignedInt24() != 4801587) {
                break;
            }
            this.f22616d.skipBytes(3);
            int synchSafeInt = this.f22616d.readSynchSafeInt();
            i10 += synchSafeInt + 10;
            gVar.advancePeekPosition(synchSafeInt);
        }
        gVar.resetPeekPosition();
        gVar.advancePeekPosition(i10);
        if (this.f22620h == -1) {
            this.f22620h = i10;
        }
        return i10;
    }

    @Override // l2.f
    public void init(l2.h hVar) {
        this.f22618f = hVar;
        this.f22614b.createTracks(hVar, new g0.d(0, 1));
        hVar.endTracks();
    }

    @Override // l2.f
    public int read(l2.g gVar, l2.n nVar) throws IOException {
        Assertions.checkStateNotNull(this.f22618f);
        long length = gVar.getLength();
        int i10 = this.f22613a;
        if ((i10 & 2) != 0 || ((i10 & 1) != 0 && length != -1)) {
            b(gVar);
        }
        int i11 = gVar.read(this.f22615c.getData(), 0, 2048);
        boolean z10 = i11 == -1;
        f(length, z10);
        if (z10) {
            return -1;
        }
        this.f22615c.setPosition(0);
        this.f22615c.setLimit(i11);
        if (!this.f22623k) {
            this.f22614b.packetStarted(this.f22619g, 4);
            this.f22623k = true;
        }
        this.f22614b.consume(this.f22615c);
        return 0;
    }

    @Override // l2.f
    public void release() {
    }

    @Override // l2.f
    public void seek(long j10, long j11) {
        this.f22623k = false;
        this.f22614b.seek();
        this.f22619g = j11;
    }

    @Override // l2.f
    public boolean sniff(l2.g gVar) throws IOException {
        int iG = g(gVar);
        int i10 = iG;
        int i11 = 0;
        int i12 = 0;
        do {
            gVar.peekFully(this.f22616d.getData(), 0, 2);
            this.f22616d.setPosition(0);
            if (AdtsReader.isAdtsSyncWord(this.f22616d.readUnsignedShort())) {
                i11++;
                if (i11 >= 4 && i12 > 188) {
                    return true;
                }
                gVar.peekFully(this.f22616d.getData(), 0, 4);
                this.f22617e.setPosition(14);
                int bits = this.f22617e.readBits(13);
                if (bits <= 6) {
                    i10++;
                    gVar.resetPeekPosition();
                    gVar.advancePeekPosition(i10);
                } else {
                    gVar.advancePeekPosition(bits - 6);
                    i12 += bits;
                }
            } else {
                i10++;
                gVar.resetPeekPosition();
                gVar.advancePeekPosition(i10);
            }
            i11 = 0;
            i12 = 0;
        } while (i10 - iG < 8192);
        return false;
    }

    public h(int i10) {
        this.f22613a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f22614b = new AdtsReader(true);
        this.f22615c = new com.google.android.exoplayer2.util.q(2048);
        this.f22621i = -1;
        this.f22620h = -1L;
        com.google.android.exoplayer2.util.q qVar = new com.google.android.exoplayer2.util.q(10);
        this.f22616d = qVar;
        this.f22617e = new com.google.android.exoplayer2.util.p(qVar.getData());
    }
}
