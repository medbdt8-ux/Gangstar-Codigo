package io.bidmachine.media3.exoplayer.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.datasource.DataSpec;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class v implements io.bidmachine.media3.datasource.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.a f60775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f60776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f60777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f60778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f60779e;

    public interface a {
        void onIcyMetadata(io.bidmachine.media3.common.util.v vVar);
    }

    public v(io.bidmachine.media3.datasource.a aVar, int i10, a aVar2) {
        Assertions.checkArgument(i10 > 0);
        this.f60775a = aVar;
        this.f60776b = i10;
        this.f60777c = aVar2;
        this.f60778d = new byte[1];
        this.f60779e = i10;
    }

    private boolean a() throws IOException {
        if (this.f60775a.read(this.f60778d, 0, 1) == -1) {
            return false;
        }
        int i10 = (this.f60778d[0] & 255) << 4;
        if (i10 == 0) {
            return true;
        }
        byte[] bArr = new byte[i10];
        int i11 = i10;
        int i12 = 0;
        while (i11 > 0) {
            int i13 = this.f60775a.read(bArr, i12, i11);
            if (i13 == -1) {
                return false;
            }
            i12 += i13;
            i11 -= i13;
        }
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        if (i10 > 0) {
            this.f60777c.onIcyMetadata(new io.bidmachine.media3.common.util.v(bArr, i10));
        }
        return true;
    }

    @Override // io.bidmachine.media3.datasource.a
    public void addTransferListener(p7.i iVar) {
        Assertions.checkNotNull(iVar);
        this.f60775a.addTransferListener(iVar);
    }

    @Override // io.bidmachine.media3.datasource.a
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // io.bidmachine.media3.datasource.a
    public Map<String, List<String>> getResponseHeaders() {
        return this.f60775a.getResponseHeaders();
    }

    @Override // io.bidmachine.media3.datasource.a
    @Nullable
    public Uri getUri() {
        return this.f60775a.getUri();
    }

    @Override // io.bidmachine.media3.datasource.a
    public long open(DataSpec dataSpec) {
        throw new UnsupportedOperationException();
    }

    @Override // io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f60779e == 0) {
            if (!a()) {
                return -1;
            }
            this.f60779e = this.f60776b;
        }
        int i12 = this.f60775a.read(bArr, i10, Math.min(this.f60779e, i11));
        if (i12 != -1) {
            this.f60779e -= i12;
        }
        return i12;
    }
}
