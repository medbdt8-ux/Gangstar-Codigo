package com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache;

import android.net.Uri;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.e0;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements com.fyber.inneractive.sdk.player.exoplayer2.upstream.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f17889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.h f17890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f17891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.h f17892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f17893e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f17894f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f17895g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.upstream.h f17896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f17897i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Uri f17898j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17899k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f17900l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f17901m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f17902n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public m f17903o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f17904p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f17905q;

    public e(l lVar, com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar, com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar2, c cVar) {
        this.f17889a = lVar;
        this.f17890b = hVar2;
        this.f17892d = hVar;
        if (cVar != null) {
            this.f17891c = new e0(hVar, cVar);
        } else {
            this.f17891c = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long a(com.fyber.inneractive.sdk.player.exoplayer2.upstream.k r9) throws java.io.IOException {
        /*
            r8 = this;
            r0 = 1
            android.net.Uri r1 = r9.f17968a     // Catch: java.io.IOException -> L23
            r8.f17898j = r1     // Catch: java.io.IOException -> L23
            int r2 = r9.f17973f     // Catch: java.io.IOException -> L23
            r8.f17899k = r2     // Catch: java.io.IOException -> L23
            java.lang.String r2 = r9.f17972e     // Catch: java.io.IOException -> L23
            if (r2 == 0) goto Le
            goto L12
        Le:
            java.lang.String r2 = r1.toString()     // Catch: java.io.IOException -> L23
        L12:
            r8.f17900l = r2     // Catch: java.io.IOException -> L23
            long r3 = r9.f17970c     // Catch: java.io.IOException -> L23
            r8.f17901m = r3     // Catch: java.io.IOException -> L23
            boolean r1 = r8.f17894f     // Catch: java.io.IOException -> L23
            r3 = -1
            if (r1 == 0) goto L25
            boolean r1 = r8.f17904p     // Catch: java.io.IOException -> L23
            if (r1 != 0) goto L2f
            goto L25
        L23:
            r9 = move-exception
            goto L63
        L25:
            long r5 = r9.f17971d     // Catch: java.io.IOException -> L23
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L31
            boolean r1 = r8.f17895g     // Catch: java.io.IOException -> L23
            if (r1 == 0) goto L31
        L2f:
            r1 = r0
            goto L32
        L31:
            r1 = 0
        L32:
            r8.f17905q = r1     // Catch: java.io.IOException -> L23
            long r5 = r9.f17971d     // Catch: java.io.IOException -> L23
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 != 0) goto L5b
            if (r1 == 0) goto L3d
            goto L5b
        L3d:
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache.l r1 = r8.f17889a     // Catch: java.io.IOException -> L23
            long r1 = r1.a(r2)     // Catch: java.io.IOException -> L23
            r8.f17902n = r1     // Catch: java.io.IOException -> L23
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L5d
            long r3 = r9.f17970c     // Catch: java.io.IOException -> L23
            long r1 = r1 - r3
            r8.f17902n = r1     // Catch: java.io.IOException -> L23
            r3 = 0
            int r9 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r9 <= 0) goto L55
            goto L5d
        L55:
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.i r9 = new com.fyber.inneractive.sdk.player.exoplayer2.upstream.i     // Catch: java.io.IOException -> L23
            r9.<init>()     // Catch: java.io.IOException -> L23
            throw r9     // Catch: java.io.IOException -> L23
        L5b:
            r8.f17902n = r5     // Catch: java.io.IOException -> L23
        L5d:
            r8.a(r0)     // Catch: java.io.IOException -> L23
            long r0 = r8.f17902n     // Catch: java.io.IOException -> L23
            return r0
        L63:
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.h r1 = r8.f17896h
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.h r2 = r8.f17890b
            if (r1 == r2) goto L6d
            boolean r1 = r9 instanceof com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache.a
            if (r1 == 0) goto L6f
        L6d:
            r8.f17904p = r0
        L6f:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache.e.a(com.fyber.inneractive.sdk.player.exoplayer2.upstream.k):long");
    }

    public final void b() {
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar = this.f17896h;
        if (hVar == null) {
            return;
        }
        try {
            hVar.close();
            this.f17896h = null;
            this.f17897i = false;
            m mVar = this.f17903o;
            if (mVar != null) {
                l lVar = this.f17889a;
                synchronized (lVar) {
                    if (mVar != lVar.f17933c.remove(mVar.f17910a)) {
                        throw new IllegalStateException();
                    }
                    lVar.notifyAll();
                }
                this.f17903o = null;
            }
        } catch (Throwable th) {
            m mVar2 = this.f17903o;
            if (mVar2 != null) {
                this.f17889a.b(mVar2);
                this.f17903o = null;
            }
            throw th;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final void close() throws IOException {
        this.f17898j = null;
        try {
            b();
        } catch (IOException e10) {
            if (this.f17896h == this.f17890b || (e10 instanceof a)) {
                this.f17904p = true;
            }
            throw e10;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        if (this.f17902n == 0) {
            return -1;
        }
        try {
            int i12 = this.f17896h.read(bArr, i10, i11);
            if (i12 >= 0) {
                long j10 = i12;
                this.f17901m += j10;
                long j11 = this.f17902n;
                if (j11 != -1) {
                    this.f17902n = j11 - j10;
                }
            } else {
                if (this.f17897i) {
                    a(this.f17901m);
                    this.f17902n = 0L;
                }
                b();
                long j12 = this.f17902n;
                if ((j12 > 0 || j12 == -1) && a(false)) {
                    return read(bArr, i10, i11);
                }
            }
            return i12;
        } catch (IOException e10) {
            if (this.f17896h == this.f17890b || (e10 instanceof a)) {
                this.f17904p = true;
            }
            throw e10;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final Uri a() {
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar = this.f17896h;
        return hVar == this.f17892d ? hVar.a() : this.f17898j;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(boolean r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache.e.a(boolean):boolean");
    }

    public final void a(long j10) {
        if (this.f17896h == this.f17891c) {
            l lVar = this.f17889a;
            String str = this.f17900l;
            synchronized (lVar) {
                try {
                    i iVar = lVar.f17934d;
                    h hVar = (h) iVar.f17920a.get(str);
                    if (hVar == null) {
                        iVar.a(str, j10);
                    } else if (hVar.f17919d != j10) {
                        hVar.f17919d = j10;
                        iVar.f17925f = true;
                    }
                    lVar.f17934d.b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
