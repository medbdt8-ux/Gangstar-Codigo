package io.odeeo.internal.r;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.g0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.f.a;
import io.odeeo.internal.r.d0;
import java.util.Collections;

/* JADX INFO: loaded from: classes10.dex */
public final class p implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f74504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.s0.w f74506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.odeeo.internal.i.x f74507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f74508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public io.odeeo.internal.d.t f74509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f74510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f74511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f74512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f74513j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f74514k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f74515l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f74516m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f74517n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f74518o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f74519p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f74520q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f74521r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f74522s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f74523t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public String f74524u;

    public p(@Nullable String str) {
        this.f74504a = str;
        io.odeeo.internal.s0.x xVar = new io.odeeo.internal.s0.x(1024);
        this.f74505b = xVar;
        this.f74506c = new io.odeeo.internal.s0.w(xVar.getData());
        this.f74514k = -9223372036854775807L;
    }

    public final void a(io.odeeo.internal.s0.w wVar, int i10) {
        int position = wVar.getPosition();
        if ((position & 7) == 0) {
            this.f74505b.setPosition(position >> 3);
        } else {
            wVar.readBits(this.f74505b.getData(), 0, i10 * 8);
            this.f74505b.setPosition(0);
        }
        this.f74507d.sampleData(this.f74505b, i10);
        long j10 = this.f74514k;
        if (j10 != -9223372036854775807L) {
            this.f74507d.sampleMetadata(j10, 1, i10, 0, null);
            this.f74514k += this.f74522s;
        }
    }

    public final void b(io.odeeo.internal.s0.w wVar) throws g0 {
        if (!wVar.readBit()) {
            this.f74515l = true;
            f(wVar);
        } else if (!this.f74515l) {
            return;
        }
        if (this.f74516m != 0) {
            throw g0.createForMalformedContainer(null, null);
        }
        if (this.f74517n != 0) {
            throw g0.createForMalformedContainer(null, null);
        }
        a(wVar, e(wVar));
        if (this.f74519p) {
            wVar.skipBits((int) this.f74520q);
        }
    }

    public final int c(io.odeeo.internal.s0.w wVar) throws g0 {
        int iBitsLeft = wVar.bitsLeft();
        a.b audioSpecificConfig = io.odeeo.internal.f.a.parseAudioSpecificConfig(wVar, true);
        this.f74524u = audioSpecificConfig.f71646c;
        this.f74521r = audioSpecificConfig.f71644a;
        this.f74523t = audioSpecificConfig.f71645b;
        return iBitsLeft - wVar.bitsLeft();
    }

    @Override // io.odeeo.internal.r.j
    public void consume(io.odeeo.internal.s0.x xVar) throws g0 {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74507d);
        while (xVar.bytesLeft() > 0) {
            int i10 = this.f74510g;
            if (i10 != 0) {
                if (i10 == 1) {
                    int unsignedByte = xVar.readUnsignedByte();
                    if ((unsignedByte & 224) == 224) {
                        this.f74513j = unsignedByte;
                        this.f74510g = 2;
                    } else if (unsignedByte != 86) {
                        this.f74510g = 0;
                    }
                } else if (i10 == 2) {
                    int unsignedByte2 = ((this.f74513j & (-225)) << 8) | xVar.readUnsignedByte();
                    this.f74512i = unsignedByte2;
                    if (unsignedByte2 > this.f74505b.getData().length) {
                        a(this.f74512i);
                    }
                    this.f74511h = 0;
                    this.f74510g = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(xVar.bytesLeft(), this.f74512i - this.f74511h);
                    xVar.readBytes(this.f74506c.f74984a, this.f74511h, iMin);
                    int i11 = this.f74511h + iMin;
                    this.f74511h = i11;
                    if (i11 == this.f74512i) {
                        this.f74506c.setPosition(0);
                        b(this.f74506c);
                        this.f74510g = 0;
                    }
                }
            } else if (xVar.readUnsignedByte() == 86) {
                this.f74510g = 1;
            }
        }
    }

    @Override // io.odeeo.internal.r.j
    public void createTracks(io.odeeo.internal.i.j jVar, d0.d dVar) {
        dVar.generateNewId();
        this.f74507d = jVar.track(dVar.getTrackId(), 1);
        this.f74508e = dVar.getFormatId();
    }

    public final void d(io.odeeo.internal.s0.w wVar) {
        int bits = wVar.readBits(3);
        this.f74518o = bits;
        if (bits == 0) {
            wVar.skipBits(8);
            return;
        }
        if (bits == 1) {
            wVar.skipBits(9);
            return;
        }
        if (bits == 3 || bits == 4 || bits == 5) {
            wVar.skipBits(6);
        } else {
            if (bits != 6 && bits != 7) {
                throw new IllegalStateException();
            }
            wVar.skipBits(1);
        }
    }

    public final int e(io.odeeo.internal.s0.w wVar) throws g0 {
        int bits;
        if (this.f74518o != 0) {
            throw g0.createForMalformedContainer(null, null);
        }
        int i10 = 0;
        do {
            bits = wVar.readBits(8);
            i10 += bits;
        } while (bits == 255);
        return i10;
    }

    public final void f(io.odeeo.internal.s0.w wVar) throws g0 {
        boolean bit;
        int bits = wVar.readBits(1);
        int bits2 = bits == 1 ? wVar.readBits(1) : 0;
        this.f74516m = bits2;
        if (bits2 != 0) {
            throw g0.createForMalformedContainer(null, null);
        }
        if (bits == 1) {
            a(wVar);
        }
        if (!wVar.readBit()) {
            throw g0.createForMalformedContainer(null, null);
        }
        this.f74517n = wVar.readBits(6);
        int bits3 = wVar.readBits(4);
        int bits4 = wVar.readBits(3);
        if (bits3 != 0 || bits4 != 0) {
            throw g0.createForMalformedContainer(null, null);
        }
        if (bits == 0) {
            int position = wVar.getPosition();
            int iC = c(wVar);
            wVar.setPosition(position);
            byte[] bArr = new byte[(iC + 7) / 8];
            wVar.readBits(bArr, 0, iC);
            io.odeeo.internal.d.t tVarBuild = new t.b().setId(this.f74508e).setSampleMimeType("audio/mp4a-latm").setCodecs(this.f74524u).setChannelCount(this.f74523t).setSampleRate(this.f74521r).setInitializationData(Collections.singletonList(bArr)).setLanguage(this.f74504a).build();
            if (!tVarBuild.equals(this.f74509f)) {
                this.f74509f = tVarBuild;
                this.f74522s = 1024000000 / ((long) tVarBuild.f71262z);
                this.f74507d.format(tVarBuild);
            }
        } else {
            wVar.skipBits(((int) a(wVar)) - c(wVar));
        }
        d(wVar);
        boolean bit2 = wVar.readBit();
        this.f74519p = bit2;
        this.f74520q = 0L;
        if (bit2) {
            if (bits == 1) {
                this.f74520q = a(wVar);
            } else {
                do {
                    bit = wVar.readBit();
                    this.f74520q = (this.f74520q << 8) + ((long) wVar.readBits(8));
                } while (bit);
            }
        }
        if (wVar.readBit()) {
            wVar.skipBits(8);
        }
    }

    @Override // io.odeeo.internal.r.j
    public void packetFinished() {
    }

    @Override // io.odeeo.internal.r.j
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f74514k = j10;
        }
    }

    @Override // io.odeeo.internal.r.j
    public void seek() {
        this.f74510g = 0;
        this.f74514k = -9223372036854775807L;
        this.f74515l = false;
    }

    public final void a(int i10) {
        this.f74505b.reset(i10);
        this.f74506c.reset(this.f74505b.getData());
    }

    public static long a(io.odeeo.internal.s0.w wVar) {
        return wVar.readBits((wVar.readBits(2) + 1) * 8);
    }
}
