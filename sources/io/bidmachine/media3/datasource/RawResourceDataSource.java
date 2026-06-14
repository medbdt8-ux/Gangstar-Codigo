package io.bidmachine.media3.datasource;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.internal.security.CertificateUtil;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class RawResourceDataSource extends p7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f58286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DataSpec f58287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AssetFileDescriptor f58288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InputStream f58289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f58290i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f58291j;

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
        this.f58286e = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i10) {
        return Uri.parse("rawresource:///" + i10);
    }

    private static AssetFileDescriptor e(Context context, DataSpec dataSpec) throws RawResourceDataSourceException {
        Resources resourcesForApplication;
        int identifier;
        Uri uriNormalizeScheme = dataSpec.f58256a.normalizeScheme();
        if (TextUtils.equals("rawresource", uriNormalizeScheme.getScheme())) {
            resourcesForApplication = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new RawResourceDataSourceException("rawresource:// URI must have exactly one path element, found " + pathSegments.size());
            }
            identifier = f(pathSegments.get(0));
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new RawResourceDataSourceException("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String strSubstring = (String) Assertions.checkNotNull(uriNormalizeScheme.getPath());
            if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new RawResourceDataSourceException("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e10, 2005);
                }
            }
            if (strSubstring.matches("\\d+")) {
                identifier = f(strSubstring);
            } else {
                identifier = resourcesForApplication.getIdentifier(packageName + CertificateUtil.DELIMITER + strSubstring, "raw", null);
                if (identifier == 0) {
                    throw new RawResourceDataSourceException("Resource not found.", null, 2005);
                }
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
            if (assetFileDescriptorOpenRawResourceFd != null) {
                return assetFileDescriptorOpenRawResourceFd;
            }
            throw new RawResourceDataSourceException("Resource is compressed: " + uriNormalizeScheme, null, 2000);
        } catch (Resources.NotFoundException e11) {
            throw new RawResourceDataSourceException(null, e11, 2005);
        }
    }

    private static int f(String str) throws RawResourceDataSourceException {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new RawResourceDataSourceException("Resource identifier must be an integer.", null, 1004);
        }
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public void close() throws RawResourceDataSourceException {
        this.f58287f = null;
        try {
            try {
                InputStream inputStream = this.f58289h;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f58289h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f58288g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e10) {
                        throw new RawResourceDataSourceException(null, e10, 2000);
                    }
                } finally {
                    this.f58288g = null;
                    if (this.f58291j) {
                        this.f58291j = false;
                        b();
                    }
                }
            } catch (IOException e11) {
                throw new RawResourceDataSourceException(null, e11, 2000);
            }
        } catch (Throwable th) {
            this.f58289h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f58288g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f58288g = null;
                    if (this.f58291j) {
                        this.f58291j = false;
                        b();
                    }
                    throw th;
                } catch (IOException e12) {
                    throw new RawResourceDataSourceException(null, e12, 2000);
                }
            } finally {
                this.f58288g = null;
                if (this.f58291j) {
                    this.f58291j = false;
                    b();
                }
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
        DataSpec dataSpec = this.f58287f;
        if (dataSpec != null) {
            return dataSpec.f58256a;
        }
        return null;
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public long open(DataSpec dataSpec) throws RawResourceDataSourceException {
        this.f58287f = dataSpec;
        c(dataSpec);
        AssetFileDescriptor assetFileDescriptorE = e(this.f58286e, dataSpec);
        this.f58288g = assetFileDescriptorE;
        long length = assetFileDescriptorE.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.f58288g.getFileDescriptor());
        this.f58289h = fileInputStream;
        if (length != -1) {
            try {
                if (dataSpec.f58262g > length) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
            } catch (RawResourceDataSourceException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RawResourceDataSourceException(null, e11, 2000);
            }
        }
        long startOffset = this.f58288g.getStartOffset();
        long jSkip = fileInputStream.skip(dataSpec.f58262g + startOffset) - startOffset;
        if (jSkip != dataSpec.f58262g) {
            throw new RawResourceDataSourceException(null, null, 2008);
        }
        if (length == -1) {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() == 0) {
                this.f58290i = -1L;
            } else {
                long size = channel.size() - channel.position();
                this.f58290i = size;
                if (size < 0) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
            }
        } else {
            long j10 = length - jSkip;
            this.f58290i = j10;
            if (j10 < 0) {
                throw new DataSourceException(2008);
            }
        }
        long jMin = dataSpec.f58263h;
        if (jMin != -1) {
            long j11 = this.f58290i;
            if (j11 != -1) {
                jMin = Math.min(j11, jMin);
            }
            this.f58290i = jMin;
        }
        this.f58291j = true;
        d(dataSpec);
        long j12 = dataSpec.f58263h;
        return j12 != -1 ? j12 : this.f58290i;
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
    public int read(byte[] bArr, int i10, int i11) throws RawResourceDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f58290i;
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
        int i12 = ((InputStream) Util.castNonNull(this.f58289h)).read(bArr, i10, i11);
        if (i12 == -1) {
            if (this.f58290i == -1) {
                return -1;
            }
            throw new RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j11 = this.f58290i;
        if (j11 != -1) {
            this.f58290i = j11 - ((long) i12);
        }
        a(i12);
        return i12;
    }
}
