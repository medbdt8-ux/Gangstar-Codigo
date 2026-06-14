package io.odeeo.internal.r;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.g0;
import io.odeeo.internal.i.h;
import io.odeeo.internal.i.v;
import io.odeeo.internal.r.d0;
import io.odeeo.internal.r.w;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class w implements io.odeeo.internal.i.h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final io.odeeo.internal.i.l f74567l = new io.odeeo.internal.i.l() { // from class: wb.e
        @Override // io.odeeo.internal.i.l
        public final h[] createExtractors() {
            return w.a();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.s0.e0 f74568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<a> f74569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f74571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f74572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f74573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f74574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f74575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public u f74576i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public io.odeeo.internal.i.j f74577j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f74578k;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f74579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.s0.e0 f74580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.s0.w f74581c = new io.odeeo.internal.s0.w(new byte[64]);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f74582d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f74583e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f74584f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f74585g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f74586h;

        public a(j jVar, io.odeeo.internal.s0.e0 e0Var) {
            this.f74579a = jVar;
            this.f74580b = e0Var;
        }

        public final void a() {
            this.f74581c.skipBits(8);
            this.f74582d = this.f74581c.readBit();
            this.f74583e = this.f74581c.readBit();
            this.f74581c.skipBits(6);
            this.f74585g = this.f74581c.readBits(8);
        }

        public final void b() {
            this.f74586h = 0L;
            if (this.f74582d) {
                this.f74581c.skipBits(4);
                long bits = ((long) this.f74581c.readBits(3)) << 30;
                this.f74581c.skipBits(1);
                long bits2 = bits | ((long) (this.f74581c.readBits(15) << 15));
                this.f74581c.skipBits(1);
                long bits3 = bits2 | ((long) this.f74581c.readBits(15));
                this.f74581c.skipBits(1);
                if (!this.f74584f && this.f74583e) {
                    this.f74581c.skipBits(4);
                    long bits4 = ((long) this.f74581c.readBits(3)) << 30;
                    this.f74581c.skipBits(1);
                    long bits5 = bits4 | ((long) (this.f74581c.readBits(15) << 15));
                    this.f74581c.skipBits(1);
                    long bits6 = bits5 | ((long) this.f74581c.readBits(15));
                    this.f74581c.skipBits(1);
                    this.f74580b.adjustTsTimestamp(bits6);
                    this.f74584f = true;
                }
                this.f74586h = this.f74580b.adjustTsTimestamp(bits3);
            }
        }

        public void consume(io.odeeo.internal.s0.x xVar) throws g0 {
            xVar.readBytes(this.f74581c.f74984a, 0, 3);
            this.f74581c.setPosition(0);
            a();
            xVar.readBytes(this.f74581c.f74984a, 0, this.f74585g);
            this.f74581c.setPosition(0);
            b();
            this.f74579a.packetStarted(this.f74586h, 4);
            this.f74579a.consume(xVar);
            this.f74579a.packetFinished();
        }

        public void seek() {
            this.f74584f = false;
            this.f74579a.seek();
        }
    }

    public w() {
        this(new io.odeeo.internal.s0.e0(0L));
    }

    public static /* synthetic */ io.odeeo.internal.i.h[] a() {
        return new io.odeeo.internal.i.h[]{new w()};
    }

    @Override // io.odeeo.internal.i.h
    public void init(io.odeeo.internal.i.j jVar) {
        this.f74577j = jVar;
    }

    @Override // io.odeeo.internal.i.h
    public int read(io.odeeo.internal.i.i iVar, io.odeeo.internal.i.u uVar) throws IOException {
        j kVar;
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74577j);
        long length = iVar.getLength();
        if (length != -1 && !this.f74571d.isDurationReadFinished()) {
            return this.f74571d.readDuration(iVar, uVar);
        }
        a(length);
        u uVar2 = this.f74576i;
        if (uVar2 != null && uVar2.isSeeking()) {
            return this.f74576i.handlePendingSeek(iVar, uVar);
        }
        iVar.resetPeekPosition();
        long peekPosition = length != -1 ? length - iVar.getPeekPosition() : -1L;
        if ((peekPosition != -1 && peekPosition < 4) || !iVar.peekFully(this.f74570c.getData(), 0, 4, true)) {
            return -1;
        }
        this.f74570c.setPosition(0);
        int i10 = this.f74570c.readInt();
        if (i10 == 441) {
            return -1;
        }
        if (i10 == 442) {
            iVar.peekFully(this.f74570c.getData(), 0, 10);
            this.f74570c.setPosition(9);
            iVar.skipFully((this.f74570c.readUnsignedByte() & 7) + 14);
            return 0;
        }
        if (i10 == 443) {
            iVar.peekFully(this.f74570c.getData(), 0, 2);
            this.f74570c.setPosition(0);
            iVar.skipFully(this.f74570c.readUnsignedShort() + 6);
            return 0;
        }
        if (((i10 & (-256)) >> 8) != 1) {
            iVar.skipFully(1);
            return 0;
        }
        int i11 = i10 & 255;
        a aVar = this.f74569b.get(i11);
        if (!this.f74572e) {
            if (aVar == null) {
                if (i11 == 189) {
                    kVar = new b();
                    this.f74573f = true;
                    this.f74575h = iVar.getPosition();
                } else if ((i10 & 224) == 192) {
                    kVar = new q();
                    this.f74573f = true;
                    this.f74575h = iVar.getPosition();
                } else if ((i10 & 240) == 224) {
                    kVar = new k();
                    this.f74574g = true;
                    this.f74575h = iVar.getPosition();
                } else {
                    kVar = null;
                }
                if (kVar != null) {
                    kVar.createTracks(this.f74577j, new d0.d(i11, 256));
                    aVar = new a(kVar, this.f74568a);
                    this.f74569b.put(i11, aVar);
                }
            }
            if (iVar.getPosition() > ((this.f74573f && this.f74574g) ? this.f74575h + PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.f74572e = true;
                this.f74577j.endTracks();
            }
        }
        iVar.peekFully(this.f74570c.getData(), 0, 2);
        this.f74570c.setPosition(0);
        int unsignedShort = this.f74570c.readUnsignedShort() + 6;
        if (aVar == null) {
            iVar.skipFully(unsignedShort);
        } else {
            this.f74570c.reset(unsignedShort);
            iVar.readFully(this.f74570c.getData(), 0, unsignedShort);
            this.f74570c.setPosition(6);
            aVar.consume(this.f74570c);
            io.odeeo.internal.s0.x xVar = this.f74570c;
            xVar.setLimit(xVar.capacity());
        }
        return 0;
    }

    @Override // io.odeeo.internal.i.h
    public void release() {
    }

    @Override // io.odeeo.internal.i.h
    public void seek(long j10, long j11) {
        boolean z10 = true;
        boolean z11 = this.f74568a.getTimestampOffsetUs() == -9223372036854775807L;
        if (z11) {
            z10 = z11;
        } else {
            long firstSampleTimestampUs = this.f74568a.getFirstSampleTimestampUs();
            if (firstSampleTimestampUs == -9223372036854775807L || firstSampleTimestampUs == 0 || firstSampleTimestampUs == j11) {
                z10 = false;
            }
        }
        if (z10) {
            this.f74568a.reset(j11);
        }
        u uVar = this.f74576i;
        if (uVar != null) {
            uVar.setSeekTargetUs(j11);
        }
        for (int i10 = 0; i10 < this.f74569b.size(); i10++) {
            this.f74569b.valueAt(i10).seek();
        }
    }

    @Override // io.odeeo.internal.i.h
    public boolean sniff(io.odeeo.internal.i.i iVar) throws IOException {
        byte[] bArr = new byte[14];
        iVar.peekFully(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        iVar.advancePeekPosition(bArr[13] & 7);
        iVar.peekFully(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    public w(io.odeeo.internal.s0.e0 e0Var) {
        this.f74568a = e0Var;
        this.f74570c = new io.odeeo.internal.s0.x(4096);
        this.f74569b = new SparseArray<>();
        this.f74571d = new v();
    }

    public final void a(long j10) {
        if (this.f74578k) {
            return;
        }
        this.f74578k = true;
        if (this.f74571d.getDurationUs() == -9223372036854775807L) {
            this.f74577j.seekMap(new v.b(this.f74571d.getDurationUs()));
            return;
        }
        u uVar = new u(this.f74571d.getScrTimestampAdjuster(), this.f74571d.getDurationUs(), j10);
        this.f74576i = uVar;
        this.f74577j.seekMap(uVar.getSeekMap());
    }
}
