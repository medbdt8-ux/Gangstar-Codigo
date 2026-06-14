package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t[] f24394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24395c;

    public u(t... tVarArr) {
        this.f24394b = tVarArr;
        this.f24393a = tVarArr.length;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f24394b, ((u) obj).f24394b);
    }

    @Nullable
    public t get(int i10) {
        return this.f24394b[i10];
    }

    public t[] getAll() {
        return (t[]) this.f24394b.clone();
    }

    public int hashCode() {
        if (this.f24395c == 0) {
            this.f24395c = IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Arrays.hashCode(this.f24394b);
        }
        return this.f24395c;
    }
}
