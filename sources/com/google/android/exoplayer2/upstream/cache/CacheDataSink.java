package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import f3.f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class CacheDataSink implements f3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cache f25037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f25038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f25039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DataSpec f25040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f25041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private File f25042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OutputStream f25043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f25044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f25045i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private j f25046j;

    public static final class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    public static final class a implements f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Cache f25047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f25048b = androidx.media3.datasource.cache.CacheDataSink.DEFAULT_FRAGMENT_SIZE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f25049c = 20480;

        @Override // f3.f.a
        public f3.f createDataSink() {
            return new CacheDataSink((Cache) Assertions.checkNotNull(this.f25047a), this.f25048b, this.f25049c);
        }

        public a setBufferSize(int i10) {
            this.f25049c = i10;
            return this;
        }

        public a setCache(Cache cache) {
            this.f25047a = cache;
            return this;
        }

        public a setFragmentSize(long j10) {
            this.f25048b = j10;
            return this;
        }
    }

    public CacheDataSink(Cache cache, long j10) {
        this(cache, j10, 20480);
    }

    private void a() throws Cache.CacheException {
        OutputStream outputStream = this.f25043g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            Util.closeQuietly(this.f25043g);
            this.f25043g = null;
            File file = (File) Util.castNonNull(this.f25042f);
            this.f25042f = null;
            this.f25037a.commitFile(file, this.f25044h);
        } catch (Throwable th) {
            Util.closeQuietly(this.f25043g);
            this.f25043g = null;
            File file2 = (File) Util.castNonNull(this.f25042f);
            this.f25042f = null;
            file2.delete();
            throw th;
        }
    }

    private void b(DataSpec dataSpec) {
        long j10 = dataSpec.f24938h;
        this.f25042f = this.f25037a.startFile((String) Util.castNonNull(dataSpec.f24939i), dataSpec.f24937g + this.f25045i, j10 != -1 ? Math.min(j10 - this.f25045i, this.f25041e) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f25042f);
        if (this.f25039c > 0) {
            j jVar = this.f25046j;
            if (jVar == null) {
                this.f25046j = new j(fileOutputStream, this.f25039c);
            } else {
                jVar.reset(fileOutputStream);
            }
            this.f25043g = this.f25046j;
        } else {
            this.f25043g = fileOutputStream;
        }
        this.f25044h = 0L;
    }

    @Override // f3.f
    public void close() throws CacheDataSinkException {
        if (this.f25040d == null) {
            return;
        }
        try {
            a();
        } catch (IOException e10) {
            throw new CacheDataSinkException(e10);
        }
    }

    @Override // f3.f
    public void open(DataSpec dataSpec) throws CacheDataSinkException {
        Assertions.checkNotNull(dataSpec.f24939i);
        if (dataSpec.f24938h == -1 && dataSpec.isFlagSet(2)) {
            this.f25040d = null;
            return;
        }
        this.f25040d = dataSpec;
        this.f25041e = dataSpec.isFlagSet(4) ? this.f25038b : Long.MAX_VALUE;
        this.f25045i = 0L;
        try {
            b(dataSpec);
        } catch (IOException e10) {
            throw new CacheDataSinkException(e10);
        }
    }

    @Override // f3.f
    public void write(byte[] bArr, int i10, int i11) throws CacheDataSinkException {
        DataSpec dataSpec = this.f25040d;
        if (dataSpec == null) {
            return;
        }
        int i12 = 0;
        while (i12 < i11) {
            try {
                if (this.f25044h == this.f25041e) {
                    a();
                    b(dataSpec);
                }
                int iMin = (int) Math.min(i11 - i12, this.f25041e - this.f25044h);
                ((OutputStream) Util.castNonNull(this.f25043g)).write(bArr, i10 + i12, iMin);
                i12 += iMin;
                long j10 = iMin;
                this.f25044h += j10;
                this.f25045i += j10;
            } catch (IOException e10) {
                throw new CacheDataSinkException(e10);
            }
        }
    }

    public CacheDataSink(Cache cache, long j10, int i10) {
        Assertions.checkState(j10 > 0 || j10 == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j10 != -1 && j10 < 2097152) {
            Log.w("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f25037a = (Cache) Assertions.checkNotNull(cache);
        this.f25038b = j10 == -1 ? Long.MAX_VALUE : j10;
        this.f25039c = i10;
    }
}
