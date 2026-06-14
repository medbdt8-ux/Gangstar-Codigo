package io.bidmachine.media3.extractor.text.ttml;

import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Util;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import v8.h;

/* JADX INFO: loaded from: classes9.dex */
final class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TtmlNode f62395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f62396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f62397c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f62398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f62399f;

    public e(TtmlNode ttmlNode, Map<String, d> map, Map<String, c> map2, Map<String, String> map3) {
        this.f62395a = ttmlNode;
        this.f62398e = map2;
        this.f62399f = map3;
        this.f62397c = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f62396b = ttmlNode.getEventTimesUs();
    }

    @Override // v8.h
    public List<Cue> getCues(long j10) {
        return this.f62395a.getCues(j10, this.f62397c, this.f62398e, this.f62399f);
    }

    @Override // v8.h
    public long getEventTime(int i10) {
        return this.f62396b[i10];
    }

    @Override // v8.h
    public int getEventTimeCount() {
        return this.f62396b.length;
    }

    @Override // v8.h
    public int getNextEventTimeIndex(long j10) {
        int iBinarySearchCeil = Util.binarySearchCeil(this.f62396b, j10, false, false);
        if (iBinarySearchCeil < this.f62396b.length) {
            return iBinarySearchCeil;
        }
        return -1;
    }
}
