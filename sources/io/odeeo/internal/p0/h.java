package io.odeeo.internal.p0;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g[] f73884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f73885c;

    public h(g... gVarArr) {
        this.f73884b = gVarArr;
        this.f73883a = gVarArr.length;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f73884b, ((h) obj).f73884b);
    }

    @Nullable
    public g get(int i10) {
        return this.f73884b[i10];
    }

    public g[] getAll() {
        return (g[]) this.f73884b.clone();
    }

    public int hashCode() {
        if (this.f73885c == 0) {
            this.f73885c = Arrays.hashCode(this.f73884b) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        }
        return this.f73885c;
    }
}
