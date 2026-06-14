package io.odeeo.internal.r0;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.Nullable;
import io.odeeo.internal.s0.g0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes10.dex */
public final class c extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AssetManager f74601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Uri f74602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public InputStream f74603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f74604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f74605i;

    public static final class a extends j {
        @Deprecated
        public a(IOException iOException) {
            super(iOException, 2000);
        }

        public a(@Nullable Throwable th, int i10) {
            super(th, i10);
        }
    }

    public c(Context context) {
        super(false);
        this.f74601e = context.getAssets();
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    public void close() throws a {
        this.f74602f = null;
        try {
            try {
                InputStream inputStream = this.f74603g;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e10) {
                throw new a(e10, 2000);
            }
        } finally {
            this.f74603g = null;
            if (this.f74605i) {
                this.f74605i = false;
                a();
            }
        }
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    @Nullable
    public Uri getUri() {
        return this.f74602f;
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    public long open(m mVar) throws a {
        try {
            Uri uri = mVar.f74640a;
            this.f74602f = uri;
            String strSubstring = (String) io.odeeo.internal.s0.a.checkNotNull(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            a(mVar);
            InputStream inputStreamOpen = this.f74601e.open(strSubstring, 1);
            this.f74603g = inputStreamOpen;
            if (inputStreamOpen.skip(mVar.f74646g) < mVar.f74646g) {
                throw new a(null, 2008);
            }
            long j10 = mVar.f74647h;
            if (j10 != -1) {
                this.f74604h = j10;
            } else {
                long jAvailable = this.f74603g.available();
                this.f74604h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f74604h = -1L;
                }
            }
            this.f74605i = true;
            b(mVar);
            return this.f74604h;
        } catch (a e10) {
            throw e10;
        } catch (IOException e11) {
            throw new a(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // io.odeeo.internal.r0.i, io.odeeo.internal.r0.g
    public int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f74604h;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new a(e10, 2000);
            }
        }
        int i12 = ((InputStream) g0.castNonNull(this.f74603g)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f74604h;
        if (j11 != -1) {
            this.f74604h = j11 - ((long) i12);
        }
        a(i12);
        return i12;
    }
}
