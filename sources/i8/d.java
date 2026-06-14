package i8;

import e8.e;
import e8.f;
import e8.g;
import e8.i;
import e8.n;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.FlacFrameReader;
import io.bidmachine.media3.extractor.FlacMetadataReader;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.k;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final i f55324o = new i() { // from class: i8.c
        @Override // e8.i
        public final e[] createExtractors() {
            return d.f();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f55325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f55326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f55327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FlacFrameReader.a f55328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g f55329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f55330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f55331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f55332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.bidmachine.media3.extractor.e f55333i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f55334j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f55335k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f55336l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f55337m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f55338n;

    public d() {
        this(0);
    }

    private long b(v vVar, boolean z10) {
        boolean zCheckAndReadFrameHeader;
        Assertions.checkNotNull(this.f55333i);
        int position = vVar.getPosition();
        while (position <= vVar.limit() - 16) {
            vVar.setPosition(position);
            if (FlacFrameReader.checkAndReadFrameHeader(vVar, this.f55333i, this.f55335k, this.f55328d)) {
                vVar.setPosition(position);
                return this.f55328d.f61545a;
            }
            position++;
        }
        if (!z10) {
            vVar.setPosition(position);
            return -1L;
        }
        while (position <= vVar.limit() - this.f55334j) {
            vVar.setPosition(position);
            try {
                zCheckAndReadFrameHeader = FlacFrameReader.checkAndReadFrameHeader(vVar, this.f55333i, this.f55335k, this.f55328d);
            } catch (IndexOutOfBoundsException unused) {
                zCheckAndReadFrameHeader = false;
            }
            if (vVar.getPosition() <= vVar.limit() ? zCheckAndReadFrameHeader : false) {
                vVar.setPosition(position);
                return this.f55328d.f61545a;
            }
            position++;
        }
        vVar.setPosition(vVar.limit());
        return -1L;
    }

    private void c(f fVar) {
        this.f55335k = FlacMetadataReader.getFrameStartMarker(fVar);
        ((g) Util.castNonNull(this.f55329e)).seekMap(d(fVar.getPosition(), fVar.getLength()));
        this.f55331g = 5;
    }

    private h d(long j10, long j11) {
        Assertions.checkNotNull(this.f55333i);
        io.bidmachine.media3.extractor.e eVar = this.f55333i;
        if (eVar.f61669k != null) {
            return new io.bidmachine.media3.extractor.d(eVar, j10);
        }
        if (j11 == -1 || eVar.f61668j <= 0) {
            return new h.b(eVar.getDurationUs());
        }
        b bVar = new b(eVar, this.f55335k, j10, j11);
        this.f55336l = bVar;
        return bVar.getSeekMap();
    }

    private void e(f fVar) throws IOException {
        byte[] bArr = this.f55325a;
        fVar.peekFully(bArr, 0, bArr.length);
        fVar.resetPeekPosition();
        this.f55331g = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e[] f() {
        return new e[]{new d()};
    }

    private void g() {
        ((k) Util.castNonNull(this.f55330f)).sampleMetadata((this.f55338n * 1000000) / ((long) ((io.bidmachine.media3.extractor.e) Util.castNonNull(this.f55333i)).f61663e), 1, this.f55337m, 0, null);
    }

    private int h(f fVar, n nVar) throws IOException {
        boolean z10;
        Assertions.checkNotNull(this.f55330f);
        Assertions.checkNotNull(this.f55333i);
        b bVar = this.f55336l;
        if (bVar != null && bVar.isSeeking()) {
            return this.f55336l.handlePendingSeek(fVar, nVar);
        }
        if (this.f55338n == -1) {
            this.f55338n = FlacFrameReader.getFirstSampleNumber(fVar, this.f55333i);
            return 0;
        }
        int iLimit = this.f55326b.limit();
        if (iLimit < 32768) {
            int i10 = fVar.read(this.f55326b.getData(), iLimit, 32768 - iLimit);
            z10 = i10 == -1;
            if (!z10) {
                this.f55326b.setLimit(iLimit + i10);
            } else if (this.f55326b.bytesLeft() == 0) {
                g();
                return -1;
            }
        } else {
            z10 = false;
        }
        int position = this.f55326b.getPosition();
        int i11 = this.f55337m;
        int i12 = this.f55334j;
        if (i11 < i12) {
            v vVar = this.f55326b;
            vVar.skipBytes(Math.min(i12 - i11, vVar.bytesLeft()));
        }
        long jB = b(this.f55326b, z10);
        int position2 = this.f55326b.getPosition() - position;
        this.f55326b.setPosition(position);
        this.f55330f.sampleData(this.f55326b, position2);
        this.f55337m += position2;
        if (jB != -1) {
            g();
            this.f55337m = 0;
            this.f55338n = jB;
        }
        int length = this.f55326b.getData().length - this.f55326b.limit();
        if (this.f55326b.bytesLeft() < 16 && length < 16) {
            int iBytesLeft = this.f55326b.bytesLeft();
            System.arraycopy(this.f55326b.getData(), this.f55326b.getPosition(), this.f55326b.getData(), 0, iBytesLeft);
            this.f55326b.setPosition(0);
            this.f55326b.setLimit(iBytesLeft);
        }
        return 0;
    }

    private void i(f fVar) {
        this.f55332h = FlacMetadataReader.readId3Metadata(fVar, !this.f55327c);
        this.f55331g = 1;
    }

    private void j(f fVar) throws IOException {
        FlacMetadataReader.a aVar = new FlacMetadataReader.a(this.f55333i);
        boolean metadataBlock = false;
        while (!metadataBlock) {
            metadataBlock = FlacMetadataReader.readMetadataBlock(fVar, aVar);
            this.f55333i = (io.bidmachine.media3.extractor.e) Util.castNonNull(aVar.f61546a);
        }
        Assertions.checkNotNull(this.f55333i);
        this.f55334j = Math.max(this.f55333i.f61661c, 6);
        ((k) Util.castNonNull(this.f55330f)).format(this.f55333i.getFormat(this.f55325a, this.f55332h).buildUpon().setContainerMimeType("audio/flac").build());
        ((k) Util.castNonNull(this.f55330f)).durationUs(this.f55333i.getDurationUs());
        this.f55331g = 4;
    }

    private void k(f fVar) throws IOException {
        FlacMetadataReader.readStreamMarker(fVar);
        this.f55331g = 3;
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
        return super.getSniffFailureDetails();
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    @Override // e8.e
    public void init(g gVar) {
        this.f55329e = gVar;
        this.f55330f = gVar.track(0, 1);
        gVar.endTracks();
    }

    @Override // e8.e
    public int read(f fVar, n nVar) throws IOException {
        int i10 = this.f55331g;
        if (i10 == 0) {
            i(fVar);
            return 0;
        }
        if (i10 == 1) {
            e(fVar);
            return 0;
        }
        if (i10 == 2) {
            k(fVar);
            return 0;
        }
        if (i10 == 3) {
            j(fVar);
            return 0;
        }
        if (i10 == 4) {
            c(fVar);
            return 0;
        }
        if (i10 == 5) {
            return h(fVar, nVar);
        }
        throw new IllegalStateException();
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        if (j10 == 0) {
            this.f55331g = 0;
        } else {
            b bVar = this.f55336l;
            if (bVar != null) {
                bVar.setSeekTargetUs(j11);
            }
        }
        this.f55338n = j11 != 0 ? -1L : 0L;
        this.f55337m = 0;
        this.f55326b.reset(0);
    }

    @Override // e8.e
    public boolean sniff(f fVar) throws IOException {
        FlacMetadataReader.peekId3Metadata(fVar, false);
        return FlacMetadataReader.checkAndPeekStreamMarker(fVar);
    }

    public d(int i10) {
        this.f55325a = new byte[42];
        this.f55326b = new v(new byte[32768], 0);
        this.f55327c = (i10 & 1) != 0;
        this.f55328d = new FlacFrameReader.a();
        this.f55331g = 0;
    }

    @Override // e8.e
    public void release() {
    }
}
