package com.bumptech.glide.load.engine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f10824a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f10825b = new HashMap();

    p() {
    }

    private Map b(boolean z10) {
        return z10 ? this.f10825b : this.f10824a;
    }

    j a(s.b bVar, boolean z10) {
        return (j) b(z10).get(bVar);
    }

    void c(s.b bVar, j jVar) {
        b(jVar.l()).put(bVar, jVar);
    }

    void d(s.b bVar, j jVar) {
        Map mapB = b(jVar.l());
        if (jVar.equals(mapB.get(bVar))) {
            mapB.remove(bVar);
        }
    }
}
