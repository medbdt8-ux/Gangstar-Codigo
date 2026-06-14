package io.bidmachine.media3.datasource.cache;

import androidx.annotation.Nullable;
import com.ironsource.C3411b4;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public class f implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f58423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f58424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f58425c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f58426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final File f58427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f58428g;

    public f(String str, long j10, long j11) {
        this(str, j10, j11, -9223372036854775807L, null);
    }

    public boolean isHoleSpan() {
        return !this.f58426e;
    }

    public boolean isOpenEnded() {
        return this.f58425c == -1;
    }

    public String toString() {
        return C3411b4.j.f36700d + this.f58424b + ", " + this.f58425c + C3411b4.j.f36702e;
    }

    public f(String str, long j10, long j11, long j12, @Nullable File file) {
        this.f58423a = str;
        this.f58424b = j10;
        this.f58425c = j11;
        this.f58426e = file != null;
        this.f58427f = file;
        this.f58428g = j12;
    }

    @Override // java.lang.Comparable
    public int compareTo(f fVar) {
        if (!this.f58423a.equals(fVar.f58423a)) {
            return this.f58423a.compareTo(fVar.f58423a);
        }
        long j10 = this.f58424b - fVar.f58424b;
        if (j10 == 0) {
            return 0;
        }
        return j10 < 0 ? -1 : 1;
    }
}
