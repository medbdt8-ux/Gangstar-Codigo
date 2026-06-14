package io.odeeo.internal.p0;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.r0;
import io.odeeo.internal.d.z0;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r0[] f73946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d[] f73947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z0 f73948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Object f73949e;

    @Deprecated
    public l(r0[] r0VarArr, d[] dVarArr, @Nullable Object obj) {
        this(r0VarArr, dVarArr, z0.f71474b, obj);
    }

    public boolean isEquivalent(@Nullable l lVar) {
        if (lVar == null || lVar.f73947c.length != this.f73947c.length) {
            return false;
        }
        for (int i10 = 0; i10 < this.f73947c.length; i10++) {
            if (!isEquivalent(lVar, i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean isRendererEnabled(int i10) {
        return this.f73946b[i10] != null;
    }

    public l(r0[] r0VarArr, d[] dVarArr, z0 z0Var, @Nullable Object obj) {
        this.f73946b = r0VarArr;
        this.f73947c = (d[]) dVarArr.clone();
        this.f73948d = z0Var;
        this.f73949e = obj;
        this.f73945a = r0VarArr.length;
    }

    public boolean isEquivalent(@Nullable l lVar, int i10) {
        return lVar != null && g0.areEqual(this.f73946b[i10], lVar.f73946b[i10]) && g0.areEqual(this.f73947c[i10], lVar.f73947c[i10]);
    }
}
