package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public final class LoadEventInfo {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicLong f23595h = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DataSpec f23597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f23598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f23599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f23601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f23602g;

    public LoadEventInfo(long j10, DataSpec dataSpec, long j11) {
        this(j10, dataSpec, dataSpec.f24931a, Collections.emptyMap(), j11, 0L, 0L);
    }

    public static long getNewId() {
        return f23595h.getAndIncrement();
    }

    public LoadEventInfo(long j10, DataSpec dataSpec, Uri uri, Map<String, List<String>> map, long j11, long j12, long j13) {
        this.f23596a = j10;
        this.f23597b = dataSpec;
        this.f23598c = uri;
        this.f23599d = map;
        this.f23600e = j11;
        this.f23601f = j12;
        this.f23602g = j13;
    }
}
