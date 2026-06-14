package io.bidmachine.media3.extractor.ts;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import androidx.media3.common.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.ts.i0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class z implements e8.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final e8.i f62857l = new e8.i() { // from class: io.bidmachine.media3.extractor.ts.y
        @Override // e8.i
        public final e8.e[] createExtractors() {
            return z.b();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimestampAdjuster f62858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f62859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PsDurationReader f62861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f62862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f62863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f62864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f62865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private x f62866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private e8.g f62867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f62868k;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l f62869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TimestampAdjuster f62870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final io.bidmachine.media3.common.util.u f62871c = new io.bidmachine.media3.common.util.u(new byte[64]);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f62872d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f62873e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f62874f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f62875g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f62876h;

        public a(l lVar, TimestampAdjuster timestampAdjuster) {
            this.f62869a = lVar;
            this.f62870b = timestampAdjuster;
        }

        private void a() {
            this.f62871c.skipBits(8);
            this.f62872d = this.f62871c.readBit();
            this.f62873e = this.f62871c.readBit();
            this.f62871c.skipBits(6);
            this.f62875g = this.f62871c.readBits(8);
        }

        private void b() {
            this.f62876h = 0L;
            if (this.f62872d) {
                this.f62871c.skipBits(4);
                long bits = ((long) this.f62871c.readBits(3)) << 30;
                this.f62871c.skipBits(1);
                long bits2 = bits | ((long) (this.f62871c.readBits(15) << 15));
                this.f62871c.skipBits(1);
                long bits3 = bits2 | ((long) this.f62871c.readBits(15));
                this.f62871c.skipBits(1);
                if (!this.f62874f && this.f62873e) {
                    this.f62871c.skipBits(4);
                    long bits4 = ((long) this.f62871c.readBits(3)) << 30;
                    this.f62871c.skipBits(1);
                    long bits5 = bits4 | ((long) (this.f62871c.readBits(15) << 15));
                    this.f62871c.skipBits(1);
                    long bits6 = bits5 | ((long) this.f62871c.readBits(15));
                    this.f62871c.skipBits(1);
                    this.f62870b.adjustTsTimestamp(bits6);
                    this.f62874f = true;
                }
                this.f62876h = this.f62870b.adjustTsTimestamp(bits3);
            }
        }

        public void consume(io.bidmachine.media3.common.util.v vVar) throws ParserException {
            vVar.readBytes(this.f62871c.f58120a, 0, 3);
            this.f62871c.setPosition(0);
            a();
            vVar.readBytes(this.f62871c.f58120a, 0, this.f62875g);
            this.f62871c.setPosition(0);
            b();
            this.f62869a.packetStarted(this.f62876h, 4);
            this.f62869a.consume(vVar);
            this.f62869a.packetFinished(false);
        }

        public void seek() {
            this.f62874f = false;
            this.f62869a.seek();
        }
    }

    public z() {
        this(new TimestampAdjuster(0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e8.e[] b() {
        return new e8.e[]{new z()};
    }

    private void c(long j10) {
        if (this.f62868k) {
            return;
        }
        this.f62868k = true;
        if (this.f62861d.getDurationUs() == -9223372036854775807L) {
            this.f62867j.seekMap(new h.b(this.f62861d.getDurationUs()));
            return;
        }
        x xVar = new x(this.f62861d.getScrTimestampAdjuster(), this.f62861d.getDurationUs(), j10);
        this.f62866i = xVar;
        this.f62867j.seekMap(xVar.getSeekMap());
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
        this.f62867j = gVar;
    }

    @Override // e8.e
    public int read(e8.f fVar, e8.n nVar) throws IOException {
        l mVar;
        Assertions.checkStateNotNull(this.f62867j);
        long length = fVar.getLength();
        if (length != -1 && !this.f62861d.isDurationReadFinished()) {
            return this.f62861d.readDuration(fVar, nVar);
        }
        c(length);
        x xVar = this.f62866i;
        if (xVar != null && xVar.isSeeking()) {
            return this.f62866i.handlePendingSeek(fVar, nVar);
        }
        fVar.resetPeekPosition();
        long peekPosition = length != -1 ? length - fVar.getPeekPosition() : -1L;
        if ((peekPosition != -1 && peekPosition < 4) || !fVar.peekFully(this.f62860c.getData(), 0, 4, true)) {
            return -1;
        }
        this.f62860c.setPosition(0);
        int i10 = this.f62860c.readInt();
        if (i10 == 441) {
            return -1;
        }
        if (i10 == 442) {
            fVar.peekFully(this.f62860c.getData(), 0, 10);
            this.f62860c.setPosition(9);
            fVar.skipFully((this.f62860c.readUnsignedByte() & 7) + 14);
            return 0;
        }
        if (i10 == 443) {
            fVar.peekFully(this.f62860c.getData(), 0, 2);
            this.f62860c.setPosition(0);
            fVar.skipFully(this.f62860c.readUnsignedShort() + 6);
            return 0;
        }
        if (((i10 & (-256)) >> 8) != 1) {
            fVar.skipFully(1);
            return 0;
        }
        int i11 = i10 & 255;
        a aVar = (a) this.f62859b.get(i11);
        if (!this.f62862e) {
            if (aVar == null) {
                if (i11 == 189) {
                    mVar = new c(MimeTypes.VIDEO_PS);
                    this.f62863f = true;
                    this.f62865h = fVar.getPosition();
                } else if ((i10 & 224) == 192) {
                    mVar = new s(MimeTypes.VIDEO_PS);
                    this.f62863f = true;
                    this.f62865h = fVar.getPosition();
                } else if ((i10 & 240) == 224) {
                    mVar = new m(MimeTypes.VIDEO_PS);
                    this.f62864g = true;
                    this.f62865h = fVar.getPosition();
                } else {
                    mVar = null;
                }
                if (mVar != null) {
                    mVar.createTracks(this.f62867j, new i0.d(i11, 256));
                    aVar = new a(mVar, this.f62858a);
                    this.f62859b.put(i11, aVar);
                }
            }
            if (fVar.getPosition() > ((this.f62863f && this.f62864g) ? this.f62865h + PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.f62862e = true;
                this.f62867j.endTracks();
            }
        }
        fVar.peekFully(this.f62860c.getData(), 0, 2);
        this.f62860c.setPosition(0);
        int unsignedShort = this.f62860c.readUnsignedShort() + 6;
        if (aVar == null) {
            fVar.skipFully(unsignedShort);
        } else {
            this.f62860c.reset(unsignedShort);
            fVar.readFully(this.f62860c.getData(), 0, unsignedShort);
            this.f62860c.setPosition(6);
            aVar.consume(this.f62860c);
            io.bidmachine.media3.common.util.v vVar = this.f62860c;
            vVar.setLimit(vVar.capacity());
        }
        return 0;
    }

    @Override // e8.e
    public void release() {
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        boolean z10 = this.f62858a.getTimestampOffsetUs() == -9223372036854775807L;
        if (!z10) {
            long firstSampleTimestampUs = this.f62858a.getFirstSampleTimestampUs();
            z10 = (firstSampleTimestampUs == -9223372036854775807L || firstSampleTimestampUs == 0 || firstSampleTimestampUs == j11) ? false : true;
        }
        if (z10) {
            this.f62858a.reset(j11);
        }
        x xVar = this.f62866i;
        if (xVar != null) {
            xVar.setSeekTargetUs(j11);
        }
        for (int i10 = 0; i10 < this.f62859b.size(); i10++) {
            ((a) this.f62859b.valueAt(i10)).seek();
        }
    }

    @Override // e8.e
    public boolean sniff(e8.f fVar) throws IOException {
        byte[] bArr = new byte[14];
        fVar.peekFully(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        fVar.advancePeekPosition(bArr[13] & 7);
        fVar.peekFully(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    public z(TimestampAdjuster timestampAdjuster) {
        this.f62858a = timestampAdjuster;
        this.f62860c = new io.bidmachine.media3.common.util.v(4096);
        this.f62859b = new SparseArray();
        this.f62861d = new PsDurationReader();
    }
}
