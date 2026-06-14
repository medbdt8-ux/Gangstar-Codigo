package io.bidmachine.media3.datasource.cache;

import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.datasource.cache.Cache;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p7.c;

/* JADX INFO: loaded from: classes9.dex */
public final class CacheDataSink implements p7.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cache f58341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f58342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f58343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DataSpec f58344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f58345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private File f58346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OutputStream f58347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f58348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f58349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private j f58350j;

    public static final class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    public static final class a implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Cache f58351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f58352b = androidx.media3.datasource.cache.CacheDataSink.DEFAULT_FRAGMENT_SIZE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f58353c = 20480;

        @Override // p7.c.a
        public p7.c createDataSink() {
            return new CacheDataSink((Cache) Assertions.checkNotNull(this.f58351a), this.f58352b, this.f58353c);
        }

        public a setBufferSize(int i10) {
            this.f58353c = i10;
            return this;
        }

        public a setCache(Cache cache) {
            this.f58351a = cache;
            return this;
        }

        public a setFragmentSize(long j10) {
            this.f58352b = j10;
            return this;
        }
    }

    public CacheDataSink(Cache cache, long j10) {
        this(cache, j10, 20480);
    }

    private void a() throws Cache.CacheException {
        OutputStream outputStream = this.f58347g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            Util.closeQuietly(this.f58347g);
            this.f58347g = null;
            File file = (File) Util.castNonNull(this.f58346f);
            this.f58346f = null;
            this.f58341a.commitFile(file, this.f58348h);
        } catch (Throwable th) {
            Util.closeQuietly(this.f58347g);
            this.f58347g = null;
            File file2 = (File) Util.castNonNull(this.f58346f);
            this.f58346f = null;
            file2.delete();
            throw th;
        }
    }

    private void b(DataSpec dataSpec) {
        long j10 = dataSpec.f58263h;
        this.f58346f = this.f58341a.startFile((String) Util.castNonNull(dataSpec.f58264i), dataSpec.f58262g + this.f58349i, j10 != -1 ? Math.min(j10 - this.f58349i, this.f58345e) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f58346f);
        if (this.f58343c > 0) {
            j jVar = this.f58350j;
            if (jVar == null) {
                this.f58350j = new j(fileOutputStream, this.f58343c);
            } else {
                jVar.reset(fileOutputStream);
            }
            this.f58347g = this.f58350j;
        } else {
            this.f58347g = fileOutputStream;
        }
        this.f58348h = 0L;
    }

    @Override // p7.c
    public void close() throws CacheDataSinkException {
        if (this.f58344d == null) {
            return;
        }
        try {
            a();
        } catch (IOException e10) {
            throw new CacheDataSinkException(e10);
        }
    }

    @Override // p7.c
    public void open(DataSpec dataSpec) throws CacheDataSinkException {
        Assertions.checkNotNull(dataSpec.f58264i);
        if (dataSpec.f58263h == -1 && dataSpec.isFlagSet(2)) {
            this.f58344d = null;
            return;
        }
        this.f58344d = dataSpec;
        this.f58345e = dataSpec.isFlagSet(4) ? this.f58342b : Long.MAX_VALUE;
        this.f58349i = 0L;
        try {
            b(dataSpec);
        } catch (IOException e10) {
            throw new CacheDataSinkException(e10);
        }
    }

    @Override // p7.c
    public void write(byte[] bArr, int i10, int i11) throws CacheDataSinkException {
        DataSpec dataSpec = this.f58344d;
        if (dataSpec == null) {
            return;
        }
        int i12 = 0;
        while (i12 < i11) {
            try {
                if (this.f58348h == this.f58345e) {
                    a();
                    b(dataSpec);
                }
                int iMin = (int) Math.min(i11 - i12, this.f58345e - this.f58348h);
                ((OutputStream) Util.castNonNull(this.f58347g)).write(bArr, i10 + i12, iMin);
                i12 += iMin;
                long j10 = iMin;
                this.f58348h += j10;
                this.f58349i += j10;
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
        this.f58341a = (Cache) Assertions.checkNotNull(cache);
        this.f58342b = j10 == -1 ? Long.MAX_VALUE : j10;
        this.f58343c = i10;
    }
}
