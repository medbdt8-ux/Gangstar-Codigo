package io.odeeo.internal.g0;

import io.odeeo.internal.f0.f;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<io.odeeo.internal.f0.a> f72167a;

    public d(List<io.odeeo.internal.f0.a> list) {
        this.f72167a = list;
    }

    @Override // io.odeeo.internal.f0.f
    public List<io.odeeo.internal.f0.a> getCues(long j10) {
        return j10 >= 0 ? this.f72167a : Collections.emptyList();
    }

    @Override // io.odeeo.internal.f0.f
    public long getEventTime(int i10) {
        io.odeeo.internal.s0.a.checkArgument(i10 == 0);
        return 0L;
    }

    @Override // io.odeeo.internal.f0.f
    public int getEventTimeCount() {
        return 1;
    }

    @Override // io.odeeo.internal.f0.f
    public int getNextEventTimeIndex(long j10) {
        return j10 < 0 ? 0 : -1;
    }
}
