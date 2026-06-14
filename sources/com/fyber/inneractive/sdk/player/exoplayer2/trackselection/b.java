package com.fyber.inneractive.sdk.player.exoplayer2.trackselection;

import android.os.SystemClock;
import com.fyber.inneractive.sdk.player.exoplayer2.o;
import com.fyber.inneractive.sdk.player.exoplayer2.source.y;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f17857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f17859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o[] f17860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f17861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17862f;

    public b(y yVar, int... iArr) {
        if (iArr.length <= 0) {
            throw new IllegalStateException();
        }
        yVar.getClass();
        this.f17857a = yVar;
        int length = iArr.length;
        this.f17858b = length;
        this.f17860d = new o[length];
        int i10 = 0;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            this.f17860d[i11] = yVar.f17846b[iArr[i11]];
        }
        Arrays.sort(this.f17860d, new a());
        this.f17859c = new int[this.f17858b];
        while (true) {
            int i12 = this.f17858b;
            if (i10 >= i12) {
                this.f17861e = new long[i12];
                return;
            } else {
                this.f17859c[i10] = yVar.a(this.f17860d[i10]);
                i10++;
            }
        }
    }

    public abstract int a();

    public final boolean a(int i10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z10 = this.f17861e[i10] > jElapsedRealtime;
        int i11 = 0;
        while (i11 < this.f17858b && !z10) {
            z10 = i11 != i10 && this.f17861e[i11] <= jElapsedRealtime;
            i11++;
        }
        if (!z10) {
            return false;
        }
        long[] jArr = this.f17861e;
        jArr[i10] = Math.max(jArr[i10], jElapsedRealtime + 60000);
        return true;
    }

    public abstract Object b();

    public abstract int c();

    public abstract void d();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f17857a == bVar.f17857a && Arrays.equals(this.f17859c, bVar.f17859c);
    }

    public final int hashCode() {
        if (this.f17862f == 0) {
            this.f17862f = Arrays.hashCode(this.f17859c) + (System.identityHashCode(this.f17857a) * 31);
        }
        return this.f17862f;
    }
}
