package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.SystemClock;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentResolver f17954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f17955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f17956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AssetFileDescriptor f17957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FileInputStream f17958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17960g;

    public f(Context context, m mVar) {
        this.f17954a = context.getContentResolver();
        this.f17955b = mVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final long a(k kVar) throws e {
        try {
            Uri uri = kVar.f17968a;
            this.f17956c = uri;
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.f17954a.openAssetFileDescriptor(uri, "r");
            this.f17957d = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new FileNotFoundException("Could not open file descriptor for: " + this.f17956c);
            }
            this.f17958e = new FileInputStream(this.f17957d.getFileDescriptor());
            long startOffset = this.f17957d.getStartOffset();
            if (this.f17958e.skip(kVar.f17970c + startOffset) - startOffset != kVar.f17970c) {
                throw new EOFException();
            }
            long j10 = kVar.f17971d;
            if (j10 != -1) {
                this.f17959f = j10;
            } else {
                long length = this.f17957d.getLength();
                this.f17959f = length;
                if (length == -1) {
                    long jAvailable = this.f17958e.available();
                    this.f17959f = jAvailable;
                    if (jAvailable == 0) {
                        this.f17959f = -1L;
                    }
                }
            }
            this.f17960g = true;
            m mVar = this.f17955b;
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
            return this.f17959f;
        } catch (IOException e10) {
            throw new e(e10);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final void close() {
        this.f17956c = null;
        try {
            try {
                FileInputStream fileInputStream = this.f17958e;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f17958e = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f17957d;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e10) {
                        throw new e(e10);
                    }
                } finally {
                    this.f17957d = null;
                    if (this.f17960g) {
                        this.f17960g = false;
                        m mVar = this.f17955b;
                        if (mVar != null) {
                            mVar.a();
                        }
                    }
                }
            } catch (IOException e11) {
                throw new e(e11);
            }
        } catch (Throwable th) {
            this.f17958e = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f17957d;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f17957d = null;
                    if (this.f17960g) {
                        this.f17960g = false;
                        m mVar2 = this.f17955b;
                        if (mVar2 != null) {
                            mVar2.a();
                        }
                    }
                    throw th;
                } catch (IOException e12) {
                    throw new e(e12);
                }
            } finally {
                this.f17957d = null;
                if (this.f17960g) {
                    this.f17960g = false;
                    m mVar3 = this.f17955b;
                    if (mVar3 != null) {
                        mVar3.a();
                    }
                }
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final int read(byte[] bArr, int i10, int i11) throws e {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f17959f;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new e(e10);
            }
        }
        int i12 = this.f17958e.read(bArr, i10, i11);
        if (i12 == -1) {
            if (this.f17959f == -1) {
                return -1;
            }
            throw new e(new EOFException());
        }
        long j11 = this.f17959f;
        if (j11 != -1) {
            this.f17959f = j11 - ((long) i12);
        }
        m mVar = this.f17955b;
        if (mVar != null) {
            synchronized (mVar) {
                mVar.f17982d += (long) i12;
            }
        }
        return i12;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final Uri a() {
        return this.f17956c;
    }
}
