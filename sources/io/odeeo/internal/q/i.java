package io.odeeo.internal.q;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.odeeo.internal.d.g0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.i.a0;
import io.odeeo.internal.q.h;
import io.odeeo.internal.s0.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class i extends h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public a f74013n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f74014o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f74015p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public a0.d f74016q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public a0.b f74017r;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a0.d f74018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a0.b f74019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f74020c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a0.c[] f74021d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f74022e;

        public a(a0.d dVar, a0.b bVar, byte[] bArr, a0.c[] cVarArr, int i10) {
            this.f74018a = dVar;
            this.f74019b = bVar;
            this.f74020c = bArr;
            this.f74021d = cVarArr;
            this.f74022e = i10;
        }
    }

    @VisibleForTesting
    public static int a(byte b10, int i10, int i11) {
        return (b10 >> i11) & (255 >>> (8 - i10));
    }

    public static boolean verifyBitstreamType(x xVar) {
        try {
            return a0.verifyVorbisHeaderCapturePattern(1, xVar, true);
        } catch (g0 unused) {
            return false;
        }
    }

    @Nullable
    @VisibleForTesting
    public a b(x xVar) throws IOException {
        a0.d dVar = this.f74016q;
        if (dVar == null) {
            this.f74016q = a0.readVorbisIdentificationHeader(xVar);
            return null;
        }
        a0.b bVar = this.f74017r;
        if (bVar == null) {
            this.f74017r = a0.readVorbisCommentHeader(xVar);
            return null;
        }
        byte[] bArr = new byte[xVar.limit()];
        System.arraycopy(xVar.getData(), 0, bArr, 0, xVar.limit());
        return new a(dVar, bVar, bArr, a0.readVorbisModes(xVar, dVar.f72490b), a0.iLog(r4.length - 1));
    }

    @Override // io.odeeo.internal.q.h
    public void c(long j10) {
        super.c(j10);
        this.f74015p = j10 != 0;
        a0.d dVar = this.f74016q;
        this.f74014o = dVar != null ? dVar.f72495g : 0;
    }

    @Override // io.odeeo.internal.q.h
    public void a(boolean z10) {
        super.a(z10);
        if (z10) {
            this.f74013n = null;
            this.f74016q = null;
            this.f74017r = null;
        }
        this.f74014o = 0;
        this.f74015p = false;
    }

    @Override // io.odeeo.internal.q.h
    public long a(x xVar) {
        if ((xVar.getData()[0] & 1) == 1) {
            return -1L;
        }
        int iA = a(xVar.getData()[0], (a) io.odeeo.internal.s0.a.checkStateNotNull(this.f74013n));
        long j10 = this.f74015p ? (this.f74014o + iA) / 4 : 0;
        a(xVar, j10);
        this.f74015p = true;
        this.f74014o = iA;
        return j10;
    }

    @Override // io.odeeo.internal.q.h
    public boolean a(x xVar, long j10, h.b bVar) throws IOException {
        if (this.f74013n != null) {
            io.odeeo.internal.s0.a.checkNotNull(bVar.f74011a);
            return false;
        }
        a aVarB = b(xVar);
        this.f74013n = aVarB;
        if (aVarB == null) {
            return true;
        }
        a0.d dVar = aVarB.f74018a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar.f72498j);
        arrayList.add(aVarB.f74020c);
        bVar.f74011a = new t.b().setSampleMimeType("audio/vorbis").setAverageBitrate(dVar.f72493e).setPeakBitrate(dVar.f72492d).setChannelCount(dVar.f72490b).setSampleRate(dVar.f72491c).setInitializationData(arrayList).build();
        return true;
    }

    @VisibleForTesting
    public static void a(x xVar, long j10) {
        if (xVar.capacity() < xVar.limit() + 4) {
            xVar.reset(Arrays.copyOf(xVar.getData(), xVar.limit() + 4));
        } else {
            xVar.setLimit(xVar.limit() + 4);
        }
        byte[] data = xVar.getData();
        data[xVar.limit() - 4] = (byte) (j10 & 255);
        data[xVar.limit() - 3] = (byte) ((j10 >>> 8) & 255);
        data[xVar.limit() - 2] = (byte) ((j10 >>> 16) & 255);
        data[xVar.limit() - 1] = (byte) ((j10 >>> 24) & 255);
    }

    public static int a(byte b10, a aVar) {
        if (!aVar.f74021d[a(b10, aVar.f74022e, 1)].f72485a) {
            return aVar.f74018a.f72495g;
        }
        return aVar.f74018a.f72496h;
    }
}
