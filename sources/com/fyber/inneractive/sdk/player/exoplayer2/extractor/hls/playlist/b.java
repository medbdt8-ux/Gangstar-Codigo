package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist;

import com.fyber.inneractive.sdk.player.exoplayer2.o;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f16846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f16847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f16848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f16849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f16850f;

    public b(String str, List list, List list2, List list3, o oVar, List list4) {
        super(str);
        this.f16846b = Collections.unmodifiableList(list);
        this.f16847c = Collections.unmodifiableList(list2);
        this.f16848d = Collections.unmodifiableList(list3);
        this.f16849e = oVar;
        this.f16850f = list4 != null ? Collections.unmodifiableList(list4) : null;
    }
}
