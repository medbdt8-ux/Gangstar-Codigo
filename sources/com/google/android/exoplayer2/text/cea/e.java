package com.google.android.exoplayer2.text.cea;

import com.google.android.exoplayer2.util.Assertions;
import java.util.Collections;
import java.util.List;
import z2.i;

/* JADX INFO: loaded from: classes5.dex */
final class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f24054a;

    public e(List<z2.b> list) {
        this.f24054a = list;
    }

    @Override // z2.i
    public List<z2.b> getCues(long j10) {
        return j10 >= 0 ? this.f24054a : Collections.emptyList();
    }

    @Override // z2.i
    public long getEventTime(int i10) {
        Assertions.checkArgument(i10 == 0);
        return 0L;
    }

    @Override // z2.i
    public int getEventTimeCount() {
        return 1;
    }

    @Override // z2.i
    public int getNextEventTimeIndex(long j10) {
        return j10 < 0 ? 0 : -1;
    }
}
