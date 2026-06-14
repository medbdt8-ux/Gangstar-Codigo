package io.odeeo.internal.r;

import androidx.annotation.Nullable;
import com.google.android.material.internal.ViewUtils;
import io.odeeo.internal.d.g0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.f.a;
import io.odeeo.internal.r.d0;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements j {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte[] f74331v = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f74332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.s0.w f74333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f74335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f74336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public io.odeeo.internal.i.x f74337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public io.odeeo.internal.i.x f74338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f74339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f74340i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f74341j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f74342k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f74343l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f74344m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f74345n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f74346o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f74347p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f74348q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f74349r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f74350s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public io.odeeo.internal.i.x f74351t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f74352u;

    public f(boolean z10) {
        this(z10, null);
    }

    public static boolean isAdtsSyncWord(int i10) {
        return (i10 & 65526) == 65520;
    }

    public final boolean a(io.odeeo.internal.s0.x xVar, byte[] bArr, int i10) {
        int iMin = Math.min(xVar.bytesLeft(), i10 - this.f74340i);
        xVar.readBytes(bArr, this.f74340i, iMin);
        int i11 = this.f74340i + iMin;
        this.f74340i = i11;
        return i11 == i10;
    }

    public final void b(io.odeeo.internal.s0.x xVar) {
        byte[] data = xVar.getData();
        int position = xVar.getPosition();
        int iLimit = xVar.limit();
        while (position < iLimit) {
            int i10 = position + 1;
            byte b10 = data[position];
            int i11 = b10 & 255;
            if (this.f74341j == 512 && a((byte) -1, (byte) i11) && (this.f74343l || a(xVar, position - 1))) {
                this.f74346o = (b10 & 8) >> 3;
                this.f74342k = (b10 & 1) == 0;
                if (this.f74343l) {
                    g();
                } else {
                    e();
                }
                xVar.setPosition(i10);
                return;
            }
            int i12 = this.f74341j;
            int i13 = i11 | i12;
            if (i13 == 329) {
                this.f74341j = ViewUtils.EDGE_TO_EDGE_FLAGS;
            } else if (i13 == 511) {
                this.f74341j = 512;
            } else if (i13 == 836) {
                this.f74341j = 1024;
            } else if (i13 == 1075) {
                h();
                xVar.setPosition(i10);
                return;
            } else if (i12 != 256) {
                this.f74341j = 256;
            }
            position = i10;
        }
        xVar.setPosition(position);
    }

    public final void c() {
        this.f74338g.sampleData(this.f74334c, 10);
        this.f74334c.setPosition(6);
        a(this.f74338g, 0L, 10, this.f74334c.readSynchSafeInt() + 10);
    }

    @Override // io.odeeo.internal.r.j
    public void consume(io.odeeo.internal.s0.x xVar) throws g0 {
        a();
        while (xVar.bytesLeft() > 0) {
            int i10 = this.f74339h;
            if (i10 == 0) {
                b(xVar);
            } else if (i10 == 1) {
                a(xVar);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    if (a(xVar, this.f74333b.f74984a, this.f74342k ? 7 : 5)) {
                        b();
                    }
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    c(xVar);
                }
            } else if (a(xVar, this.f74334c.getData(), 10)) {
                c();
            }
        }
    }

    @Override // io.odeeo.internal.r.j
    public void createTracks(io.odeeo.internal.i.j jVar, d0.d dVar) {
        dVar.generateNewId();
        this.f74336e = dVar.getFormatId();
        io.odeeo.internal.i.x xVarTrack = jVar.track(dVar.getTrackId(), 1);
        this.f74337f = xVarTrack;
        this.f74351t = xVarTrack;
        if (!this.f74332a) {
            this.f74338g = new io.odeeo.internal.i.g();
            return;
        }
        dVar.generateNewId();
        io.odeeo.internal.i.x xVarTrack2 = jVar.track(dVar.getTrackId(), 5);
        this.f74338g = xVarTrack2;
        xVarTrack2.format(new t.b().setId(dVar.getFormatId()).setSampleMimeType("application/id3").build());
    }

    public final void d() {
        this.f74343l = false;
        f();
    }

    public final void e() {
        this.f74339h = 1;
        this.f74340i = 0;
    }

    public final void f() {
        this.f74339h = 0;
        this.f74340i = 0;
        this.f74341j = 256;
    }

    public final void g() {
        this.f74339h = 3;
        this.f74340i = 0;
    }

    public long getSampleDurationUs() {
        return this.f74348q;
    }

    public final void h() {
        this.f74339h = 2;
        this.f74340i = f74331v.length;
        this.f74349r = 0;
        this.f74334c.setPosition(0);
    }

    @Override // io.odeeo.internal.r.j
    public void packetFinished() {
    }

    @Override // io.odeeo.internal.r.j
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f74350s = j10;
        }
    }

    @Override // io.odeeo.internal.r.j
    public void seek() {
        this.f74350s = -9223372036854775807L;
        d();
    }

    public f(boolean z10, @Nullable String str) {
        this.f74333b = new io.odeeo.internal.s0.w(new byte[7]);
        this.f74334c = new io.odeeo.internal.s0.x(Arrays.copyOf(f74331v, 10));
        f();
        this.f74344m = -1;
        this.f74345n = -1;
        this.f74348q = -9223372036854775807L;
        this.f74350s = -9223372036854775807L;
        this.f74332a = z10;
        this.f74335d = str;
    }

    public final void a(io.odeeo.internal.i.x xVar, long j10, int i10, int i11) {
        this.f74339h = 4;
        this.f74340i = i10;
        this.f74351t = xVar;
        this.f74352u = j10;
        this.f74349r = i11;
    }

    public final void c(io.odeeo.internal.s0.x xVar) {
        int iMin = Math.min(xVar.bytesLeft(), this.f74349r - this.f74340i);
        this.f74351t.sampleData(xVar, iMin);
        int i10 = this.f74340i + iMin;
        this.f74340i = i10;
        int i11 = this.f74349r;
        if (i10 == i11) {
            long j10 = this.f74350s;
            if (j10 != -9223372036854775807L) {
                this.f74351t.sampleMetadata(j10, 1, i11, 0, null);
                this.f74350s += this.f74352u;
            }
            f();
        }
    }

    public final void a(io.odeeo.internal.s0.x xVar) {
        if (xVar.bytesLeft() == 0) {
            return;
        }
        this.f74333b.f74984a[0] = xVar.getData()[xVar.getPosition()];
        this.f74333b.setPosition(2);
        int bits = this.f74333b.readBits(4);
        int i10 = this.f74345n;
        if (i10 != -1 && bits != i10) {
            d();
            return;
        }
        if (!this.f74343l) {
            this.f74343l = true;
            this.f74344m = this.f74346o;
            this.f74345n = bits;
        }
        g();
    }

    public final boolean a(io.odeeo.internal.s0.x xVar, int i10) {
        xVar.setPosition(i10 + 1);
        if (!b(xVar, this.f74333b.f74984a, 1)) {
            return false;
        }
        this.f74333b.setPosition(4);
        int bits = this.f74333b.readBits(1);
        int i11 = this.f74344m;
        if (i11 != -1 && bits != i11) {
            return false;
        }
        if (this.f74345n != -1) {
            if (!b(xVar, this.f74333b.f74984a, 1)) {
                return true;
            }
            this.f74333b.setPosition(2);
            if (this.f74333b.readBits(4) != this.f74345n) {
                return false;
            }
            xVar.setPosition(i10 + 2);
        }
        if (!b(xVar, this.f74333b.f74984a, 4)) {
            return true;
        }
        this.f74333b.setPosition(14);
        int bits2 = this.f74333b.readBits(13);
        if (bits2 < 7) {
            return false;
        }
        byte[] data = xVar.getData();
        int iLimit = xVar.limit();
        int i12 = i10 + bits2;
        if (i12 >= iLimit) {
            return true;
        }
        byte b10 = data[i12];
        if (b10 == -1) {
            int i13 = i12 + 1;
            if (i13 == iLimit) {
                return true;
            }
            return a((byte) -1, data[i13]) && ((data[i13] & 8) >> 3) == bits;
        }
        if (b10 != 73) {
            return false;
        }
        int i14 = i12 + 1;
        if (i14 == iLimit) {
            return true;
        }
        if (data[i14] != 68) {
            return false;
        }
        int i15 = i12 + 2;
        return i15 == iLimit || data[i15] == 51;
    }

    public final boolean b(io.odeeo.internal.s0.x xVar, byte[] bArr, int i10) {
        if (xVar.bytesLeft() < i10) {
            return false;
        }
        xVar.readBytes(bArr, 0, i10);
        return true;
    }

    public final void b() throws g0 {
        this.f74333b.setPosition(0);
        if (!this.f74347p) {
            int i10 = 2;
            int bits = this.f74333b.readBits(2) + 1;
            if (bits != 2) {
                io.odeeo.internal.s0.p.w("AdtsReader", "Detected audio object type: " + bits + ", but assuming AAC LC.");
            } else {
                i10 = bits;
            }
            this.f74333b.skipBits(5);
            byte[] bArrBuildAudioSpecificConfig = io.odeeo.internal.f.a.buildAudioSpecificConfig(i10, this.f74345n, this.f74333b.readBits(3));
            a.b audioSpecificConfig = io.odeeo.internal.f.a.parseAudioSpecificConfig(bArrBuildAudioSpecificConfig);
            io.odeeo.internal.d.t tVarBuild = new t.b().setId(this.f74336e).setSampleMimeType("audio/mp4a-latm").setCodecs(audioSpecificConfig.f71646c).setChannelCount(audioSpecificConfig.f71645b).setSampleRate(audioSpecificConfig.f71644a).setInitializationData(Collections.singletonList(bArrBuildAudioSpecificConfig)).setLanguage(this.f74335d).build();
            this.f74348q = 1024000000 / ((long) tVarBuild.f71262z);
            this.f74337f.format(tVarBuild);
            this.f74347p = true;
        } else {
            this.f74333b.skipBits(10);
        }
        this.f74333b.skipBits(4);
        int bits2 = this.f74333b.readBits(13);
        int i11 = bits2 - 7;
        if (this.f74342k) {
            i11 = bits2 - 9;
        }
        a(this.f74337f, this.f74348q, 0, i11);
    }

    public final boolean a(byte b10, byte b11) {
        return isAdtsSyncWord(((b10 & 255) << 8) | (b11 & 255));
    }

    public final void a() {
        io.odeeo.internal.s0.a.checkNotNull(this.f74337f);
        io.odeeo.internal.s0.g0.castNonNull(this.f74351t);
        io.odeeo.internal.s0.g0.castNonNull(this.f74338g);
    }
}
