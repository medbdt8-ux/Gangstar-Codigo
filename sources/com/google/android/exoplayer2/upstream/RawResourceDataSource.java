package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.internal.security.CertificateUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class RawResourceDataSource extends f3.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Resources f25013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f25014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Uri f25015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AssetFileDescriptor f25016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InputStream f25017i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f25018j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f25019k;

    public static class RawResourceDataSourceException extends DataSourceException {
        @Deprecated
        public RawResourceDataSourceException(String str) {
            super(str, null, 2000);
        }

        @Deprecated
        public RawResourceDataSourceException(Throwable th) {
            super(th, 2000);
        }

        public RawResourceDataSourceException(@Nullable String str, @Nullable Throwable th, int i10) {
            super(str, th, i10);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f25013e = context.getResources();
        this.f25014f = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i10) {
        return Uri.parse("rawresource:///" + i10);
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public void close() throws RawResourceDataSourceException {
        this.f25015g = null;
        try {
            try {
                InputStream inputStream = this.f25017i;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f25017i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f25016h;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e10) {
                        throw new RawResourceDataSourceException(null, e10, 2000);
                    }
                } finally {
                    this.f25016h = null;
                    if (this.f25019k) {
                        this.f25019k = false;
                        b();
                    }
                }
            } catch (IOException e11) {
                throw new RawResourceDataSourceException(null, e11, 2000);
            }
        } catch (Throwable th) {
            this.f25017i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f25016h;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f25016h = null;
                    if (this.f25019k) {
                        this.f25019k = false;
                        b();
                    }
                    throw th;
                } catch (IOException e12) {
                    throw new RawResourceDataSourceException(null, e12, 2000);
                }
            } finally {
                this.f25016h = null;
                if (this.f25019k) {
                    this.f25019k = false;
                    b();
                }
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
        return this.f25015g;
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public long open(DataSpec dataSpec) throws RawResourceDataSourceException {
        int identifier;
        String str;
        Uri uri = dataSpec.f24931a;
        this.f25015g = uri;
        if (TextUtils.equals("rawresource", uri.getScheme()) || (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1 && ((String) Assertions.checkNotNull(uri.getLastPathSegment())).matches("\\d+"))) {
            try {
                identifier = Integer.parseInt((String) Assertions.checkNotNull(uri.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new RawResourceDataSourceException("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", uri.getScheme())) {
                throw new RawResourceDataSourceException("URI must either use scheme rawresource or android.resource", null, 1004);
            }
            String strSubstring = (String) Assertions.checkNotNull(uri.getPath());
            if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            String host = uri.getHost();
            StringBuilder sb2 = new StringBuilder();
            if (TextUtils.isEmpty(host)) {
                str = "";
            } else {
                str = host + CertificateUtil.DELIMITER;
            }
            sb2.append(str);
            sb2.append(strSubstring);
            identifier = this.f25013e.getIdentifier(sb2.toString(), "raw", this.f25014f);
            if (identifier == 0) {
                throw new RawResourceDataSourceException("Resource not found.", null, 2005);
            }
        }
        c(dataSpec);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f25013e.openRawResourceFd(identifier);
            this.f25016h = assetFileDescriptorOpenRawResourceFd;
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new RawResourceDataSourceException("Resource is compressed: " + uri, null, 2000);
            }
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
            this.f25017i = fileInputStream;
            if (length != -1) {
                try {
                    if (dataSpec.f24937g > length) {
                        throw new RawResourceDataSourceException(null, null, 2008);
                    }
                } catch (RawResourceDataSourceException e10) {
                    throw e10;
                } catch (IOException e11) {
                    throw new RawResourceDataSourceException(null, e11, 2000);
                }
            }
            long startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
            long jSkip = fileInputStream.skip(dataSpec.f24937g + startOffset) - startOffset;
            if (jSkip != dataSpec.f24937g) {
                throw new RawResourceDataSourceException(null, null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                if (channel.size() == 0) {
                    this.f25018j = -1L;
                } else {
                    long size = channel.size() - channel.position();
                    this.f25018j = size;
                    if (size < 0) {
                        throw new RawResourceDataSourceException(null, null, 2008);
                    }
                }
            } else {
                long j10 = length - jSkip;
                this.f25018j = j10;
                if (j10 < 0) {
                    throw new DataSourceException(2008);
                }
            }
            long jMin = dataSpec.f24938h;
            if (jMin != -1) {
                long j11 = this.f25018j;
                if (j11 != -1) {
                    jMin = Math.min(j11, jMin);
                }
                this.f25018j = jMin;
            }
            this.f25019k = true;
            d(dataSpec);
            long j12 = dataSpec.f24938h;
            return j12 != -1 ? j12 : this.f25018j;
        } catch (Resources.NotFoundException e12) {
            throw new RawResourceDataSourceException(null, e12, 2005);
        }
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c, f3.d
    public int read(byte[] bArr, int i10, int i11) throws RawResourceDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f25018j;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new RawResourceDataSourceException(null, e10, 2000);
            }
        }
        int i12 = ((InputStream) Util.castNonNull(this.f25017i)).read(bArr, i10, i11);
        if (i12 == -1) {
            if (this.f25018j == -1) {
                return -1;
            }
            throw new RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j11 = this.f25018j;
        if (j11 != -1) {
            this.f25018j = j11 - ((long) i12);
        }
        a(i12);
        return i12;
    }
}
