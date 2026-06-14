package io.bidmachine.media3.exoplayer.source;

import android.net.Uri;
import io.bidmachine.media3.datasource.DataSpec;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes9.dex */
public final class LoadEventInfo {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicLong f60440h = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f60441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DataSpec f60442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f60443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f60444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f60445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f60446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f60447g;

    public LoadEventInfo(long j10, DataSpec dataSpec, long j11) {
        this(j10, dataSpec, dataSpec.f58256a, Collections.emptyMap(), j11, 0L, 0L);
    }

    public static long getNewId() {
        return f60440h.getAndIncrement();
    }

    public LoadEventInfo(long j10, DataSpec dataSpec, Uri uri, Map<String, List<String>> map, long j11, long j12, long j13) {
        this.f60441a = j10;
        this.f60442b = dataSpec;
        this.f60443c = uri;
        this.f60444d = map;
        this.f60445e = j11;
        this.f60446f = j12;
        this.f60447g = j13;
    }
}
