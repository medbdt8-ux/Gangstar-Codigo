package io.bidmachine.media3.common;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f57896b;

    public d(int i10, float f10) {
        this.f57895a = i10;
        this.f57896b = f10;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f57895a == dVar.f57895a && Float.compare(dVar.f57896b, this.f57896b) == 0;
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f57895a) * 31) + Float.floatToIntBits(this.f57896b);
    }
}
