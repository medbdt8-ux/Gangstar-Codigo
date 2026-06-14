package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f16861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f16862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f16863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f16864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f16866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f16867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f16868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f16869k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f16870l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f16871m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List f16872n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f16873o;

    public d(int i10, String str, long j10, long j11, boolean z10, int i11, int i12, int i13, long j12, boolean z11, boolean z12, c cVar, List list, List list2) {
        super(str);
        this.f16860b = i10;
        this.f16862d = j11;
        this.f16863e = z10;
        this.f16864f = i11;
        this.f16865g = i12;
        this.f16866h = i13;
        this.f16867i = j12;
        this.f16868j = z11;
        this.f16869k = z12;
        this.f16870l = cVar;
        this.f16871m = Collections.unmodifiableList(list);
        if (list.isEmpty()) {
            this.f16873o = 0L;
        } else {
            c cVar2 = (c) list.get(list.size() - 1);
            this.f16873o = cVar2.f16854d + cVar2.f16852b;
        }
        this.f16861c = j10 == -9223372036854775807L ? -9223372036854775807L : j10 >= 0 ? j10 : this.f16873o + j10;
        this.f16872n = Collections.unmodifiableList(list2);
    }
}
