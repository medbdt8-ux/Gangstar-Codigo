package io.bidmachine.media3.datasource;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class AssetDataSource extends p7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AssetManager f58245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f58246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InputStream f58247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f58248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f58249i;

    public static final class AssetDataSourceException extends DataSourceException {
        @Deprecated
        public AssetDataSourceException(IOException iOException) {
            super(iOException, 2000);
        }

        public AssetDataSourceException(@Nullable Throwable th, int i10) {
            super(th, i10);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f58245e = context.getAssets();
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public void close() throws AssetDataSourceException {
        this.f58246f = null;
        try {
            try {
                InputStream inputStream = this.f58247g;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e10) {
                throw new AssetDataSourceException(e10, 2000);
            }
        } finally {
            this.f58247g = null;
            if (this.f58249i) {
                this.f58249i = false;
                b();
            }
        }
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public /* bridge */ /* synthetic */ Map getResponseHeaders() {
        return super.getResponseHeaders();
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    @Nullable
    public Uri getUri() {
        return this.f58246f;
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public long open(DataSpec dataSpec) throws AssetDataSourceException {
        try {
            Uri uri = dataSpec.f58256a;
            this.f58246f = uri;
            String strSubstring = (String) Assertions.checkNotNull(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            c(dataSpec);
            InputStream inputStreamOpen = this.f58245e.open(strSubstring, 1);
            this.f58247g = inputStreamOpen;
            if (inputStreamOpen.skip(dataSpec.f58262g) < dataSpec.f58262g) {
                throw new AssetDataSourceException(null, 2008);
            }
            long j10 = dataSpec.f58263h;
            if (j10 != -1) {
                this.f58248h = j10;
            } else {
                long jAvailable = this.f58247g.available();
                this.f58248h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f58248h = -1L;
                }
            }
            this.f58249i = true;
            d(dataSpec);
            return this.f58248h;
        } catch (AssetDataSourceException e10) {
            throw e10;
        } catch (IOException e11) {
            throw new AssetDataSourceException(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
    public int read(byte[] bArr, int i10, int i11) throws AssetDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f58248h;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new AssetDataSourceException(e10, 2000);
            }
        }
        int i12 = ((InputStream) Util.castNonNull(this.f58247g)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f58248h;
        if (j11 != -1) {
            this.f58248h = j11 - ((long) i12);
        }
        a(i12);
        return i12;
    }
}
