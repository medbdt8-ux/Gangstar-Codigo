package io.odeeo.internal.c0;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class m implements io.odeeo.internal.r0.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.r0.i f70621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f70622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f70623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f70624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f70625e;

    public interface a {
        void onIcyMetadata(io.odeeo.internal.s0.x xVar);
    }

    public m(io.odeeo.internal.r0.i iVar, int i10, a aVar) {
        io.odeeo.internal.s0.a.checkArgument(i10 > 0);
        this.f70621a = iVar;
        this.f70622b = i10;
        this.f70623c = aVar;
        this.f70624d = new byte[1];
        this.f70625e = i10;
    }

    public final boolean a() throws IOException {
        if (this.f70621a.read(this.f70624d, 0, 1) == -1) {
            return false;
        }
        int i10 = (this.f70624d[0] & 255) << 4;
        if (i10 == 0) {
            return true;
        }
        byte[] bArr = new byte[i10];
        int i11 = i10;
        int i12 = 0;
        while (i11 > 0) {
            int i13 = this.f70621a.read(bArr, i12, i11);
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
            this.f70623c.onIcyMetadata(new io.odeeo.internal.s0.x(bArr, i10));
        }
        return true;
    }

    @Override // io.odeeo.internal.r0.i
    public void addTransferListener(io.odeeo.internal.r0.b0 b0Var) {
        io.odeeo.internal.s0.a.checkNotNull(b0Var);
        this.f70621a.addTransferListener(b0Var);
    }

    @Override // io.odeeo.internal.r0.i
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // io.odeeo.internal.r0.i
    public Map<String, List<String>> getResponseHeaders() {
        return this.f70621a.getResponseHeaders();
    }

    @Override // io.odeeo.internal.r0.i
    @Nullable
    public Uri getUri() {
        return this.f70621a.getUri();
    }

    @Override // io.odeeo.internal.r0.i
    public long open(io.odeeo.internal.r0.m mVar) {
        throw new UnsupportedOperationException();
    }

    @Override // io.odeeo.internal.r0.i, io.odeeo.internal.r0.g
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f70625e == 0) {
            if (!a()) {
                return -1;
            }
            this.f70625e = this.f70622b;
        }
        int i12 = this.f70621a.read(bArr, i10, Math.min(this.f70625e, i11));
        if (i12 != -1) {
            this.f70625e -= i12;
        }
        return i12;
    }
}
