package io.bidmachine.media3.exoplayer.trackselection;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f60977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w[] f60978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f60979c;

    public x(w... wVarArr) {
        this.f60978b = wVarArr;
        this.f60977a = wVarArr.length;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f60978b, ((x) obj).f60978b);
    }

    @Nullable
    public w get(int i10) {
        return this.f60978b[i10];
    }

    public w[] getAll() {
        return (w[]) this.f60978b.clone();
    }

    public int hashCode() {
        if (this.f60979c == 0) {
            this.f60979c = IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Arrays.hashCode(this.f60978b);
        }
        return this.f60979c;
    }
}
