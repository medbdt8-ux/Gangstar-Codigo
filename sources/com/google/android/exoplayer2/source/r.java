package com.google.android.exoplayer2.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class r implements com.google.android.exoplayer2.upstream.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.c f23864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f23866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f23867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f23868e;

    public interface a {
        void onIcyMetadata(com.google.android.exoplayer2.util.q qVar);
    }

    public r(com.google.android.exoplayer2.upstream.c cVar, int i10, a aVar) {
        Assertions.checkArgument(i10 > 0);
        this.f23864a = cVar;
        this.f23865b = i10;
        this.f23866c = aVar;
        this.f23867d = new byte[1];
        this.f23868e = i10;
    }

    private boolean a() throws IOException {
        if (this.f23864a.read(this.f23867d, 0, 1) == -1) {
            return false;
        }
        int i10 = (this.f23867d[0] & 255) << 4;
        if (i10 == 0) {
            return true;
        }
        byte[] bArr = new byte[i10];
        int i11 = i10;
        int i12 = 0;
        while (i11 > 0) {
            int i13 = this.f23864a.read(bArr, i12, i11);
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
            this.f23866c.onIcyMetadata(new com.google.android.exoplayer2.util.q(bArr, i10));
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public void addTransferListener(f3.r rVar) {
        Assertions.checkNotNull(rVar);
        this.f23864a.addTransferListener(rVar);
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public Map<String, List<String>> getResponseHeaders() {
        return this.f23864a.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.c
    @Nullable
    public Uri getUri() {
        return this.f23864a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public long open(DataSpec dataSpec) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.c, f3.d
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f23868e == 0) {
            if (!a()) {
                return -1;
            }
            this.f23868e = this.f23865b;
        }
        int i12 = this.f23864a.read(bArr, i10, Math.min(this.f23868e, i11));
        if (i12 != -1) {
            this.f23868e -= i12;
        }
        return i12;
    }
}
