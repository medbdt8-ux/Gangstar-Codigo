package io.odeeo.internal.r0;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.odeeo.internal.s0.g0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public abstract class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f74619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b0> f74620b = new ArrayList<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public m f74622d;

    public e(boolean z10) {
        this.f74619a = z10;
    }

    public final void a(m mVar) {
        for (int i10 = 0; i10 < this.f74621c; i10++) {
            this.f74620b.get(i10).onTransferInitializing(this, mVar, this.f74619a);
        }
    }

    @Override // io.odeeo.internal.r0.i
    public final void addTransferListener(b0 b0Var) {
        io.odeeo.internal.s0.a.checkNotNull(b0Var);
        if (this.f74620b.contains(b0Var)) {
            return;
        }
        this.f74620b.add(b0Var);
        this.f74621c++;
    }

    public final void b(m mVar) {
        this.f74622d = mVar;
        for (int i10 = 0; i10 < this.f74621c; i10++) {
            this.f74620b.get(i10).onTransferStart(this, mVar, this.f74619a);
        }
    }

    @Override // io.odeeo.internal.r0.i
    public abstract /* synthetic */ void close() throws IOException;

    @Override // io.odeeo.internal.r0.i
    public /* bridge */ /* synthetic */ Map getResponseHeaders() {
        return super.getResponseHeaders();
    }

    @Override // io.odeeo.internal.r0.i
    @Nullable
    public abstract /* synthetic */ Uri getUri();

    @Override // io.odeeo.internal.r0.i
    public abstract /* synthetic */ long open(m mVar) throws IOException;

    public final void a(int i10) {
        m mVar = (m) g0.castNonNull(this.f74622d);
        for (int i11 = 0; i11 < this.f74621c; i11++) {
            this.f74620b.get(i11).onBytesTransferred(this, mVar, this.f74619a, i10);
        }
    }

    public final void a() {
        m mVar = (m) g0.castNonNull(this.f74622d);
        for (int i10 = 0; i10 < this.f74621c; i10++) {
            this.f74620b.get(i10).onTransferEnd(this, mVar, this.f74619a);
        }
        this.f74622d = null;
    }
}
