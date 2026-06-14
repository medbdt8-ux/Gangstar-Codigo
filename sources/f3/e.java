package f3;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DataSpec f54686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f54687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f54688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f54689h;

    public e() {
        super(false);
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public void close() {
        if (this.f54687f != null) {
            this.f54687f = null;
            b();
        }
        this.f54686e = null;
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public /* bridge */ /* synthetic */ Map getResponseHeaders() {
        return super.getResponseHeaders();
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    @Nullable
    public Uri getUri() {
        DataSpec dataSpec = this.f54686e;
        if (dataSpec != null) {
            return dataSpec.f24931a;
        }
        return null;
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public long open(DataSpec dataSpec) throws IOException {
        c(dataSpec);
        this.f54686e = dataSpec;
        Uri uri = dataSpec.f24931a;
        String scheme = uri.getScheme();
        Assertions.checkArgument("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrSplit = Util.split(uri.getSchemeSpecificPart(), ",");
        if (strArrSplit.length != 2) {
            throw ParserException.createForMalformedDataOfUnknownType("Unexpected URI format: " + uri, null);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f54687f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e10) {
                throw ParserException.createForMalformedDataOfUnknownType("Error while parsing Base64 encoded string: " + str, e10);
            }
        } else {
            this.f54687f = Util.getUtf8Bytes(URLDecoder.decode(str, com.google.common.base.a.f26135a.name()));
        }
        long j10 = dataSpec.f24937g;
        byte[] bArr = this.f54687f;
        if (j10 > bArr.length) {
            this.f54687f = null;
            throw new DataSourceException(2008);
        }
        int i10 = (int) j10;
        this.f54688g = i10;
        int length = bArr.length - i10;
        this.f54689h = length;
        long j11 = dataSpec.f24938h;
        if (j11 != -1) {
            this.f54689h = (int) Math.min(length, j11);
        }
        d(dataSpec);
        long j12 = dataSpec.f24938h;
        return j12 != -1 ? j12 : this.f54689h;
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c, f3.d
    public int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f54689h;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        System.arraycopy(Util.castNonNull(this.f54687f), this.f54688g, bArr, i10, iMin);
        this.f54688g += iMin;
        this.f54689h -= iMin;
        a(iMin);
        return iMin;
    }
}
