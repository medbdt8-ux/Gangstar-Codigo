package com.google.android.exoplayer2.text.ttml;

import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import z2.i;

/* JADX INFO: loaded from: classes5.dex */
final class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TtmlNode f24162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f24163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f24164c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f24165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f24166f;

    public e(TtmlNode ttmlNode, Map<String, d> map, Map<String, c> map2, Map<String, String> map3) {
        this.f24162a = ttmlNode;
        this.f24165e = map2;
        this.f24166f = map3;
        this.f24164c = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f24163b = ttmlNode.getEventTimesUs();
    }

    @Override // z2.i
    public List<z2.b> getCues(long j10) {
        return this.f24162a.getCues(j10, this.f24164c, this.f24165e, this.f24166f);
    }

    @Override // z2.i
    public long getEventTime(int i10) {
        return this.f24163b[i10];
    }

    @Override // z2.i
    public int getEventTimeCount() {
        return this.f24163b.length;
    }

    @Override // z2.i
    public int getNextEventTimeIndex(long j10) {
        int iBinarySearchCeil = Util.binarySearchCeil(this.f24163b, j10, false, false);
        if (iBinarySearchCeil < this.f24163b.length) {
            return iBinarySearchCeil;
        }
        return -1;
    }
}
