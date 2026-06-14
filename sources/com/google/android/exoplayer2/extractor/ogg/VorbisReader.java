package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.VorbisUtil;
import com.google.android.exoplayer2.extractor.ogg.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.q;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class VorbisReader extends g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a f22431n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f22432o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f22433p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private VorbisUtil.d f22434q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private VorbisUtil.b f22435r;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final VorbisUtil.d f22436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final VorbisUtil.b f22437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f22438c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final VorbisUtil.c[] f22439d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f22440e;

        public a(VorbisUtil.d dVar, VorbisUtil.b bVar, byte[] bArr, VorbisUtil.c[] cVarArr, int i10) {
            this.f22436a = dVar;
            this.f22437b = bVar;
            this.f22438c = bArr;
            this.f22439d = cVarArr;
            this.f22440e = i10;
        }
    }

    VorbisReader() {
    }

    static void n(q qVar, long j10) {
        if (qVar.capacity() < qVar.limit() + 4) {
            qVar.reset(Arrays.copyOf(qVar.getData(), qVar.limit() + 4));
        } else {
            qVar.setLimit(qVar.limit() + 4);
        }
        byte[] data = qVar.getData();
        data[qVar.limit() - 4] = (byte) (j10 & 255);
        data[qVar.limit() - 3] = (byte) ((j10 >>> 8) & 255);
        data[qVar.limit() - 2] = (byte) ((j10 >>> 16) & 255);
        data[qVar.limit() - 1] = (byte) ((j10 >>> 24) & 255);
    }

    private static int o(byte b10, a aVar) {
        return !aVar.f22439d[p(b10, aVar.f22440e, 1)].f21972a ? aVar.f22436a.f21982g : aVar.f22436a.f21983h;
    }

    static int p(byte b10, int i10, int i11) {
        return (b10 >> i11) & (255 >>> (8 - i10));
    }

    public static boolean verifyBitstreamType(q qVar) {
        try {
            return VorbisUtil.verifyVorbisHeaderCapturePattern(1, qVar, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    protected void e(long j10) {
        super.e(j10);
        this.f22433p = j10 != 0;
        VorbisUtil.d dVar = this.f22434q;
        this.f22432o = dVar != null ? dVar.f21982g : 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    protected long f(q qVar) {
        if ((qVar.getData()[0] & 1) == 1) {
            return -1L;
        }
        int iO = o(qVar.getData()[0], (a) Assertions.checkStateNotNull(this.f22431n));
        long j10 = this.f22433p ? (this.f22432o + iO) / 4 : 0;
        n(qVar, j10);
        this.f22433p = true;
        this.f22432o = iO;
        return j10;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    protected boolean h(q qVar, long j10, g.b bVar) throws ParserException {
        if (this.f22431n != null) {
            Assertions.checkNotNull(bVar.f22487a);
            return false;
        }
        a aVarQ = q(qVar);
        this.f22431n = aVarQ;
        if (aVarQ == null) {
            return true;
        }
        VorbisUtil.d dVar = aVarQ.f22436a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar.f21985j);
        arrayList.add(aVarQ.f22438c);
        bVar.f22487a = new Format.b().setSampleMimeType("audio/vorbis").setAverageBitrate(dVar.f21980e).setPeakBitrate(dVar.f21979d).setChannelCount(dVar.f21977b).setSampleRate(dVar.f21978c).setInitializationData(arrayList).setMetadata(VorbisUtil.parseVorbisComments(ImmutableList.copyOf(aVarQ.f22437b.f21970b))).build();
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f22431n = null;
            this.f22434q = null;
            this.f22435r = null;
        }
        this.f22432o = 0;
        this.f22433p = false;
    }

    a q(q qVar) throws ParserException {
        VorbisUtil.d dVar = this.f22434q;
        if (dVar == null) {
            this.f22434q = VorbisUtil.readVorbisIdentificationHeader(qVar);
            return null;
        }
        VorbisUtil.b bVar = this.f22435r;
        if (bVar == null) {
            this.f22435r = VorbisUtil.readVorbisCommentHeader(qVar);
            return null;
        }
        byte[] bArr = new byte[qVar.limit()];
        System.arraycopy(qVar.getData(), 0, bArr, 0, qVar.limit());
        return new a(dVar, bVar, bArr, VorbisUtil.readVorbisModes(qVar, dVar.f21977b), VorbisUtil.iLog(r4.length - 1));
    }
}
