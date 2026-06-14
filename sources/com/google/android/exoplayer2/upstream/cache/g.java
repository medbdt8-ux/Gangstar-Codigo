package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.cache.a f25125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Cache f25126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DataSpec f25127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f25128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f25129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f25130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f25131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f25132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f25133i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f25134j;

    public interface a {
        void onProgress(long j10, long j11, long j12);
    }

    public g(com.google.android.exoplayer2.upstream.cache.a aVar, DataSpec dataSpec, @Nullable byte[] bArr, @Nullable a aVar2) {
        this.f25125a = aVar;
        this.f25126b = aVar.getCache();
        this.f25127c = dataSpec;
        this.f25129e = bArr == null ? new byte[131072] : bArr;
        this.f25130f = aVar2;
        this.f25128d = aVar.getCacheKeyFactory().buildCacheKey(dataSpec);
        this.f25131g = dataSpec.f24937g;
    }

    private long a() {
        long j10 = this.f25132h;
        if (j10 == -1) {
            return -1L;
        }
        return j10 - this.f25127c.f24937g;
    }

    private void b(long j10) {
        this.f25133i += j10;
        a aVar = this.f25130f;
        if (aVar != null) {
            aVar.onProgress(a(), this.f25133i, j10);
        }
    }

    private void c(long j10) {
        if (this.f25132h == j10) {
            return;
        }
        this.f25132h = j10;
        a aVar = this.f25130f;
        if (aVar != null) {
            aVar.onProgress(a(), this.f25133i, 0L);
        }
    }

    private long d(long j10, long j11) throws IOException {
        long jOpen;
        boolean z10 = true;
        boolean z11 = j10 + j11 == this.f25132h || j11 == -1;
        if (j11 != -1) {
            try {
                jOpen = this.f25125a.open(this.f25127c.buildUpon().setPosition(j10).setLength(j11).build());
            } catch (IOException unused) {
                DataSourceUtil.closeQuietly(this.f25125a);
                z10 = false;
                jOpen = -1;
            }
        } else {
            z10 = false;
            jOpen = -1;
        }
        if (!z10) {
            e();
            try {
                jOpen = this.f25125a.open(this.f25127c.buildUpon().setPosition(j10).setLength(-1L).build());
            } catch (IOException e10) {
                DataSourceUtil.closeQuietly(this.f25125a);
                throw e10;
            }
        }
        if (z11 && jOpen != -1) {
            try {
                c(jOpen + j10);
            } catch (IOException e11) {
                DataSourceUtil.closeQuietly(this.f25125a);
                throw e11;
            }
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 != -1) {
            e();
            com.google.android.exoplayer2.upstream.cache.a aVar = this.f25125a;
            byte[] bArr = this.f25129e;
            i10 = aVar.read(bArr, 0, bArr.length);
            if (i10 != -1) {
                b(i10);
                i11 += i10;
            }
        }
        if (z11) {
            c(j10 + ((long) i11));
        }
        this.f25125a.close();
        return i11;
    }

    private void e() throws InterruptedIOException {
        if (this.f25134j) {
            throw new InterruptedIOException();
        }
    }

    @WorkerThread
    public void cache() throws IOException {
        e();
        Cache cache = this.f25126b;
        String str = this.f25128d;
        DataSpec dataSpec = this.f25127c;
        this.f25133i = cache.getCachedBytes(str, dataSpec.f24937g, dataSpec.f24938h);
        DataSpec dataSpec2 = this.f25127c;
        long j10 = dataSpec2.f24938h;
        if (j10 != -1) {
            this.f25132h = dataSpec2.f24937g + j10;
        } else {
            long contentLength = ContentMetadata.getContentLength(this.f25126b.getContentMetadata(this.f25128d));
            if (contentLength == -1) {
                contentLength = -1;
            }
            this.f25132h = contentLength;
        }
        a aVar = this.f25130f;
        if (aVar != null) {
            aVar.onProgress(a(), this.f25133i, 0L);
        }
        while (true) {
            long j11 = this.f25132h;
            if (j11 != -1 && this.f25131g >= j11) {
                return;
            }
            e();
            long j12 = this.f25132h;
            long cachedLength = this.f25126b.getCachedLength(this.f25128d, this.f25131g, j12 == -1 ? Long.MAX_VALUE : j12 - this.f25131g);
            if (cachedLength > 0) {
                this.f25131g += cachedLength;
            } else {
                long j13 = -cachedLength;
                if (j13 == Long.MAX_VALUE) {
                    j13 = -1;
                }
                long j14 = this.f25131g;
                this.f25131g = j14 + d(j14, j13);
            }
        }
    }

    public void cancel() {
        this.f25134j = true;
    }
}
