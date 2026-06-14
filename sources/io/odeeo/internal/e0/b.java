package io.odeeo.internal.e0;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.t;
import io.odeeo.internal.r0.i;
import io.odeeo.internal.r0.m;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f71594j;

    public b(i iVar, m mVar, t tVar, int i10, @Nullable Object obj, long j10, long j11, long j12) {
        super(iVar, mVar, 1, tVar, i10, obj, j10, j11);
        io.odeeo.internal.s0.a.checkNotNull(tVar);
        this.f71594j = j12;
    }

    public long getNextChunkIndex() {
        long j10 = this.f71594j;
        if (j10 != -1) {
            return 1 + j10;
        }
        return -1L;
    }

    public abstract boolean isLoadCompleted();
}
