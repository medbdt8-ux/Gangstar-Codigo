package io.odeeo.internal.p0;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import io.odeeo.internal.c0.k0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.s0.g0;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f73819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f73820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f73821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f73822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t[] f73823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f73824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f73825g;

    public b(k0 k0Var, int... iArr) {
        this(k0Var, iArr, 0);
    }

    public static /* synthetic */ int a(t tVar, t tVar2) {
        return tVar2.f71244h - tVar.f71244h;
    }

    @Override // io.odeeo.internal.p0.d
    public boolean blacklist(int i10, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zIsBlacklisted = isBlacklisted(i10, jElapsedRealtime);
        int i11 = 0;
        while (i11 < this.f73820b && !zIsBlacklisted) {
            zIsBlacklisted = (i11 == i10 || isBlacklisted(i11, jElapsedRealtime)) ? false : true;
            i11++;
        }
        if (!zIsBlacklisted) {
            return false;
        }
        long[] jArr = this.f73824f;
        jArr[i10] = Math.max(jArr[i10], g0.addWithOverflowDefault(jElapsedRealtime, j10, Long.MAX_VALUE));
        return true;
    }

    @Override // io.odeeo.internal.p0.d
    public void disable() {
    }

    @Override // io.odeeo.internal.p0.d
    public void enable() {
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f73819a == bVar.f73819a && Arrays.equals(this.f73821c, bVar.f73821c);
    }

    @Override // io.odeeo.internal.p0.d
    public int evaluateQueueSize(long j10, List<? extends io.odeeo.internal.e0.b> list) {
        return list.size();
    }

    @Override // io.odeeo.internal.p0.d, io.odeeo.internal.p0.g
    public final t getFormat(int i10) {
        return this.f73823e[i10];
    }

    @Override // io.odeeo.internal.p0.d, io.odeeo.internal.p0.g
    public final int getIndexInTrackGroup(int i10) {
        return this.f73821c[i10];
    }

    @Override // io.odeeo.internal.p0.d
    public final t getSelectedFormat() {
        return this.f73823e[getSelectedIndex()];
    }

    @Override // io.odeeo.internal.p0.d
    public abstract /* synthetic */ int getSelectedIndex();

    @Override // io.odeeo.internal.p0.d
    public final int getSelectedIndexInTrackGroup() {
        return this.f73821c[getSelectedIndex()];
    }

    @Override // io.odeeo.internal.p0.d
    @Nullable
    public abstract /* synthetic */ Object getSelectionData();

    @Override // io.odeeo.internal.p0.d
    public abstract /* synthetic */ int getSelectionReason();

    @Override // io.odeeo.internal.p0.d, io.odeeo.internal.p0.g
    public final k0 getTrackGroup() {
        return this.f73819a;
    }

    @Override // io.odeeo.internal.p0.d, io.odeeo.internal.p0.g
    public final int getType() {
        return this.f73822d;
    }

    public int hashCode() {
        if (this.f73825g == 0) {
            this.f73825g = (System.identityHashCode(this.f73819a) * 31) + Arrays.hashCode(this.f73821c);
        }
        return this.f73825g;
    }

    @Override // io.odeeo.internal.p0.d, io.odeeo.internal.p0.g
    public final int indexOf(t tVar) {
        for (int i10 = 0; i10 < this.f73820b; i10++) {
            if (this.f73823e[i10] == tVar) {
                return i10;
            }
        }
        return -1;
    }

    @Override // io.odeeo.internal.p0.d
    public boolean isBlacklisted(int i10, long j10) {
        return this.f73824f[i10] > j10;
    }

    @Override // io.odeeo.internal.p0.d, io.odeeo.internal.p0.g
    public final int length() {
        return this.f73821c.length;
    }

    @Override // io.odeeo.internal.p0.d
    public /* bridge */ /* synthetic */ void onDiscontinuity() {
        super.onDiscontinuity();
    }

    @Override // io.odeeo.internal.p0.d
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z10) {
        super.onPlayWhenReadyChanged(z10);
    }

    @Override // io.odeeo.internal.p0.d
    public void onPlaybackSpeed(float f10) {
    }

    @Override // io.odeeo.internal.p0.d
    public /* bridge */ /* synthetic */ void onRebuffer() {
        super.onRebuffer();
    }

    @Override // io.odeeo.internal.p0.d
    public /* bridge */ /* synthetic */ boolean shouldCancelChunkLoad(long j10, io.odeeo.internal.e0.a aVar, List list) {
        return super.shouldCancelChunkLoad(j10, aVar, list);
    }

    @Override // io.odeeo.internal.p0.d
    public abstract /* synthetic */ void updateSelectedTrack(long j10, long j11, long j12, List list, io.odeeo.internal.e0.c[] cVarArr);

    public b(k0 k0Var, int[] iArr, int i10) {
        int i11 = 0;
        io.odeeo.internal.s0.a.checkState(iArr.length > 0);
        this.f73822d = i10;
        this.f73819a = (k0) io.odeeo.internal.s0.a.checkNotNull(k0Var);
        int length = iArr.length;
        this.f73820b = length;
        this.f73823e = new t[length];
        for (int i12 = 0; i12 < iArr.length; i12++) {
            this.f73823e[i12] = k0Var.getFormat(iArr[i12]);
        }
        Arrays.sort(this.f73823e, new Comparator() { // from class: tb.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return io.odeeo.internal.p0.b.a((t) obj, (t) obj2);
            }
        });
        this.f73821c = new int[this.f73820b];
        while (true) {
            int i13 = this.f73820b;
            if (i11 >= i13) {
                this.f73824f = new long[i13];
                return;
            } else {
                this.f73821c[i11] = k0Var.indexOf(this.f73823e[i11]);
                i11++;
            }
        }
    }

    @Override // io.odeeo.internal.p0.d, io.odeeo.internal.p0.g
    public final int indexOf(int i10) {
        for (int i11 = 0; i11 < this.f73820b; i11++) {
            if (this.f73821c[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }
}
