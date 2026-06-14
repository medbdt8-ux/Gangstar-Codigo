package io.odeeo.internal.r0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.odeeo.internal.s0.g0;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes10.dex */
public final class f extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ContentResolver f74623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Uri f74624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public AssetFileDescriptor f74625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public FileInputStream f74626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f74627i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f74628j;

    @RequiresApi(31)
    public static final class a {
        @DoNotInline
        public static void disableTranscoding(Bundle bundle) {
            bundle.putParcelable("android.provider.extra.MEDIA_CAPABILITIES", xb.e.a().addSupportedVideoMimeType("video/hevc").addSupportedHdrType("android.media.feature.hdr.dolby_vision").addSupportedHdrType("android.media.feature.hdr.hdr10").addSupportedHdrType("android.media.feature.hdr.hdr10_plus").addSupportedHdrType("android.media.feature.hdr.hlg").build());
        }
    }

    public static class b extends j {
        @Deprecated
        public b(IOException iOException) {
            this(iOException, 2000);
        }

        public b(@Nullable IOException iOException, int i10) {
            super(iOException, i10);
        }
    }

    public f(Context context) {
        super(false);
        this.f74623e = context.getContentResolver();
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    public void close() throws b {
        this.f74624f = null;
        try {
            try {
                FileInputStream fileInputStream = this.f74626h;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f74626h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f74625g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e10) {
                        throw new b(e10, 2000);
                    }
                } finally {
                    this.f74625g = null;
                    if (this.f74628j) {
                        this.f74628j = false;
                        a();
                    }
                }
            } catch (IOException e11) {
                throw new b(e11, 2000);
            }
        } catch (Throwable th) {
            this.f74626h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f74625g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f74625g = null;
                    if (this.f74628j) {
                        this.f74628j = false;
                        a();
                    }
                    throw th;
                } catch (IOException e12) {
                    throw new b(e12, 2000);
                }
            } finally {
                this.f74625g = null;
                if (this.f74628j) {
                    this.f74628j = false;
                    a();
                }
            }
        }
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    @Nullable
    public Uri getUri() {
        return this.f74624f;
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    public long open(m mVar) throws b {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uri = mVar.f74640a;
            this.f74624f = uri;
            a(mVar);
            if ("content".equals(mVar.f74640a.getScheme())) {
                Bundle bundle = new Bundle();
                if (g0.f74881a >= 31) {
                    a.disableTranscoding(bundle);
                }
                assetFileDescriptorOpenAssetFileDescriptor = this.f74623e.openTypedAssetFileDescriptor(uri, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.f74623e.openAssetFileDescriptor(uri, "r");
            }
            this.f74625g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new b(new IOException("Could not open file descriptor for: " + uri), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f74626h = fileInputStream;
            if (length != -1 && mVar.f74646g > length) {
                throw new b(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(mVar.f74646g + startOffset) - startOffset;
            if (jSkip != mVar.f74646g) {
                throw new b(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f74627i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f74627i = jPosition;
                    if (jPosition < 0) {
                        throw new b(null, 2008);
                    }
                }
            } else {
                long j10 = length - jSkip;
                this.f74627i = j10;
                if (j10 < 0) {
                    throw new b(null, 2008);
                }
            }
            long jMin = mVar.f74647h;
            if (jMin != -1) {
                long j11 = this.f74627i;
                if (j11 != -1) {
                    jMin = Math.min(j11, jMin);
                }
                this.f74627i = jMin;
            }
            this.f74628j = true;
            b(mVar);
            long j12 = mVar.f74647h;
            return j12 != -1 ? j12 : this.f74627i;
        } catch (b e10) {
            throw e10;
        } catch (IOException e11) {
            throw new b(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // io.odeeo.internal.r0.i, io.odeeo.internal.r0.g
    public int read(byte[] bArr, int i10, int i11) throws b {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f74627i;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new b(e10, 2000);
            }
        }
        int i12 = ((FileInputStream) g0.castNonNull(this.f74626h)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f74627i;
        if (j11 != -1) {
            this.f74627i = j11 - ((long) i12);
        }
        a(i12);
        return i12;
    }
}
