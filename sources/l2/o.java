package l2;

import androidx.annotation.Nullable;
import com.ironsource.C3411b4;

/* JADX INFO: loaded from: classes5.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f79716c = new o(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f79717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f79718b;

    public o(long j10, long j11) {
        this.f79717a = j10;
        this.f79718b = j11;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return this.f79717a == oVar.f79717a && this.f79718b == oVar.f79718b;
    }

    public int hashCode() {
        return (((int) this.f79717a) * 31) + ((int) this.f79718b);
    }

    public String toString() {
        return "[timeUs=" + this.f79717a + ", position=" + this.f79718b + C3411b4.j.f36702e;
    }
}
