package com.google.android.exoplayer2.drm;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.upstream.e;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.z5;
import com.google.common.primitives.Ints;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f21885a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediaItem.f f21886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DrmSessionManager f21887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c.a f21888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f21889e;

    private DrmSessionManager a(MediaItem.f fVar) {
        c.a userAgent = this.f21888d;
        if (userAgent == null) {
            userAgent = new e.b().setUserAgent(this.f21889e);
        }
        Uri uri = fVar.f21180c;
        z zVar = new z(uri == null ? null : uri.toString(), fVar.f21185h, userAgent);
        z5 it = fVar.f21182e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zVar.setKeyRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        DefaultDrmSessionManager defaultDrmSessionManagerBuild = new DefaultDrmSessionManager.b().setUuidAndExoMediaDrmProvider(fVar.f21178a, FrameworkMediaDrm.f21869d).setMultiSession(fVar.f21183f).setPlayClearSamplesWithoutKeys(fVar.f21184g).setUseDrmSessionsForClearContent(Ints.toArray(fVar.f21187j)).build(zVar);
        defaultDrmSessionManagerBuild.setMode(0, fVar.getKeySetId());
        return defaultDrmSessionManagerBuild;
    }

    @Override // com.google.android.exoplayer2.drm.r
    public DrmSessionManager get(MediaItem mediaItem) {
        DrmSessionManager drmSessionManager;
        Assertions.checkNotNull(mediaItem.f21141b);
        MediaItem.f fVar = mediaItem.f21141b.f21211c;
        if (fVar == null || Util.f25287a < 18) {
            return DrmSessionManager.f21866a;
        }
        synchronized (this.f21885a) {
            try {
                if (!Util.areEqual(fVar, this.f21886b)) {
                    this.f21886b = fVar;
                    this.f21887c = a(fVar);
                }
                drmSessionManager = (DrmSessionManager) Assertions.checkNotNull(this.f21887c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return drmSessionManager;
    }

    public void setDrmHttpDataSourceFactory(@Nullable c.a aVar) {
        this.f21888d = aVar;
    }

    @Deprecated
    public void setDrmUserAgent(@Nullable String str) {
        this.f21889e = str;
    }
}
