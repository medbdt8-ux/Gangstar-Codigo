package io.odeeo.internal.u1;

import io.odeeo.internal.u1.d;
import io.odeeo.sdk.AdUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class e {
    @NotNull
    public final d getError(int i10) {
        d eVar;
        if (i10 == 0) {
            eVar = new d.e(0, 1, null);
        } else if (i10 == 8001) {
            eVar = new d.j(0, 1, null);
        } else if (i10 == 8006) {
            eVar = new d.b(0, 1, null);
        } else if (i10 == 8054) {
            eVar = new d.c(0, 1, null);
        } else if (i10 == 8003) {
            eVar = new d.i(0, 1, null);
        } else if (i10 != 8004) {
            switch (i10) {
                case AdUnit.ERROR_STOPPED_MANUALLY /* 8010 */:
                    eVar = new d.C1018d(0, 1, null);
                    break;
                case AdUnit.ERROR_PAUSE_EXPIRED /* 8011 */:
                    eVar = new d.g(0, 1, null);
                    break;
                case AdUnit.ERROR_STOPPED_CLOSEBTN /* 8012 */:
                    eVar = new d.k(0, 1, null);
                    break;
                case 8013:
                    eVar = new d.h(0, 1, null);
                    break;
                default:
                    return new d.a(i10, "Unknown error");
            }
        } else {
            eVar = new d.f(0, 1, null);
        }
        return eVar;
    }

    @NotNull
    public final d webViewToAdError(int i10) {
        return i10 != -8 ? i10 != -2 ? new d.a(i10, "Unknown error") : new d.j(0, 1, null) : new d.h(0, 1, null);
    }
}
