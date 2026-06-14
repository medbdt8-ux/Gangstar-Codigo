package io.odeeo.internal.h;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class s extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.r0.m f72310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f72311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, List<String>> f72312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f72313d;

    public s(io.odeeo.internal.r0.m mVar, Uri uri, Map<String, List<String>> map, long j10, Throwable th) {
        super(th);
        this.f72310a = mVar;
        this.f72311b = uri;
        this.f72312c = map;
        this.f72313d = j10;
    }
}
