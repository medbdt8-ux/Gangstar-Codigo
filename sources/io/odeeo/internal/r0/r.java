package io.odeeo.internal.r0;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.g0;
import io.odeeo.internal.r0.t;
import io.odeeo.internal.r0.v;
import io.odeeo.internal.r0.w;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class r implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74734a;

    public r() {
        this(-1);
    }

    public boolean a(IOException iOException) {
        if (!(iOException instanceof t.e)) {
            return false;
        }
        int i10 = ((t.e) iOException).f74742d;
        return i10 == 403 || i10 == 404 || i10 == 410 || i10 == 416 || i10 == 500 || i10 == 503;
    }

    @Override // io.odeeo.internal.r0.v
    @Nullable
    public v.b getFallbackSelectionFor(v.a aVar, v.c cVar) {
        if (!a(cVar.f74758c)) {
            return null;
        }
        if (aVar.isFallbackAvailable(1)) {
            return new v.b(1, 300000L);
        }
        if (aVar.isFallbackAvailable(2)) {
            return new v.b(2, 60000L);
        }
        return null;
    }

    @Override // io.odeeo.internal.r0.v
    public int getMinimumLoadableRetryCount(int i10) {
        int i11 = this.f74734a;
        return i11 == -1 ? i10 == 7 ? 6 : 3 : i11;
    }

    @Override // io.odeeo.internal.r0.v
    public long getRetryDelayMsFor(v.c cVar) {
        IOException iOException = cVar.f74758c;
        if ((iOException instanceof g0) || (iOException instanceof FileNotFoundException) || (iOException instanceof t.a) || (iOException instanceof w.h) || j.isCausedByPositionOutOfRange(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((cVar.f74759d - 1) * 1000, 5000);
    }

    @Override // io.odeeo.internal.r0.v
    public /* bridge */ /* synthetic */ void onLoadTaskConcluded(long j10) {
        super.onLoadTaskConcluded(j10);
    }

    public r(int i10) {
        this.f74734a = i10;
    }
}
