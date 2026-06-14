package z2;

import androidx.media3.common.MimeTypes;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class l implements l2.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f83511a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Format f83514d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l2.h f83517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f83518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f83519i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f83512b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f83513c = new q();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f83515e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f83516f = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f83520j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f83521k = -9223372036854775807L;

    public l(j jVar, Format format) {
        this.f83511a = jVar;
        this.f83514d = format.buildUpon().setSampleMimeType(MimeTypes.TEXT_EXOPLAYER_CUES).setCodecs(format.f21098m).build();
    }

    private void a() throws ParserException, DecoderException, InterruptedIOException {
        try {
            m mVar = (m) this.f83511a.dequeueInputBuffer();
            while (mVar == null) {
                Thread.sleep(5L);
                mVar = (m) this.f83511a.dequeueInputBuffer();
            }
            mVar.ensureSpaceForWrite(this.f83519i);
            mVar.f21778c.put(this.f83513c.getData(), 0, this.f83519i);
            mVar.f21778c.limit(this.f83519i);
            this.f83511a.queueInputBuffer(mVar);
            n nVar = (n) this.f83511a.dequeueOutputBuffer();
            while (nVar == null) {
                Thread.sleep(5L);
                nVar = (n) this.f83511a.dequeueOutputBuffer();
            }
            for (int i10 = 0; i10 < nVar.getEventTimeCount(); i10++) {
                byte[] bArrEncode = this.f83512b.encode(nVar.getCues(nVar.getEventTime(i10)));
                this.f83515e.add(Long.valueOf(nVar.getEventTime(i10)));
                this.f83516f.add(new q(bArrEncode));
            }
            nVar.release();
        } catch (SubtitleDecoderException e10) {
            throw ParserException.createForMalformedContainer("SubtitleDecoder failed.", e10);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    private boolean b(l2.g gVar) throws IOException {
        int iCapacity = this.f83513c.capacity();
        int i10 = this.f83519i;
        if (iCapacity == i10) {
            this.f83513c.ensureCapacity(i10 + 1024);
        }
        int i11 = gVar.read(this.f83513c.getData(), this.f83519i, this.f83513c.capacity() - this.f83519i);
        if (i11 != -1) {
            this.f83519i += i11;
        }
        long length = gVar.getLength();
        return (length != -1 && ((long) this.f83519i) == length) || i11 == -1;
    }

    private boolean c(l2.g gVar) {
        return gVar.skip((gVar.getLength() > (-1L) ? 1 : (gVar.getLength() == (-1L) ? 0 : -1)) != 0 ? Ints.checkedCast(gVar.getLength()) : 1024) == -1;
    }

    private void d() {
        Assertions.checkStateNotNull(this.f83518h);
        Assertions.checkState(this.f83515e.size() == this.f83516f.size());
        long j10 = this.f83521k;
        for (int iBinarySearchFloor = j10 == -9223372036854775807L ? 0 : Util.binarySearchFloor((List<? extends Comparable<? super Long>>) this.f83515e, Long.valueOf(j10), true, true); iBinarySearchFloor < this.f83516f.size(); iBinarySearchFloor++) {
            q qVar = (q) this.f83516f.get(iBinarySearchFloor);
            qVar.setPosition(0);
            int length = qVar.getData().length;
            this.f83518h.sampleData(qVar, length);
            this.f83518h.sampleMetadata(((Long) this.f83515e.get(iBinarySearchFloor)).longValue(), 1, length, 0, null);
        }
    }

    @Override // l2.f
    public void init(l2.h hVar) {
        Assertions.checkState(this.f83520j == 0);
        this.f83517g = hVar;
        this.f83518h = hVar.track(0, 3);
        this.f83517g.endTracks();
        this.f83517g.seekMap(new com.google.android.exoplayer2.extractor.f(new long[]{0}, new long[]{0}, -9223372036854775807L));
        this.f83518h.format(this.f83514d);
        this.f83520j = 1;
    }

    @Override // l2.f
    public int read(l2.g gVar, l2.n nVar) throws IOException, DecoderException {
        int i10 = this.f83520j;
        Assertions.checkState((i10 == 0 || i10 == 5) ? false : true);
        if (this.f83520j == 1) {
            this.f83513c.reset(gVar.getLength() != -1 ? Ints.checkedCast(gVar.getLength()) : 1024);
            this.f83519i = 0;
            this.f83520j = 2;
        }
        if (this.f83520j == 2 && b(gVar)) {
            a();
            d();
            this.f83520j = 4;
        }
        if (this.f83520j == 3 && c(gVar)) {
            d();
            this.f83520j = 4;
        }
        return this.f83520j == 4 ? -1 : 0;
    }

    @Override // l2.f
    public void release() {
        if (this.f83520j == 5) {
            return;
        }
        this.f83511a.release();
        this.f83520j = 5;
    }

    @Override // l2.f
    public void seek(long j10, long j11) {
        int i10 = this.f83520j;
        Assertions.checkState((i10 == 0 || i10 == 5) ? false : true);
        this.f83521k = j11;
        if (this.f83520j == 2) {
            this.f83520j = 1;
        }
        if (this.f83520j == 4) {
            this.f83520j = 3;
        }
    }

    @Override // l2.f
    public boolean sniff(l2.g gVar) throws IOException {
        return true;
    }
}
