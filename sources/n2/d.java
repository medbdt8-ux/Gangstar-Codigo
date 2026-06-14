package n2;

import com.google.android.exoplayer2.extractor.FlacFrameReader;
import com.google.android.exoplayer2.extractor.FlacMetadataReader;
import com.google.android.exoplayer2.extractor.e;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import l2.f;
import l2.g;
import l2.h;
import l2.j;
import l2.n;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final j f79979o = new j() { // from class: n2.c
        @Override // l2.j
        public final f[] createExtractors() {
            return d.f();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f79980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f79981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f79982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FlacFrameReader.a f79983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f79984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f79985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f79986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Metadata f79987h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private e f79988i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f79989j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f79990k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f79991l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f79992m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f79993n;

    public d() {
        this(0);
    }

    private long b(q qVar, boolean z10) {
        boolean zCheckAndReadFrameHeader;
        Assertions.checkNotNull(this.f79988i);
        int position = qVar.getPosition();
        while (position <= qVar.limit() - 16) {
            qVar.setPosition(position);
            if (FlacFrameReader.checkAndReadFrameHeader(qVar, this.f79988i, this.f79990k, this.f79983d)) {
                qVar.setPosition(position);
                return this.f79983d.f21962a;
            }
            position++;
        }
        if (!z10) {
            qVar.setPosition(position);
            return -1L;
        }
        while (position <= qVar.limit() - this.f79989j) {
            qVar.setPosition(position);
            try {
                zCheckAndReadFrameHeader = FlacFrameReader.checkAndReadFrameHeader(qVar, this.f79988i, this.f79990k, this.f79983d);
            } catch (IndexOutOfBoundsException unused) {
                zCheckAndReadFrameHeader = false;
            }
            if (qVar.getPosition() <= qVar.limit() ? zCheckAndReadFrameHeader : false) {
                qVar.setPosition(position);
                return this.f79983d.f21962a;
            }
            position++;
        }
        qVar.setPosition(qVar.limit());
        return -1L;
    }

    private void c(g gVar) {
        this.f79990k = FlacMetadataReader.getFrameStartMarker(gVar);
        ((h) Util.castNonNull(this.f79984e)).seekMap(d(gVar.getPosition(), gVar.getLength()));
        this.f79986g = 5;
    }

    private com.google.android.exoplayer2.extractor.g d(long j10, long j11) {
        Assertions.checkNotNull(this.f79988i);
        e eVar = this.f79988i;
        if (eVar.f22057k != null) {
            return new com.google.android.exoplayer2.extractor.d(eVar, j10);
        }
        if (j11 == -1 || eVar.f22056j <= 0) {
            return new g.b(eVar.getDurationUs());
        }
        b bVar = new b(eVar, this.f79990k, j10, j11);
        this.f79991l = bVar;
        return bVar.getSeekMap();
    }

    private void e(l2.g gVar) throws IOException {
        byte[] bArr = this.f79980a;
        gVar.peekFully(bArr, 0, bArr.length);
        gVar.resetPeekPosition();
        this.f79986g = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f[] f() {
        return new f[]{new d()};
    }

    private void g() {
        ((com.google.android.exoplayer2.extractor.h) Util.castNonNull(this.f79985f)).sampleMetadata((this.f79993n * 1000000) / ((long) ((e) Util.castNonNull(this.f79988i)).f22051e), 1, this.f79992m, 0, null);
    }

    private int h(l2.g gVar, n nVar) throws IOException {
        boolean z10;
        Assertions.checkNotNull(this.f79985f);
        Assertions.checkNotNull(this.f79988i);
        b bVar = this.f79991l;
        if (bVar != null && bVar.isSeeking()) {
            return this.f79991l.handlePendingSeek(gVar, nVar);
        }
        if (this.f79993n == -1) {
            this.f79993n = FlacFrameReader.getFirstSampleNumber(gVar, this.f79988i);
            return 0;
        }
        int iLimit = this.f79981b.limit();
        if (iLimit < 32768) {
            int i10 = gVar.read(this.f79981b.getData(), iLimit, 32768 - iLimit);
            z10 = i10 == -1;
            if (!z10) {
                this.f79981b.setLimit(iLimit + i10);
            } else if (this.f79981b.bytesLeft() == 0) {
                g();
                return -1;
            }
        } else {
            z10 = false;
        }
        int position = this.f79981b.getPosition();
        int i11 = this.f79992m;
        int i12 = this.f79989j;
        if (i11 < i12) {
            q qVar = this.f79981b;
            qVar.skipBytes(Math.min(i12 - i11, qVar.bytesLeft()));
        }
        long jB = b(this.f79981b, z10);
        int position2 = this.f79981b.getPosition() - position;
        this.f79981b.setPosition(position);
        this.f79985f.sampleData(this.f79981b, position2);
        this.f79992m += position2;
        if (jB != -1) {
            g();
            this.f79992m = 0;
            this.f79993n = jB;
        }
        if (this.f79981b.bytesLeft() < 16) {
            int iBytesLeft = this.f79981b.bytesLeft();
            System.arraycopy(this.f79981b.getData(), this.f79981b.getPosition(), this.f79981b.getData(), 0, iBytesLeft);
            this.f79981b.setPosition(0);
            this.f79981b.setLimit(iBytesLeft);
        }
        return 0;
    }

    private void i(l2.g gVar) {
        this.f79987h = FlacMetadataReader.readId3Metadata(gVar, !this.f79982c);
        this.f79986g = 1;
    }

    private void j(l2.g gVar) throws IOException {
        FlacMetadataReader.a aVar = new FlacMetadataReader.a(this.f79988i);
        boolean metadataBlock = false;
        while (!metadataBlock) {
            metadataBlock = FlacMetadataReader.readMetadataBlock(gVar, aVar);
            this.f79988i = (e) Util.castNonNull(aVar.f21963a);
        }
        Assertions.checkNotNull(this.f79988i);
        this.f79989j = Math.max(this.f79988i.f22049c, 6);
        ((com.google.android.exoplayer2.extractor.h) Util.castNonNull(this.f79985f)).format(this.f79988i.getFormat(this.f79980a, this.f79987h));
        this.f79986g = 4;
    }

    private void k(l2.g gVar) throws IOException {
        FlacMetadataReader.readStreamMarker(gVar);
        this.f79986g = 3;
    }

    @Override // l2.f
    public void init(h hVar) {
        this.f79984e = hVar;
        this.f79985f = hVar.track(0, 1);
        hVar.endTracks();
    }

    @Override // l2.f
    public int read(l2.g gVar, n nVar) throws IOException {
        int i10 = this.f79986g;
        if (i10 == 0) {
            i(gVar);
            return 0;
        }
        if (i10 == 1) {
            e(gVar);
            return 0;
        }
        if (i10 == 2) {
            k(gVar);
            return 0;
        }
        if (i10 == 3) {
            j(gVar);
            return 0;
        }
        if (i10 == 4) {
            c(gVar);
            return 0;
        }
        if (i10 == 5) {
            return h(gVar, nVar);
        }
        throw new IllegalStateException();
    }

    @Override // l2.f
    public void seek(long j10, long j11) {
        if (j10 == 0) {
            this.f79986g = 0;
        } else {
            b bVar = this.f79991l;
            if (bVar != null) {
                bVar.setSeekTargetUs(j11);
            }
        }
        this.f79993n = j11 != 0 ? -1L : 0L;
        this.f79992m = 0;
        this.f79981b.reset(0);
    }

    @Override // l2.f
    public boolean sniff(l2.g gVar) throws IOException {
        FlacMetadataReader.peekId3Metadata(gVar, false);
        return FlacMetadataReader.checkAndPeekStreamMarker(gVar);
    }

    public d(int i10) {
        this.f79980a = new byte[42];
        this.f79981b = new q(new byte[32768], 0);
        this.f79982c = (i10 & 1) != 0;
        this.f79983d = new FlacFrameReader.a();
        this.f79986g = 0;
    }

    @Override // l2.f
    public void release() {
    }
}
