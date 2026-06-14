package io.bidmachine.media3.datasource.cache;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import io.bidmachine.media3.datasource.DataSourceUtil;
import io.bidmachine.media3.datasource.DataSpec;
import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes9.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.cache.a f58429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Cache f58430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DataSpec f58431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f58432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f58433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f58434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f58435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f58436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f58437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f58438j;

    public interface a {
        void onProgress(long j10, long j11, long j12);
    }

    public g(io.bidmachine.media3.datasource.cache.a aVar, DataSpec dataSpec, @Nullable byte[] bArr, @Nullable a aVar2) {
        this.f58429a = aVar;
        this.f58430b = aVar.getCache();
        this.f58431c = dataSpec;
        this.f58433e = bArr == null ? new byte[131072] : bArr;
        this.f58434f = aVar2;
        this.f58432d = aVar.getCacheKeyFactory().buildCacheKey(dataSpec);
        this.f58435g = dataSpec.f58262g;
    }

    private long a() {
        long j10 = this.f58436h;
        if (j10 == -1) {
            return -1L;
        }
        return j10 - this.f58431c.f58262g;
    }

    private void b(long j10) {
        this.f58437i += j10;
        a aVar = this.f58434f;
        if (aVar != null) {
            aVar.onProgress(a(), this.f58437i, j10);
        }
    }

    private void c(long j10) {
        if (this.f58436h == j10) {
            return;
        }
        this.f58436h = j10;
        a aVar = this.f58434f;
        if (aVar != null) {
            aVar.onProgress(a(), this.f58437i, 0L);
        }
    }

    private long d(long j10, long j11) throws Exception {
        long jOpen;
        boolean z10 = true;
        boolean z11 = j10 + j11 == this.f58436h || j11 == -1;
        if (j11 != -1) {
            try {
                jOpen = this.f58429a.open(this.f58431c.buildUpon().setPosition(j10).setLength(j11).build());
            } catch (Exception unused) {
                DataSourceUtil.closeQuietly(this.f58429a);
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
                jOpen = this.f58429a.open(this.f58431c.buildUpon().setPosition(j10).setLength(-1L).build());
            } catch (Exception e10) {
                DataSourceUtil.closeQuietly(this.f58429a);
                throw e10;
            }
        }
        if (z11 && jOpen != -1) {
            try {
                c(jOpen + j10);
            } catch (Exception e11) {
                DataSourceUtil.closeQuietly(this.f58429a);
                throw e11;
            }
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 != -1) {
            e();
            io.bidmachine.media3.datasource.cache.a aVar = this.f58429a;
            byte[] bArr = this.f58433e;
            i10 = aVar.read(bArr, 0, bArr.length);
            if (i10 != -1) {
                b(i10);
                i11 += i10;
            }
        }
        if (z11) {
            c(j10 + ((long) i11));
        }
        this.f58429a.close();
        return i11;
    }

    private void e() throws InterruptedIOException {
        if (this.f58438j) {
            throw new InterruptedIOException();
        }
    }

    @WorkerThread
    public void cache() throws IOException {
        e();
        Cache cache = this.f58430b;
        String str = this.f58432d;
        DataSpec dataSpec = this.f58431c;
        this.f58437i = cache.getCachedBytes(str, dataSpec.f58262g, dataSpec.f58263h);
        DataSpec dataSpec2 = this.f58431c;
        long j10 = dataSpec2.f58263h;
        if (j10 != -1) {
            this.f58436h = dataSpec2.f58262g + j10;
        } else {
            long contentLength = ContentMetadata.getContentLength(this.f58430b.getContentMetadata(this.f58432d));
            if (contentLength == -1) {
                contentLength = -1;
            }
            this.f58436h = contentLength;
        }
        a aVar = this.f58434f;
        if (aVar != null) {
            aVar.onProgress(a(), this.f58437i, 0L);
        }
        while (true) {
            long j11 = this.f58436h;
            if (j11 != -1 && this.f58435g >= j11) {
                return;
            }
            e();
            long j12 = this.f58436h;
            long cachedLength = this.f58430b.getCachedLength(this.f58432d, this.f58435g, j12 == -1 ? Long.MAX_VALUE : j12 - this.f58435g);
            if (cachedLength > 0) {
                this.f58435g += cachedLength;
            } else {
                long j13 = -cachedLength;
                if (j13 == Long.MAX_VALUE) {
                    j13 = -1;
                }
                long j14 = this.f58435g;
                this.f58435g = j14 + d(j14, j13);
            }
        }
    }

    public void cancel() {
        this.f58438j = true;
    }
}
