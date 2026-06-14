package io.bidmachine.media3.extractor.ogg;

import androidx.media3.common.MimeTypes;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.VorbisUtil;
import io.bidmachine.media3.extractor.ogg.g;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class VorbisReader extends g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a f62108n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f62109o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f62110p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private VorbisUtil.c f62111q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private VorbisUtil.a f62112r;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final VorbisUtil.c f62113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final VorbisUtil.a f62114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f62115c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final VorbisUtil.b[] f62116d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f62117e;

        public a(VorbisUtil.c cVar, VorbisUtil.a aVar, byte[] bArr, VorbisUtil.b[] bVarArr, int i10) {
            this.f62113a = cVar;
            this.f62114b = aVar;
            this.f62115c = bArr;
            this.f62116d = bVarArr;
            this.f62117e = i10;
        }
    }

    VorbisReader() {
    }

    static void n(v vVar, long j10) {
        if (vVar.capacity() < vVar.limit() + 4) {
            vVar.reset(Arrays.copyOf(vVar.getData(), vVar.limit() + 4));
        } else {
            vVar.setLimit(vVar.limit() + 4);
        }
        byte[] data = vVar.getData();
        data[vVar.limit() - 4] = (byte) (j10 & 255);
        data[vVar.limit() - 3] = (byte) ((j10 >>> 8) & 255);
        data[vVar.limit() - 2] = (byte) ((j10 >>> 16) & 255);
        data[vVar.limit() - 1] = (byte) ((j10 >>> 24) & 255);
    }

    private static int o(byte b10, a aVar) {
        return !aVar.f62116d[p(b10, aVar.f62117e, 1)].f61579a ? aVar.f62113a.f61589g : aVar.f62113a.f61590h;
    }

    static int p(byte b10, int i10, int i11) {
        return (b10 >> i11) & (255 >>> (8 - i10));
    }

    public static boolean verifyBitstreamType(v vVar) {
        try {
            return VorbisUtil.verifyVorbisHeaderCapturePattern(1, vVar, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // io.bidmachine.media3.extractor.ogg.g
    protected void e(long j10) {
        super.e(j10);
        this.f62110p = j10 != 0;
        VorbisUtil.c cVar = this.f62111q;
        this.f62109o = cVar != null ? cVar.f61589g : 0;
    }

    @Override // io.bidmachine.media3.extractor.ogg.g
    protected long f(v vVar) {
        if ((vVar.getData()[0] & 1) == 1) {
            return -1L;
        }
        int iO = o(vVar.getData()[0], (a) Assertions.checkStateNotNull(this.f62108n));
        long j10 = this.f62110p ? (this.f62109o + iO) / 4 : 0;
        n(vVar, j10);
        this.f62110p = true;
        this.f62109o = iO;
        return j10;
    }

    @Override // io.bidmachine.media3.extractor.ogg.g
    protected boolean i(v vVar, long j10, g.b bVar) throws ParserException {
        if (this.f62108n != null) {
            Assertions.checkNotNull(bVar.f62164a);
            return false;
        }
        a aVarQ = q(vVar);
        this.f62108n = aVarQ;
        if (aVarQ == null) {
            return true;
        }
        VorbisUtil.c cVar = aVarQ.f62113a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar.f61592j);
        arrayList.add(aVarQ.f62115c);
        bVar.f62164a = new Format.b().setContainerMimeType(MimeTypes.AUDIO_OGG).setSampleMimeType("audio/vorbis").setAverageBitrate(cVar.f61587e).setPeakBitrate(cVar.f61586d).setChannelCount(cVar.f61584b).setSampleRate(cVar.f61585c).setInitializationData(arrayList).setMetadata(VorbisUtil.parseVorbisComments(ImmutableList.copyOf(aVarQ.f62114b.f61577b))).build();
        return true;
    }

    @Override // io.bidmachine.media3.extractor.ogg.g
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f62108n = null;
            this.f62111q = null;
            this.f62112r = null;
        }
        this.f62109o = 0;
        this.f62110p = false;
    }

    a q(v vVar) throws ParserException {
        VorbisUtil.c cVar = this.f62111q;
        if (cVar == null) {
            this.f62111q = VorbisUtil.readVorbisIdentificationHeader(vVar);
            return null;
        }
        VorbisUtil.a aVar = this.f62112r;
        if (aVar == null) {
            this.f62112r = VorbisUtil.readVorbisCommentHeader(vVar);
            return null;
        }
        byte[] bArr = new byte[vVar.limit()];
        System.arraycopy(vVar.getData(), 0, bArr, 0, vVar.limit());
        return new a(cVar, aVar, bArr, VorbisUtil.readVorbisModes(vVar, cVar.f61584b), VorbisUtil.iLog(r4.length - 1));
    }
}
