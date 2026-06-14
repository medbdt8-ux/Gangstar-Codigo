package io.odeeo.internal.r;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.t;
import io.odeeo.internal.f.r;
import io.odeeo.internal.r.d0;

/* JADX INFO: loaded from: classes10.dex */
public final class q implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r.a f74526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f74527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.odeeo.internal.i.x f74528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f74529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f74530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f74531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f74532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f74533i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f74534j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f74535k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f74536l;

    public q() {
        this(null);
    }

    public final void a(io.odeeo.internal.s0.x xVar) {
        byte[] data = xVar.getData();
        int iLimit = xVar.limit();
        for (int position = xVar.getPosition(); position < iLimit; position++) {
            byte b10 = data[position];
            boolean z10 = (b10 & 255) == 255;
            boolean z11 = this.f74533i && (b10 & 224) == 224;
            this.f74533i = z10;
            if (z11) {
                xVar.setPosition(position + 1);
                this.f74533i = false;
                this.f74525a.getData()[1] = data[position];
                this.f74531g = 2;
                this.f74530f = 1;
                return;
            }
        }
        xVar.setPosition(iLimit);
    }

    public final void b(io.odeeo.internal.s0.x xVar) {
        int iMin = Math.min(xVar.bytesLeft(), this.f74535k - this.f74531g);
        this.f74528d.sampleData(xVar, iMin);
        int i10 = this.f74531g + iMin;
        this.f74531g = i10;
        int i11 = this.f74535k;
        if (i10 < i11) {
            return;
        }
        long j10 = this.f74536l;
        if (j10 != -9223372036854775807L) {
            this.f74528d.sampleMetadata(j10, 1, i11, 0, null);
            this.f74536l += this.f74534j;
        }
        this.f74531g = 0;
        this.f74530f = 0;
    }

    public final void c(io.odeeo.internal.s0.x xVar) {
        int iMin = Math.min(xVar.bytesLeft(), 4 - this.f74531g);
        xVar.readBytes(this.f74525a.getData(), this.f74531g, iMin);
        int i10 = this.f74531g + iMin;
        this.f74531g = i10;
        if (i10 < 4) {
            return;
        }
        this.f74525a.setPosition(0);
        if (!this.f74526b.setForHeaderData(this.f74525a.readInt())) {
            this.f74531g = 0;
            this.f74530f = 1;
            return;
        }
        r.a aVar = this.f74526b;
        this.f74535k = aVar.f71814c;
        if (!this.f74532h) {
            this.f74534j = (((long) aVar.f71818g) * 1000000) / ((long) aVar.f71815d);
            this.f74528d.format(new t.b().setId(this.f74529e).setSampleMimeType(this.f74526b.f71813b).setMaxInputSize(4096).setChannelCount(this.f74526b.f71816e).setSampleRate(this.f74526b.f71815d).setLanguage(this.f74527c).build());
            this.f74532h = true;
        }
        this.f74525a.setPosition(0);
        this.f74528d.sampleData(this.f74525a, 4);
        this.f74530f = 2;
    }

    @Override // io.odeeo.internal.r.j
    public void consume(io.odeeo.internal.s0.x xVar) {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74528d);
        while (xVar.bytesLeft() > 0) {
            int i10 = this.f74530f;
            if (i10 == 0) {
                a(xVar);
            } else if (i10 == 1) {
                c(xVar);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                b(xVar);
            }
        }
    }

    @Override // io.odeeo.internal.r.j
    public void createTracks(io.odeeo.internal.i.j jVar, d0.d dVar) {
        dVar.generateNewId();
        this.f74529e = dVar.getFormatId();
        this.f74528d = jVar.track(dVar.getTrackId(), 1);
    }

    @Override // io.odeeo.internal.r.j
    public void packetFinished() {
    }

    @Override // io.odeeo.internal.r.j
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f74536l = j10;
        }
    }

    @Override // io.odeeo.internal.r.j
    public void seek() {
        this.f74530f = 0;
        this.f74531g = 0;
        this.f74533i = false;
        this.f74536l = -9223372036854775807L;
    }

    public q(@Nullable String str) {
        this.f74530f = 0;
        io.odeeo.internal.s0.x xVar = new io.odeeo.internal.s0.x(4);
        this.f74525a = xVar;
        xVar.getData()[0] = -1;
        this.f74526b = new r.a();
        this.f74536l = -9223372036854775807L;
        this.f74527c = str;
    }
}
