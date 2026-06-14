package p7;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSourceException;
import io.bidmachine.media3.datasource.DataSpec;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DataSpec f81574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f81575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f81576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f81577h;

    public b() {
        super(false);
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public void close() {
        if (this.f81575f != null) {
            this.f81575f = null;
            b();
        }
        this.f81574e = null;
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public /* bridge */ /* synthetic */ Map getResponseHeaders() {
        return super.getResponseHeaders();
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    @Nullable
    public Uri getUri() {
        DataSpec dataSpec = this.f81574e;
        if (dataSpec != null) {
            return dataSpec.f58256a;
        }
        return null;
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public long open(DataSpec dataSpec) throws IOException {
        c(dataSpec);
        this.f81574e = dataSpec;
        Uri uriNormalizeScheme = dataSpec.f58256a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        Assertions.checkArgument("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrSplit = Util.split(uriNormalizeScheme.getSchemeSpecificPart(), ",");
        if (strArrSplit.length != 2) {
            throw ParserException.createForMalformedDataOfUnknownType("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f81575f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e10) {
                throw ParserException.createForMalformedDataOfUnknownType("Error while parsing Base64 encoded string: " + str, e10);
            }
        } else {
            this.f81575f = Util.getUtf8Bytes(URLDecoder.decode(str, StandardCharsets.US_ASCII.name()));
        }
        long j10 = dataSpec.f58262g;
        byte[] bArr = this.f81575f;
        if (j10 > bArr.length) {
            this.f81575f = null;
            throw new DataSourceException(2008);
        }
        int i10 = (int) j10;
        this.f81576g = i10;
        int length = bArr.length - i10;
        this.f81577h = length;
        long j11 = dataSpec.f58263h;
        if (j11 != -1) {
            this.f81577h = (int) Math.min(length, j11);
        }
        d(dataSpec);
        long j12 = dataSpec.f58263h;
        return j12 != -1 ? j12 : this.f81577h;
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
    public int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f81577h;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        System.arraycopy(Util.castNonNull(this.f81575f), this.f81576g, bArr, i10, iMin);
        this.f81576g += iMin;
        this.f81577h -= iMin;
        a(iMin);
        return iMin;
    }
}
