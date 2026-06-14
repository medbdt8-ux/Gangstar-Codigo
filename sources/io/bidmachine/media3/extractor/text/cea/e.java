package io.bidmachine.media3.extractor.text.cea;

import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Assertions;
import java.util.Collections;
import java.util.List;
import v8.h;

/* JADX INFO: loaded from: classes9.dex */
final class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f62271a;

    public e(List<Cue> list) {
        this.f62271a = list;
    }

    @Override // v8.h
    public List<Cue> getCues(long j10) {
        return j10 >= 0 ? this.f62271a : Collections.emptyList();
    }

    @Override // v8.h
    public long getEventTime(int i10) {
        Assertions.checkArgument(i10 == 0);
        return 0L;
    }

    @Override // v8.h
    public int getEventTimeCount() {
        return 1;
    }

    @Override // v8.h
    public int getNextEventTimeIndex(long j10) {
        return j10 < 0 ? 0 : -1;
    }
}
