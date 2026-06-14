package com.fyber.inneractive.sdk.player.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class x implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w f16626d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f16629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ShortBuffer f16630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ByteBuffer f16631i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f16632j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f16633k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f16634l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f16627e = 1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f16628f = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16624b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16625c = -1;

    public x() {
        ByteBuffer byteBuffer = c.f16518a;
        this.f16629g = byteBuffer;
        this.f16630h = byteBuffer.asShortBuffer();
        this.f16631i = byteBuffer;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.audio.c
    public final boolean a(int i10, int i11, int i12) throws b {
        if (i12 != 2) {
            throw new b(i10, i11, i12);
        }
        if (this.f16625c == i10 && this.f16624b == i11) {
            return false;
        }
        this.f16625c = i10;
        this.f16624b = i11;
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.audio.c
    public final void b() {
        int i10;
        w wVar = this.f16626d;
        int i11 = wVar.f16616q;
        float f10 = wVar.f16614o;
        float f11 = wVar.f16615p;
        int i12 = wVar.f16617r + ((int) ((((i11 / (f10 / f11)) + wVar.f16618s) / f11) + 0.5f));
        wVar.a((wVar.f16604e * 2) + i11);
        int i13 = 0;
        while (true) {
            i10 = wVar.f16604e * 2;
            int i14 = wVar.f16601b;
            if (i13 >= i10 * i14) {
                break;
            }
            wVar.f16607h[(i14 * i11) + i13] = 0;
            i13++;
        }
        wVar.f16616q = i10 + wVar.f16616q;
        wVar.a();
        if (wVar.f16617r > i12) {
            wVar.f16617r = i12;
        }
        wVar.f16616q = 0;
        wVar.f16619t = 0;
        wVar.f16618s = 0;
        this.f16634l = true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.audio.c
    public final boolean c() {
        w wVar;
        return this.f16634l && ((wVar = this.f16626d) == null || wVar.f16617r == 0);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.audio.c
    public final boolean d() {
        return Math.abs(this.f16627e - 1.0f) >= 0.01f || Math.abs(this.f16628f - 1.0f) >= 0.01f;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.audio.c
    public final int e() {
        return this.f16624b;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.audio.c
    public final void f() {
        this.f16626d = null;
        ByteBuffer byteBuffer = c.f16518a;
        this.f16629g = byteBuffer;
        this.f16630h = byteBuffer.asShortBuffer();
        this.f16631i = byteBuffer;
        this.f16624b = -1;
        this.f16625c = -1;
        this.f16632j = 0L;
        this.f16633k = 0L;
        this.f16634l = false;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.audio.c
    public final void flush() {
        w wVar = new w(this.f16625c, this.f16624b);
        this.f16626d = wVar;
        wVar.f16614o = this.f16627e;
        wVar.f16615p = this.f16628f;
        this.f16631i = c.f16518a;
        this.f16632j = 0L;
        this.f16633k = 0L;
        this.f16634l = false;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.audio.c
    public final void a(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f16632j += (long) iRemaining;
            w wVar = this.f16626d;
            wVar.getClass();
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i10 = wVar.f16601b;
            int i11 = iRemaining2 / i10;
            wVar.a(i11);
            shortBufferAsShortBuffer.get(wVar.f16607h, wVar.f16616q * wVar.f16601b, ((i10 * i11) * 2) / 2);
            wVar.f16616q += i11;
            wVar.a();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
        int i12 = this.f16626d.f16617r * this.f16624b * 2;
        if (i12 > 0) {
            if (this.f16629g.capacity() < i12) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i12).order(ByteOrder.nativeOrder());
                this.f16629g = byteBufferOrder;
                this.f16630h = byteBufferOrder.asShortBuffer();
            } else {
                this.f16629g.clear();
                this.f16630h.clear();
            }
            w wVar2 = this.f16626d;
            ShortBuffer shortBuffer = this.f16630h;
            wVar2.getClass();
            int iMin = Math.min(shortBuffer.remaining() / wVar2.f16601b, wVar2.f16617r);
            shortBuffer.put(wVar2.f16609j, 0, wVar2.f16601b * iMin);
            int i13 = wVar2.f16617r - iMin;
            wVar2.f16617r = i13;
            short[] sArr = wVar2.f16609j;
            int i14 = wVar2.f16601b;
            System.arraycopy(sArr, iMin * i14, sArr, 0, i13 * i14);
            this.f16633k += (long) i12;
            this.f16629g.limit(i12);
            this.f16631i = this.f16629g;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.audio.c
    public final ByteBuffer a() {
        ByteBuffer byteBuffer = this.f16631i;
        this.f16631i = c.f16518a;
        return byteBuffer;
    }
}
