package com.fyber.inneractive.sdk.player.cache;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f16371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean[] f16372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f16374d;

    public d(g gVar, e eVar) {
        this.f16374d = gVar;
        this.f16371a = eVar;
        this.f16372b = eVar.f16377c ? null : new boolean[gVar.f16388g];
    }

    public final void a(byte[] bArr) {
        OutputStream cVar;
        FileOutputStream fileOutputStream;
        g gVar = this.f16374d;
        if (gVar.f16388g <= 0) {
            throw new IllegalArgumentException("Expected index 0 to be greater than 0 and less than the maximum value count of " + this.f16374d.f16388g);
        }
        synchronized (gVar) {
            try {
                e eVar = this.f16371a;
                if (eVar.f16378d != this) {
                    throw new IllegalStateException();
                }
                if (!eVar.f16377c) {
                    this.f16372b[0] = true;
                }
                File fileB = eVar.b(0);
                try {
                    fileOutputStream = new FileOutputStream(fileB);
                } catch (FileNotFoundException unused) {
                    this.f16374d.f16382a.mkdirs();
                    try {
                        fileOutputStream = new FileOutputStream(fileB);
                    } catch (FileNotFoundException unused2) {
                        cVar = g.f16381q;
                    }
                }
                cVar = new c(this, fileOutputStream);
            } finally {
            }
        }
        try {
            cVar.write(bArr);
            Charset charset = l.f16404a;
            try {
                cVar.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused3) {
            }
        } catch (Throwable th) {
            Charset charset2 = l.f16404a;
            if (cVar != null) {
                try {
                    cVar.close();
                } catch (RuntimeException e11) {
                    throw e11;
                } catch (Exception unused4) {
                }
            }
            throw th;
        }
    }

    public final void a() {
        if (this.f16373c) {
            g.a(this.f16374d, this, false);
            this.f16374d.c(this.f16371a.f16375a);
        } else {
            g.a(this.f16374d, this, true);
        }
    }
}
