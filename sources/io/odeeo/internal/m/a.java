package io.odeeo.internal.m;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import io.odeeo.internal.d.t;
import io.odeeo.internal.i.h;
import io.odeeo.internal.i.i;
import io.odeeo.internal.i.j;
import io.odeeo.internal.i.u;
import io.odeeo.internal.i.v;
import io.odeeo.internal.p.g;
import io.odeeo.internal.s0.x;
import io.odeeo.internal.u.a;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f73309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f73310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f73311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f73312e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.a0.b f73314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i f73315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f73316i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public g f73317j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f73308a = new x(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f73313f = -1;

    public final void a(i iVar) throws IOException {
        this.f73308a.reset(2);
        iVar.peekFully(this.f73308a.getData(), 0, 2);
        iVar.advancePeekPosition(this.f73308a.readUnsignedShort() - 2);
    }

    public final int b(i iVar) throws IOException {
        this.f73308a.reset(2);
        iVar.peekFully(this.f73308a.getData(), 0, 2);
        return this.f73308a.readUnsignedShort();
    }

    public final void c(i iVar) throws IOException {
        this.f73308a.reset(2);
        iVar.readFully(this.f73308a.getData(), 0, 2);
        int unsignedShort = this.f73308a.readUnsignedShort();
        this.f73311d = unsignedShort;
        if (unsignedShort == 65498) {
            if (this.f73313f != -1) {
                this.f73310c = 4;
                return;
            } else {
                a();
                return;
            }
        }
        if ((unsignedShort < 65488 || unsignedShort > 65497) && unsignedShort != 65281) {
            this.f73310c = 1;
        }
    }

    public final void d(i iVar) throws IOException {
        String nullTerminatedString;
        if (this.f73311d == 65505) {
            x xVar = new x(this.f73312e);
            iVar.readFully(xVar.getData(), 0, this.f73312e);
            if (this.f73314g == null && "http://ns.adobe.com/xap/1.0/".equals(xVar.readNullTerminatedString()) && (nullTerminatedString = xVar.readNullTerminatedString()) != null) {
                io.odeeo.internal.a0.b bVarA = a(nullTerminatedString, iVar.getLength());
                this.f73314g = bVarA;
                if (bVarA != null) {
                    this.f73313f = bVarA.f70281d;
                }
            }
        } else {
            iVar.skipFully(this.f73312e);
        }
        this.f73310c = 0;
    }

    public final void e(i iVar) throws IOException {
        this.f73308a.reset(2);
        iVar.readFully(this.f73308a.getData(), 0, 2);
        this.f73312e = this.f73308a.readUnsignedShort() - 2;
        this.f73310c = 2;
    }

    public final void f(i iVar) throws IOException {
        if (!iVar.peekFully(this.f73308a.getData(), 0, 1, true)) {
            a();
            return;
        }
        iVar.resetPeekPosition();
        if (this.f73317j == null) {
            this.f73317j = new g();
        }
        c cVar = new c(iVar, this.f73313f);
        this.f73316i = cVar;
        if (!this.f73317j.sniff(cVar)) {
            a();
        } else {
            this.f73317j.init(new d(this.f73313f, (j) io.odeeo.internal.s0.a.checkNotNull(this.f73309b)));
            b();
        }
    }

    @Override // io.odeeo.internal.i.h
    public void init(j jVar) {
        this.f73309b = jVar;
    }

    @Override // io.odeeo.internal.i.h
    public int read(i iVar, u uVar) throws IOException {
        int i10 = this.f73310c;
        if (i10 == 0) {
            c(iVar);
            return 0;
        }
        if (i10 == 1) {
            e(iVar);
            return 0;
        }
        if (i10 == 2) {
            d(iVar);
            return 0;
        }
        if (i10 == 4) {
            long position = iVar.getPosition();
            long j10 = this.f73313f;
            if (position != j10) {
                uVar.f72565a = j10;
                return 1;
            }
            f(iVar);
            return 0;
        }
        if (i10 != 5) {
            if (i10 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f73316i == null || iVar != this.f73315h) {
            this.f73315h = iVar;
            this.f73316i = new c(iVar, this.f73313f);
        }
        int i11 = ((g) io.odeeo.internal.s0.a.checkNotNull(this.f73317j)).read(this.f73316i, uVar);
        if (i11 == 1) {
            uVar.f72565a += this.f73313f;
        }
        return i11;
    }

    @Override // io.odeeo.internal.i.h
    public void release() {
        g gVar = this.f73317j;
        if (gVar != null) {
            gVar.release();
        }
    }

    @Override // io.odeeo.internal.i.h
    public void seek(long j10, long j11) {
        if (j10 == 0) {
            this.f73310c = 0;
            this.f73317j = null;
        } else if (this.f73310c == 5) {
            ((g) io.odeeo.internal.s0.a.checkNotNull(this.f73317j)).seek(j10, j11);
        }
    }

    @Override // io.odeeo.internal.i.h
    public boolean sniff(i iVar) throws IOException {
        if (b(iVar) != 65496) {
            return false;
        }
        int iB = b(iVar);
        this.f73311d = iB;
        if (iB == 65504) {
            a(iVar);
            this.f73311d = b(iVar);
        }
        if (this.f73311d != 65505) {
            return false;
        }
        iVar.advancePeekPosition(2);
        this.f73308a.reset(6);
        iVar.peekFully(this.f73308a.getData(), 0, 6);
        return this.f73308a.readUnsignedInt() == 1165519206 && this.f73308a.readUnsignedShort() == 0;
    }

    public final void b() {
        a((a.b) io.odeeo.internal.s0.a.checkNotNull(this.f73314g));
        this.f73310c = 5;
    }

    public final void a() {
        a(new a.b[0]);
        ((j) io.odeeo.internal.s0.a.checkNotNull(this.f73309b)).endTracks();
        this.f73309b.seekMap(new v.b(-9223372036854775807L));
        this.f73310c = 6;
    }

    public final void a(a.b... bVarArr) {
        ((j) io.odeeo.internal.s0.a.checkNotNull(this.f73309b)).track(1024, 4).format(new t.b().setContainerMimeType(MimeTypes.IMAGE_JPEG).setMetadata(new io.odeeo.internal.u.a(bVarArr)).build());
    }

    @Nullable
    public static io.odeeo.internal.a0.b a(String str, long j10) throws IOException {
        b bVar;
        if (j10 == -1 || (bVar = e.parse(str)) == null) {
            return null;
        }
        return bVar.getMotionPhotoMetadata(j10);
    }
}
