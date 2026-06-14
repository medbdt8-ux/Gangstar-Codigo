package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.SystemClock;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AssetManager f17940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f17941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f17942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InputStream f17943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f17944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17945f;

    public d(Context context, m mVar) {
        this.f17940a = context.getAssets();
        this.f17941b = mVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final long a(k kVar) throws c {
        try {
            Uri uri = kVar.f17968a;
            this.f17942c = uri;
            String path = uri.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            InputStream inputStreamOpen = this.f17940a.open(path, 1);
            this.f17943d = inputStreamOpen;
            if (inputStreamOpen.skip(kVar.f17970c) < kVar.f17970c) {
                throw new EOFException();
            }
            long j10 = kVar.f17971d;
            if (j10 != -1) {
                this.f17944e = j10;
            } else {
                long jAvailable = this.f17943d.available();
                this.f17944e = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f17944e = -1L;
                }
            }
            this.f17945f = true;
            m mVar = this.f17941b;
            if (mVar != null) {
                synchronized (mVar) {
                    try {
                        if (mVar.f17980b == 0) {
                            mVar.f17981c = SystemClock.elapsedRealtime();
                        }
                        mVar.f17980b++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f17944e;
        } catch (IOException e10) {
            throw new c(e10);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final void close() {
        this.f17942c = null;
        try {
            try {
                InputStream inputStream = this.f17943d;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e10) {
                throw new c(e10);
            }
        } finally {
            this.f17943d = null;
            if (this.f17945f) {
                this.f17945f = false;
                m mVar = this.f17941b;
                if (mVar != null) {
                    mVar.a();
                }
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final int read(byte[] bArr, int i10, int i11) throws c {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f17944e;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new c(e10);
            }
        }
        int i12 = this.f17943d.read(bArr, i10, i11);
        if (i12 == -1) {
            if (this.f17944e == -1) {
                return -1;
            }
            throw new c(new EOFException());
        }
        long j11 = this.f17944e;
        if (j11 != -1) {
            this.f17944e = j11 - ((long) i12);
        }
        m mVar = this.f17941b;
        if (mVar != null) {
            synchronized (mVar) {
                mVar.f17982d += (long) i12;
            }
        }
        return i12;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final Uri a() {
        return this.f17942c;
    }
}
