package io.odeeo.internal.r;

import androidx.annotation.Nullable;
import io.odeeo.internal.r.d0;

/* JADX INFO: loaded from: classes10.dex */
public final class h implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f74358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f74359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.odeeo.internal.i.x f74360d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f74362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f74363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f74364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public io.odeeo.internal.d.t f74365i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f74366j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74357a = new io.odeeo.internal.s0.x(new byte[18]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74361e = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f74367k = -9223372036854775807L;

    public h(@Nullable String str) {
        this.f74358b = str;
    }

    public final boolean a(io.odeeo.internal.s0.x xVar, byte[] bArr, int i10) {
        int iMin = Math.min(xVar.bytesLeft(), i10 - this.f74362f);
        xVar.readBytes(bArr, this.f74362f, iMin);
        int i11 = this.f74362f + iMin;
        this.f74362f = i11;
        return i11 == i10;
    }

    @Override // io.odeeo.internal.r.j
    public void consume(io.odeeo.internal.s0.x xVar) {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74360d);
        while (xVar.bytesLeft() > 0) {
            int i10 = this.f74361e;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(xVar.bytesLeft(), this.f74366j - this.f74362f);
                    this.f74360d.sampleData(xVar, iMin);
                    int i11 = this.f74362f + iMin;
                    this.f74362f = i11;
                    int i12 = this.f74366j;
                    if (i11 == i12) {
                        long j10 = this.f74367k;
                        if (j10 != -9223372036854775807L) {
                            this.f74360d.sampleMetadata(j10, 1, i12, 0, null);
                            this.f74367k += this.f74364h;
                        }
                        this.f74361e = 0;
                    }
                } else if (a(xVar, this.f74357a.getData(), 18)) {
                    a();
                    this.f74357a.setPosition(0);
                    this.f74360d.sampleData(this.f74357a, 18);
                    this.f74361e = 2;
                }
            } else if (a(xVar)) {
                this.f74361e = 1;
            }
        }
    }

    @Override // io.odeeo.internal.r.j
    public void createTracks(io.odeeo.internal.i.j jVar, d0.d dVar) {
        dVar.generateNewId();
        this.f74359c = dVar.getFormatId();
        this.f74360d = jVar.track(dVar.getTrackId(), 1);
    }

    @Override // io.odeeo.internal.r.j
    public void packetFinished() {
    }

    @Override // io.odeeo.internal.r.j
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f74367k = j10;
        }
    }

    @Override // io.odeeo.internal.r.j
    public void seek() {
        this.f74361e = 0;
        this.f74362f = 0;
        this.f74363g = 0;
        this.f74367k = -9223372036854775807L;
    }

    public final boolean a(io.odeeo.internal.s0.x xVar) {
        while (xVar.bytesLeft() > 0) {
            int i10 = this.f74363g << 8;
            this.f74363g = i10;
            int unsignedByte = i10 | xVar.readUnsignedByte();
            this.f74363g = unsignedByte;
            if (io.odeeo.internal.f.o.isSyncWord(unsignedByte)) {
                byte[] data = this.f74357a.getData();
                int i11 = this.f74363g;
                data[0] = (byte) ((i11 >> 24) & 255);
                data[1] = (byte) ((i11 >> 16) & 255);
                data[2] = (byte) ((i11 >> 8) & 255);
                data[3] = (byte) (i11 & 255);
                this.f74362f = 4;
                this.f74363g = 0;
                return true;
            }
        }
        return false;
    }

    public final void a() {
        byte[] data = this.f74357a.getData();
        if (this.f74365i == null) {
            io.odeeo.internal.d.t dtsFormat = io.odeeo.internal.f.o.parseDtsFormat(data, this.f74359c, this.f74358b, null);
            this.f74365i = dtsFormat;
            this.f74360d.format(dtsFormat);
        }
        this.f74366j = io.odeeo.internal.f.o.getDtsFrameSize(data);
        this.f74364h = (int) ((((long) io.odeeo.internal.f.o.parseDtsAudioSampleCount(data)) * 1000000) / ((long) this.f74365i.f71262z));
    }
}
