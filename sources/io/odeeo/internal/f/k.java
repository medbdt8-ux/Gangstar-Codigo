package io.odeeo.internal.f;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes10.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f71735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f71736b;

    public k(int i10, float f10) {
        this.f71735a = i10;
        this.f71736b = f10;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.f71735a == kVar.f71735a && Float.compare(kVar.f71736b, this.f71736b) == 0;
    }

    public int hashCode() {
        return ((this.f71735a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Float.floatToIntBits(this.f71736b);
    }
}
