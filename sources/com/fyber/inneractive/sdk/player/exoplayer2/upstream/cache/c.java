package com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache;

import com.fyber.inneractive.sdk.player.exoplayer2.util.p;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f17878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17879b = 10485760;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17880c = 20480;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.upstream.k f17881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public File f17882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public OutputStream f17883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FileOutputStream f17884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f17886i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p f17887j;

    public c(l lVar) {
        this.f17878a = lVar;
    }

    public final void a() {
        OutputStream outputStream = this.f17883f;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            this.f17884g.getFD().sync();
            z.a(this.f17883f);
            this.f17883f = null;
            File file = this.f17882e;
            this.f17882e = null;
            l lVar = this.f17878a;
            synchronized (lVar) {
                m mVarA = m.a(file, lVar.f17934d);
                if (mVarA == null) {
                    throw new IllegalStateException();
                }
                if (!lVar.f17933c.containsKey(mVarA.f17910a)) {
                    throw new IllegalStateException();
                }
                if (file.exists()) {
                    if (file.length() == 0) {
                        file.delete();
                        return;
                    }
                    long jA = lVar.a(mVarA.f17910a);
                    if (jA != -1 && mVarA.f17911b + mVarA.f17912c > jA) {
                        throw new IllegalStateException();
                    }
                    lVar.a(mVarA);
                    lVar.f17934d.b();
                    lVar.notifyAll();
                }
            }
        } catch (Throwable th) {
            z.a(this.f17883f);
            this.f17883f = null;
            File file2 = this.f17882e;
            this.f17882e = null;
            file2.delete();
            throw th;
        }
    }

    public final void b() {
        File file;
        long j10 = this.f17881d.f17971d;
        long jMin = j10 == -1 ? this.f17879b : Math.min(j10 - this.f17886i, this.f17879b);
        l lVar = this.f17878a;
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar = this.f17881d;
        String str = kVar.f17972e;
        long j11 = kVar.f17969b + this.f17886i;
        synchronized (lVar) {
            try {
                if (!lVar.f17933c.containsKey(str)) {
                    throw new IllegalStateException();
                }
                if (!lVar.f17931a.exists()) {
                    lVar.a();
                    lVar.f17931a.mkdirs();
                }
                lVar.f17932b.a(lVar, jMin);
                File file2 = lVar.f17931a;
                i iVar = lVar.f17934d;
                h hVarA = (h) iVar.f17920a.get(str);
                if (hVarA == null) {
                    hVarA = iVar.a(str, -1L);
                }
                int i10 = hVarA.f17916a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Pattern pattern = m.f17937g;
                file = new File(file2, i10 + "." + j11 + "." + jCurrentTimeMillis + ".v3.exo");
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f17882e = file;
        FileOutputStream fileOutputStream = new FileOutputStream(this.f17882e);
        this.f17884g = fileOutputStream;
        if (this.f17880c > 0) {
            p pVar = this.f17887j;
            if (pVar == null) {
                this.f17887j = new p(this.f17884g, this.f17880c);
            } else {
                pVar.a(fileOutputStream);
            }
            this.f17883f = this.f17887j;
        } else {
            this.f17883f = fileOutputStream;
        }
        this.f17885h = 0L;
    }
}
