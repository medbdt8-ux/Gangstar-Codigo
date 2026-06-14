package com.fyber.inneractive.sdk.cache.session;

import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends HashMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15165a = 25;

    public a() {
        for (com.fyber.inneractive.sdk.cache.session.enums.c cVar : com.fyber.inneractive.sdk.cache.session.enums.c.values()) {
            if (cVar != com.fyber.inneractive.sdk.cache.session.enums.c.NONE) {
                put(cVar, new k(this.f15165a));
            }
        }
    }
}
