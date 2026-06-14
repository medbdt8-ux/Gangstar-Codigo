package io.odeeo.internal.f0;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public abstract class l extends io.odeeo.internal.g.h implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public f f71934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f71935e;

    @Override // io.odeeo.internal.g.a
    public void clear() {
        super.clear();
        this.f71934d = null;
    }

    @Override // io.odeeo.internal.f0.f
    public List<a> getCues(long j10) {
        return ((f) io.odeeo.internal.s0.a.checkNotNull(this.f71934d)).getCues(j10 - this.f71935e);
    }

    @Override // io.odeeo.internal.f0.f
    public long getEventTime(int i10) {
        return ((f) io.odeeo.internal.s0.a.checkNotNull(this.f71934d)).getEventTime(i10) + this.f71935e;
    }

    @Override // io.odeeo.internal.f0.f
    public int getEventTimeCount() {
        return ((f) io.odeeo.internal.s0.a.checkNotNull(this.f71934d)).getEventTimeCount();
    }

    @Override // io.odeeo.internal.f0.f
    public int getNextEventTimeIndex(long j10) {
        return ((f) io.odeeo.internal.s0.a.checkNotNull(this.f71934d)).getNextEventTimeIndex(j10 - this.f71935e);
    }

    public void setContent(long j10, f fVar, long j11) {
        this.f72054b = j10;
        this.f71934d = fVar;
        if (j11 != Long.MAX_VALUE) {
            j10 = j11;
        }
        this.f71935e = j10;
    }
}
