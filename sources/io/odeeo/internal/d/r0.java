package io.odeeo.internal.d;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class r0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r0 f71234b = new r0(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f71235a;

    public r0(boolean z10) {
        this.f71235a = z10;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && r0.class == obj.getClass() && this.f71235a == ((r0) obj).f71235a;
    }

    public int hashCode() {
        return !this.f71235a ? 1 : 0;
    }
}
