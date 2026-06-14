package io.odeeo.internal.r0;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class a0 implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f74597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f74598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f74599c = Uri.EMPTY;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<String, List<String>> f74600d = Collections.emptyMap();

    public a0(i iVar) {
        this.f74597a = (i) io.odeeo.internal.s0.a.checkNotNull(iVar);
    }

    @Override // io.odeeo.internal.r0.i
    public void addTransferListener(b0 b0Var) {
        io.odeeo.internal.s0.a.checkNotNull(b0Var);
        this.f74597a.addTransferListener(b0Var);
    }

    @Override // io.odeeo.internal.r0.i
    public void close() throws IOException {
        this.f74597a.close();
    }

    public long getBytesRead() {
        return this.f74598b;
    }

    public Uri getLastOpenedUri() {
        return this.f74599c;
    }

    public Map<String, List<String>> getLastResponseHeaders() {
        return this.f74600d;
    }

    @Override // io.odeeo.internal.r0.i
    public Map<String, List<String>> getResponseHeaders() {
        return this.f74597a.getResponseHeaders();
    }

    @Override // io.odeeo.internal.r0.i
    @Nullable
    public Uri getUri() {
        return this.f74597a.getUri();
    }

    @Override // io.odeeo.internal.r0.i
    public long open(m mVar) throws IOException {
        this.f74599c = mVar.f74640a;
        this.f74600d = Collections.emptyMap();
        long jOpen = this.f74597a.open(mVar);
        this.f74599c = (Uri) io.odeeo.internal.s0.a.checkNotNull(getUri());
        this.f74600d = getResponseHeaders();
        return jOpen;
    }

    @Override // io.odeeo.internal.r0.i, io.odeeo.internal.r0.g
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f74597a.read(bArr, i10, i11);
        if (i12 != -1) {
            this.f74598b += (long) i12;
        }
        return i12;
    }

    public void resetBytesRead() {
        this.f74598b = 0L;
    }
}
