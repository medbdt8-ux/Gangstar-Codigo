package com.google.android.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class ContentDataSource extends f3.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ContentResolver f24925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f24926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AssetFileDescriptor f24927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private FileInputStream f24928h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f24929i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f24930j;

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
        this.f24925e = context.getContentResolver();
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public void close() throws ContentDataSourceException {
        this.f24926f = null;
        try {
            try {
                FileInputStream fileInputStream = this.f24928h;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f24928h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f24927g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e10) {
                        throw new ContentDataSourceException(e10, 2000);
                    }
                } finally {
                    this.f24927g = null;
                    if (this.f24930j) {
                        this.f24930j = false;
                        b();
                    }
                }
            } catch (IOException e11) {
                throw new ContentDataSourceException(e11, 2000);
            }
        } catch (Throwable th) {
            this.f24928h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f24927g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f24927g = null;
                    if (this.f24930j) {
                        this.f24930j = false;
                        b();
                    }
                    throw th;
                } catch (IOException e12) {
                    throw new ContentDataSourceException(e12, 2000);
                }
            } finally {
                this.f24927g = null;
                if (this.f24930j) {
                    this.f24930j = false;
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
        return this.f24926f;
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public long open(DataSpec dataSpec) throws ContentDataSourceException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uri = dataSpec.f24931a;
            this.f24926f = uri;
            c(dataSpec);
            if ("content".equals(dataSpec.f24931a.getScheme())) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = this.f24925e.openTypedAssetFileDescriptor(uri, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.f24925e.openAssetFileDescriptor(uri, "r");
            }
            this.f24927g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new ContentDataSourceException(new IOException("Could not open file descriptor for: " + uri), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f24928h = fileInputStream;
            if (length != -1 && dataSpec.f24937g > length) {
                throw new ContentDataSourceException(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(dataSpec.f24937g + startOffset) - startOffset;
            if (jSkip != dataSpec.f24937g) {
                throw new ContentDataSourceException(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f24929i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f24929i = jPosition;
                    if (jPosition < 0) {
                        throw new ContentDataSourceException(null, 2008);
                    }
                }
            } else {
                long j10 = length - jSkip;
                this.f24929i = j10;
                if (j10 < 0) {
                    throw new ContentDataSourceException(null, 2008);
                }
            }
            long jMin = dataSpec.f24938h;
            if (jMin != -1) {
                long j11 = this.f24929i;
                if (j11 != -1) {
                    jMin = Math.min(j11, jMin);
                }
                this.f24929i = jMin;
            }
            this.f24930j = true;
            d(dataSpec);
            long j12 = dataSpec.f24938h;
            return j12 != -1 ? j12 : this.f24929i;
        } catch (ContentDataSourceException e10) {
            throw e10;
        } catch (IOException e11) {
            throw new ContentDataSourceException(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c, f3.d
    public int read(byte[] bArr, int i10, int i11) throws ContentDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f24929i;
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
        int i12 = ((FileInputStream) Util.castNonNull(this.f24928h)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f24929i;
        if (j11 != -1) {
            this.f24929i = j11 - ((long) i12);
        }
        a(i12);
        return i12;
    }
}
