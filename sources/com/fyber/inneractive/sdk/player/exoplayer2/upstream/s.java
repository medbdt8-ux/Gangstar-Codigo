package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import android.net.Uri;
import android.os.SystemClock;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes5.dex */
public final class s implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f18015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RandomAccessFile f18016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f18017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f18018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18019e;

    public s(m mVar) {
        this.f18015a = mVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final long a(k kVar) throws r {
        try {
            this.f18017c = kVar.f17968a;
            RandomAccessFile randomAccessFile = new RandomAccessFile(kVar.f17968a.getPath(), "r");
            this.f18016b = randomAccessFile;
            randomAccessFile.seek(kVar.f17970c);
            long length = kVar.f17971d;
            if (length == -1) {
                length = this.f18016b.length() - kVar.f17970c;
            }
            this.f18018d = length;
            if (length < 0) {
                throw new EOFException();
            }
            this.f18019e = true;
            m mVar = this.f18015a;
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
            return this.f18018d;
        } catch (IOException e10) {
            throw new r(e10);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final void close() {
        this.f18017c = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f18016b;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e10) {
                throw new r(e10);
            }
        } finally {
            this.f18016b = null;
            if (this.f18019e) {
                this.f18019e = false;
                m mVar = this.f18015a;
                if (mVar != null) {
                    mVar.a();
                }
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final int read(byte[] bArr, int i10, int i11) throws r {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f18018d;
        if (j10 == 0) {
            return -1;
        }
        try {
            int i12 = this.f18016b.read(bArr, i10, (int) Math.min(j10, i11));
            if (i12 > 0) {
                long j11 = i12;
                this.f18018d -= j11;
                m mVar = this.f18015a;
                if (mVar != null) {
                    synchronized (mVar) {
                        mVar.f17982d += j11;
                    }
                }
            }
            return i12;
        } catch (IOException e10) {
            throw new r(e10);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final Uri a() {
        return this.f18017c;
    }
}
