package io.odeeo.internal.c0;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes10.dex */
public final class n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicLong f70627h = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f70628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.r0.m f70629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f70630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, List<String>> f70631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f70632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f70633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f70634g;

    public n(long j10, io.odeeo.internal.r0.m mVar, long j11) {
        this(j10, mVar, mVar.f74640a, Collections.emptyMap(), j11, 0L, 0L);
    }

    public static long getNewId() {
        return f70627h.getAndIncrement();
    }

    public n(long j10, io.odeeo.internal.r0.m mVar, Uri uri, Map<String, List<String>> map, long j11, long j12, long j13) {
        this.f70628a = j10;
        this.f70629b = mVar;
        this.f70630c = uri;
        this.f70631d = map;
        this.f70632e = j11;
        this.f70633f = j12;
        this.f70634g = j13;
    }
}
