package io.odeeo.internal.r;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.t;
import io.odeeo.internal.f.b;
import io.odeeo.internal.r.d0;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.s0.w f74241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f74243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f74244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public io.odeeo.internal.i.x f74245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f74246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f74247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f74248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f74249i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public io.odeeo.internal.d.t f74250j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f74251k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f74252l;

    public b() {
        this(null);
    }

    public final boolean a(io.odeeo.internal.s0.x xVar, byte[] bArr, int i10) {
        int iMin = Math.min(xVar.bytesLeft(), i10 - this.f74247g);
        xVar.readBytes(bArr, this.f74247g, iMin);
        int i11 = this.f74247g + iMin;
        this.f74247g = i11;
        return i11 == i10;
    }

    @Override // io.odeeo.internal.r.j
    public void consume(io.odeeo.internal.s0.x xVar) {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74245e);
        while (xVar.bytesLeft() > 0) {
            int i10 = this.f74246f;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(xVar.bytesLeft(), this.f74251k - this.f74247g);
                        this.f74245e.sampleData(xVar, iMin);
                        int i11 = this.f74247g + iMin;
                        this.f74247g = i11;
                        int i12 = this.f74251k;
                        if (i11 == i12) {
                            long j10 = this.f74252l;
                            if (j10 != -9223372036854775807L) {
                                this.f74245e.sampleMetadata(j10, 1, i12, 0, null);
                                this.f74252l += this.f74249i;
                            }
                            this.f74246f = 0;
                        }
                    }
                } else if (a(xVar, this.f74242b.getData(), 128)) {
                    a();
                    this.f74242b.setPosition(0);
                    this.f74245e.sampleData(this.f74242b, 128);
                    this.f74246f = 2;
                }
            } else if (a(xVar)) {
                this.f74246f = 1;
                this.f74242b.getData()[0] = 11;
                this.f74242b.getData()[1] = 119;
                this.f74247g = 2;
            }
        }
    }

    @Override // io.odeeo.internal.r.j
    public void createTracks(io.odeeo.internal.i.j jVar, d0.d dVar) {
        dVar.generateNewId();
        this.f74244d = dVar.getFormatId();
        this.f74245e = jVar.track(dVar.getTrackId(), 1);
    }

    @Override // io.odeeo.internal.r.j
    public void packetFinished() {
    }

    @Override // io.odeeo.internal.r.j
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f74252l = j10;
        }
    }

    @Override // io.odeeo.internal.r.j
    public void seek() {
        this.f74246f = 0;
        this.f74247g = 0;
        this.f74248h = false;
        this.f74252l = -9223372036854775807L;
    }

    public b(@Nullable String str) {
        io.odeeo.internal.s0.w wVar = new io.odeeo.internal.s0.w(new byte[128]);
        this.f74241a = wVar;
        this.f74242b = new io.odeeo.internal.s0.x(wVar.f74984a);
        this.f74246f = 0;
        this.f74252l = -9223372036854775807L;
        this.f74243c = str;
    }

    public final boolean a(io.odeeo.internal.s0.x xVar) {
        while (true) {
            if (xVar.bytesLeft() <= 0) {
                return false;
            }
            if (!this.f74248h) {
                this.f74248h = xVar.readUnsignedByte() == 11;
            } else {
                int unsignedByte = xVar.readUnsignedByte();
                if (unsignedByte == 119) {
                    this.f74248h = false;
                    return true;
                }
                this.f74248h = unsignedByte == 11;
            }
        }
    }

    public final void a() {
        this.f74241a.setPosition(0);
        b.C0957b ac3SyncframeInfo = io.odeeo.internal.f.b.parseAc3SyncframeInfo(this.f74241a);
        io.odeeo.internal.d.t tVar = this.f74250j;
        if (tVar == null || ac3SyncframeInfo.f71656d != tVar.f71261y || ac3SyncframeInfo.f71655c != tVar.f71262z || !g0.areEqual(ac3SyncframeInfo.f71653a, tVar.f71248l)) {
            io.odeeo.internal.d.t tVarBuild = new t.b().setId(this.f74244d).setSampleMimeType(ac3SyncframeInfo.f71653a).setChannelCount(ac3SyncframeInfo.f71656d).setSampleRate(ac3SyncframeInfo.f71655c).setLanguage(this.f74243c).build();
            this.f74250j = tVarBuild;
            this.f74245e.format(tVarBuild);
        }
        this.f74251k = ac3SyncframeInfo.f71657e;
        this.f74249i = (((long) ac3SyncframeInfo.f71658f) * 1000000) / ((long) this.f74250j.f71262z);
    }
}
