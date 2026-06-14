package io.bidmachine.media3.datasource;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Util;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class ContentDataSource extends p7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ContentResolver f58250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f58251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AssetFileDescriptor f58252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private FileInputStream f58253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f58254i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f58255j;

    public static class ContentDataSourceException extends DataSourceException {
        @Deprecated
        public ContentDataSourceException(IOException iOException) {
            this(iOException, 2000);
        }

        public ContentDataSourceException(@Nullable IOException iOException, int i10) {
            super(iOException, i10);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f58250e = context.getContentResolver();
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public void close() throws ContentDataSourceException {
        this.f58251f = null;
        try {
            try {
                FileInputStream fileInputStream = this.f58253h;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f58253h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f58252g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e10) {
                        throw new ContentDataSourceException(e10, 2000);
                    }
                } finally {
                    this.f58252g = null;
                    if (this.f58255j) {
                        this.f58255j = false;
                        b();
                    }
                }
            } catch (IOException e11) {
                throw new ContentDataSourceException(e11, 2000);
            }
        } catch (Throwable th) {
            this.f58253h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f58252g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f58252g = null;
                    if (this.f58255j) {
                        this.f58255j = false;
                        b();
                    }
                    throw th;
                } catch (IOException e12) {
                    throw new ContentDataSourceException(e12, 2000);
                }
            } finally {
                this.f58252g = null;
                if (this.f58255j) {
                    this.f58255j = false;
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
        return this.f58251f;
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public long open(DataSpec dataSpec) throws ContentDataSourceException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uriNormalizeScheme = dataSpec.f58256a.normalizeScheme();
            this.f58251f = uriNormalizeScheme;
            c(dataSpec);
            if ("content".equals(uriNormalizeScheme.getScheme())) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = this.f58250e.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.f58250e.openAssetFileDescriptor(uriNormalizeScheme, "r");
            }
            this.f58252g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new ContentDataSourceException(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f58253h = fileInputStream;
            if (length != -1 && dataSpec.f58262g > length) {
                throw new ContentDataSourceException(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(dataSpec.f58262g + startOffset) - startOffset;
            if (jSkip != dataSpec.f58262g) {
                throw new ContentDataSourceException(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f58254i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f58254i = jPosition;
                    if (jPosition < 0) {
                        throw new ContentDataSourceException(null, 2008);
                    }
                }
            } else {
                long j10 = length - jSkip;
                this.f58254i = j10;
                if (j10 < 0) {
                    throw new ContentDataSourceException(null, 2008);
                }
            }
            long jMin = dataSpec.f58263h;
            if (jMin != -1) {
                long j11 = this.f58254i;
                if (j11 != -1) {
                    jMin = Math.min(j11, jMin);
                }
                this.f58254i = jMin;
            }
            this.f58255j = true;
            d(dataSpec);
            long j12 = dataSpec.f58263h;
            return j12 != -1 ? j12 : this.f58254i;
        } catch (ContentDataSourceException e10) {
            throw e10;
        } catch (IOException e11) {
            throw new ContentDataSourceException(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
    public int read(byte[] bArr, int i10, int i11) throws ContentDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f58254i;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new ContentDataSourceException(e10, 2000);
            }
        }
        int i12 = ((FileInputStream) Util.castNonNull(this.f58253h)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f58254i;
        if (j11 != -1) {
            this.f58254i = j11 - ((long) i12);
        }
        a(i12);
        return i12;
    }
}
