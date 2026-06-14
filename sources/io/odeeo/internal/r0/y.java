package io.odeeo.internal.r0;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.internal.security.CertificateUtil;
import io.odeeo.internal.s0.g0;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes10.dex */
public final class y extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Resources f74780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f74781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public Uri f74782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public AssetFileDescriptor f74783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public InputStream f74784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f74785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f74786k;

    public static class a extends j {
        @Deprecated
        public a(String str) {
            super(str, null, 2000);
        }

        @Deprecated
        public a(Throwable th) {
            super(th, 2000);
        }

        public a(@Nullable String str, @Nullable Throwable th, int i10) {
            super(str, th, i10);
        }
    }

    public y(Context context) {
        super(false);
        this.f74780e = context.getResources();
        this.f74781f = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i10) {
        return Uri.parse("rawresource:///" + i10);
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    public void close() throws a {
        this.f74782g = null;
        try {
            try {
                InputStream inputStream = this.f74784i;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f74784i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f74783h;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e10) {
                        throw new a(null, e10, 2000);
                    }
                } finally {
                    this.f74783h = null;
                    if (this.f74786k) {
                        this.f74786k = false;
                        a();
                    }
                }
            } catch (IOException e11) {
                throw new a(null, e11, 2000);
            }
        } catch (Throwable th) {
            this.f74784i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f74783h;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f74783h = null;
                    if (this.f74786k) {
                        this.f74786k = false;
                        a();
                    }
                    throw th;
                } catch (IOException e12) {
                    throw new a(null, e12, 2000);
                }
            } finally {
                this.f74783h = null;
                if (this.f74786k) {
                    this.f74786k = false;
                    a();
                }
            }
        }
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    @Nullable
    public Uri getUri() {
        return this.f74782g;
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    public long open(m mVar) throws a {
        int identifier;
        String str;
        Uri uri = mVar.f74640a;
        this.f74782g = uri;
        if (TextUtils.equals("rawresource", uri.getScheme()) || (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1 && ((String) io.odeeo.internal.s0.a.checkNotNull(uri.getLastPathSegment())).matches("\\d+"))) {
            try {
                identifier = Integer.parseInt((String) io.odeeo.internal.s0.a.checkNotNull(uri.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new a("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", uri.getScheme())) {
                throw new a("URI must either use scheme rawresource or android.resource", null, 1004);
            }
            String strSubstring = (String) io.odeeo.internal.s0.a.checkNotNull(uri.getPath());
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
            identifier = this.f74780e.getIdentifier(sb2.toString(), "raw", this.f74781f);
            if (identifier == 0) {
                throw new a("Resource not found.", null, 2005);
            }
        }
        a(mVar);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f74780e.openRawResourceFd(identifier);
            this.f74783h = assetFileDescriptorOpenRawResourceFd;
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new a("Resource is compressed: " + uri, null, 2000);
            }
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
            this.f74784i = fileInputStream;
            if (length != -1) {
                try {
                    if (mVar.f74646g > length) {
                        throw new a(null, null, 2008);
                    }
                } catch (a e10) {
                    throw e10;
                } catch (IOException e11) {
                    throw new a(null, e11, 2000);
                }
            }
            long startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
            long jSkip = fileInputStream.skip(mVar.f74646g + startOffset) - startOffset;
            if (jSkip != mVar.f74646g) {
                throw new a(null, null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                if (channel.size() == 0) {
                    this.f74785j = -1L;
                } else {
                    long size = channel.size() - channel.position();
                    this.f74785j = size;
                    if (size < 0) {
                        throw new a(null, null, 2008);
                    }
                }
            } else {
                long j10 = length - jSkip;
                this.f74785j = j10;
                if (j10 < 0) {
                    throw new j(2008);
                }
            }
            long jMin = mVar.f74647h;
            if (jMin != -1) {
                long j11 = this.f74785j;
                if (j11 != -1) {
                    jMin = Math.min(j11, jMin);
                }
                this.f74785j = jMin;
            }
            this.f74786k = true;
            b(mVar);
            long j12 = mVar.f74647h;
            return j12 != -1 ? j12 : this.f74785j;
        } catch (Resources.NotFoundException e12) {
            throw new a(null, e12, 2005);
        }
    }

    @Override // io.odeeo.internal.r0.i, io.odeeo.internal.r0.g
    public int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f74785j;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new a(null, e10, 2000);
            }
        }
        int i12 = ((InputStream) g0.castNonNull(this.f74784i)).read(bArr, i10, i11);
        if (i12 == -1) {
            if (this.f74785j == -1) {
                return -1;
            }
            throw new a("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j11 = this.f74785j;
        if (j11 != -1) {
            this.f74785j = j11 - ((long) i12);
        }
        a(i12);
        return i12;
    }
}
