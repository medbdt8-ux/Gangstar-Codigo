package io.odeeo.internal.r0;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import io.odeeo.internal.s0.g0;
import java.io.IOException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes10.dex */
public final class h extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public m f74629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public byte[] f74630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f74631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f74632h;

    public h() {
        super(false);
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    public void close() {
        if (this.f74630f != null) {
            this.f74630f = null;
            a();
        }
        this.f74629e = null;
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    @Nullable
    public Uri getUri() {
        m mVar = this.f74629e;
        if (mVar != null) {
            return mVar.f74640a;
        }
        return null;
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    public long open(m mVar) throws IOException {
        a(mVar);
        this.f74629e = mVar;
        Uri uri = mVar.f74640a;
        String scheme = uri.getScheme();
        io.odeeo.internal.s0.a.checkArgument("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrSplit = g0.split(uri.getSchemeSpecificPart(), ",");
        if (strArrSplit.length != 2) {
            throw io.odeeo.internal.d.g0.createForMalformedDataOfUnknownType("Unexpected URI format: " + uri, null);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f74630f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e10) {
                throw io.odeeo.internal.d.g0.createForMalformedDataOfUnknownType("Error while parsing Base64 encoded string: " + str, e10);
            }
        } else {
            this.f74630f = g0.getUtf8Bytes(URLDecoder.decode(str, io.odeeo.internal.v0.e.f75452a.name()));
        }
        long j10 = mVar.f74646g;
        byte[] bArr = this.f74630f;
        if (j10 > bArr.length) {
            this.f74630f = null;
            throw new j(2008);
        }
        int i10 = (int) j10;
        this.f74631g = i10;
        int length = bArr.length - i10;
        this.f74632h = length;
        long j11 = mVar.f74647h;
        if (j11 != -1) {
            this.f74632h = (int) Math.min(length, j11);
        }
        b(mVar);
        long j12 = mVar.f74647h;
        return j12 != -1 ? j12 : this.f74632h;
    }

    @Override // io.odeeo.internal.r0.i, io.odeeo.internal.r0.g
    public int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f74632h;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        System.arraycopy(g0.castNonNull(this.f74630f), this.f74631g, bArr, i10, iMin);
        this.f74631g += iMin;
        this.f74632h -= iMin;
        a(iMin);
        return iMin;
    }
}
