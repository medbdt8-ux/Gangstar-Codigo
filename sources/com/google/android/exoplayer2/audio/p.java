package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f21602b;

    public p(int i10, float f10) {
        this.f21601a = i10;
        this.f21602b = f10;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        return this.f21601a == pVar.f21601a && Float.compare(pVar.f21602b, this.f21602b) == 0;
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f21601a) * 31) + Float.floatToIntBits(this.f21602b);
    }
}
