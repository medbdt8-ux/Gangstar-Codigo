package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.ironsource.C3411b4;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class f implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f25120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f25121c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f25122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final File f25123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f25124g;

    public f(String str, long j10, long j11) {
        this(str, j10, j11, -9223372036854775807L, null);
    }

    public boolean isHoleSpan() {
        return !this.f25122e;
    }

    public boolean isOpenEnded() {
        return this.f25121c == -1;
    }

    public String toString() {
        return C3411b4.j.f36700d + this.f25120b + ", " + this.f25121c + C3411b4.j.f36702e;
    }

    public f(String str, long j10, long j11, long j12, @Nullable File file) {
        this.f25119a = str;
        this.f25120b = j10;
        this.f25121c = j11;
        this.f25122e = file != null;
        this.f25123f = file;
        this.f25124g = j12;
    }

    @Override // java.lang.Comparable
    public int compareTo(f fVar) {
        if (!this.f25119a.equals(fVar.f25119a)) {
            return this.f25119a.compareTo(fVar.f25119a);
        }
        long j10 = this.f25120b - fVar.f25120b;
        if (j10 == 0) {
            return 0;
        }
        return j10 < 0 ? -1 : 1;
    }
}
