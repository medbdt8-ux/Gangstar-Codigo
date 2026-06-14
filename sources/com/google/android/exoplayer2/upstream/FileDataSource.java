package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import f3.r;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class FileDataSource extends f3.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RandomAccessFile f24979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f24980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f24981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f24982h;

    public static class FileDataSourceException extends DataSourceException {
        @Deprecated
        public FileDataSourceException(Exception exc) {
            super(exc, 2000);
        }

        @Deprecated
        public FileDataSourceException(String str, IOException iOException) {
            super(str, iOException, 2000);
        }

        public FileDataSourceException(Throwable th, int i10) {
            super(th, i10);
        }

        public FileDataSourceException(@Nullable String str, @Nullable Throwable th, int i10) {
            super(str, th, i10);
        }
    }

    private static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        @DoNotInline
        public static boolean b(@Nullable Throwable th) {
            return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
        }
    }

    public static final class b implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private r f24983a;

        public b setListener(@Nullable r rVar) {
            this.f24983a = rVar;
            return this;
        }

        @Override // com.google.android.exoplayer2.upstream.c.a
        public FileDataSource createDataSource() {
            FileDataSource fileDataSource = new FileDataSource();
            r rVar = this.f24983a;
            if (rVar != null) {
                fileDataSource.addTransferListener(rVar);
            }
            return fileDataSource;
        }
    }

    public FileDataSource() {
        super(false);
    }

    private static RandomAccessFile e(Uri uri) throws FileDataSourceException {
        try {
            return new RandomAccessFile((String) Assertions.checkNotNull(uri.getPath()), "r");
        } catch (FileNotFoundException e10) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new FileDataSourceException(e10, (Util.f25287a < 21 || !a.b(e10.getCause())) ? 2005 : 2006);
            }
            throw new FileDataSourceException(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e10, 1004);
        } catch (SecurityException e11) {
            throw new FileDataSourceException(e11, 2006);
        } catch (RuntimeException e12) {
            throw new FileDataSourceException(e12, 2000);
        }
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public void close() throws FileDataSourceException {
        this.f24980f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f24979e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e10) {
                throw new FileDataSourceException(e10, 2000);
            }
        } finally {
            this.f24979e = null;
            if (this.f24982h) {
                this.f24982h = false;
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
        return this.f24980f;
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public long open(DataSpec dataSpec) throws FileDataSourceException {
        Uri uri = dataSpec.f24931a;
        this.f24980f = uri;
        c(dataSpec);
        RandomAccessFile randomAccessFileE = e(uri);
        this.f24979e = randomAccessFileE;
        try {
            randomAccessFileE.seek(dataSpec.f24937g);
            long length = dataSpec.f24938h;
            if (length == -1) {
                length = this.f24979e.length() - dataSpec.f24937g;
            }
            this.f24981g = length;
            if (length < 0) {
                throw new FileDataSourceException(null, null, 2008);
            }
            this.f24982h = true;
            d(dataSpec);
            return this.f24981g;
        } catch (IOException e10) {
            throw new FileDataSourceException(e10, 2000);
        }
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c, f3.d
    public int read(byte[] bArr, int i10, int i11) throws FileDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        if (this.f24981g == 0) {
            return -1;
        }
        try {
            int i12 = ((RandomAccessFile) Util.castNonNull(this.f24979e)).read(bArr, i10, (int) Math.min(this.f24981g, i11));
            if (i12 > 0) {
                this.f24981g -= (long) i12;
                a(i12);
            }
            return i12;
        } catch (IOException e10) {
            throw new FileDataSourceException(e10, 2000);
        }
    }
}
