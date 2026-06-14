package com.google.android.exoplayer2.extractor.ts;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class y implements l2.f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final l2.j f22831l = new l2.j() { // from class: com.google.android.exoplayer2.extractor.ts.x
        @Override // l2.j
        public final l2.f[] createExtractors() {
            return y.b();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimestampAdjuster f22832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f22833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PsDurationReader f22835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f22837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f22838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f22839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private w f22840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private l2.h f22841j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f22842k;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l f22843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TimestampAdjuster f22844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.p f22845c = new com.google.android.exoplayer2.util.p(new byte[64]);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f22846d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f22847e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f22848f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f22849g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f22850h;

        public a(l lVar, TimestampAdjuster timestampAdjuster) {
            this.f22843a = lVar;
            this.f22844b = timestampAdjuster;
        }

        private void a() {
            this.f22845c.skipBits(8);
            this.f22846d = this.f22845c.readBit();
            this.f22847e = this.f22845c.readBit();
            this.f22845c.skipBits(6);
            this.f22849g = this.f22845c.readBits(8);
        }

        private void b() {
            this.f22850h = 0L;
            if (this.f22846d) {
                this.f22845c.skipBits(4);
                long bits = ((long) this.f22845c.readBits(3)) << 30;
                this.f22845c.skipBits(1);
                long bits2 = bits | ((long) (this.f22845c.readBits(15) << 15));
                this.f22845c.skipBits(1);
                long bits3 = bits2 | ((long) this.f22845c.readBits(15));
                this.f22845c.skipBits(1);
                if (!this.f22848f && this.f22847e) {
                    this.f22845c.skipBits(4);
                    long bits4 = ((long) this.f22845c.readBits(3)) << 30;
                    this.f22845c.skipBits(1);
                    long bits5 = bits4 | ((long) (this.f22845c.readBits(15) << 15));
                    this.f22845c.skipBits(1);
                    long bits6 = bits5 | ((long) this.f22845c.readBits(15));
                    this.f22845c.skipBits(1);
                    this.f22844b.adjustTsTimestamp(bits6);
                    this.f22848f = true;
                }
                this.f22850h = this.f22844b.adjustTsTimestamp(bits3);
            }
        }

        public void consume(com.google.android.exoplayer2.util.q qVar) throws ParserException {
            qVar.readBytes(this.f22845c.f25346a, 0, 3);
            this.f22845c.setPosition(0);
            a();
            qVar.readBytes(this.f22845c.f25346a, 0, this.f22849g);
            this.f22845c.setPosition(0);
            b();
            this.f22843a.packetStarted(this.f22850h, 4);
            this.f22843a.consume(qVar);
            this.f22843a.packetFinished();
        }

        public void seek() {
            this.f22848f = false;
            this.f22843a.seek();
        }
    }

    public y() {
        this(new TimestampAdjuster(0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l2.f[] b() {
        return new l2.f[]{new y()};
    }

    private void c(long j10) {
        if (this.f22842k) {
            return;
        }
        this.f22842k = true;
        if (this.f22835d.getDurationUs() == -9223372036854775807L) {
            this.f22841j.seekMap(new g.b(this.f22835d.getDurationUs()));
            return;
        }
        w wVar = new w(this.f22835d.getScrTimestampAdjuster(), this.f22835d.getDurationUs(), j10);
        this.f22840i = wVar;
        this.f22841j.seekMap(wVar.getSeekMap());
    }

    @Override // l2.f
    public void init(l2.h hVar) {
        this.f22841j = hVar;
    }

    @Override // l2.f
    public int read(l2.g gVar, l2.n nVar) throws IOException {
        l mVar;
        Assertions.checkStateNotNull(this.f22841j);
        long length = gVar.getLength();
        if (length != -1 && !this.f22835d.isDurationReadFinished()) {
            return this.f22835d.readDuration(gVar, nVar);
        }
        c(length);
        w wVar = this.f22840i;
        if (wVar != null && wVar.isSeeking()) {
            return this.f22840i.handlePendingSeek(gVar, nVar);
        }
        gVar.resetPeekPosition();
        long peekPosition = length != -1 ? length - gVar.getPeekPosition() : -1L;
        if ((peekPosition != -1 && peekPosition < 4) || !gVar.peekFully(this.f22834c.getData(), 0, 4, true)) {
            return -1;
        }
        this.f22834c.setPosition(0);
        int i10 = this.f22834c.readInt();
        if (i10 == 441) {
            return -1;
        }
        if (i10 == 442) {
            gVar.peekFully(this.f22834c.getData(), 0, 10);
            this.f22834c.setPosition(9);
            gVar.skipFully((this.f22834c.readUnsignedByte() & 7) + 14);
            return 0;
        }
        if (i10 == 443) {
            gVar.peekFully(this.f22834c.getData(), 0, 2);
            this.f22834c.setPosition(0);
            gVar.skipFully(this.f22834c.readUnsignedShort() + 6);
            return 0;
        }
        if (((i10 & (-256)) >> 8) != 1) {
            gVar.skipFully(1);
            return 0;
        }
        int i11 = i10 & 255;
        a aVar = (a) this.f22833b.get(i11);
        if (!this.f22836e) {
            if (aVar == null) {
                if (i11 == 189) {
                    mVar = new c();
                    this.f22837f = true;
                    this.f22839h = gVar.getPosition();
                } else if ((i10 & 224) == 192) {
                    mVar = new s();
                    this.f22837f = true;
                    this.f22839h = gVar.getPosition();
                } else if ((i10 & 240) == 224) {
                    mVar = new m();
                    this.f22838g = true;
                    this.f22839h = gVar.getPosition();
                } else {
                    mVar = null;
                }
                if (mVar != null) {
                    mVar.createTracks(this.f22841j, new g0.d(i11, 256));
                    aVar = new a(mVar, this.f22832a);
                    this.f22833b.put(i11, aVar);
                }
            }
            if (gVar.getPosition() > ((this.f22837f && this.f22838g) ? this.f22839h + PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.f22836e = true;
                this.f22841j.endTracks();
            }
        }
        gVar.peekFully(this.f22834c.getData(), 0, 2);
        this.f22834c.setPosition(0);
        int unsignedShort = this.f22834c.readUnsignedShort() + 6;
        if (aVar == null) {
            gVar.skipFully(unsignedShort);
        } else {
            this.f22834c.reset(unsignedShort);
            gVar.readFully(this.f22834c.getData(), 0, unsignedShort);
            this.f22834c.setPosition(6);
            aVar.consume(this.f22834c);
            com.google.android.exoplayer2.util.q qVar = this.f22834c;
            qVar.setLimit(qVar.capacity());
        }
        return 0;
    }

    @Override // l2.f
    public void release() {
    }

    @Override // l2.f
    public void seek(long j10, long j11) {
        boolean z10 = this.f22832a.getTimestampOffsetUs() == -9223372036854775807L;
        if (!z10) {
            long firstSampleTimestampUs = this.f22832a.getFirstSampleTimestampUs();
            z10 = (firstSampleTimestampUs == -9223372036854775807L || firstSampleTimestampUs == 0 || firstSampleTimestampUs == j11) ? false : true;
        }
        if (z10) {
            this.f22832a.reset(j11);
        }
        w wVar = this.f22840i;
        if (wVar != null) {
            wVar.setSeekTargetUs(j11);
        }
        for (int i10 = 0; i10 < this.f22833b.size(); i10++) {
            ((a) this.f22833b.valueAt(i10)).seek();
        }
    }

    @Override // l2.f
    public boolean sniff(l2.g gVar) throws IOException {
        byte[] bArr = new byte[14];
        gVar.peekFully(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        gVar.advancePeekPosition(bArr[13] & 7);
        gVar.peekFully(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    public y(TimestampAdjuster timestampAdjuster) {
        this.f22832a = timestampAdjuster;
        this.f22834c = new com.google.android.exoplayer2.util.q(4096);
        this.f22833b = new SparseArray();
        this.f22835d = new PsDurationReader();
    }
}
