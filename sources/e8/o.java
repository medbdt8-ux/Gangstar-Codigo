package e8;

import androidx.annotation.Nullable;
import com.ironsource.C3411b4;

/* JADX INFO: loaded from: classes9.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f54618c = new o(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f54619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f54620b;

    public o(long j10, long j11) {
        this.f54619a = j10;
        this.f54620b = j11;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return this.f54619a == oVar.f54619a && this.f54620b == oVar.f54620b;
    }

    public int hashCode() {
        return (((int) this.f54619a) * 31) + ((int) this.f54620b);
    }

    public String toString() {
        return "[timeUs=" + this.f54619a + ", position=" + this.f54620b + C3411b4.j.f36702e;
    }
}
