package v8;

import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Assertions;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public abstract class l extends q7.e implements h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f82879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f82880g;

    @Override // q7.e, q7.a
    public void clear() {
        super.clear();
        this.f82879f = null;
    }

    @Override // v8.h
    public List<Cue> getCues(long j10) {
        return ((h) Assertions.checkNotNull(this.f82879f)).getCues(j10 - this.f82880g);
    }

    @Override // v8.h
    public long getEventTime(int i10) {
        return ((h) Assertions.checkNotNull(this.f82879f)).getEventTime(i10) + this.f82880g;
    }

    @Override // v8.h
    public int getEventTimeCount() {
        return ((h) Assertions.checkNotNull(this.f82879f)).getEventTimeCount();
    }

    @Override // v8.h
    public int getNextEventTimeIndex(long j10) {
        return ((h) Assertions.checkNotNull(this.f82879f)).getNextEventTimeIndex(j10 - this.f82880g);
    }

    public void setContent(long j10, h hVar, long j11) {
        this.f81929b = j10;
        this.f82879f = hVar;
        if (j11 != Long.MAX_VALUE) {
            j10 = j11;
        }
        this.f82880g = j10;
    }
}
