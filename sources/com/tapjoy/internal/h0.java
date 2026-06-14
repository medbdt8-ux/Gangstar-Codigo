package com.tapjoy.internal;

import androidx.work.WorkRequest;
import com.unity3d.ads.BuildConfig;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Map f53326f = Collections.unmodifiableMap(new HashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f53327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f53328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f53329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f53330e;

    public h0() {
        this.f53355a.add(new i());
        i iVar = new i();
        this.f53355a.add(iVar);
        this.f53327b = iVar;
        i iVar2 = new i();
        this.f53355a.add(iVar2);
        this.f53328c = iVar2;
        iVar2.f53343a = new ConcurrentHashMap();
        i iVar3 = new i();
        this.f53355a.add(iVar3);
        this.f53329d = iVar3;
        i iVar4 = new i();
        this.f53355a.add(iVar4);
        this.f53330e = iVar4;
        i iVar5 = new i();
        this.f53355a.add(iVar5);
        HashMap map = new HashMap();
        map.put("placement_request_content_retry_timeout", -1);
        map.put("placement_request_content_retry_backoff", Arrays.asList(0L, 500L, Long.valueOf(WorkRequest.MIN_BACKOFF_MILLIS), Double.valueOf(2.0d)));
        iVar5.f53343a = map;
    }

    public final void a(HashMap map) {
        Map map2;
        Map map3;
        if (map != null) {
            map2 = (Map) map.get("final");
            map3 = (Map) map.get(BuildConfig.FLAVOR);
        } else {
            map2 = null;
            map3 = null;
        }
        this.f53327b.f53343a = map2;
        this.f53330e.f53343a = map3;
        setChanged();
    }
}
