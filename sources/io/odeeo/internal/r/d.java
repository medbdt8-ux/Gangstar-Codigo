package io.odeeo.internal.r;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import io.odeeo.internal.d.t;
import io.odeeo.internal.f.c;
import io.odeeo.internal.r.d0;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.s0.w f74293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f74295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f74296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public io.odeeo.internal.i.x f74297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f74298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f74299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f74300h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f74301i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f74302j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public io.odeeo.internal.d.t f74303k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f74304l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f74305m;

    public d() {
        this(null);
    }

    public final boolean a(io.odeeo.internal.s0.x xVar, byte[] bArr, int i10) {
        int iMin = Math.min(xVar.bytesLeft(), i10 - this.f74299g);
        xVar.readBytes(bArr, this.f74299g, iMin);
        int i11 = this.f74299g + iMin;
        this.f74299g = i11;
        return i11 == i10;
    }

    @Override // io.odeeo.internal.r.j
    public void consume(io.odeeo.internal.s0.x xVar) {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74297e);
        while (xVar.bytesLeft() > 0) {
            int i10 = this.f74298f;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(xVar.bytesLeft(), this.f74304l - this.f74299g);
                        this.f74297e.sampleData(xVar, iMin);
                        int i11 = this.f74299g + iMin;
                        this.f74299g = i11;
                        int i12 = this.f74304l;
                        if (i11 == i12) {
                            long j10 = this.f74305m;
                            if (j10 != -9223372036854775807L) {
                                this.f74297e.sampleMetadata(j10, 1, i12, 0, null);
                                this.f74305m += this.f74302j;
                            }
                            this.f74298f = 0;
                        }
                    }
                } else if (a(xVar, this.f74294b.getData(), 16)) {
                    a();
                    this.f74294b.setPosition(0);
                    this.f74297e.sampleData(this.f74294b, 16);
                    this.f74298f = 2;
                }
            } else if (a(xVar)) {
                this.f74298f = 1;
                this.f74294b.getData()[0] = -84;
                this.f74294b.getData()[1] = (byte) (this.f74301i ? 65 : 64);
                this.f74299g = 2;
            }
        }
    }

    @Override // io.odeeo.internal.r.j
    public void createTracks(io.odeeo.internal.i.j jVar, d0.d dVar) {
        dVar.generateNewId();
        this.f74296d = dVar.getFormatId();
        this.f74297e = jVar.track(dVar.getTrackId(), 1);
    }

    @Override // io.odeeo.internal.r.j
    public void packetFinished() {
    }

    @Override // io.odeeo.internal.r.j
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f74305m = j10;
        }
    }

    @Override // io.odeeo.internal.r.j
    public void seek() {
        this.f74298f = 0;
        this.f74299g = 0;
        this.f74300h = false;
        this.f74301i = false;
        this.f74305m = -9223372036854775807L;
    }

    public d(@Nullable String str) {
        io.odeeo.internal.s0.w wVar = new io.odeeo.internal.s0.w(new byte[16]);
        this.f74293a = wVar;
        this.f74294b = new io.odeeo.internal.s0.x(wVar.f74984a);
        this.f74298f = 0;
        this.f74299g = 0;
        this.f74300h = false;
        this.f74301i = false;
        this.f74305m = -9223372036854775807L;
        this.f74295c = str;
    }

    public final boolean a(io.odeeo.internal.s0.x xVar) {
        int unsignedByte;
        while (true) {
            if (xVar.bytesLeft() <= 0) {
                return false;
            }
            if (!this.f74300h) {
                this.f74300h = xVar.readUnsignedByte() == 172;
            } else {
                unsignedByte = xVar.readUnsignedByte();
                this.f74300h = unsignedByte == 172;
                if (unsignedByte == 64 || unsignedByte == 65) {
                    break;
                }
            }
        }
        this.f74301i = unsignedByte == 65;
        return true;
    }

    public final void a() {
        this.f74293a.setPosition(0);
        c.b ac4SyncframeInfo = io.odeeo.internal.f.c.parseAc4SyncframeInfo(this.f74293a);
        io.odeeo.internal.d.t tVar = this.f74303k;
        if (tVar == null || ac4SyncframeInfo.f71662c != tVar.f71261y || ac4SyncframeInfo.f71661b != tVar.f71262z || !MimeTypes.AUDIO_AC4.equals(tVar.f71248l)) {
            io.odeeo.internal.d.t tVarBuild = new t.b().setId(this.f74296d).setSampleMimeType(MimeTypes.AUDIO_AC4).setChannelCount(ac4SyncframeInfo.f71662c).setSampleRate(ac4SyncframeInfo.f71661b).setLanguage(this.f74295c).build();
            this.f74303k = tVarBuild;
            this.f74297e.format(tVarBuild);
        }
        this.f74304l = ac4SyncframeInfo.f71663d;
        this.f74302j = (((long) ac4SyncframeInfo.f71664e) * 1000000) / ((long) this.f74303k.f71262z);
    }
}
