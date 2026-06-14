package io.odeeo.internal.g;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.d.t;

/* JADX INFO: loaded from: classes10.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f72057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f72058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f72059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f72060e;

    public i(String str, t tVar, t tVar2, int i10, int i11) {
        io.odeeo.internal.s0.a.checkArgument(i10 == 0 || i11 == 0);
        this.f72056a = io.odeeo.internal.s0.a.checkNotEmpty(str);
        this.f72057b = (t) io.odeeo.internal.s0.a.checkNotNull(tVar);
        this.f72058c = (t) io.odeeo.internal.s0.a.checkNotNull(tVar2);
        this.f72059d = i10;
        this.f72060e = i11;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f72059d == iVar.f72059d && this.f72060e == iVar.f72060e && this.f72056a.equals(iVar.f72056a) && this.f72057b.equals(iVar.f72057b) && this.f72058c.equals(iVar.f72058c);
    }

    public int hashCode() {
        return ((((((((this.f72059d + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f72060e) * 31) + this.f72056a.hashCode()) * 31) + this.f72057b.hashCode()) * 31) + this.f72058c.hashCode();
    }
}
