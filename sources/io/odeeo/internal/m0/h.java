package io.odeeo.internal.m0;

import io.odeeo.internal.s0.g0;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class h implements io.odeeo.internal.f0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f73399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f73400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, g> f73401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, e> f73402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f73403e;

    public h(d dVar, Map<String, g> map, Map<String, e> map2, Map<String, String> map3) {
        this.f73399a = dVar;
        this.f73402d = map2;
        this.f73403e = map3;
        this.f73401c = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f73400b = dVar.getEventTimesUs();
    }

    @Override // io.odeeo.internal.f0.f
    public List<io.odeeo.internal.f0.a> getCues(long j10) {
        return this.f73399a.getCues(j10, this.f73401c, this.f73402d, this.f73403e);
    }

    @Override // io.odeeo.internal.f0.f
    public long getEventTime(int i10) {
        return this.f73400b[i10];
    }

    @Override // io.odeeo.internal.f0.f
    public int getEventTimeCount() {
        return this.f73400b.length;
    }

    @Override // io.odeeo.internal.f0.f
    public int getNextEventTimeIndex(long j10) {
        int iBinarySearchCeil = g0.binarySearchCeil(this.f73400b, j10, false, false);
        if (iBinarySearchCeil < this.f73400b.length) {
            return iBinarySearchCeil;
        }
        return -1;
    }
}
