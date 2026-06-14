package io.odeeo.internal.h;

import android.net.Uri;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.odeeo.internal.d.z;
import io.odeeo.internal.h.c;
import io.odeeo.internal.r0.q;
import io.odeeo.internal.r0.t;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.w0.q3;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f72266a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    public z.f f72267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lock")
    public h f72268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public t.b f72269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f72270e;

    @RequiresApi(18)
    public final h a(z.f fVar) {
        t.b userAgent = this.f72269d;
        if (userAgent == null) {
            userAgent = new q.b().setUserAgent(this.f72270e);
        }
        Uri uri = fVar.f71424c;
        p pVar = new p(uri == null ? null : uri.toString(), fVar.f71429h, userAgent);
        q3<Map.Entry<String, String>> it = fVar.f71426e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            pVar.setKeyRequestProperty(next.getKey(), next.getValue());
        }
        c cVarBuild = new c.b().setUuidAndExoMediaDrmProvider(fVar.f71422a, o.f72302d).setMultiSession(fVar.f71427f).setPlayClearSamplesWithoutKeys(fVar.f71428g).setUseDrmSessionsForClearContent(io.odeeo.internal.y0.d.toArray(fVar.f71431j)).build(pVar);
        cVarBuild.setMode(0, fVar.getKeySetId());
        return cVarBuild;
    }

    @Override // io.odeeo.internal.h.i
    public h get(z zVar) {
        h hVar;
        io.odeeo.internal.s0.a.checkNotNull(zVar.f71387b);
        z.f fVar = zVar.f71387b.f71455c;
        if (fVar == null || g0.f74881a < 18) {
            return h.f72286a;
        }
        synchronized (this.f72266a) {
            try {
                if (!g0.areEqual(fVar, this.f72267b)) {
                    this.f72267b = fVar;
                    this.f72268c = a(fVar);
                }
                hVar = (h) io.odeeo.internal.s0.a.checkNotNull(this.f72268c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public void setDrmHttpDataSourceFactory(@Nullable t.b bVar) {
        this.f72269d = bVar;
    }

    public void setDrmUserAgent(@Nullable String str) {
        this.f72270e = str;
    }
}
