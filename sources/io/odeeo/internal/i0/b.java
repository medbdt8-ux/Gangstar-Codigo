package io.odeeo.internal.i0;

import io.odeeo.internal.f0.f;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<io.odeeo.internal.f0.a> f72601a;

    public b(List<io.odeeo.internal.f0.a> list) {
        this.f72601a = list;
    }

    @Override // io.odeeo.internal.f0.f
    public List<io.odeeo.internal.f0.a> getCues(long j10) {
        return this.f72601a;
    }

    @Override // io.odeeo.internal.f0.f
    public long getEventTime(int i10) {
        return 0L;
    }

    @Override // io.odeeo.internal.f0.f
    public int getEventTimeCount() {
        return 1;
    }

    @Override // io.odeeo.internal.f0.f
    public int getNextEventTimeIndex(long j10) {
        return -1;
    }
}
