package io.bidmachine.media3.exoplayer.drm;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.common.collect.z5;
import com.google.common.primitives.Ints;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.datasource.a;
import io.bidmachine.media3.datasource.c;
import io.bidmachine.media3.exoplayer.drm.DefaultDrmSessionManager;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class i implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f59290a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediaItem.DrmConfiguration f59291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q f59292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a.InterfaceC0832a f59293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f59294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.bidmachine.media3.exoplayer.upstream.d f59295f;

    private q a(MediaItem.DrmConfiguration drmConfiguration) {
        a.InterfaceC0832a userAgent = this.f59293d;
        if (userAgent == null) {
            userAgent = new c.b().setUserAgent(this.f59294e);
        }
        Uri uri = drmConfiguration.f57405c;
        e0 e0Var = new e0(uri == null ? null : uri.toString(), drmConfiguration.f57410h, userAgent);
        z5 it = drmConfiguration.f57407e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            e0Var.setKeyRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        DefaultDrmSessionManager.b useDrmSessionsForClearContent = new DefaultDrmSessionManager.b().setUuidAndExoMediaDrmProvider(drmConfiguration.f57403a, FrameworkMediaDrm.f59259d).setMultiSession(drmConfiguration.f57408f).setPlayClearSamplesWithoutKeys(drmConfiguration.f57409g).setUseDrmSessionsForClearContent(Ints.toArray(drmConfiguration.f57412j));
        io.bidmachine.media3.exoplayer.upstream.d dVar = this.f59295f;
        if (dVar != null) {
            useDrmSessionsForClearContent.setLoadErrorHandlingPolicy(dVar);
        }
        DefaultDrmSessionManager defaultDrmSessionManagerBuild = useDrmSessionsForClearContent.build(e0Var);
        defaultDrmSessionManagerBuild.setMode(0, drmConfiguration.getKeySetId());
        return defaultDrmSessionManagerBuild;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.s
    public q get(MediaItem mediaItem) {
        q qVar;
        Assertions.checkNotNull(mediaItem.f57363b);
        MediaItem.DrmConfiguration drmConfiguration = mediaItem.f57363b.f57448c;
        if (drmConfiguration == null) {
            return q.f59325a;
        }
        synchronized (this.f59290a) {
            try {
                if (!drmConfiguration.equals(this.f59291b)) {
                    this.f59291b = drmConfiguration;
                    this.f59292c = a(drmConfiguration);
                }
                qVar = (q) Assertions.checkNotNull(this.f59292c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return qVar;
    }

    public void setDrmHttpDataSourceFactory(@Nullable a.InterfaceC0832a interfaceC0832a) {
        this.f59293d = interfaceC0832a;
    }

    public void setDrmLoadErrorHandlingPolicy(io.bidmachine.media3.exoplayer.upstream.d dVar) {
        this.f59295f = dVar;
    }

    @Deprecated
    public void setDrmUserAgent(@Nullable String str) {
        this.f59294e = str;
    }
}
