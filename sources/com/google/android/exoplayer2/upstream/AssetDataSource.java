package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class AssetDataSource extends f3.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AssetManager f24920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f24921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InputStream f24922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f24923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24924i;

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
        this.f24920e = context.getAssets();
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public void close() throws AssetDataSourceException {
        this.f24921f = null;
        try {
            try {
                InputStream inputStream = this.f24922g;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e10) {
                throw new AssetDataSourceException(e10, 2000);
            }
        } finally {
            this.f24922g = null;
            if (this.f24924i) {
                this.f24924i = false;
                b();
            }
        }
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public /* bridge */ /* synthetic */ Map getResponseHeaders() {
        return super.getResponseHeaders();
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    @Nullable
    public Uri getUri() {
        return this.f24921f;
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public long open(DataSpec dataSpec) throws AssetDataSourceException {
        try {
            Uri uri = dataSpec.f24931a;
            this.f24921f = uri;
            String strSubstring = (String) Assertions.checkNotNull(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            c(dataSpec);
            InputStream inputStreamOpen = this.f24920e.open(strSubstring, 1);
            this.f24922g = inputStreamOpen;
            if (inputStreamOpen.skip(dataSpec.f24937g) < dataSpec.f24937g) {
                throw new AssetDataSourceException(null, 2008);
            }
            long j10 = dataSpec.f24938h;
            if (j10 != -1) {
                this.f24923h = j10;
            } else {
                long jAvailable = this.f24922g.available();
                this.f24923h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f24923h = -1L;
                }
            }
            this.f24924i = true;
            d(dataSpec);
            return this.f24923h;
        } catch (AssetDataSourceException e10) {
            throw e10;
        } catch (IOException e11) {
            throw new AssetDataSourceException(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c, f3.d
    public int read(byte[] bArr, int i10, int i11) throws AssetDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f24923h;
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
        int i12 = ((InputStream) Util.castNonNull(this.f24922g)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f24923h;
        if (j11 != -1) {
            this.f24923h = j11 - ((long) i12);
        }
        a(i12);
        return i12;
    }
}
