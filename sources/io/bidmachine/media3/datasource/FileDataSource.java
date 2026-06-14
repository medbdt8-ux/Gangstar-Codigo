package io.bidmachine.media3.datasource;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.a;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;
import p7.i;

/* JADX INFO: loaded from: classes9.dex */
public final class FileDataSource extends p7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RandomAccessFile f58277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f58278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f58279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f58280h;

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

    public static final class a implements a.InterfaceC0832a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private i f58281a;

        public a setListener(@Nullable i iVar) {
            this.f58281a = iVar;
            return this;
        }

        @Override // io.bidmachine.media3.datasource.a.InterfaceC0832a
        public FileDataSource createDataSource() {
            FileDataSource fileDataSource = new FileDataSource();
            i iVar = this.f58281a;
            if (iVar != null) {
                fileDataSource.addTransferListener(iVar);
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
                throw new FileDataSourceException(e10, ((e10.getCause() instanceof ErrnoException) && ((ErrnoException) e10.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005);
            }
            throw new FileDataSourceException(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e10, 1004);
        } catch (SecurityException e11) {
            throw new FileDataSourceException(e11, 2006);
        } catch (RuntimeException e12) {
            throw new FileDataSourceException(e12, 2000);
        }
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public void close() throws FileDataSourceException {
        this.f58278f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f58277e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e10) {
                throw new FileDataSourceException(e10, 2000);
            }
        } finally {
            this.f58277e = null;
            if (this.f58280h) {
                this.f58280h = false;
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
        return this.f58278f;
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public long open(DataSpec dataSpec) throws FileDataSourceException {
        Uri uri = dataSpec.f58256a;
        this.f58278f = uri;
        c(dataSpec);
        RandomAccessFile randomAccessFileE = e(uri);
        this.f58277e = randomAccessFileE;
        try {
            randomAccessFileE.seek(dataSpec.f58262g);
            long length = dataSpec.f58263h;
            if (length == -1) {
                length = this.f58277e.length() - dataSpec.f58262g;
            }
            this.f58279g = length;
            if (length < 0) {
                throw new FileDataSourceException(null, null, 2008);
            }
            this.f58280h = true;
            d(dataSpec);
            return this.f58279g;
        } catch (IOException e10) {
            throw new FileDataSourceException(e10, 2000);
        }
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
    public int read(byte[] bArr, int i10, int i11) throws FileDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        if (this.f58279g == 0) {
            return -1;
        }
        try {
            int i12 = ((RandomAccessFile) Util.castNonNull(this.f58277e)).read(bArr, i10, (int) Math.min(this.f58279g, i11));
            if (i12 > 0) {
                this.f58279g -= (long) i12;
                a(i12);
            }
            return i12;
        } catch (IOException e10) {
            throw new FileDataSourceException(e10, 2000);
        }
    }
}
