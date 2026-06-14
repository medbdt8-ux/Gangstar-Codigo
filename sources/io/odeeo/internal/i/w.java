package io.odeeo.internal.i;

import androidx.annotation.Nullable;
import com.ironsource.C3411b4;

/* JADX INFO: loaded from: classes10.dex */
public final class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f72570c = new w(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f72571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f72572b;

    public w(long j10, long j11) {
        this.f72571a = j10;
        this.f72572b = j11;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w.class != obj.getClass()) {
            return false;
        }
        w wVar = (w) obj;
        return this.f72571a == wVar.f72571a && this.f72572b == wVar.f72572b;
    }

    public int hashCode() {
        return (((int) this.f72571a) * 31) + ((int) this.f72572b);
    }

    public String toString() {
        return "[timeUs=" + this.f72571a + ", position=" + this.f72572b + C3411b4.j.f36702e;
    }
}
