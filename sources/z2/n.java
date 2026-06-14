package z2;

import com.google.android.exoplayer2.util.Assertions;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class n extends k2.f implements i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f83523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f83524f;

    @Override // k2.a
    public void clear() {
        super.clear();
        this.f83523e = null;
    }

    @Override // z2.i
    public List<b> getCues(long j10) {
        return ((i) Assertions.checkNotNull(this.f83523e)).getCues(j10 - this.f83524f);
    }

    @Override // z2.i
    public long getEventTime(int i10) {
        return ((i) Assertions.checkNotNull(this.f83523e)).getEventTime(i10) + this.f83524f;
    }

    @Override // z2.i
    public int getEventTimeCount() {
        return ((i) Assertions.checkNotNull(this.f83523e)).getEventTimeCount();
    }

    @Override // z2.i
    public int getNextEventTimeIndex(long j10) {
        return ((i) Assertions.checkNotNull(this.f83523e)).getNextEventTimeIndex(j10 - this.f83524f);
    }

    public void setContent(long j10, i iVar, long j11) {
        this.f77388b = j10;
        this.f83523e = iVar;
        if (j11 != Long.MAX_VALUE) {
            j10 = j11;
        }
        this.f83524f = j10;
    }
}
